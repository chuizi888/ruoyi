package com.ruoyi.interview.domain.entity;

/**
 * @author myy on 2025/6/27
 */
import com.ruoyi.interview.domain.InterviewDimensionScore;

import java.math.BigDecimal;

/**
 * 维度详情对象
 */
public class ReportDimensionDetail extends InterviewDimensionScore {

    /**
     * 维度名称
     */
    private String dimensionName;
    /**
     * 维度描述
     */
    private String description;
    /**
     * 维度权重
     */
    private BigDecimal weight;
    /**
     * 维度排序
     */
    private Long sort;

    public String getDimensionName() {
        return dimensionName;
    }

    public void setDimensionName(String dimensionName) {
        this.dimensionName = dimensionName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public Long getSort() {
        return sort;
    }

    public void setSort(Long sort) {
        this.sort = sort;
    }
}
