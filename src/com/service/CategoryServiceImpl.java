package com.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.CategoryMapper;
import com.model.Category;
import com.util.PageBean;

/**
 * 商品分类Service实现类
 */
@Service
public class CategoryServiceImpl implements CategoryService {
	/**
	 * 注入mapper
	 */
	@Autowired
	private CategoryMapper categoryMapper;

	/**
	 * 查询商品分类记录数
	 * 
	 * @param category
	 * @return
	 */
	public int getCount(Category category) {
		Map<String, Object> map = getQueryMap(category, null);
		return categoryMapper.getCount(map);
	}

	/**
	 * 查询所有商品分类
	 * 
	 * @return
	 */
	public List<Category> queryCategoryList(Category category, PageBean page) throws Exception {
		Map<String, Object> map = getQueryMap(category, page);
		List<Category> list = categoryMapper.query(map);
		return list;
	}

	/**
	 * 封装查询条件
	 * 
	 * @param category
	 * @param page
	 * @return
	 */
	private Map<String, Object> getQueryMap(Category category, PageBean page) {
		Map<String, Object> map = new HashMap<String, Object>();
		if (category != null) {
			map.put("id", category.getId());
			map.put("name", category.getName());
		}
		if (page != null) {
			PageBean.setPageMap(map, page);
		}
		return map;
	}

	/**
	 * 保存商品分类
	 * 
	 * @param category
	 * @return
	 */
	public int insertCategory(Category category) throws Exception {
		return categoryMapper.insertCategory(category);
	}

	/**
	 * 删除商品分类
	 * 
	 * @param id
	 * @return
	 */
	public int deleteCategory(int id) throws Exception {
		return categoryMapper.deleteCategory(id);
	}

	/**
	 * 更新商品分类
	 * 
	 * @param category
	 * @return
	 */
	public int updateCategory(Category category) throws Exception {
		return categoryMapper.updateCategory(category);
	}

	/**
	 * 根据ID查询记录
	 * 
	 * @param id
	 * @return
	 */
	public Category queryCategoryById(int id) throws Exception {
		return categoryMapper.queryCategoryById(id);
	}
}
