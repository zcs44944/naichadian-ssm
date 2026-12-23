package com.service;

import java.util.List;
import com.model.Orderitem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import com.util.PageBean;
import java.util.Map;
import com.mapper.OrderitemMapper;

/**
 * 订单明细Service实现类
 */
@Service
public class OrderitemServiceImpl implements OrderitemService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private OrderitemMapper orderitemMapper;

	/**
	 * 查询订单明细记录数
	 * 
	 * @param orderitem
	 * @return
	 */
	public int getCount(Orderitem orderitem) {
		Map<String, Object> map = getQueryMap(orderitem, null);
		return orderitemMapper.getCount(map);
	}

	/**
	 * 查询所有订单明细
	 * 
	 * @return
	 */
	public List<Orderitem> queryOrderitemList(Orderitem orderitem, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(orderitem, page);
		List<Orderitem> list = orderitemMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param orderitem
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Orderitem orderitem, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (orderitem != null) {
			map.put("id", orderitem.getId());
			map.put("oid", orderitem.getOid());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存订单明细
	 * 
	 * @param orderitem
	 * @return
	 */
	public int insertOrderitem(Orderitem orderitem) throws Exception {
		return orderitemMapper.insertOrderitem(orderitem);
	}

	/**
	 * 删除订单明细
	 * 
	 * @param id
	 * @return
	 */
	public int deleteOrderitem(int id) throws Exception {
		return orderitemMapper.deleteOrderitem(id);
	}

	/**
	 * 更新订单明细
	 * 
	 * @param orderitem
	 * @return
	 */
	public int updateOrderitem(Orderitem orderitem) throws Exception {
		return orderitemMapper.updateOrderitem(orderitem);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Orderitem queryOrderitemById(int id) throws Exception {
		return orderitemMapper.queryOrderitemById(id);
	}
}
