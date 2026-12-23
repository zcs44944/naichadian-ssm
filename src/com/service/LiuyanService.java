package com.service;

import java.util.List;
import com.util.PageBean;
import com.model.Liuyan;

/**
 * 分享信息Service接口
 */
public interface LiuyanService {
	/**
	 * 查询分享信息记录数
	 * 
	 * @param liuyan
	 * @return
	 */
	public int getCount(Liuyan liuyan);

	/**
	 * 查询所有分享信息
	 * 
	 * @return
	 */
	public List<Liuyan> queryLiuyanList(Liuyan liuyan, PageBean page) throws Exception;

	/**
	 * 保存分享信息
	 * 
	 * @param liuyan
	 * @return
	 */
	public int insertLiuyan(Liuyan liuyan) throws Exception;

	/**
	 * 删除分享信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteLiuyan(int id) throws Exception;

	/**
	 * 更新分享信息
	 * 
	 * @param liuyan
	 * @return
	 */
	public int updateLiuyan(Liuyan liuyan) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Liuyan queryLiuyanById(int id) throws Exception;
}
