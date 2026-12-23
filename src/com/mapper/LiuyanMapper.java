package com.mapper;

import com.model.Liuyan;
import java.util.List;
import java.util.Map;

public interface LiuyanMapper {
	/**
	 * 查询所有分享信息
	 * 
	 * @return
	 */
	public List<Liuyan> query(Map<String, Object> inputParam);

	/**
	 * 查询分享信息记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 保存分享信息
	 * 
	 * @param liuyan
	 * @return
	 */
	public int insertLiuyan(Liuyan liuyan);

	/**
	 * 删除分享信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteLiuyan(int id);

	/**
	 * 更新分享信息
	 * 
	 * @param liuyan
	 * @return
	 */
	public int updateLiuyan(Liuyan liuyan);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Liuyan queryLiuyanById(int id);
}
