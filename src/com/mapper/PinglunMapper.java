package com.mapper;

import com.model.Pinglun;
import java.util.List;
import java.util.Map;

public interface PinglunMapper {
	/**
	 * 查询所有评论信息
	 * 
	 * @return
	 */
	public List<Pinglun> query(Map<String, Object> inputParam);

	/**
	 * 查询评论信息记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 保存评论信息
	 * 
	 * @param pinglun
	 * @return
	 */
	public int insertPinglun(Pinglun pinglun);

	/**
	 * 删除评论信息
	 * 
	 * @param id
	 * @return
	 */
	public int deletePinglun(int id);

	/**
	 * 更新评论信息
	 * 
	 * @param pinglun
	 * @return
	 */
	public int updatePinglun(Pinglun pinglun);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Pinglun queryPinglunById(int id);
}
