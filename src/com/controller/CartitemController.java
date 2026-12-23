package com.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.model.Cartitem;
import com.model.Userinfo;
import com.service.CartitemService;

/**
 * 购物车信息Controller业务控制类
 */
@Controller
public class CartitemController {
	/**
	 * 注入Service
	 */
	@Autowired
	private CartitemService cartitemService;

	/**
	 * 添加商品到购物车
	 * 
	 * @param cartitem
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/cartitem_add")
	public String add(HttpServletRequest request) throws Exception {
		// 先判断用户是否登录，没有登录直接跳转到登录界面
		if (request.getSession().getAttribute("userinfo") == null) {
			return "redirect:qiantai/login.jsp";
		} else {
			int goodsid = Integer.parseInt(request.getParameter("goodsid"));
			int nums = Integer.parseInt(request.getParameter("nums"));
			String lx = request.getParameter("lx");
			String bx = request.getParameter("bx");
			String jl = request.getParameter("jl");
			String wd = request.getParameter("wd");
			String td = request.getParameter("td");
			String dprice = request.getParameter("dprice");

			String msinfo = bx + "/" + wd + "/" + td;

			if (goodsid == -1) {
				msinfo = lx + "/" + msinfo;
			}
			if (jl != null && !jl.equals("")) {
				msinfo = msinfo + "/" + jl;
			}

			Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
			Cartitem cart = new Cartitem();
			cart.setUid(userinfo.getId());
			cart.setGid(goodsid);
			cart.setPrice(Integer.parseInt(dprice));
			cart.setMsinfo(msinfo);
			List<Cartitem> clist = cartitemService.queryCartitemList(cart, null);
			// 购物车中存在这个商品就修改数量，不存在就添加
			if (clist != null && clist.size() > 0) {
				Cartitem cartitem = clist.get(0);
				cartitem.setNums(cartitem.getNums() + nums);
				cartitemService.updateCartitem(cartitem);
			} else {
				cart.setChecked(1);
				cart.setNums(nums);
				// 保存到数据库
				cartitemService.insertCartitem(cart);
			}
		}
		return "/qiantai/cartsuccess.jsp";
	}

	/**
	 * 我的购物车
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/cartitem_list")
	public String list(HttpServletRequest request) throws Exception {
		// 先判断用户是否登录，没有登录直接跳转到登录界面
		if (request.getSession().getAttribute("userinfo") == null) {
			return "redirect:qiantai/login.jsp";
		} else {
			int allchecked = 1; // 是否全部被选中
			Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
			Cartitem cartitem = new Cartitem();
			cartitem.setUid(userinfo.getId());
			Integer total = cartitemService.getCartTotal(userinfo.getId());
			List<Cartitem> cartitemList = cartitemService.queryCartitemList(cartitem, null);
			if (cartitemList != null && cartitemList.size() > 0) {
				for (Cartitem cart : cartitemList) {
					if (cart.getChecked() == 0) {
						allchecked = 0;
						break;
					}
				}
			} else {
				allchecked = 0;
			}
			request.setAttribute("allchecked", allchecked);
			request.setAttribute("total", total == null ? 0 : total);
			request.setAttribute("list", cartitemList);
			return "/qiantai/cart.jsp";
		}

	}

	/**
	 * 修改购物车商品数量
	 * 
	 * @return
	 */
	@ResponseBody
	@RequestMapping(value = "/cartitem_modifynums")
	public String modifynums(HttpServletRequest request) throws Exception {
		Integer total = 0;
		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		int goodsid = Integer.parseInt(request.getParameter("goodsid"));
		int nums = Integer.parseInt(request.getParameter("nums"));
		Cartitem cart = new Cartitem();
		cart.setUid(userinfo.getId());
		cart.setGid(goodsid);
		List<Cartitem> clist = cartitemService.queryCartitemList(cart, null);
		Cartitem cartitem = clist.get(0);
		cartitem.setNums(nums);
		cartitemService.updateCartitem(cartitem);
		total = cartitemService.getCartTotal(userinfo.getId());
		return total == null ? "0" : total + "";
	}

	/**
	 * 选中或取消购物车中商品
	 * 
	 * @return
	 */
	@ResponseBody
	@RequestMapping(value = "/cartitem_checked")
	public String checked(HttpServletRequest request) throws Exception {
		Integer total = 0;
		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		int goodsid = Integer.parseInt(request.getParameter("goodsid"));
		int checked = Integer.parseInt(request.getParameter("checked"));
		Cartitem cart = new Cartitem();
		cart.setUid(userinfo.getId());
		cart.setGid(goodsid);
		List<Cartitem> clist = cartitemService.queryCartitemList(cart, null);
		Cartitem cartitem = clist.get(0);
		cartitem.setChecked(checked);
		cartitemService.updateCartitem(cartitem);
		total = cartitemService.getCartTotal(userinfo.getId());
		return total == null ? "0" : total + "";
	}

	/**
	 * 删除购物车中项目
	 * 
	 * @return
	 */
	@ResponseBody
	@RequestMapping(value = "/cartitem_del")
	public String del(HttpServletRequest request) throws Exception {
		Integer total = 0;
		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		int cartid = Integer.parseInt(request.getParameter("cartid"));
		cartitemService.deleteCartitem(cartid);
		total = cartitemService.getCartTotal(userinfo.getId());
		return total == null ? "0" : total + "";
	}

	/**
	 * 清空购物车
	 * 
	 * @return
	 */
	@ResponseBody
	@RequestMapping(value = "/cartitem_clear")
	public String clear(HttpServletRequest request) throws Exception {
		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		cartitemService.deleteCartitemByUid(userinfo.getId());
		return "0";
	}

	/**
	 * 全选或取消全选时候获取总价
	 * 
	 * @return
	 */
	@ResponseBody
	@RequestMapping(value = "/cartitem_allchecked")
	public String allchecked(HttpServletRequest request) throws Exception {
		Integer total = 0;
		int checked = Integer.parseInt(request.getParameter("checked")); // 是否全选 1 时 0 否
		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		Cartitem cart = new Cartitem();
		cart.setUid(userinfo.getId());
		List<Cartitem> clist = cartitemService.queryCartitemList(cart, null);
		if (clist != null && clist.size() > 0) {
			for (Cartitem cartitem : clist) {
				cartitem.setChecked(checked);
				cartitemService.updateCartitem(cartitem);
			}
		}
		total = cartitemService.getCartTotal(userinfo.getId());
		return total == null ? "0" : total + "";
	}

}
