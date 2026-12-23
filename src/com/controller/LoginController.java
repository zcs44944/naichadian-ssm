package com.controller;

import com.model.Tadmin;
import com.service.TadminService;
import com.util.MD5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 登录Controller控制类
 */
@Controller
public class LoginController {
    /**
     * 注入Service
     */
    @Autowired
    private TadminService tadminService;

    /**
     * 管理员登录
     *
     * @param request
     * @return
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/tadmin_login")
    public String login(HttpServletRequest request) throws Exception {
        String code = request.getParameter("code");
        String value = (String) request.getSession().getAttribute("code");
        if (StringUtils.isEmpty(value) || StringUtils.isEmpty(code)) {
            request.setAttribute("errinfo", "验证码信息不正确");
            return "1";
        }
        if (!value.equalsIgnoreCase(code)) {
            request.setAttribute("errinfo", "验证码信息不正确");
            return "1";
        }
        String flag = "false";
        String uname = request.getParameter("uname");
        String upwd = request.getParameter("upwd");
        Tadmin tadmin = new Tadmin();
        tadmin.setUname(uname);
        List<Tadmin> tadminList = tadminService.queryTadminList(tadmin, null);
        if (tadminList != null && tadminList.size() > 0) {
            Tadmin admin = tadminList.get(0);
            if (MD5Util.verifySaltPassword(upwd, admin.getUpwd())) {
                request.getSession().setAttribute("cuser", admin);
                flag = "true";
            }
        }
        return flag;
    }

    @RequestMapping(value = "/tadmin_loginout")
    public String loginout(HttpServletRequest request) throws Exception {
        request.getSession().setAttribute("cuser", null);
        request.getSession().invalidate();
        return "/admin/login.jsp";
    }

}
