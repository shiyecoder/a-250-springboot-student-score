package com.score.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.github.pagehelper.PageInfo;
import com.score.bean.ResultObject;
import com.score.bean.TScore;
import com.score.bean.TStudent;
import com.score.service.IScoreService;
import com.score.util.Constant;
import com.score.util.ExcelUtil;

@RequestMapping("/score")
@RestController //标识为返回类型为Json的控制
public class ScoreController {
	/**
	 * 注入成绩
	 */
	@Autowired
	private IScoreService scoreService;
	
	  //标识请求地址
    @RequestMapping("/addScore")
    public ResultObject<Object> addScore(TScore score) {
    	ResultObject<Object> rs=scoreService.insertScore(score);
    	return rs;
    }
    
	  //标识请求地址
    @RequestMapping("/getAllScore")
    public ResultObject<List<TScore>> getAllScore(TScore score,@RequestParam("limit") int limit,@RequestParam("page") int page) {
    	PageInfo<TScore> pageInfo=scoreService.getAllScore(score,limit, page);
    	ResultObject<List<TScore>> rs=new ResultObject<List<TScore>>();
    	List<TScore> list=pageInfo.getList();
    	for(TScore temp:list) {
    		String type=temp.getScoreType();
    		if("1".equals(type)) {
    			temp.setScoreTypeName("linux");
    		}
    		if("2".equals(type)) {
    			temp.setScoreTypeName("python");
    		}
    		if("3".equals(type)) {
    			temp.setScoreTypeName("mysql");
    		}
    	}
    	rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    	rs.setMsg("查询成功");
    	rs.setData(list);
    	rs.setCount(pageInfo.getTotal());
    	return rs;
    }
    
    
    
    //标识请求地址
    @RequestMapping("/updateScore")
    public ResultObject<Object> updateScore(TScore score) {
    	Integer total=scoreService.updateScore(score);
    	//统一返回
    	ResultObject<Object> rs=new ResultObject<Object>();
    	if(null==total||0==total) {
    		rs.setCode(Constant.FAILURE_RETUEN_CODE);
    		rs.setMsg("修改学生成绩信息失败");
    	}else {
    		rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    		rs.setMsg("修改学生成绩信息成功");
    	}
    	return rs;
    }
    //标识请求地址
    @RequestMapping("/deleteScore")
    public ResultObject<Object> deleteScore(@RequestParam(value = "scoreId", required = false) Integer scoreId) {
    	//统一返回
    	ResultObject<Object> rs=new ResultObject<Object>();
    	if(scoreId == null) {
    		rs.setCode(Constant.FAILURE_RETUEN_CODE);
    		rs.setMsg("成绩编号不能为空");
    		return rs;
    	}
    	try {
    		Integer total = scoreService.deleteScore(scoreId);
    		if(null==total||0==total) {
    			rs.setCode(Constant.FAILURE_RETUEN_CODE);
    			rs.setMsg("删除学生成绩信息失败");
    		}else {
    			rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    			rs.setMsg("删除学生成绩信息成功");
    		}
    	} catch (Exception e) {
    		e.printStackTrace();
    		rs.setCode(Constant.FAILURE_RETUEN_CODE);
    		rs.setMsg("删除学生成绩信息失败：" + e.getMessage());
    	}
    	return rs;
    }
    
    @RequestMapping("/getAllSumScore")
    public ResultObject<List<TStudent>> getAllSumScore(TStudent student,@RequestParam("limit") int limit,@RequestParam("page") int page) {
    	PageInfo<TStudent> pageInfo =scoreService.getAllFinalScore(student, limit, page);
    	ResultObject<List<TStudent>> rs=new ResultObject<List<TStudent>>();
    	rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    	rs.setMsg("查询成功");
    	rs.setData(pageInfo.getList());
    	rs.setCount(pageInfo.getTotal());
    	return rs;
    	
    }
    //获取我的成绩
    @RequestMapping("/getMyScore")
    public ResultObject<List<TStudent>> getAllSumScore(HttpServletRequest request,@RequestParam("limit") int limit,@RequestParam("page") int page) {
    	TStudent student = (TStudent)request.getSession().getAttribute("student");
    	PageInfo<TStudent> pageInfo =scoreService.getAllFinalScore(student, limit, page);
    	ResultObject<List<TStudent>> rs=new ResultObject<List<TStudent>>();
    	rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    	rs.setMsg("查询成功");
    	rs.setData(pageInfo.getList());
    	rs.setCount(pageInfo.getTotal());
    	return rs;
    	
    } 
    
    @RequestMapping("/getMyScoreInfo")
    public ResultObject<List<TScore>> getMyScoreInfo(HttpServletRequest request,@RequestParam("limit") int limit,@RequestParam("page") int page) {
    	TStudent student = (TStudent)request.getSession().getAttribute("student");
    	TScore score=new TScore();
    	score.setStudentId(student.getStudentNo());
    	PageInfo<TScore> pageInfo=scoreService.getAllScore(score,limit, page);
    	ResultObject<List<TScore>> rs=new ResultObject<List<TScore>>();
    	List<TScore> list=pageInfo.getList();
    	for(TScore temp:list) {
    		String type=temp.getScoreType();
    		if("1".equals(type)) {
    			temp.setScoreTypeName("linux");
    		}
    		if("2".equals(type)) {
    			temp.setScoreTypeName("python");
    		}
    		if("3".equals(type)) {
    			temp.setScoreTypeName("mysql");
    		}
    	}
    	rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    	rs.setMsg("查询成功");
    	rs.setData(list);
    	rs.setCount(pageInfo.getTotal());
    	return rs;
    	
    }
    
    /**
     * 批量导入成绩
     */
    @RequestMapping("/batchImportScore")
    public ResultObject<Object> batchImportScore(@RequestParam("file") MultipartFile file) {
        ResultObject<Object> rs = new ResultObject<Object>();
        try {
            List<List<String>> dataList = ExcelUtil.readExcel(file);
            List<TScore> scoreList = new ArrayList<>();
            
            for (List<String> row : dataList) {
                if (row.size() < 3) {
                    continue;
                }
                TScore score = new TScore();
                try {
                    score.setStudentId(Integer.parseInt(row.get(0)));
                    score.setScoreType(row.get(1));
                    score.setScoreValue(Integer.parseInt(row.get(2)));
                    scoreList.add(score);
                } catch (NumberFormatException e) {
                    // 跳过格式错误的数据
                    continue;
                }
            }
            
            rs = scoreService.batchImportScore(scoreList);
        } catch (Exception e) {
            rs.setCode(Constant.FAILURE_RETUEN_CODE);
            rs.setMsg("导入失败：" + e.getMessage());
        }
        return rs;
    }
    
    /**
     * 导出成绩模板
     */
    @RequestMapping("/exportScoreTemplate")
    public void exportScoreTemplate(HttpServletResponse response) throws Exception {
        List<String> headers = new ArrayList<>();
        headers.add("学号");
        headers.add("成绩类型(1-linux,2-python,3-mysql)");
        headers.add("成绩值");
        
        List<List<String>> dataList = new ArrayList<>();
        
        ExcelUtil.exportExcel(response, headers, dataList, "成绩导入模板");
    }
    
    /**
     * 导出成绩数据
     */
    @RequestMapping("/exportScore")
    public void exportScore(TScore score, HttpServletResponse response) throws Exception {
        List<String> headers = new ArrayList<>();
        headers.add("成绩编号");
        headers.add("学号");
        headers.add("姓名");
        headers.add("班级");
        headers.add("成绩类型");
        headers.add("成绩值");
        
        PageInfo<TScore> pageInfo = scoreService.getAllScore(score, 10000, 1);
        List<TScore> list = pageInfo.getList();
        
        List<List<String>> dataList = new ArrayList<>();
        for (TScore temp : list) {
            List<String> row = new ArrayList<>();
            row.add(String.valueOf(temp.getScoreId()));
            row.add(String.valueOf(temp.getStudentId()));
            row.add(temp.getStudentName() != null ? temp.getStudentName() : "");
            row.add(temp.getClassName() != null ? temp.getClassName() : "");
            String typeName = "";
            if ("1".equals(temp.getScoreType())) {
                typeName = "linux";
            } else if ("2".equals(temp.getScoreType())) {
                typeName = "python";
            } else if ("3".equals(temp.getScoreType())) {
                typeName = "mysql";
            }
            row.add(typeName);
            row.add(String.valueOf(temp.getScoreValue()));
            dataList.add(row);
        }
        
        ExcelUtil.exportExcel(response, headers, dataList, "成绩数据");
    }
    
    /**
     * 查询班级排名
     */
    @RequestMapping("/getClassRanking")
    public ResultObject<List<TStudent>> getClassRanking(TStudent student, 
            @RequestParam(value = "limit", defaultValue = "10") int limit, 
            @RequestParam(value = "page", defaultValue = "1") int page) {
        PageInfo<TStudent> pageInfo = scoreService.getClassRanking(student, limit, page);
        ResultObject<List<TStudent>> rs = new ResultObject<List<TStudent>>();
        rs.setCode(Constant.SUCCESS_RETUEN_CODE);
        rs.setMsg("查询成功");
        rs.setData(pageInfo.getList());
        rs.setCount(pageInfo.getTotal());
        return rs;
    }
    
    /**
     * 查询学生班级排名
     */
    @RequestMapping("/getStudentClassRank")
    public ResultObject<Integer> getStudentClassRank(@RequestParam("studentNo") Integer studentNo) {
        ResultObject<Integer> rs = new ResultObject<Integer>();
        Integer rank = scoreService.getStudentClassRank(studentNo);
        rs.setCode(Constant.SUCCESS_RETUEN_CODE);
        rs.setMsg("查询成功");
        rs.setData(rank);
        return rs;
    }
    
    /**
     * 查询班级成绩统计（按等级筛选）
     */
    @RequestMapping("/getClassScoreByLevel")
    public ResultObject<List<TStudent>> getClassScoreByLevel(
            @RequestParam("classId") Integer classId,
            @RequestParam("level") Integer level,
            @RequestParam(value = "limit", defaultValue = "10") int limit,
            @RequestParam(value = "page", defaultValue = "1") int page) {
        PageInfo<TStudent> pageInfo = scoreService.getClassScoreByLevel(classId, level, limit, page);
        ResultObject<List<TStudent>> rs = new ResultObject<List<TStudent>>();
        rs.setCode(Constant.SUCCESS_RETUEN_CODE);
        rs.setMsg("查询成功");
        rs.setData(pageInfo.getList());
        rs.setCount(pageInfo.getTotal());
        return rs;
    }
}
