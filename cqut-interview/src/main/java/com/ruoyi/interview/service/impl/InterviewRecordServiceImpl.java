package com.ruoyi.interview.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.interview.domain.InterviewQuestion;
import com.ruoyi.interview.domain.VO.DeepSeekQuestionVO;
import com.ruoyi.interview.domain.VO.DeepSeekResponseData;
import com.ruoyi.interview.mapper.InterviewQuestionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.interview.mapper.InterviewRecordMapper;
import com.ruoyi.interview.domain.InterviewRecord;
import com.ruoyi.interview.service.IInterviewRecordService;

/**
 * 模拟面试记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-06-16
 */
@Service
public class InterviewRecordServiceImpl implements IInterviewRecordService 
{
    @Autowired
    private InterviewRecordMapper interviewRecordMapper;
    @Autowired
    private InterviewQuestionMapper interviewQuestionMapper;
    /**
     * 查询模拟面试记录
     * 
     * @param id 模拟面试记录主键
     * @return 模拟面试记录
     */
    @Override
    public InterviewRecord selectInterviewRecordById(Long id)
    {
        return interviewRecordMapper.selectInterviewRecordById(id);
    }

    /**
     * 查询模拟面试记录列表
     * 
     * @param interviewRecord 模拟面试记录
     * @return 模拟面试记录
     */
    @Override
    public List<InterviewRecord> selectInterviewRecordList(InterviewRecord interviewRecord)
    {
        return interviewRecordMapper.selectInterviewRecordList(interviewRecord);
    }

    /**
     * 新增模拟面试记录
     * 
     * @param interviewRecord 模拟面试记录
     * @return 结果
     */
    @Override
    public int insertInterviewRecord(InterviewRecord interviewRecord)
    {
        interviewRecord.setCreateTime(DateUtils.getNowDate());
        return interviewRecordMapper.insertInterviewRecord(interviewRecord);
    }

    /**
     * 修改模拟面试记录
     * 
     * @param interviewRecord 模拟面试记录
     * @return 结果
     */
    @Override
    public int updateInterviewRecord(InterviewRecord interviewRecord)
    {
        interviewRecord.setUpdateTime(DateUtils.getNowDate());
        return interviewRecordMapper.updateInterviewRecord(interviewRecord);
    }

    /**
     * 批量删除模拟面试记录
     * 
     * @param ids 需要删除的模拟面试记录主键
     * @return 结果
     */
    @Override
    public int deleteInterviewRecordByIds(Long[] ids)
    {
        return interviewRecordMapper.deleteInterviewRecordByIds(ids);
    }

    /**
     * 删除模拟面试记录信息
     * 
     * @param id 模拟面试记录主键
     * @return 结果
     */
    @Override
    public int deleteInterviewRecordById(Long id)
    {
        return interviewRecordMapper.deleteInterviewRecordById(id);
    }

    @Override
    public Long generateRecord(Long positionId, String message) {
        Long wxUserId = SecurityUtils.getLoginUser().getUserId();
        InterviewRecord record = new InterviewRecord();
        record.setPositionId(positionId);
        record.setUserId(wxUserId);
        interviewRecordMapper.insertInterviewRecord(record);
        
        // 处理包含```json前缀的情况
        if (message.contains("```json")) {
            message = message.substring(message.indexOf("{"), message.lastIndexOf("}") + 1);
        }
        // 确保message是纯JSON格式
        message = message.trim();
        if (!message.startsWith("{")) {
            message = message.substring(message.indexOf("{"), message.lastIndexOf("}") + 1);
        }
        
        DeepSeekResponseData data = JSONObject.parseObject(message, DeepSeekResponseData.class);
        List<DeepSeekQuestionVO> questions = data.getQuestions();
        List<InterviewQuestion> interviewQuestions = new ArrayList<InterviewQuestion>();
        for (int i = 0; i < questions.size(); i++) {
            DeepSeekQuestionVO question = questions.get(i);
            InterviewQuestion interviewQuestion = new InterviewQuestion();
            interviewQuestion.setRecordId(record.getId());
            interviewQuestion.setQuestionNo((long)i);
            interviewQuestion.setContent(question.getText());
            interviewQuestion.setQuestionPrompt(question.getSample_answer());
            interviewQuestion.setCreateTime(new Date());
            interviewQuestions.add(interviewQuestion);
        }
        interviewQuestionMapper.insertInterviewQuestionBatch(interviewQuestions);
        return record.getId();
    }

    public List<InterviewQuestion> start(Long recordId){
        InterviewRecord record =  interviewRecordMapper.selectInterviewRecordById(recordId);
        record.setStartTime(new Date());
        record.setStatus("0");
        interviewRecordMapper.updateInterviewRecord(record);

        //查询面试题目
        InterviewQuestion query = new InterviewQuestion();
        query.setRecordId(recordId);
        List<InterviewQuestion> InterviewQuestions = interviewQuestionMapper.selectInterviewQuestionList(query);
        return InterviewQuestions;
    }
}
