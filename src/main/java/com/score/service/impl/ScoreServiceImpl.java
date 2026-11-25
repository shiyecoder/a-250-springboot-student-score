package com.score.service.impl;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.score.bean.ResultObject;
import com.score.bean.TScore;
import com.score.bean.TStudent;
import com.score.dao.TScoreMapper;
import com.score.dao.TStudentMapper;
import com.score.service.IScoreService;
import com.score.util.Constant;

@Service
public class ScoreServiceImpl implements IScoreService {

	@Autowired
	private TScoreMapper scoreMapper;

	@Autowired
	private TStudentMapper studentMapper;

	@Override
	public PageInfo<TScore> getAllScore(TScore score, int limit, int page) {
		// 首先开启PageHelper的分页
		PageHelper.startPage(page, limit);
		// 查询分页信息 调用方式与普通方式一致
		List<TScore> list = scoreMapper.selectAll(score);
		// 生成PageInfo对象
		PageInfo<TScore> pageInfo = new PageInfo<TScore>(list);
		return pageInfo;
	}

	@Override
	public ResultObject<Object> insertScore(TScore score) {

		int count = scoreMapper.countByType(score);
		String type = score.getScoreType();
		boolean flag = true;
		String str="";
		switch (Integer.parseInt(type)) {
		case 1:
			if (count >= 16) {
				flag = false;
				str = "该学生的习题成绩已经达到16条";
			}
			break;
		case 2:
			if (count >= 8) {
				flag = false;
				str = "该学生的测验成绩已经达到8条";
			}
			break;
		case 3:
			if (count >= 4) {
				flag = false;
				str = "该学生的考试成绩已经达到4条";
			}
			break;
		default:
			flag = true;
			break;
		}
		ResultObject<Object> rs = new ResultObject<Object>();
		if (!flag) {
			rs.setCode(Constant.FAILURE_RETUEN_CODE);
			rs.setMsg(str);
		} else {
			int i = scoreMapper.insert(score);
			if (i > 0) {
				rs.setCode(Constant.SUCCESS_RETUEN_CODE);
				rs.setMsg("添加成绩成功");
			} else {
				rs.setCode(Constant.FAILURE_RETUEN_CODE);
				rs.setMsg("添加成绩失败");
			}
		}
		return rs;

	}

	@Override
	public Integer updateScore(TScore score) {

		return scoreMapper.updateByPrimaryKey(score);

	}

	@Override
	public Integer deleteScore(int scoreId) {

		return scoreMapper.deleteByPrimaryKey(scoreId);

	}

	@Override
	public TScore selectScoreById(int scoreId) {

		return scoreMapper.selectByPrimaryKey(scoreId);

	}

	@Override
	public PageInfo<TStudent> getAllFinalScore(TStudent student, int limit, int page) {
		// 首先开启PageHelper的分页
		PageHelper.startPage(page, limit);
		// 查询分页信息 调用方式与普通方式一致
		List<TStudent> list = studentMapper.selectFinalStudent(student);
		// 生成PageInfo对象
		PageInfo<TStudent> pageInfo = new PageInfo<TStudent>(list);
		return pageInfo;
	}

	@Override
	public ResultObject<Object> batchImportScore(List<TScore> scoreList) {
		ResultObject<Object> rs = new ResultObject<Object>();
		int successCount = 0;
		int errorCount = 0;
		
		if (scoreList != null && !scoreList.isEmpty()) {
			for (TScore score : scoreList) {
				try {
					int count = scoreMapper.countByType(score);
					String type = score.getScoreType();
					boolean flag = true;
					
					switch (Integer.parseInt(type)) {
					case 1:
						if (count >= 16) {
							flag = false;
						}
						break;
					case 2:
						if (count >= 8) {
							flag = false;
						}
						break;
					case 3:
						if (count >= 4) {
							flag = false;
						}
						break;
					default:
						flag = true;
						break;
					}
					
					if (flag) {
						scoreMapper.insert(score);
						successCount++;
					} else {
						errorCount++;
					}
				} catch (Exception e) {
					errorCount++;
				}
			}
			
			rs.setCode(Constant.SUCCESS_RETUEN_CODE);
			rs.setMsg("导入完成，成功" + successCount + "条，失败" + errorCount + "条");
		} else {
			rs.setCode(Constant.FAILURE_RETUEN_CODE);
			rs.setMsg("没有可导入的数据");
		}
		
		return rs;
	}

	@Override
	public PageInfo<TStudent> getClassRanking(TStudent student, int limit, int page) {
		// 首先开启PageHelper的分页
		PageHelper.startPage(page, limit);
		// 查询分页信息 调用方式与普通方式一致
		List<TStudent> list = studentMapper.selectClassRanking(student);
		// 生成PageInfo对象
		PageInfo<TStudent> pageInfo = new PageInfo<TStudent>(list);
		return pageInfo;
	}

	@Override
	public Integer getStudentClassRank(Integer studentNo) {
		// 查询学生在班级中的排名
		return studentMapper.selectStudentClassRank(studentNo);
	}

	@Override
	public PageInfo<TStudent> getClassScoreByLevel(Integer classId, Integer level, int limit, int page) {
		// 首先开启PageHelper的分页
		PageHelper.startPage(page, limit);
		// 根据等级查询班级成绩
		List<TStudent> list = studentMapper.selectClassScoreByLevel(classId, level);
		// 生成PageInfo对象
		PageInfo<TStudent> pageInfo = new PageInfo<TStudent>(list);
		return pageInfo;
	}
}