package com.mapper;

import java.util.List;
import java.util.Map;

import com.model.Orderinfo;

public interface OrderinfoMapper {
	/**
	 * 查询所有订单信息
	 * 
	 * @return
	 */
	public List<Orderinfo> query(Map<String, Object> inputParam);

	/**
	 * 查询订单信息记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 保存订单信息
	 * 
	 * @param orderinfo
	 * @return
	 */
	public int insertOrderinfo(Orderinfo orderinfo);

	/**
	 * 删除订单信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteOrderinfo(int id);

	/**
	 * 更新订单信息
	 * 
	 * @param orderinfo
	 * @return
	 */
	public int updateOrderinfo(Orderinfo orderinfo);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Orderinfo queryOrderinfoById(int id);

}
