package com.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Newsinfo;
import com.service.NewsinfoService;
import com.util.PageBean;

/**
 * 新闻公告Controller业务控制类
 */
@Controller
public class NewsinfoController {
	/**
	 * 注入Service
	 */
	@Autowired
	private NewsinfoService newsinfoService;

	/**
	 * 新闻公告列表
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/newsinfo_list")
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
		Newsinfo newsinfo = new Newsinfo();
		String title = request.getParameter("title");
		newsinfo.setTitle(title);
		int gtype = Integer.parseInt(request.getParameter("gtype"));
		newsinfo.setGtype(gtype);
		request.setAttribute("title", title);
		String pdateStart = request.getParameter("pdateStart");
		String pdateEnd = request.getParameter("pdateEnd");
		newsinfo.setPdateStart(pdateStart);
		newsinfo.setPdateEnd(pdateEnd);
		request.setAttribute("pdateStart", pdateStart);
		request.setAttribute("pdateEnd", pdateEnd);
		// 查询记录总数
		counts = newsinfoService.getCount(newsinfo);
		// 获取当前页记录
		List newsinfoList = newsinfoService.queryNewsinfoList(newsinfo, page);
		request.setAttribute("list", newsinfoList);
		// 将分页相关参数放到request中
		request.setAttribute("itemSize", counts);
		int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
		request.setAttribute("pageItem", PageBean.PAGE_IETM);
		request.setAttribute("pageTotal", page_count);
		request.setAttribute("gtype", gtype);
		return "/admin/newsinfo/newsinfo_list.jsp";
	}

	/**
	 * 跳转到新增新闻公告界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/newsinfo_toAdd")
	public String toAdd(HttpServletRequest request) throws Exception {
		request.setAttribute("gtype", request.getParameter("gtype"));
		return "/admin/newsinfo/newsinfo_add.jsp";
	}

	/**
	 * 保存新增新闻公告
	 * 
	 * @param newsinfo
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/newsinfo_add")
	public String add(Newsinfo newsinfo, HttpServletRequest request) throws Exception {
		newsinfo.setPdate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
		// 保存到数据库
		newsinfoService.insertNewsinfo(newsinfo);
		return "redirect:newsinfo_list.action?gtype=" + newsinfo.getGtype();
	}

	/**
	 * 跳转到更新新闻公告界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/newsinfo_toUpdate")
	public String toUpdate(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出需要更新的记录
		Newsinfo newsinfo = newsinfoService.queryNewsinfoById(id);
		request.setAttribute("newsinfo", newsinfo);
		return "/admin/newsinfo/newsinfo_update.jsp";
	}

	/**
	 * 更新新闻公告
	 * 
	 * @param newsinfo
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/newsinfo_update")
	public String update(Newsinfo newsinfo, HttpServletRequest request) throws Exception {
		// 更新数据库
		newsinfoService.updateNewsinfo(newsinfo);
		return "redirect:newsinfo_list.action?gtype=" + newsinfo.getGtype();
	}

	/**
	 * 删除新闻公告
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/newsinfo_delete")
	public String delete(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		Newsinfo newsinfo = newsinfoService.queryNewsinfoById(id);
		newsinfoService.deleteNewsinfo(id);
		return "redirect:newsinfo_list.action?gtype=" + newsinfo.getGtype();
	}

	/**
	 * 查看新闻公告详情
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/newsinfo_toView")
	public String toView(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出记录放到request中，到前台jsp界面显示
		Newsinfo newsinfo = newsinfoService.queryNewsinfoById(id);
		request.setAttribute("newsinfo", newsinfo);
		return "/admin/newsinfo/newsinfo_view.jsp";
	}
}
