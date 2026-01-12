package com.ruoyi.education.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.education.mapper.EduClassMapper;
import com.ruoyi.education.domain.EduClass;
import com.ruoyi.education.service.EduClassService;

/**
 * 班级管理Service业务层处理
 * 
 * @author Myy
 * @date 2025-06-12
 */
@Service
public class EduClassServiceImpl implements EduClassService
{
    @Autowired
    private EduClassMapper eduClassMapper;

    /**
     * 查询班级管理
     * 
     * @param id 班级管理主键
     * @return 班级管理
     */
    @Override
    public EduClass selectEduClassById(Long id)
    {
        return eduClassMapper.selectEduClassById(id);
    }

    /**
     * 查询班级管理列表
     * 
     * @param eduClass 班级管理
     * @return 班级管理
     */
    @Override
    public List<EduClass> selectEduClassList(EduClass eduClass)
    {
        return eduClassMapper.selectEduClassList(eduClass);
    }

    /**
     * 新增班级管理
     * 
     * @param eduClass 班级管理
     * @return 结果
     */
    @Override
    public int insertEduClass(EduClass eduClass)
    {
        eduClass.setCreateTime(DateUtils.getNowDate());
        return eduClassMapper.insertEduClass(eduClass);
    }

    /**
     * 修改班级管理
     * 
     * @param eduClass 班级管理
     * @return 结果
     */
    @Override
    public int updateEduClass(EduClass eduClass)
    {
        eduClass.setUpdateTime(DateUtils.getNowDate());
        return eduClassMapper.updateEduClass(eduClass);
    }

    /**
     * 批量删除班级管理
     * 
     * @param ids 需要删除的班级管理主键
     * @return 结果
     */
    @Override
    public int deleteEduClassByIds(Long[] ids)
    {
        return eduClassMapper.deleteEduClassByIds(ids);
    }

    /**
     * 删除班级管理信息
     * 
     * @param id 班级管理主键
     * @return 结果
     */
    @Override
    public int deleteEduClassById(Long id)
    {
        return eduClassMapper.deleteEduClassById(id);
    }

    @Override
    public List<EduClass> listAll(){
        return eduClassMapper.selectAll();
    }
}
