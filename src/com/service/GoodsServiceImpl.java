package com.service;

import java.util.List;
import com.model.Goods;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import com.util.PageBean;
import java.util.Map;
import com.mapper.GoodsMapper;

/**
 * 商品信息Service实现类
 */
@Service
public class GoodsServiceImpl implements GoodsService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private GoodsMapper goodsMapper;

	/**
	 * 查询商品信息记录数
	 * 
	 * @param goods
	 * @return
	 */
	public int getCount(Goods goods) {
		Map<String, Object> map = getQueryMap(goods, null);
		return goodsMapper.getCount(map);
	}

	/**
	 * 查询所有商品信息
	 * 
	 * @return
	 */
	public List<Goods> queryGoodsList(Goods goods, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(goods, page);
		List<Goods> list = goodsMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param goods
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Goods goods, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (goods != null) {
			map.put("id", goods.getId());
			map.put("bianhao", goods.getBianhao());
			map.put("name", goods.getName());
			map.put("qname", goods.getQname());
			map.put("cid", goods.getCid());
			map.put("saleflag", goods.getSaleflag());
			map.put("delflag", goods.getDelflag());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存商品信息
	 * 
	 * @param goods
	 * @return
	 */
	public int insertGoods(Goods goods) throws Exception {
		return goodsMapper.insertGoods(goods);
	}

	/**
	 * 删除商品信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteGoods(int id) throws Exception {
		return goodsMapper.deleteGoods(id);
	}

	/**
	 * 更新商品信息
	 * 
	 * @param goods
	 * @return
	 */
	public int updateGoods(Goods goods) throws Exception {
		return goodsMapper.updateGoods(goods);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Goods queryGoodsById(int id) throws Exception {
		return goodsMapper.queryGoodsById(id);
	}
	
	public List<Goods> paihang() {
		return goodsMapper.paihang();
	}
	 
	public List<Goods> tuijian(int uid) throws Exception {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("uid", uid);
		List<Goods> list = goodsMapper.tuijian(map);
		return list;
	}

}
