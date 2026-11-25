package com.score.service;

import com.github.pagehelper.PageInfo;
import com.score.bean.TClass;
import java.util.List;

public interface TClassService {
    /**
     * 分页查询所有班级
     */
    PageInfo<TClass> getAll(TClass tClass, int page, int limit);
    
    /**
     * 查询所有班级（不分页，用于下拉框）
     */
    List<TClass> selectAllClass();
    
    /**
     * 根据ID查询班级
     */
    TClass selectByPrimaryKey(Integer classId);
    
    /**
     * 添加班级
     */
    Integer addClass(TClass tClass);
    
    /**
     * 更新班级
     */
    Integer updateClass(TClass tClass);
    
    /**
     * 删除班级
     */
    Integer deleteClass(Integer classId);
    
    /**
     * 查询班级统计信息
     */
    TClass getClassStatistics(Integer classId);
    
    /**
     * 查询所有班级统计信息
     */
    List<TClass> getAllClassStatistics();
}





