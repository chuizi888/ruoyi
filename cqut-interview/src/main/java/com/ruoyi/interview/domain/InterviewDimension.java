package com.ruoyi.interview.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 面试维度对象 interview_dimension
 * 
 * @author ruoyi
 * @date 2025-06-16
 */
public class InterviewDimension extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 维度ID */
    private Long id;

    /** 关联岗位ID */
    @Excel(name = "关联岗位ID")
    private Long positionId;

    /** 维度名称 */
    @Excel(name = "维度名称")
    private String name;

    /** 维度描述 */
    @Excel(name = "维度描述")
    private String description;

    /** 权重(0-1) */
    @Excel(name = "权重(0-1)")
    private BigDecimal weight;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private Long sort;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setPositionId(Long positionId) 
    {
        this.positionId = positionId;
    }

    public Long getPositionId() 
    {
        return positionId;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setWeight(BigDecimal weight) 
    {
        this.weight = weight;
    }

    public BigDecimal getWeight() 
    {
        return weight;
    }

    public void setSort(Long sort) 
    {
        this.sort = sort;
    }

    public Long getSort() 
    {
        return sort;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("positionId", getPositionId())
            .append("name", getName())
            .append("description", getDescription())
            .append("weight", getWeight())
            .append("sort", getSort())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
