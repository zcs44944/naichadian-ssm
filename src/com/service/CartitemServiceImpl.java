package com.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.CartitemMapper;
import com.model.Cartitem;
import com.util.PageBean;

/**
 * 购物车信息Service实现类
 */
@Service
public class CartitemServiceImpl implements CartitemService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private CartitemMapper cartitemMapper;

	/**
	 * 查询购物车信息记录数
	 * 
	 * @param cartitem
	 * @return
	 */
	public int getCount(Cartitem cartitem) {
		Map<String, Object> map = getQueryMap(cartitem, null);
		return cartitemMapper.getCount(map);
	}

	/**
	 * 查询购物车总金额
	 * 
	 * @param inputParam
	 * @return
	 */
	public Integer getCartTotal(int uid) {
		return cartitemMapper.getCartTotal(uid);
	}

	/**
	 * 查询所有购物车信息
	 * 
	 * @return
	 */
	public List<Cartitem> queryCartitemList(Cartitem cartitem, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(cartitem, page);
		List<Cartitem> list = cartitemMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param cartitem
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Cartitem cartitem, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (cartitem != null) {
			map.put("id", cartitem.getId());
			map.put("uid", cartitem.getUid());
			map.put("gid", cartitem.getGid());
			map.put("msinfo", cartitem.getMsinfo());
			map.put("checked", cartitem.getChecked());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存购物车信息
	 * 
	 * @param cartitem
	 * @return
	 */
	public int insertCartitem(Cartitem cartitem) throws Exception {
		return cartitemMapper.insertCartitem(cartitem);
	}

	/**
	 * 删除购物车信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCartitem(int id) throws Exception {
		return cartitemMapper.deleteCartitem(id);
	}

	/**
	 * 更新购物车信息
	 * 
	 * @param cartitem
	 * @return
	 */
	public int updateCartitem(Cartitem cartitem) throws Exception {
		return cartitemMapper.updateCartitem(cartitem);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Cartitem queryCartitemById(int id) throws Exception {
		return cartitemMapper.queryCartitemById(id);
	}

	/**
	 * 清空用户购物车信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCartitemByUid(int uid) {
		return cartitemMapper.deleteCartitemByUid(uid);
	}
}
