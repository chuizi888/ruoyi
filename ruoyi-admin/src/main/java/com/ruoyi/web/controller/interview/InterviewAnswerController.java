package com.ruoyi.web.controller.interview;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.HuaWeiSISUtils;
import com.ruoyi.common.utils.QiNiuUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.interview.domain.InterviewAnswer;
import com.ruoyi.interview.service.IInterviewAnswerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 面试回答Controller
 * 
 * @author ruoyi
 * @date 2025-06-24
 */
@RestController
@RequestMapping("/interview/answer")
public class InterviewAnswerController extends BaseController
{
    @Autowired
    private IInterviewAnswerService interviewAnswerService;

    /**
     * 查询面试回答列表
     */
    @PreAuthorize("@ss.hasPermi('interview:answer:list')")
    @GetMapping("/list")
    public TableDataInfo list(InterviewAnswer interviewAnswer)
    {
        startPage();
        List<InterviewAnswer> list = interviewAnswerService.selectInterviewAnswerList(interviewAnswer);
        return getDataTable(list);
    }

    /**
     * 导出面试回答列表
     */
    @PreAuthorize("@ss.hasPermi('interview:answer:export')")
    @Log(title = "面试回答", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, InterviewAnswer interviewAnswer)
    {
        List<InterviewAnswer> list = interviewAnswerService.selectInterviewAnswerList(interviewAnswer);
        ExcelUtil<InterviewAnswer> util = new ExcelUtil<InterviewAnswer>(InterviewAnswer.class);
        util.exportExcel(response, list, "面试回答数据");
    }

    /**
     * 获取面试回答详细信息
     */
    @PreAuthorize("@ss.hasPermi('interview:answer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(interviewAnswerService.selectInterviewAnswerById(id));
    }

    /**
     * 新增面试回答
     */
    @PreAuthorize("@ss.hasPermi('interview:answer:add')")
    @Log(title = "面试回答", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody InterviewAnswer interviewAnswer)
    {
        return toAjax(interviewAnswerService.insertInterviewAnswer(interviewAnswer));
    }

    /**
     * 修改面试回答
     */
    @PreAuthorize("@ss.hasPermi('interview:answer:edit')")
    @Log(title = "面试回答", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody InterviewAnswer interviewAnswer)
    {
        return toAjax(interviewAnswerService.updateInterviewAnswer(interviewAnswer));
    }

    /**
     * 删除面试回答
     */
    @PreAuthorize("@ss.hasPermi('interview:answer:remove')")
    @Log(title = "面试回答", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(interviewAnswerService.deleteInterviewAnswerByIds(ids));
    }

    @PostMapping("/handleAnswer")
    public AjaxResult submitAnswer(MultipartFile file, Long questionId) throws IOException {
        if (file == null || file.isEmpty()) {
            return AjaxResult.error("文件不能为空");
        }

        try {
            String fileName = file.getOriginalFilename();
            // 如果没有传入questionId，则从文件名中提取
            if (questionId == null) {
                if (fileName != null && fileName.contains(".") && fileName.contains("_")) {
                    String fileNameWithoutExt = fileName.split("\\.")[0];
                    String questionIdStr = fileNameWithoutExt.substring(fileNameWithoutExt.lastIndexOf("_")+1);
                    questionId = Long.parseLong(questionIdStr);
                } else {
                    return AjaxResult.error("无法从文件名中提取问题ID，且未提供questionId参数");
                }
            }

            // 上传文件到七牛云
            QiNiuUtils.upload(file.getInputStream(), fileName);

            // 检查是否已存在相同question_id的记录
            InterviewAnswer interviewAnswer = new InterviewAnswer();
            interviewAnswer.setQuestionId(questionId);

            // 查询是否已存在
            List<InterviewAnswer> existingAnswers = interviewAnswerService.selectInterviewAnswerList(interviewAnswer);

            // 使用不带token的URL存储在数据库中
            final String fileUrl = Constants.QINIU_URL_PREFIX + fileName;

            if (existingAnswers != null && !existingAnswers.isEmpty()) {
                // 已存在记录，执行更新
                InterviewAnswer existingAnswer = existingAnswers.get(0);
                existingAnswer.setAudioUrl(fileUrl);
                interviewAnswerService.updateInterviewAnswer(existingAnswer);
                interviewAnswer = existingAnswer; // 使用现有记录
            } else {
                // 不存在记录，执行插入
                interviewAnswer.setAudioUrl(fileUrl);
                interviewAnswerService.insertInterviewAnswer(interviewAnswer);
            }

            final Long answerId = interviewAnswer.getId();
            final String finalFileName = fileName;

            // 使用线程池处理异步任务
            java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
                try {
                    // 使用带token的URL提供给华为云
                    String accessibleUrl = QiNiuUtils.getDownloadUrl(finalFileName);
                    String jobId = HuaWeiSISUtils.doSubmit(accessibleUrl);

                    if (jobId != null) {
                        Map<String,Object> map = HuaWeiSISUtils.getResult(jobId);
                        if (map != null) {
                            InterviewAnswer interviewAnswer1 = interviewAnswerService.selectInterviewAnswerById(answerId);
                            if (interviewAnswer1 != null) {
                                Integer audioDuration = (Integer) map.get("audioDuration");
                                if (audioDuration != null) {
                                    interviewAnswer1.setDuration(audioDuration.longValue());
                                }
                                interviewAnswer1.setContent((String) map.get("text"));
                                interviewAnswerService.updateInterviewAnswer(interviewAnswer1);
                            }
                        }
                    }
                } catch (Exception e) {
                    // 捕获所有异常，防止线程崩溃
                    logger.error("处理音频识别任务失败", e);
                }
            });

            return AjaxResult.success();
        } catch (Exception e) {
            logger.error("提交答案失败", e);
            return AjaxResult.error("提交答案失败：" + e.getMessage());
        }
    }
}
