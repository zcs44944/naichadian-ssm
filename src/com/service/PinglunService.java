package com.service;

import java.util.List;
import com.util.PageBean;
import com.model.Pinglun;

/**
 * 评论信息Service接口
 */
public interface PinglunService {
	/**
	 * 查询评论信息记录数
	 * 
	 * @param pinglun
	 * @return
	 */
	public int getCount(Pinglun pinglun);

	/**
	 * 查询所有评论信息
	 * 
	 * @return
	 */
	public List<Pinglun> queryPinglunList(Pinglun pinglun, PageBean page) throws Exception;

	/**
	 * 保存评论信息
	 * 
	 * @param pinglun
	 * @return
	 */
	public int insertPinglun(Pinglun pinglun) throws Exception;

	/**
	 * 删除评论信息
	 * 
	 * @param id
	 * @return
	 */
	public int deletePinglun(int id) throws Exception;

	/**
	 * 更新评论信息
	 * 
	 * @param pinglun
	 * @return
	 */
	public int updatePinglun(Pinglun pinglun) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Pinglun queryPinglunById(int id) throws Exception;
}
