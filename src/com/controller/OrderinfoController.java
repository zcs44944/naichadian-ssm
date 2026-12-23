package com.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Orderinfo;
import com.model.Orderitem;
import com.model.Userinfo;
import com.service.OrderinfoService;
import com.service.OrderitemService;
import com.service.UserinfoService;
import com.util.PageBean;

/**
 * 订单信息Controller业务控制类
 */
@Controller
public class OrderinfoController {
	/**
	 * 注入Service
	 */
	@Autowired
	private OrderinfoService orderinfoService;
	@Autowired
	private UserinfoService userinfoService;
	@Autowired
	private OrderitemService orderitemService;

	/**
	 * 订单信息列表
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderinfo_list")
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
		Orderinfo orderinfo = new Orderinfo();
		String orderno = request.getParameter("orderno");
		orderinfo.setOrderno(orderno);
		request.setAttribute("orderno", orderno);
		String uid = request.getParameter("uid");
		orderinfo.setUid(Integer.parseInt(uid == null || "".equals(uid) ? "0" : uid));
		request.setAttribute("uid", uid);
		// 查询记录总数
		counts = orderinfoService.getCount(orderinfo);
		// 获取当前页记录
		List orderinfoList = orderinfoService.queryOrderinfoList(orderinfo, page);
		request.setAttribute("list", orderinfoList);
		Userinfo userinfoQuery = new Userinfo();
		List<Userinfo> userinfoList = userinfoService.queryUserinfoList(userinfoQuery, null);
		request.setAttribute("userinfoList", userinfoList);
		// 将分页相关参数放到request中
		request.setAttribute("itemSize", counts);
		int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
		request.setAttribute("pageItem", PageBean.PAGE_IETM);
		request.setAttribute("pageTotal", page_count);
		return "/admin/orderinfo/orderinfo_list.jsp";
	}

	/**
	 * 发货界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderinfo_tofahuo")
	public String tofahuo(HttpServletRequest request) throws Exception {
		int oid = Integer.parseInt(request.getParameter("oid"));
		request.setAttribute("oid", oid);
		return "/admin/orderinfo/orderinfo_fahuo.jsp";
	}

	/**
	 * 发货
	 * 
	 * @param orderinfo
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderinfo_fahuo")
	public String fahuo(Orderinfo orderinfo, HttpServletRequest request) throws Exception {
		Orderinfo order = orderinfoService.queryOrderinfoById(orderinfo.getId());
		order.setFhdate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
		order.setKdname(orderinfo.getKdname());
		order.setKdno(orderinfo.getKdno());
		order.setOrderstate(Orderinfo.ORDERSTATE_YFH);
		// 更新数据库
		orderinfoService.updateOrderinfo(order);
		return "redirect:orderinfo_list.action";
	}

	/**
	 * 物流信息
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderinfo_wuliu")
	public String wuliu(HttpServletRequest request) throws Exception {
		int oid = Integer.parseInt(request.getParameter("oid"));
		request.setAttribute("oinfo", orderinfoService.queryOrderinfoById(oid));
		return "/admin/orderinfo/orderinfo_wuliu.jsp";
	}

	/**
	 * 删除订单信息
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderinfo_delete")
	public String delete(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		orderinfoService.deleteOrderinfo(id);

		Orderitem item = new Orderitem();
		item.setOid(id);
		List<Orderitem> ilist = orderitemService.queryOrderitemList(item, null);
		if (ilist != null && ilist.size() > 0) {
			for (Orderitem orderitem : ilist) {
				orderitemService.deleteOrderitem(orderitem.getId());
			}
		}
		return "redirect:orderinfo_list.action";
	}

	/**
	 * 跳转到评价界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderinfo_topingjia")
	public String topingjia(HttpServletRequest request) throws Exception {
		int oid = Integer.parseInt(request.getParameter("oid"));
		Orderitem oitem = new Orderitem();
		oitem.setOid(oid);
		List<Orderitem> olist = orderitemService.queryOrderitemList(oitem, null);
		request.setAttribute("olist", olist);
		request.setAttribute("gsize", olist.size());
		request.setAttribute("oid", oid);
		return "/admin/orderinfo/orderinfo_pingjia.jsp";
	}

	/**
	 * 查看订单信息详情
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/orderinfo_toView")
	public String toView(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出记录放到request中，到前台jsp界面显示
		Orderinfo orderinfo = new Orderinfo();
		orderinfo.setId(id);
		List<Orderinfo> list = orderinfoService.queryOrderinfoList(orderinfo, null);
		orderinfo = list.get(0);
		request.setAttribute("orderinfo", orderinfo);
		return "/admin/orderinfo/orderinfo_view.jsp";
	}

}
