package com.ruoyi.interview.domain.entity;

/**
 * @author myy on 2025/6/27
 */
import java.math.BigDecimal;
import java.util.Date;

public class ReportListEntity {
    /**
     * 面试报告ID
     */
    private Long reportId;
    /**
     * 面试记录ID
     */
    private Long recordId;
    /**
     * 职位名称
     */
    private String positionName;
    /**
     * 面试开始时间
     */
    private Date startTime;
    /**
     * 面试结束时间
     */
    private Date endTime;
    /**
     * 综合评分
     */
    private BigDecimal overallScore;

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public String getPositionName() {
        return positionName;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public BigDecimal getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(BigDecimal overallScore) {
        this.overallScore = overallScore;
    }
}