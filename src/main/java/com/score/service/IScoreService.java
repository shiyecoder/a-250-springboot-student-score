package com.score.service;

import com.github.pagehelper.PageInfo;
import com.score.bean.ResultObject;
import com.score.bean.TScore;
import com.score.bean.TStudent;

import java.util.List;

public interface IScoreService {
	/**
	 * 模糊查询学生成绩
	 * @param score
	 * @return
	 */
	public PageInfo<TScore> getAllScore(TScore score,int limit,int page);

	/**
	 * 增加学生成绩
	 * @param score
	 * @return
	 */
	public ResultObject<Object> insertScore(TScore score);

	/**
	 * 更改学生成绩
	 * @param score
	 * @return
	 */
	public Integer updateScore(TScore score);

	/**
	 * 删除学生学生成绩
	 * @param score
	 * @return
	 */
	public Integer deleteScore(int scoreId);

	/**
	 * 根据编号查询学生成绩
	 * @param score
	 * @return
	 */
	public TScore selectScoreById(int scoreId);

	/**
	 * 查询成绩报表
	 * @param student
	 * @param limit
	 * @param page
	 * @return
	 */
	public PageInfo<TStudent> getAllFinalScore(TStudent student, int limit, int page);

	/**
	 * 批量导入成绩
	 * @param scoreList
	 * @return
	 */
	public ResultObject<Object> batchImportScore(List<TScore> scoreList);

	/**
	 * 查询班级排名（带排名）
	 * @param student
	 * @param limit
	 * @param page
	 * @return
	 */
	public PageInfo<TStudent> getClassRanking(TStudent student, int limit, int page);

	/**
	 * 查询学生班级排名
	 * @param studentNo
	 * @return
	 */
	public Integer getStudentClassRank(Integer studentNo);

	/**
	 * 查询班级成绩统计（不及格、及格、优秀学生）
	 * @param classId
	 * @param level 1-不及格 2-及格 3-优秀
	 * @param limit
	 * @param page
	 * @return
	 */
	public PageInfo<TStudent> getClassScoreByLevel(Integer classId, Integer level, int limit, int page);
}
