package com.service;

import java.util.List;
import com.util.PageBean;
import com.model.Category;

/**
 * 商品分类Service接口
 */
public interface CategoryService {
	/**
	 * 查询商品分类记录数
	 * 
	 * @param category
	 * @return
	 */
	public int getCount(Category category);

	/**
	 * 查询所有商品分类
	 * 
	 * @return
	 */
	public List<Category> queryCategoryList(Category category, PageBean page) throws Exception;

	/**
	 * 保存商品分类
	 * 
	 * @param category
	 * @return
	 */
	public int insertCategory(Category category) throws Exception;

	/**
	 * 删除商品分类
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCategory(int id) throws Exception;

	/**
	 * 更新商品分类
	 * 
	 * @param category
	 * @return
	 */
	public int updateCategory(Category category) throws Exception;

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Category queryCategoryById(int id) throws Exception;
}
