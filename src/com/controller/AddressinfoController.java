package com.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Addressinfo;
import com.model.Userinfo;
import com.service.AddressinfoService;

/**
 * 地址信息Controller业务控制类
 */
@Controller
public class AddressinfoController {
	/**
	 * 注入Service
	 */
	@Autowired
	private AddressinfoService addressinfoService;

	/**
	 * 我的收货地址
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/addressinfo_list")
	public String list(HttpServletRequest request) throws Exception {
		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		Addressinfo addressinfo = new Addressinfo();
		addressinfo.setUid(userinfo.getId());
		List<Addressinfo> addressinfoList = addressinfoService.queryAddressinfoList(addressinfo, null);
		request.setAttribute("list", addressinfoList);
		request.setAttribute("menu", "管理收货地址");
		return "/qiantai/myaddress.jsp";
	}

	/**
	 * 保存新增地址信息
	 * 
	 * @param addressinfo
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/addressinfo_add")
	public String add(Addressinfo addressinfo, HttpServletRequest request) throws Exception {
		String from = request.getParameter("from");
		String url = "redirect:addressinfo_list.action";
		if ("submitorder".equals(from)) { // 如果是在结算页面添加地址就跳转到结算页面
			url = "redirect:index_jiesuan.action";
		}
		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		addressinfo.setUid(userinfo.getId());
		// 保存到数据库
		addressinfoService.insertAddressinfo(addressinfo);
		return url;
	}

	/**
	 * 删除地址信息
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/addressinfo_delete")
	public String delete(HttpServletRequest request) throws Exception {
		// 根据id删除数据库记录
		int id = Integer.parseInt(request.getParameter("id"));
		addressinfoService.deleteAddressinfo(id);
		return "redirect:addressinfo_list.action";
	}

	/**
	 * 跳转到更新地址信息界面
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/addressinfo_toUpdate")
	public String toUpdate(HttpServletRequest request) throws Exception {
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出需要更新的记录
		Addressinfo addressinfo = addressinfoService.queryAddressinfoById(id);
		request.setAttribute("addressinfo", addressinfo);
		return "/qiantai/updateaddress.jsp";
	}

	/**
	 * 更新地址信息
	 * 
	 * @param addressinfo
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/addressinfo_update")
	public String update(Addressinfo addressinfo, HttpServletRequest request) throws Exception {
		// 更新数据库
		addressinfoService.updateAddressinfo(addressinfo);
		return "redirect:addressinfo_list.action";
	}

	/**
	 * 查看地址信息详情
	 * 
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/addressinfo_default")
	public String defaultAddress(HttpServletRequest request) throws Exception {
		Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
		Addressinfo addressinfo = new Addressinfo();
		addressinfo.setUid(userinfo.getId());
		List<Addressinfo> addressinfoList = addressinfoService.queryAddressinfoList(addressinfo, null);
		if (addressinfoList != null && addressinfoList.size() > 0) {
			for (Addressinfo ainfo : addressinfoList) {
				ainfo.setDefaults(0);
				addressinfoService.updateAddressinfo(ainfo);
			}
		}
		int id = Integer.parseInt(request.getParameter("id"));
		// 根据ID查询出记录放到request中，到前台jsp界面显示
		addressinfo = addressinfoService.queryAddressinfoById(id);
		addressinfo.setDefaults(1);
		addressinfoService.updateAddressinfo(addressinfo);
		return "redirect:addressinfo_list.action";
	}
}
