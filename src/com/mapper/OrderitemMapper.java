package com.mapper;

import com.model.Orderitem;
import java.util.List;
import java.util.Map;

public interface OrderitemMapper {
	/**
	 * 查询所有订单明细
	 * 
	 * @return
	 */
	public List<Orderitem> query(Map<String, Object> inputParam);

	/**
	 * 查询订单明细记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 保存订单明细
	 * 
	 * @param orderitem
	 * @return
	 */
	public int insertOrderitem(Orderitem orderitem);

	/**
	 * 删除订单明细
	 * 
	 * @param id
	 * @return
	 */
	public int deleteOrderitem(int id);

	/**
	 * 更新订单明细
	 * 
	 * @param orderitem
	 * @return
	 */
	public int updateOrderitem(Orderitem orderitem);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Orderitem queryOrderitemById(int id);
}
