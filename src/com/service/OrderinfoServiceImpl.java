package com.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.OrderinfoMapper;
import com.model.Orderinfo;
import com.util.PageBean;

/**
 * 订单信息Service实现类
 */
@Service
public class OrderinfoServiceImpl implements OrderinfoService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private OrderinfoMapper orderinfoMapper;

	/**
	 * 查询订单信息记录数
	 * 
	 * @param orderinfo
	 * @return
	 */
	public int getCount(Orderinfo orderinfo) {
		Map<String, Object> map = getQueryMap(orderinfo, null);
		return orderinfoMapper.getCount(map);
	}

	/**
	 * 查询所有订单信息
	 * 
	 * @return
	 */
	public List<Orderinfo> queryOrderinfoList(Orderinfo orderinfo, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(orderinfo, page);
		List<Orderinfo> list = orderinfoMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param orderinfo
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Orderinfo orderinfo, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (orderinfo != null) {
			map.put("id", orderinfo.getId());
			map.put("orderno", orderinfo.getOrderno());
			map.put("uid", orderinfo.getUid());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存订单信息
	 * 
	 * @param orderinfo
	 * @return
	 */
	public int insertOrderinfo(Orderinfo orderinfo) throws Exception {
		return orderinfoMapper.insertOrderinfo(orderinfo);
	}

	/**
	 * 删除订单信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteOrderinfo(int id) throws Exception {
		return orderinfoMapper.deleteOrderinfo(id);
	}

	/**
	 * 更新订单信息
	 * 
	 * @param orderinfo
	 * @return
	 */
	public int updateOrderinfo(Orderinfo orderinfo) throws Exception {
		return orderinfoMapper.updateOrderinfo(orderinfo);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Orderinfo queryOrderinfoById(int id) throws Exception {
		return orderinfoMapper.queryOrderinfoById(id);
	}

}
