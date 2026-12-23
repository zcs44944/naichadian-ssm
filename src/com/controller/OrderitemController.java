package com.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Goods;
import com.model.Orderinfo;
import com.model.Orderitem;
import com.service.GoodsService;
import com.service.OrderinfoService;
import com.service.OrderitemService;
import com.util.PageBean;

/**
 * 订单明细Controller业务控制类
 */
@Controller
public class OrderitemController {
	/**
	 * 注入Service
	 */
	@Autowired
	private OrderitemService orderitemService;
	@Autowired
	private OrderinfoService orderinfoService;
	@Autowired
	private GoodsService goodsService;

	/**
	 * 订单明细列表
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderitem_list")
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
		Orderitem orderitem = new Orderitem();
		String oid = request.getParameter("oid");
		orderitem.setOid(Integer.parseInt(oid == null || "".equals(oid) ? "0" : oid));
		request.setAttribute("oid", oid);
		// 查询记录总数
		counts = orderitemService.getCount(orderitem);
		// 获取当前页记录
		List orderitemList = orderitemService.queryOrderitemList(orderitem, page);
		request.setAttribute("list", orderitemList);
		Orderinfo orderinfoQuery = new Orderinfo();
		List<Orderinfo> orderinfoList = orderinfoService.queryOrderinfoList(orderinfoQuery, null);
		request.setAttribute("orderinfoList", orderinfoList);
		Goods goodsQuery = new Goods();
		List<Goods> goodsList = goodsService.queryGoodsList(goodsQuery, null);
		request.setAttribute("goodsList", goodsList);
		// 将分页相关参数放到request中
		request.setAttribute("itemSize", counts);
		int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
		request.setAttribute("pageItem", PageBean.PAGE_IETM);
		request.setAttribute("pageTotal", page_count);
		return "/admin/orderitem/orderitem_list.jsp";
	}

	/**
	 * 跳转到新增订单明细界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderitem_toAdd")
	public String toAdd(HttpServletRequest request) throws Exception {
		Orderinfo orderinfo = new Orderinfo();
		List<Orderinfo> orderinfoList = orderinfoService.queryOrderinfoList(orderinfo, null);
		request.setAttribute("orderinfoList", orderinfoList);
		Goods goods = new Goods();
		List<Goods> goodsList = goodsService.queryGoodsList(goods, null);
		request.setAttribute("goodsList", goodsList);
		return "/admin/orderitem/orderitem_add.jsp";
	}

	/**
	 * 保存新增订单明细
	 * 
	 * @param orderitem
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderitem_add")
	public String add(Orderitem orderitem, HttpServletRequest request) throws Exception {
		// 保存到数据库
		orderitemService.insertOrderitem(orderitem);
		return "redirect:orderitem_list.action";
	}

	/**
	 * 跳转到更新订单明细界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderitem_toUpdate")
	public String toUpdate(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出需要更新的记录
		Orderitem orderitem = orderitemService.queryOrderitemById(id);
		request.setAttribute("orderitem", orderitem);
		Orderinfo orderinfo = new Orderinfo();
		List<Orderinfo> orderinfoList = orderinfoService.queryOrderinfoList(orderinfo, null);
		request.setAttribute("orderinfoList", orderinfoList);
		Goods goods = new Goods();
		List<Goods> goodsList = goodsService.queryGoodsList(goods, null);
		request.setAttribute("goodsList", goodsList);
		return "/admin/orderitem/orderitem_update.jsp";
	}

	/**
	 * 更新订单明细
	 * 
	 * @param orderitem
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderitem_update")
	public String update(Orderitem orderitem, HttpServletRequest request) throws Exception {
		// 更新数据库
		orderitemService.updateOrderitem(orderitem);
		return "redirect:orderitem_list.action";
	}

	/**
	 * 删除订单明细
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderitem_delete")
	public String delete(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		orderitemService.deleteOrderitem(id);
		return "redirect:orderitem_list.action";
	}

	/**
	 * 查看订单明细详情
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderitem_toView")
	public String toView(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出记录放到request中，到前台jsp界面显示
		Orderitem orderitem = new Orderitem();
		orderitem.setId(id);
		List<Orderitem> list = orderitemService.queryOrderitemList(orderitem, null);
		orderitem = list.get(0);
		request.setAttribute("orderitem", orderitem);
		return "/admin/orderitem/orderitem_view.jsp";
	}
}
