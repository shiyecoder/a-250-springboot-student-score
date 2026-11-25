package com.score.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.score.bean.TClass;
import com.score.dao.TClassMapper;
import com.score.service.TClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TClassServiceImpl implements TClassService {
    
    @Autowired
    private TClassMapper classMapper;
    
    @Override
    public PageInfo<TClass> getAll(TClass tClass, int page, int limit) {
        PageHelper.startPage(page, limit);
        List<TClass> list = classMapper.selectAll(tClass);
        return new PageInfo<>(list);
    }
    
    @Override
    public List<TClass> selectAllClass() {
        return classMapper.selectAll(new TClass());
    }
    
    @Override
    public TClass selectByPrimaryKey(Integer classId) {
        return classMapper.selectByPrimaryKey(classId);
    }
    
    @Override
    public Integer addClass(TClass tClass) {
        return classMapper.insert(tClass);
    }
    
    @Override
    public Integer updateClass(TClass tClass) {
        return classMapper.updateByPrimaryKey(tClass);
    }
    
    @Override
    public Integer deleteClass(Integer classId) {
        return classMapper.deleteByPrimaryKey(classId);
    }
    
    @Override
    public TClass getClassStatistics(Integer classId) {
        return classMapper.selectClassStatistics(classId);
    }
    
    @Override
    public List<TClass> getAllClassStatistics() {
        return classMapper.selectAllClassStatistics();
    }
}





