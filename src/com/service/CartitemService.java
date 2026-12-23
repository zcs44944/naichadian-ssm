package com.service;

import java.util.List;

import com.model.Cartitem;
import com.util.PageBean;

/**
 * 购物车信息Service接口
 */
public interface CartitemService {
	/**
	 * 查询购物车信息记录数
	 * 
	 * @param cartitem
	 * @return
	 */
	public int getCount(Cartitem cartitem);

	/**
	 * 查询购物车总金额
	 * 
	 * @param inputParam
	 * @return
	 */
	public Integer getCartTotal(int uid);

	/**
	 * 查询所有购物车信息
	 * 
	 * @return
	 */
	public List<Cartitem> queryCartitemList(Cartitem cartitem, PageBean page) throws Exception;

	/**
	 * 保存购物车信息
	 * 
	 * @param cartitem
	 * @return
	 */
	public int insertCartitem(Cartitem cartitem) throws Exception;

	/**
	 * 删除购物车信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCartitem(int id) throws Exception;

	/**
	 * 更新购物车信息
	 * 
	 * @param cartitem
	 * @return
	 */
	public int updateCartitem(Cartitem cartitem) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Cartitem queryCartitemById(int id) throws Exception;

	/**
	 * 清空用户购物车信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCartitemByUid(int uid);
}
