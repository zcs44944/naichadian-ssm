package com.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Category;
import com.service.CategoryService;
import com.util.PageBean;

/**
 * 商品分类Controller业务控制类
 */
@Controller
public class CategoryController {
	/**
	 * 注入Service
	 */
	@Autowired
	private CategoryService categoryService;

	/**
	 * 商品分类列表
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/category_list")
	public String list(HttpServletRequest request) throws Exception {
		/**
		 * 获取分页参数
		 */
		int offset = 0; // 记录偏移量
		int counts = 0; // 总记录数
		try {
			offset = Integer.parseInt(request.getParameter("pager.offset"));
		} catch (Exception e) {
		}
		PageBean page = new PageBean(offset);
		Category category = new Category();
		String name = request.getParameter("name");
		category.setName(name);
		request.setAttribute("name", name);
		// 查询记录总数
		counts = categoryService.getCount(category);
		// 获取当前页记录
		List<Category> categoryList = categoryService.queryCategoryList(category, page);

		request.setAttribute("list", categoryList);
		// 将分页相关参数放到request中
		request.setAttribute("itemSize", counts);
		int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
		request.setAttribute("pageItem", PageBean.PAGE_IETM);
		request.setAttribute("pageTotal", page_count);
		return "/admin/category/category_list.jsp";
	}

	/**
	 * 跳转到新增商品分类界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/category_toAdd")
	public String toAdd(HttpServletRequest request) throws Exception {
		return "/admin/category/category_add.jsp";
	}

	/**
	 * 保存新增商品分类
	 * 
	 * @param category
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/category_add")
	public String add(Category category, HttpServletRequest request) throws Exception {
		// 保存到数据库
		categoryService.insertCategory(category);
		return "redirect:category_list.action";
	}

	/**
	 * 跳转到更新商品分类界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/category_toUpdate")
	public String toUpdate(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出需要更新的记录
		Category category = categoryService.queryCategoryById(id);
		request.setAttribute("category", category);

		return "/admin/category/category_update.jsp";
	}

	/**
	 * 更新商品分类
	 * 
	 * @param category
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/category_update")
	public String update(Category category, HttpServletRequest request) throws Exception {
		// 更新数据库
		categoryService.updateCategory(category);
		return "redirect:category_list.action";
	}

	/**
	 * 删除商品分类
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/category_delete")
	public String delete(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		categoryService.deleteCategory(id);
		return "redirect:category_list.action";
	}

	/**
	 * 查看商品分类详情
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/category_toView")
	public String toView(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出记录放到request中，到前台jsp界面显示
		Category category = categoryService.queryCategoryById(id);
		request.setAttribute("category", category);
		return "/admin/category/category_view.jsp";
	}

}
