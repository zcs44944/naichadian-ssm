package com.mapper;

import com.model.Goods;
import java.util.List;
import java.util.Map;

public interface GoodsMapper {
	/**
	 * 查询所有商品信息
	 * 
	 * @return
	 */
	public List<Goods> query(Map<String, Object> inputParam);

	/**
	 * 查询商品信息记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 保存商品信息
	 * 
	 * @param goods
	 * @return
	 */
	public int insertGoods(Goods goods);

	/**
	 * 删除商品信息
	 * 
	 * @param id
	 * @return
	 */
	public int deleteGoods(int id);

	/**
	 * 更新商品信息
	 * 
	 * @param goods
	 * @return
	 */
	public int updateGoods(Goods goods);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Goods queryGoodsById(int id);
	public List<Goods> paihang();
	public List<Goods> tuijian(Map<String, Object> inputParam);
}
