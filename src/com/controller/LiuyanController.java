package com.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Liuyan;
import com.model.Userinfo;
import com.service.LiuyanService;
import com.service.UserinfoService;
import com.util.PageBean;

/**
 * 分享信息Controller业务控制类
 */
@Controller
public class LiuyanController {
	/**
	 * 注入Service
	 */
	@Autowired
	private LiuyanService liuyanService;
	@Autowired
	private UserinfoService userinfoService;

	/**
	 * 分享信息列表
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/liuyan_list")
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
		Liuyan liuyan = new Liuyan();
		// 查询记录总数
		counts = liuyanService.getCount(liuyan);
		// 获取当前页记录
		List liuyanList = liuyanService.queryLiuyanList(liuyan, page);
		request.setAttribute("list", liuyanList);
		Userinfo userinfoQuery = new Userinfo();
		List<Userinfo> userinfoList = userinfoService.queryUserinfoList(userinfoQuery, null);
		request.setAttribute("userinfoList", userinfoList);
		// 将分页相关参数放到request中
		request.setAttribute("itemSize", counts);
		int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
		request.setAttribute("pageItem", PageBean.PAGE_IETM);
		request.setAttribute("pageTotal", page_count);
		return "/admin/liuyan/liuyan_list.jsp";
	}

	/**
	 * 跳转到新增分享信息界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/liuyan_toAdd")
	public String toAdd(HttpServletRequest request) throws Exception {
		Userinfo userinfo = new Userinfo();
		List<Userinfo> userinfoList = userinfoService.queryUserinfoList(userinfo, null);
		request.setAttribute("userinfoList", userinfoList);
		return "/admin/liuyan/liuyan_add.jsp";
	}

	/**
	 * 删除分享信息
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/liuyan_delete")
	public String delete(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		liuyanService.deleteLiuyan(id);
		return "redirect:liuyan_list.action";
	}

}
