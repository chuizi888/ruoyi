package com.ruoyi.interview.domain.entity;

/**
 * @author myy on 2025/6/27
 */
import com.ruoyi.interview.domain.InterviewReport;

import java.util.List;

/**
 * 报告详情实体类
 */
public class ReportDetailEntity extends InterviewReport {
    /**
     * 岗位名称
     */
    private String positionName;
    /**
     * 维度评分详情
     */
    private List<ReportDimensionDetail> dimensionDetails;

    public String getPositionName() {
        return positionName;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }

    public List<ReportDimensionDetail> getDimensionDetails() {
        return dimensionDetails;
    }

    public void setDimensionDetails(List<ReportDimensionDetail> dimensionDetails) {
        this.dimensionDetails = dimensionDetails;
    }
}