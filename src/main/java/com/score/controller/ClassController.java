package com.score.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.github.pagehelper.PageInfo;
import com.score.bean.ResultObject;
import com.score.bean.TClass;
import com.score.service.TClassService;
import com.score.util.Constant;

/**
 * 班级管理控制器
 */
@RequestMapping("/class")
@RestController
public class ClassController {
    
    @Autowired
    private TClassService classService;
    
    /**
     * 分页查询所有班级
     */
    @RequestMapping("/getAllClass")
    public ResultObject<List<TClass>> getAllClass(TClass tClass, @RequestParam("limit") int limit, @RequestParam("page") int page) {
        PageInfo<TClass> pageInfo = classService.getAll(tClass, page, limit);
        ResultObject<List<TClass>> rs = new ResultObject<List<TClass>>();
        rs.setCode(Constant.SUCCESS_RETUEN_CODE);
        rs.setMsg("查询成功");
        rs.setData(pageInfo.getList());
        rs.setCount(pageInfo.getTotal());
        return rs;
    }
    
    /**
     * 查询所有班级（下拉框用）
     */
    @RequestMapping("/classSelect")
    public ResultObject<List<TClass>> classSelect() {
        ResultObject<List<TClass>> rs = new ResultObject<List<TClass>>();
        List<TClass> list = classService.selectAllClass();
        rs.setCode(Constant.SUCCESS_RETUEN_CODE);
        rs.setMsg("查询成功");
        rs.setData(list);
        rs.setCount((long) list.size());
        return rs;
    }
    
    /**
     * 添加班级
     */
    @RequestMapping("/addClass")
    public ResultObject<Object> addClass(TClass tClass) {
        ResultObject<Object> rs = new ResultObject<Object>();
        Integer total = classService.addClass(tClass);
        if (null == total || 0 == total) {
            rs.setCode(Constant.FAILURE_RETUEN_CODE);
            rs.setMsg("添加班级失败");
        } else {
            rs.setCode(Constant.SUCCESS_RETUEN_CODE);
            rs.setMsg("添加班级成功");
        }
        return rs;
    }
    
    /**
     * 更新班级
     */
    @RequestMapping("/updateClass")
    public ResultObject<Object> updateClass(TClass tClass) {
        ResultObject<Object> rs = new ResultObject<Object>();
        Integer total = classService.updateClass(tClass);
        if (null == total || 0 == total) {
            rs.setCode(Constant.FAILURE_RETUEN_CODE);
            rs.setMsg("修改班级失败");
        } else {
            rs.setCode(Constant.SUCCESS_RETUEN_CODE);
            rs.setMsg("修改班级成功");
        }
        return rs;
    }
    
    /**
     * 删除班级
     */
    @RequestMapping("/deleteClass")
    public ResultObject<Object> deleteClass(@RequestParam("classId") int classId) {
        ResultObject<Object> rs = new ResultObject<Object>();
        Integer total = classService.deleteClass(classId);
        if (null == total || 0 == total) {
            rs.setCode(Constant.FAILURE_RETUEN_CODE);
            rs.setMsg("删除班级失败");
        } else {
            rs.setCode(Constant.SUCCESS_RETUEN_CODE);
            rs.setMsg("删除班级成功");
        }
        return rs;
    }
    
    /**
     * 查询班级统计信息
     */
    @RequestMapping("/getClassStatistics")
    public ResultObject<TClass> getClassStatistics(@RequestParam("classId") Integer classId) {
        ResultObject<TClass> rs = new ResultObject<TClass>();
        TClass tClass = classService.getClassStatistics(classId);
        rs.setCode(Constant.SUCCESS_RETUEN_CODE);
        rs.setMsg("查询成功");
        rs.setData(tClass);
        return rs;
    }
    
    /**
     * 查询所有班级统计信息
     */
    @RequestMapping("/getAllClassStatistics")
    public ResultObject<List<TClass>> getAllClassStatistics() {
        ResultObject<List<TClass>> rs = new ResultObject<List<TClass>>();
        List<TClass> list = classService.getAllClassStatistics();
        rs.setCode(Constant.SUCCESS_RETUEN_CODE);
        rs.setMsg("查询成功");
        rs.setData(list);
        rs.setCount((long) list.size());
        return rs;
    }
}





