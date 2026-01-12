package com.ruoyi.web.controller.interview;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.interview.domain.InterviewDimension;
import com.ruoyi.interview.domain.InterviewPosition;
import com.ruoyi.interview.domain.InterviewQuestion;
import com.ruoyi.interview.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.web.util.ChatUtil;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author myy on 2025/6/16
 */

@RestController
@RequestMapping("/interview/question")
public class InterviewQuestionController {
    @Autowired
    private IInterviewPositionService interviewPositionService;
    @Autowired
    private IInterviewDimensionService interviewDimensionService;
    @Autowired
    private IInterviewRecordService interviewRecordService;
    @Autowired
    private IInterviewQuestionService interviewQuestionService;
    @Autowired
    private IInterviewAnswerService interviewAnswerService;

    private static final int QUESTION_NUMBER = 5;

    @GetMapping("/genQuestion")
    public AjaxResult genQuestion(Long positionId) {
        InterviewPosition interviewPosition = interviewPositionService.selectInterviewPositionById(positionId);
        List<InterviewDimension> dimentionList =  interviewDimensionService.selectDimensionsByPositionId(positionId);
        String dimension = genDimensionPrompt(dimentionList);
        IQuestionGenerateService service = ChatUtil.getService(IQuestionGenerateService.class);
        String message = service.generateQuestionByPosition(interviewPosition.getName(), QUESTION_NUMBER,dimension);
        Long recordId = interviewRecordService.generateRecord(positionId,message);
        return AjaxResult.success(recordId);
    }

    private String genDimensionPrompt(List<InterviewDimension> dimentionList) {
         return dimentionList.stream().map(dimension ->{
           return  "[" + dimension.getName() +"("+dimension.getWeight()+")]";
        }).collect(Collectors.joining("、"));
    }


    @GetMapping("/getQuestions")
    public AjaxResult getQuestions(Long recordId) {
        InterviewQuestion interviewQuestion = new InterviewQuestion();
        interviewQuestion.setRecordId(recordId);
        List<InterviewQuestion> interviewQuestions = interviewQuestionService.selectInterviewQuestionList(interviewQuestion);
        return AjaxResult.success(interviewQuestions);
    }

}
