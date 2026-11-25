package com.score.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.github.pagehelper.PageInfo;
import com.score.bean.ResultObject;
import com.score.bean.TStudent;
import com.score.service.IScoreService;
import com.score.service.TStudentService;
import com.score.util.Constant;
import com.score.util.ExcelUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @author hmg
 *
 */
@RequestMapping("/student")
@RestController //标识为返回类型为Json的控制
public class StudentController {
	@Autowired
	private TStudentService studentService;

	@Autowired
	private IScoreService scoreService;
	  //标识请求地址
    @RequestMapping("/getAllStudent")
    public ResultObject<List<TStudent>> getUsers(TStudent student,@RequestParam("limit") int limit,@RequestParam("page") int page) {
		System.out.println(student);
    	PageInfo<TStudent> pageInfo=studentService.getAll(student, page, limit);
    	ResultObject<List<TStudent>> rs=new ResultObject<List<TStudent>>();
    	rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    	rs.setMsg("查询成功");
    	rs.setData(pageInfo.getList());
    	rs.setCount(pageInfo.getTotal());
    	return rs;
    }

    /**
     * 查询学生班级排名（学生端）
     */
    @RequestMapping("/getMyClassRank")
    public ResultObject<Integer> getMyClassRank(HttpServletRequest request) {
    	TStudent student = (TStudent)request.getSession().getAttribute("student");
    	ResultObject<Integer> rs = new ResultObject<Integer>();
    	if (student == null) {
    		rs.setCode(Constant.FAILURE_RETUEN_CODE);
    		rs.setMsg("未登录");
    		return rs;
    	}
    	Integer rank = scoreService.getStudentClassRank(student.getStudentNo());
    	rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    	rs.setMsg("查询成功");
    	rs.setData(rank);
    	return rs;
    }
	  //标识请求地址
    @RequestMapping("/addStudent")
    public ResultObject<Object> addStudent(TStudent student) {

    	Integer studentNo=student.getStudentNo();
    	student.setStuPass(studentNo.toString());
    	TStudent result=studentService.selectByNo(studentNo);
    	//统一返回
    	ResultObject<Object> rs=new ResultObject<Object>();
    	if(null==result) {
    		studentService.addStudent(student);
    		rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    		rs.setMsg("增加学生信息成功");
    	}else {
    		rs.setCode(Constant.HASE_RETUEN_CODE);
        	rs.setMsg("学号已存在");
    	}
    	return rs;
    }
	  //标识请求地址
    @RequestMapping("/updateStudent")
    public ResultObject<Object> updateStudent(TStudent student) {
    	Integer total=studentService.updateStudent(student);
    	//统一返回
    	ResultObject<Object> rs=new ResultObject<Object>();
    	if(null==total||0==total) {
    		rs.setCode(Constant.FAILURE_RETUEN_CODE);
    		rs.setMsg("修改学生信息失败");
    	}else {
    		rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    		rs.setMsg("修改学生信息成功");
    	}
    	return rs;
    }
	  //标识请求地址
    @RequestMapping("/deleteStudent")
    public ResultObject<Object> deleteStudent(@RequestParam("studentNo") int studentNo) {
    	Integer total=studentService.deleteStudent(studentNo);
    	//统一返回
    	ResultObject<Object> rs=new ResultObject<Object>();
    	if(null==total||0==total) {
    		rs.setCode(Constant.FAILURE_RETUEN_CODE);
    		rs.setMsg("修改学生信息失败");
    	}else {
    		rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    		rs.setMsg("修改学生信息成功");
    	}
    	return rs;
    }

    /**
     * 获取学生下拉框
     * @return
     */
    @RequestMapping("/studentSelect")
    public ResultObject<List<TStudent>> studentSelect() {
    	ResultObject<List<TStudent>> rs=new ResultObject<List<TStudent>>();
    	List<TStudent> list=studentService.selectAllStudent();
    	rs.setCode(Constant.SUCCESS_RETUEN_CODE);
    	rs.setMsg("查询成功");
    	rs.setData(list);
    	int total=list.size();
    	Long a=Long.parseLong(String.valueOf(total));
    	rs.setCount(a);
    	return rs;
    }

    /**
     * 下载学生导入模板
     */
    @RequestMapping("/exportStudentTemplate")
    public void exportStudentTemplate(HttpServletResponse response) throws Exception {
        List<String> headers = new ArrayList<>();
        headers.add("学号");
        headers.add("姓名");
        headers.add("性别(男/女)");
        headers.add("班级ID");
        headers.add("初始密码(可为空,默认为学号)");
        List<List<String>> rows = new ArrayList<>();
        List<String> sample = new ArrayList<>();
        sample.add("202901"); sample.add("张三"); sample.add("男"); sample.add("1"); sample.add("");
        rows.add(sample);
        ExcelUtil.exportExcel(response, headers, rows, "学生导入模板");
    }

    /**
     * 批量导入学生
     */
    @RequestMapping("/batchImportStudent")
    public ResultObject<Object> batchImportStudent(@RequestParam("file") MultipartFile file) {
        ResultObject<Object> rs = new ResultObject<Object>();
        try {
            List<List<String>> dataList = ExcelUtil.readExcel(file);
            List<TStudent> list = new ArrayList<>();
            for (List<String> row : dataList) {
                if (row == null || row.size() < 4) continue;
                try {
                    TStudent st = new TStudent();
                    st.setStudentNo(Integer.parseInt(row.get(0).trim()));
                    st.setStudentName(row.get(1).trim());
                    String sex = row.get(2).trim();
                    if (!"男".equals(sex) && !"女".equals(sex)) sex = "男";
                    st.setStudentSex(sex);
                    st.setClassId(Integer.parseInt(row.get(3).trim()));
                    if (row.size() >= 5 && row.get(4) != null && !row.get(4).trim().isEmpty()) {
                        st.setStuPass(row.get(4).trim());
                    }
                    list.add(st);
                } catch (NumberFormatException e) {
                    continue;
                }
            }
            rs = studentService.batchImportStudent(list);
        } catch (Exception e) {
            e.printStackTrace();
            rs.setCode(Constant.FAILURE_RETUEN_CODE);
            rs.setMsg("导入失败：" + e.getMessage());
        }
        return rs;
    }

}
