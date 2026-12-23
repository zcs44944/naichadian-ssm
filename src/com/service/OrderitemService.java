package com.service;

import java.util.List;
import com.util.PageBean;
import com.model.Orderitem;

/**
 * 订单明细Service接口
 */
public interface OrderitemService {
	/**
	 * 查询订单明细记录数
	 * 
	 * @param orderitem
	 * @return
	 */
	public int getCount(Orderitem orderitem);

	/**
	 * 查询所有订单明细
	 * 
	 * @return
	 */
	public List<Orderitem> queryOrderitemList(Orderitem orderitem, PageBean page) throws Exception;

	/**
	 * 保存订单明细
	 * 
	 * @param orderitem
	 * @return
	 */
	public int insertOrderitem(Orderitem orderitem) throws Exception;

	/**
	 * 删除订单明细
	 * 
	 * @param id
	 * @return
	 */
	public int deleteOrderitem(int id) throws Exception;

	/**
	 * 更新订单明细
	 * 
	 * @param orderitem
	 * @return
	 */
	public int updateOrderitem(Orderitem orderitem) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Orderitem queryOrderitemById(int id) throws Exception;
}
