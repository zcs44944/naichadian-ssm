package com.mapper;

import java.util.List;
import java.util.Map;

import com.model.Cartitem;

public interface CartitemMapper {
	/**
	 * 查询所有购物车信息
	 * 
	 * @return
	 */
	public List<Cartitem> query(Map<String, Object> inputParam);

	/**
	 * 查询购物车信息记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 查询购物车总金额
	 * 
	 * @param inputParam
	 * @return
	 */
	public Integer getCartTotal(int uid);

	/**
	 * 保存购物车信息
	 * 
	 * @param cartitem
	 * @return
	 */
	public int insertCartitem(Cartitem cartitem);

	/**
	 * 删除购物车信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCartitem(int id);

	/**
	 * 更新购物车信息
	 * 
	 * @param cartitem
	 * @return
	 */
	public int updateCartitem(Cartitem cartitem);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Cartitem queryCartitemById(int id);

	/**
	 * 清空用户购物车信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCartitemByUid(int uid);

}
