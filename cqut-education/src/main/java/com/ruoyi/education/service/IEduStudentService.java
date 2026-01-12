package com.ruoyi.education.service;

import java.util.List;
import com.ruoyi.education.domain.EduStudent;

/**
 * 学生管理Service接口
 * 
 * @author Myy
 * @date 2025-06-12
 */
public interface IEduStudentService 
{
    /**
     * 查询学生管理
     * 
     * @param id 学生管理主键
     * @return 学生管理
     */
    public EduStudent selectEduStudentById(Long id);

    /**
     * 查询学生管理列表
     * 
     * @param eduStudent 学生管理
     * @return 学生管理集合
     */
    public List<EduStudent> selectEduStudentList(EduStudent eduStudent);

    /**
     * 新增学生管理
     * 
     * @param eduStudent 学生管理
     * @return 结果
     */
    public int insertEduStudent(EduStudent eduStudent);

    /**
     * 修改学生管理
     * 
     * @param eduStudent 学生管理
     * @return 结果
     */
    public int updateEduStudent(EduStudent eduStudent);

    /**
     * 批量删除学生管理
     * 
     * @param ids 需要删除的学生管理主键集合
     * @return 结果
     */
    public int deleteEduStudentByIds(Long[] ids);

    /**
     * 删除学生管理信息
     * 
     * @param id 学生管理主键
     * @return 结果
     */
    public int deleteEduStudentById(Long id);
}
