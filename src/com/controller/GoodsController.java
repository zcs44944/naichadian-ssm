package com.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.model.Category;
import com.model.Goods;
import com.service.CategoryService;
import com.service.GoodsService;
import com.util.PageBean;

/**
 * 商品信息Controller业务控制类
 */
@Controller
public class GoodsController {
	/**
	 * 注入Service
	 */
	@Autowired
	private GoodsService goodsService;
	@Autowired
	private CategoryService categoryService;

	/**
	 * 商品信息列表
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/goods_list")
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
		Goods goods = new Goods();
		String bianhao = request.getParameter("bianhao");
		goods.setBianhao(bianhao);
		request.setAttribute("bianhao", bianhao);
		String name = request.getParameter("name");
		goods.setName(name);
		goods.setDelflag("1");// 查询未删除的商品
		request.setAttribute("name", name);
		// 查询记录总数
		counts = goodsService.getCount(goods);
		// 获取当前页记录
		List goodsList = goodsService.queryGoodsList(goods, page);
		request.setAttribute("list", goodsList);
		Category categoryQuery = new Category();
		List<Category> categoryList = categoryService.queryCategoryList(categoryQuery, null);
		request.setAttribute("categoryList", categoryList);
		// 将分页相关参数放到request中
		request.setAttribute("itemSize", counts);
		int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
		request.setAttribute("pageItem", PageBean.PAGE_IETM);
		request.setAttribute("pageTotal", page_count);
		return "/admin/goods/goods_list.jsp";
	}

	/**
	 * 跳转到新增商品信息界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/goods_toAdd")
	public String toAdd(HttpServletRequest request) throws Exception {
		Category category = new Category();
		List<Category> categoryList = categoryService.queryCategoryList(category, null);
		request.setAttribute("categoryList", categoryList);
		return "/admin/goods/goods_add.jsp";
	}

	/**
	 * 保存新增商品信息
	 * 
	 * @param goods
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/goods_add")
	public String add(Goods goods, HttpServletRequest request) throws Exception {
		goods.setSaleflag("1"); // 上架
		goods.setDelflag("1"); // 正常
		// 保存到数据库
		goodsService.insertGoods(goods);
		return "redirect:goods_list.action";
	}

	/**
	 * 跳转到更新商品信息界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/goods_toUpdate")
	public String toUpdate(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出需要更新的记录
		Goods goods = goodsService.queryGoodsById(id);
		request.setAttribute("goods", goods);
		Category category = new Category();
		List<Category> categoryList = categoryService.queryCategoryList(category, null);
		request.setAttribute("categoryList", categoryList);
		return "/admin/goods/goods_update.jsp";
	}

	/**
	 * 更新商品信息
	 * 
	 * @param goods
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/goods_update")
	public String update(Goods goods, HttpServletRequest request) throws Exception {
		// 更新数据库
		goodsService.updateGoods(goods);
		return "redirect:goods_list.action";
	}

	/**
	 * 删除商品信息
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/goods_delete")
	public String delete(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		Goods goods = goodsService.queryGoodsById(id);
		goods.setDelflag("-1");// 修改状态为已删除
		goodsService.updateGoods(goods);
		return "redirect:goods_list.action";
	}

	/**
	 * 商品上下架
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/goods_saleflag")
	public String saleflag(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		String saleflag = request.getParameter("saleflag");
		Goods goods = goodsService.queryGoodsById(id);
		goods.setSaleflag(saleflag);
		goodsService.updateGoods(goods);
		return "redirect:goods_list.action";
	}

	/**
	 * 查看商品信息详情
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/goods_toView")
	public String toView(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出记录放到request中，到前台jsp界面显示
		Goods goods = new Goods();
		goods.setId(id);
		List<Goods> list = goodsService.queryGoodsList(goods, null);
		goods = list.get(0);
		request.setAttribute("goods", goods);
		return "/admin/goods/goods_view.jsp";
	}

	/**
	 * 判断商品编号是否存在
	 * 
	 * @return
	 */
	@ResponseBody
	@RequestMapping(value = "/goods_bianhaoExist")
	public String bianhaoExist(HttpServletRequest request) throws Exception {
		String exist = "true";
		String bianhao = request.getParameter("bianhao");
		Goods goods = new Goods();
		goods.setBianhao(bianhao);
		List list = goodsService.queryGoodsList(goods, null);
		if (list != null && list.size() > 0) {
			exist = "false"; // 验证插件需要返回false 返回false时验证提示已存在
		}
		return exist;
	}

}
