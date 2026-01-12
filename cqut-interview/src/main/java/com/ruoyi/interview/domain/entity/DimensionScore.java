package com.ruoyi.interview.domain.entity;

import java.math.BigDecimal;

public class DimensionScore {
    /**
     * 维度ID
     */
    private Long dimension_id;
    /**
     * 维度名称
     */
    private String dimension_name;
    /**
     * 维度得分
     */
    private BigDecimal score;
    /**
     * 维度评价
     */
    private String evaluation;

    public DimensionScore() {
    }

    public DimensionScore(Long dimension_id, String dimension_name, BigDecimal score, String evaluation) {
        this.dimension_id = dimension_id;
        this.dimension_name = dimension_name;
        this.score = score;
        this.evaluation = evaluation;
    }

    public Long getDimension_id() {
        return dimension_id;
    }

    public void setDimension_id(Long dimension_id) {
        this.dimension_id = dimension_id;
    }

    public String getDimension_name() {
        return dimension_name;
    }

    public void setDimension_name(String dimension_name) {
        this.dimension_name = dimension_name;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public String getEvaluation() {
        return evaluation;
    }

    public void setEvaluation(String evaluation) {
        this.evaluation = evaluation;
    }
}