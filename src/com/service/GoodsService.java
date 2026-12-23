package com.service;

import java.util.List;
import com.util.PageBean;
import com.model.Goods;

/**
 * 商品信息Service接口
 */
public interface GoodsService {
	/**
	 * 查询商品信息记录数
	 * 
	 * @param goods
	 * @return
	 */
	public int getCount(Goods goods);

	/**
	 * 查询所有商品信息
	 * 
	 * @return
	 */
	public List<Goods> queryGoodsList(Goods goods, PageBean page) throws Exception;

	/**
	 * 保存商品信息
	 * 
	 * @param goods
	 * @return
	 */
	public int insertGoods(Goods goods) throws Exception;

	/**
	 * 删除商品信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteGoods(int id) throws Exception;

	/**
	 * 更新商品信息
	 * 
	 * @param goods
	 * @return
	 */
	public int updateGoods(Goods goods) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Goods queryGoodsById(int id) throws Exception;
	
	public List<Goods> paihang();
	public List<Goods> tuijian(int uid) throws Exception;
}
