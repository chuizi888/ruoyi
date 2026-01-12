package com.ruoyi.education.service.impl;

import java.util.Arrays;
import java.util.List;

import com.ruoyi.education.mapper.EduClassMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.education.mapper.EduStudentMapper;
import com.ruoyi.education.domain.EduStudent;
import com.ruoyi.education.service.IEduStudentService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 学生管理Service业务层处理
 * 
 * @author Myy
 * @date 2025-06-12
 */
@Service
public class EduStudentServiceImpl implements IEduStudentService 
{
    @Autowired
    private EduStudentMapper eduStudentMapper;

    @Autowired
    private EduClassMapper eduClassMapper;

    /**
     * 查询学生管理
     * 
     * @param id 学生管理主键
     * @return 学生管理
     */
    @Override
    public EduStudent selectEduStudentById(Long id)
    {
        return eduStudentMapper.selectEduStudentById(id);
    }

    /**
     * 查询学生管理列表
     * 
     * @param eduStudent 学生管理
     * @return 学生管理
     */
    @Override
    public List<EduStudent> selectEduStudentList(EduStudent eduStudent)
    {
        return eduStudentMapper.selectEduStudentList(eduStudent);
    }

    /**
     * 新增学生管理
     * 
     * @param eduStudent 学生管理
     * @return 结果
     */
    @Override
    public int insertEduStudent(EduStudent eduStudent)
    {
         eduStudentMapper.insertEduStudent(eduStudent);

         return eduClassMapper.increaseStudentCount(eduStudent.getClassNumber());
    }

    /**
     * 修改学生管理
     * 
     * @param eduStudent 学生管理
     * @return 结果
     */
    @Override
    @Transactional
    public int updateEduStudent(EduStudent eduStudent)
    {
        Long classNumber = eduStudentMapper.selectEduStudentById(eduStudent.getId()).getClassNumber();
        if(classNumber != eduStudent.getClassNumber()){
            eduClassMapper.decrementStudentCount(classNumber);
            eduClassMapper.increaseStudentCount(eduStudent.getClassNumber());
        }
        return eduStudentMapper.updateEduStudent(eduStudent);
    }

    /**
     * 批量删除学生管理
     * 
     * @param ids 需要删除的学生管理主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteEduStudentByIds(Long[] ids)
    {
         Arrays.stream(ids).forEach(id -> {
              Long classNumber = eduStudentMapper.selectEduStudentById(id).getClassNumber();
              eduClassMapper.decrementStudentCount(classNumber);
         });
        eduStudentMapper.deleteEduStudentByIds(ids);
         return 1;
    }



    /**
     * 删除学生管理信息
     * 
     * @param id 学生管理主键
     * @return 结果
     */
    @Override
    public int deleteEduStudentById(Long id)
    {
        return eduStudentMapper.deleteEduStudentById(id);
    }
}
