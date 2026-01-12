package com.ruoyi.interview.domain.VO;

import java.util.List;

/**
 * @author myy on 2025/6/16
 */
public class DeepSeekResponseData {
    private List<DeepSeekQuestionVO> questions;

    public List<DeepSeekQuestionVO> getQuestions() {
        return questions;
    }

    public void setQuestions(List<DeepSeekQuestionVO> questions) {
        this.questions = questions;
    }
}
