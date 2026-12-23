package com.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Goods;
import com.model.Orderinfo;
import com.model.Pinglun;
import com.model.Userinfo;
import com.service.GoodsService;
import com.service.OrderinfoService;
import com.service.PinglunService;
import com.service.UserinfoService;
import com.util.PageBean;

/**
 * 评论信息Controller业务控制类
 */
@Controller
public class PinglunController {
	/**
	 * 注入Service
	 */
	@Autowired
	private PinglunService pinglunService;
	@Autowired
	private GoodsService goodsService;
	@Autowired
	private UserinfoService userinfoService;
	@Autowired
	private OrderinfoService orderinfoService;

	/**
	 * 评论信息列表
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/pinglun_list")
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
		Pinglun pinglun = new Pinglun();
		String uid = request.getParameter("uid");
		pinglun.setUid(Integer.parseInt(uid == null || "".equals(uid) ? "0" : uid));
		request.setAttribute("uid", uid);
		// 查询记录总数
		counts = pinglunService.getCount(pinglun);
		// 获取当前页记录
		List pinglunList = pinglunService.queryPinglunList(pinglun, page);
		request.setAttribute("list", pinglunList);
		Goods goodsQuery = new Goods();
		List<Goods> goodsList = goodsService.queryGoodsList(goodsQuery, null);
		request.setAttribute("goodsList", goodsList);
		Userinfo userinfoQuery = new Userinfo();
		List<Userinfo> userinfoList = userinfoService.queryUserinfoList(userinfoQuery, null);
		request.setAttribute("userinfoList", userinfoList);
		// 将分页相关参数放到request中
		request.setAttribute("itemSize", counts);
		int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
		request.setAttribute("pageItem", PageBean.PAGE_IETM);
		request.setAttribute("pageTotal", page_count);
		return "/admin/pinglun/pinglun_list.jsp";
	}

	/**
	 * 保存新增评论信息
	 * 
	 * @param pinglun
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/pinglun_add")
	public String add(HttpServletRequest request) throws Exception {
		int gsize = request.getParameter("gsize") == null ? 0 : Integer.parseInt(request.getParameter("gsize"));
		int oid = request.getParameter("oid") == null ? 0 : Integer.parseInt(request.getParameter("oid"));

		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		String plsj = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
		for (int i = 0; i < gsize; i++) {
			String plnr = request.getParameter("plnr" + i);
			String gid = request.getParameter("gid" + i);
			String fs = request.getParameter("fs" + i);
			Pinglun pinglun = new Pinglun();
			pinglun.setUid(userinfo.getId());
			pinglun.setGid(Integer.parseInt(gid));
			pinglun.setPlnr(plnr);
			pinglun.setPlsj(plsj);
			pinglun.setFs(Integer.parseInt(fs));
			// 保存到数据库
			pinglunService.insertPinglun(pinglun);
		}
		Orderinfo oinfo = orderinfoService.queryOrderinfoById(oid);
		oinfo.setAppraise(1);// 已评论
		orderinfoService.updateOrderinfo(oinfo);
		return "redirect:index_myorders.action";
	}

	 

	/**
	 * 删除评论信息
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/pinglun_delete")
	public String delete(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		pinglunService.deletePinglun(id);
		return "redirect:pinglun_list.action";
	}

}
