package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduClass;

/**
 * 班级管理Mapper接口
 * 
 * @author Myy
 * @date 2025-06-12
 */
public interface EduClassMapper 
{
    /**
     * 查询班级管理
     * 
     * @param id 班级管理主键
     * @return 班级管理
     */
    public EduClass selectEduClassById(Long id);

    /**
     * 查询班级管理列表
     * 
     * @param eduClass 班级管理
     * @return 班级管理集合
     */
    public List<EduClass> selectEduClassList(EduClass eduClass);

    /**
     * 新增班级管理
     * 
     * @param eduClass 班级管理
     * @return 结果
     */
    public int insertEduClass(EduClass eduClass);

    /**
     * 修改班级管理
     * 
     * @param eduClass 班级管理
     * @return 结果
     */
    public int updateEduClass(EduClass eduClass);

    /**
     * 删除班级管理
     * 
     * @param id 班级管理主键
     * @return 结果
     */
    public int deleteEduClassById(Long id);

    /**
     * 批量删除班级管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEduClassByIds(Long[] ids);

    int increaseStudentCount(Long classNumber);

    List<EduClass> selectAll();

    void decrementStudentCount(Long classNumber);

}
