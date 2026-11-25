package com.score.dao;

import com.score.bean.TClass;
import java.util.List;

public interface TClassMapper {
    /**
     * 查询所有班级
     */
    List<TClass> selectAll(TClass tClass);
    
    /**
     * 根据ID查询班级
     */
    TClass selectByPrimaryKey(Integer classId);
    
    /**
     * 插入班级
     */
    int insert(TClass tClass);
    
    /**
     * 更新班级
     */
    int updateByPrimaryKey(TClass tClass);
    
    /**
     * 删除班级
     */
    int deleteByPrimaryKey(Integer classId);
    
    /**
     * 查询班级统计信息（平均分、最高分、最低分等）
     */
    TClass selectClassStatistics(Integer classId);
    
    /**
     * 查询所有班级的统计信息
     */
    List<TClass> selectAllClassStatistics();
}





