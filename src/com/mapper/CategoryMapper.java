package com.mapper;

import com.model.Category;
import java.util.List;
import java.util.Map;

public interface CategoryMapper {
	/**
	 * 查询所有商品分类
	 * 
	 * @return
	 */
	public List<Category> query(Map<String, Object> inputParam);

	/**
	 * 查询商品分类记录数
	 * 
	 * @param inputParam
	 * @return
	 */
	public int getCount(Map<String, Object> inputParam);

	/**
	 * 保存商品分类
	 * 
	 * @param category
	 * @return
	 */
	public int insertCategory(Category category);

	/**
	 * 删除商品分类
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCategory(int id);

	/**
	 * 更新商品分类
	 * 
	 * @param category
	 * @return
	 */
	public int updateCategory(Category category);

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Category queryCategoryById(int id);
}
