package com.service;

import java.util.List;

import com.model.Orderinfo;
import com.util.PageBean;

/**
 * 订单信息Service接口
 */
public interface OrderinfoService {
	/**
	 * 查询订单信息记录数
	 * 
	 * @param orderinfo
	 * @return
	 */
	public int getCount(Orderinfo orderinfo);

	/**
	 * 查询所有订单信息
	 * 
	 * @return
	 */
	public List<Orderinfo> queryOrderinfoList(Orderinfo orderinfo, PageBean page) throws Exception;

	/**
	 * 保存订单信息
	 * 
	 * @param orderinfo
	 * @return
	 */
	public int insertOrderinfo(Orderinfo orderinfo) throws Exception;

	/**
	 * 删除订单信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteOrderinfo(int id) throws Exception;

	/**
	 * 更新订单信息
	 * 
	 * @param orderinfo
	 * @return
	 */
	public int updateOrderinfo(Orderinfo orderinfo) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Orderinfo queryOrderinfoById(int id) throws Exception;

}
