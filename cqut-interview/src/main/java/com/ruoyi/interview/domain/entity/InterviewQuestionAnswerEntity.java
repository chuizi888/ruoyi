package com.ruoyi.interview.domain.entity;

/**
 * @author myy on 2025/6/27
 */
public class InterviewQuestionAnswerEntity {
    private String questionId;
    private String answerId;
    private String questionContent;
    private String answerContent;

    public InterviewQuestionAnswerEntity() {

    }

    public InterviewQuestionAnswerEntity(String answerContent, String questionContent, String answerId, String questionId) {
        this.answerContent = answerContent;
        this.questionContent = questionContent;
        this.answerId = answerId;
        this.questionId = questionId;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public String getAnswerId() {
        return answerId;
    }

    public void setAnswerId(String answerId) {
        this.answerId = answerId;
    }

    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }

    public String getAnswerContent() {
        return answerContent;
    }

    public void setAnswerContent(String answerContent) {
        this.answerContent = answerContent;
    }



}
