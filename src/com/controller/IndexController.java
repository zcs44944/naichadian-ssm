package com.controller;

import com.model.*;
import com.service.*;
import com.util.CodeUtil;
import com.util.ListUtil;
import com.util.MD5Util;
import com.util.PageBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 前台相关操作Controller业务控制类
 */
@Controller
public class IndexController {
    /**
     * 类别Service
     */
    @Autowired
    private CategoryService categoryService;
    /**
     * 商品Service
     */
    @Autowired
    private GoodsService goodsService;
    /**
     * 注入Service
     */
    @Autowired
    private UserinfoService userinfoService;

    /**
     * 注入Service
     */
    @Autowired
    private NewsinfoService newsinfoService;
    @Autowired
    private AddressinfoService addressinfoService;
    @Autowired
    private CartitemService cartitemService;
    @Autowired
    private OrderinfoService orderinfoService;
    @Autowired
    private OrderitemService orderitemService;
    @Autowired
    private LiuyanService liuyanService;
    @Autowired
    private PinglunService pinglunService;

    /**
     * 前台首页
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_home")
    public String home(HttpServletRequest request) throws Exception {
        // 查询分类信息放到sesseion中
        initCategory(request);
        // 查询最新上架商品
        initNewsGoods(request);
        if (request.getSession().getAttribute("userinfo") == null) { // 没有登录就按销量推荐
            xltj(request);
        } else {
            Userinfo uinfo = (Userinfo) request.getSession().getAttribute("userinfo");
            // 登录就按购买记录推荐
            List<Goods> glist = goodsService.tuijian(uinfo.getId());
            if (glist == null || glist.size() == 0) {
                xltj(request);
            } else {

                if (glist == null || glist.size() < 5) {
                    List<Goods> goods = new ArrayList<Goods>();
                    goods.addAll(glist);
                    goods.addAll(xltj(request));
                    // 根据id去重
                    List<Goods> rlist = ListUtil.listDeduplication(goods, g -> {
                        return g.getId();
                    });
                    request.setAttribute("tjlist", rlist);
                } else {
                    request.setAttribute("tjlist", glist);
                }

            }
        }

        request.setAttribute("indexmenu", "首页");
        return "/qiantai/index.jsp";

    }

    private List<Goods> xltj(HttpServletRequest request) throws Exception {
        // 热销排行推荐
        List<Goods> glist = goodsService.paihang();
        List<Goods> topxlist = new ArrayList<Goods>();
        if (glist != null && glist.size() > 0) {
            for (Goods goods : glist) {
                Goods good = goodsService.queryGoodsById(goods.getGid().intValue());
                good.setQuantity(goods.getQuantity());
                topxlist.add(good);
            }
        }
        request.setAttribute("tjlist", topxlist);
        return topxlist;
    }

    /**
     * 前台用户注册
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/quserinfo_register")
    public String register(Userinfo userinfo, HttpServletRequest request) throws Exception {
        userinfo.setState("正常");
        userinfo.setDelflag(0);
        userinfo.setUpwd(MD5Util.generateSaltPassword(userinfo.getUpwd()));
        // 保存到数据库
        userinfoService.insertUserinfo(userinfo);
        return "/qiantai/login.jsp";

    }

    /**
     * 获取验证码
     *
     * @throws Exception
     */
    @RequestMapping(value = "/img_code")
    public void getCode(HttpServletRequest request, HttpServletResponse response) throws Exception {
        //获取验证码
        Map<String, Object> codeAndPic = CodeUtil.generateCodeAndPic(190, 40);
        //获取验证码中随机生成的4个字符
        String code = (String) codeAndPic.get("code");
        //将验证码中的随机字符放入session中
        request.getSession().setAttribute("code", code);
        //将数组写入图片中
        BufferedImage image = (BufferedImage) codeAndPic.get("codePic");
        //设置图片响应类型
        response.setContentType("image/png");
        //响应图片
        //参数1:输出的图片对象是谁   参数2:输出图片格式  //参数3:以什么样的流输出
        ImageIO.write(image, "png", response.getOutputStream());
    }

    /**
     * 前台用户登录
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/quserinfo_login")
    public String login(Userinfo userinfo, HttpServletRequest request) throws Exception {
        String code = request.getParameter("code");
        String value = (String) request.getSession().getAttribute("code");
        if (StringUtils.isEmpty(value) || StringUtils.isEmpty(code)) {
            request.setAttribute("errinfo", "验证码信息不正确");
            return "/qiantai/login.jsp";
        }
        if (!value.equalsIgnoreCase(code)) {
            request.setAttribute("errinfo", "验证码信息不正确");
            return "/qiantai/login.jsp";
        }
        String upwd = userinfo.getUpwd();
        userinfo.setUpwd(null);
        List<Userinfo> ulist = userinfoService.queryUserinfoList(userinfo, null);
        if (ulist != null && ulist.size() > 0) {
            Userinfo uinfo = ulist.get(0);
            if (!MD5Util.verifySaltPassword(upwd, uinfo.getUpwd())) {
                request.setAttribute("errinfo", "用户名或密码错误");
                return "/qiantai/login.jsp";
            }
            if ("正常".equals(uinfo.getState())) {
                request.getSession().setAttribute("userinfo", uinfo);
                return "redirect:index_home.action";
            } else {
                request.setAttribute("errinfo", "账号已冻结，请联系管理员");
                return "/qiantai/login.jsp";
            }

        } else {
            request.setAttribute("errinfo", "用户名或密码错误");
            return "/qiantai/login.jsp";
        }
    }

    /**
     * 前台用户退出
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/quserinfo_loginout")
    public String loginout(Userinfo userinfo, HttpServletRequest request) throws Exception {
        request.getSession().setAttribute("userinfo", null);
        request.getSession().invalidate();
        return "redirect:index_home.action";
    }

    /**
     * 用户个人资料界面
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/quserinfo_info")
    public String userinfo(HttpServletRequest request) throws Exception {
        // 先判断用户是否登录，没有登录直接跳转到登录界面
        if (request.getSession().getAttribute("userinfo") == null) {
            return "redirect:qiantai/login.jsp";
        } else {
            request.setAttribute("menu", "个人资料");
            return "/qiantai/userinfo.jsp";
        }
    }

    /**
     * 用户修改个人资料
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/quserinfo_update")
    public String updateUserinfo(HttpServletRequest request) throws Exception {
        Userinfo uinfo = (Userinfo) request.getSession().getAttribute("userinfo");
        uinfo.setUpwd(request.getParameter("upwd"));
        uinfo.setTel(request.getParameter("tel"));
        userinfoService.updateUserinfo(uinfo);
        request.setAttribute("menu", "个人资料");
        return "/qiantai/userinfo.jsp";
    }

    /**
     * 根据类别查询商品列表信息
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_goodscategory")
    public String goodscategory(HttpServletRequest request) throws Exception {
        /**
         * 获取分页参数
         */
        int offset = 0; // 记录偏移量
        int counts = 0; // 总记录数
        try {
            offset = Integer.parseInt(request.getParameter("pager.offset"));
        } catch (Exception e) {
        }
        int cid = request.getParameter("cid") == null || "".equals(request.getParameter("cid")) ? 0 : Integer.parseInt(request.getParameter("cid"));
        if (cid != 0) {
            Category cate = categoryService.queryCategoryById(cid);
            request.setAttribute("qname", cate.getName());
            request.setAttribute("cid", cid);
        }
        PageBean page = new PageBean(offset);
        Goods goods = new Goods();
        goods.setCid(cid);
        String qname = request.getParameter("qname");
        goods.setQname(qname);
        goods.setDelflag("1");// 查询未删除的商品
        if (qname != null && !qname.equals("")) {
            request.setAttribute("qname", qname);
        }
        // 查询记录总数
        counts = goodsService.getCount(goods);
        // 获取当前页记录
        List goodsList = goodsService.queryGoodsList(goods, page);
        request.setAttribute("list", goodsList);
        // 将分页相关参数放到request中
        request.setAttribute("itemSize", counts);
        int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
        request.setAttribute("pageItem", PageBean.PAGE_IETM);
        request.setAttribute("pageTotal", page_count);
        return "/qiantai/goodslist.jsp";
    }

    /**
     * 查看商品详情
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_goodsview")
    public String goodsview(HttpServletRequest request, HttpServletResponse response) throws Exception {
        int id = Integer.parseInt(request.getParameter("id"));
        Goods goods = goodsService.queryGoodsById(id);
        request.setAttribute("goods", goods);

        // 商品的评论信息
        Pinglun pinglun = new Pinglun();
        pinglun.setGid(id);
        List<Pinglun> plist = pinglunService.queryPinglunList(pinglun, null);
        request.setAttribute("plist", plist);
        return "/qiantai/goodsdetail.jsp";
    }

    /**
     * 新闻公告列表
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_newsinfolist")
    public String newsinfolist(HttpServletRequest request) throws Exception {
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
        int gtype = Integer.parseInt(request.getParameter("gtype"));
        newsinfo.setGtype(gtype);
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
        if (gtype == 1) {
            request.setAttribute("indexmenu", "网站公告");
        }
        if (gtype == 2) {
            request.setAttribute("indexmenu", "系统帮助");
        }
        return "/qiantai/newslist.jsp";
    }

    /**
     * 查看新闻公告详情
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_newsview")
    public String newsview(HttpServletRequest request) throws Exception {
        int id = Integer.parseInt(request.getParameter("id"));
        // 根据ID查询出记录放到request中，到前台jsp界面显示
        Newsinfo newsinfo = newsinfoService.queryNewsinfoById(id);
        request.setAttribute("newsinfo", newsinfo);
        return "/qiantai/newsdetail.jsp";
    }

    /**
     * 跳转到结算界面
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_jiesuan")
    public String jiesuan(HttpServletRequest request) throws Exception {
        // 先判断用户是否登录，没有登录直接跳转到登录界面
        if (request.getSession().getAttribute("userinfo") == null) {
            return "redirect:qiantai/login.jsp";
        } else {
            Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
            // 获取用户的收货地址列表
            Addressinfo address = new Addressinfo();
            address.setUid(userinfo.getId());
            List<Addressinfo> alist = addressinfoService.queryAddressinfoList(address, null);
            request.setAttribute("alist", alist);
            // 获取购买商品列表
            Cartitem cartitem = new Cartitem();
            cartitem.setChecked(1);
            cartitem.setUid(userinfo.getId());
            List<Cartitem> clist = cartitemService.queryCartitemList(cartitem, null);
            request.setAttribute("clist", clist);
            request.setAttribute("total", cartitemService.getCartTotal(userinfo.getId()));
        }
        return "/qiantai/submitorder.jsp";
    }

    /**
     * 判断库存是否足够
     *
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/index_checkkucun")
    public String checkkucun(HttpServletRequest request) throws Exception {
        String flag = "true";
        Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
        Cartitem cartitem = new Cartitem();
        cartitem.setChecked(1);
        cartitem.setUid(userinfo.getId());
        List<Cartitem> clist = cartitemService.queryCartitemList(cartitem, null);
        if (clist != null && clist.size() > 0) {
            for (Cartitem cart : clist) {
                int gid = cart.getGid();
                int nums = cart.getNums();
                Goods goods = goodsService.queryGoodsById(gid);
                if (goods.getKucun() < nums) {
                    flag = "false";
                    break;
                }
            }
        }
        return flag;
    }

    /**
     * 提交订单
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_submitorder")
    public String submitorder(HttpServletRequest request) throws Exception {
        // 先判断用户是否登录，没有登录直接跳转到登录界面
        if (request.getSession().getAttribute("userinfo") == null) {
            return "redirect:qiantai/login.jsp";
        } else {
            Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
            int aid = Integer.parseInt(request.getParameter("aid"));
            String paytype = request.getParameter("paytype");
            // 获取用户的收货地址
            Addressinfo address = addressinfoService.queryAddressinfoById(aid);
            // 获取购买商品列表
            Cartitem cartitem = new Cartitem();
            cartitem.setChecked(1);
            cartitem.setUid(userinfo.getId());
            List<Cartitem> clist = cartitemService.queryCartitemList(cartitem, null);
            Integer total = cartitemService.getCartTotal(userinfo.getId()); // 总价

            // 保存数据到订单信息主表
            Orderinfo oinfo = new Orderinfo();
            oinfo.setOrderno(new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()));
            oinfo.setUid(userinfo.getId());
            oinfo.setTotalmoney(total);
            oinfo.setRealmoney(total);
            oinfo.setOrderstate(Orderinfo.ORDERSTATE_NOPAY);
            oinfo.setAppraise(0);
            oinfo.setPaytype(paytype);
            oinfo.setUname(address.getUname());
            oinfo.setAddress(address.getAddress());
            oinfo.setTel(address.getTel());
            oinfo.setShdate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            orderinfoService.insertOrderinfo(oinfo);
            // 保存数据到订单明细表
            if (clist != null && clist.size() > 0) {
                for (Cartitem cinfo : clist) {
                    Orderitem oitem = new Orderitem();
                    oitem.setOid(oinfo.getId());
                    oitem.setGid(cinfo.getGid());
                    oitem.setQuantity(cinfo.getNums());
                    oitem.setPrice(cinfo.getPrice());
                    oitem.setMsinfo(cinfo.getMsinfo());
                    int totalPrice = oitem.getQuantity() * oitem.getPrice();

                    oitem.setTotal(totalPrice);
                    orderitemService.insertOrderitem(oitem);
                    // 减库存
                    Goods goods = goodsService.queryGoodsById(cinfo.getGid());
                    int kucun = goods.getKucun() - cinfo.getNums();
                    goods.setKucun(kucun);
                    goodsService.updateGoods(goods);

                    cartitemService.deleteCartitem(cinfo.getId());// 删除购物车项目
                }
            }
            request.setAttribute("orderno", oinfo.getOrderno());
            request.setAttribute("oid", oinfo.getId());
        }
        return "/qiantai/pay.jsp";
    }

    /**
     * 我的订单列表
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_myorders")
    public String myorders(HttpServletRequest request, HttpServletResponse response) throws Exception {
        // 先判断用户是否登录，没有登录直接跳转到登录界面
        if (request.getSession().getAttribute("userinfo") == null) {
            return "redirect:qiantai/login.jsp";
        } else {
            Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
            Orderinfo oinfo = new Orderinfo();
            oinfo.setUid(userinfo.getId());
            List<Orderinfo> olist = orderinfoService.queryOrderinfoList(oinfo, null);
            request.setAttribute("olist", olist);
            request.setAttribute("menu", "我的订单");
            return "/qiantai/myorder.jsp";
        }
    }

    /**
     * 订单明细信息
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_orderitemlist")
    public String orderitemlist(HttpServletRequest request, HttpServletResponse response) throws Exception {
        int oid = Integer.parseInt(request.getParameter("oid"));
        Orderitem oitem = new Orderitem();
        oitem.setOid(oid);
        List<Orderitem> olist = orderitemService.queryOrderitemList(oitem, null);
        request.setAttribute("olist", olist);
        return "/qiantai/oitemlist.jsp";
    }

    /**
     * 跳转到支付界面
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_topay")
    public String topay(HttpServletRequest request, HttpServletResponse response) throws Exception {
        int oid = Integer.parseInt(request.getParameter("oid"));
        request.setAttribute("oid", oid);
        return "/qiantai/pay.jsp";
    }

    /**
     * 完成支付
     *
     * @param userinfo
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_pay")
    public String pay(HttpServletRequest request, HttpServletResponse response) throws Exception {
        int oid = Integer.parseInt(request.getParameter("oid"));
        Orderinfo oinfo = orderinfoService.queryOrderinfoById(oid);
        oinfo.setOrderstate(Orderinfo.ORDERSTATE_PAY);
        orderinfoService.updateOrderinfo(oinfo);
        Goods goods = new Goods();
        PageBean page = new PageBean(0, 5);
        List<Goods> glist = goodsService.queryGoodsList(goods, page);
        request.setAttribute("glist", glist);
        return "/qiantai/paysuccess.jsp";
    }

    /**
     * 确认收货
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_shouhuo")
    public String shouhuo(HttpServletRequest request) throws Exception {
        int oid = Integer.parseInt(request.getParameter("oid"));
        Orderinfo order = orderinfoService.queryOrderinfoById(oid);
        order.setOrderstate(Orderinfo.ORDERSTATE_WC);
        // 更新数据库
        orderinfoService.updateOrderinfo(order);
        return "redirect:index_myorders.action";
    }

    /**
     * 用户删除订单
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_orderdelete")
    public String orderdelete(HttpServletRequest request) throws Exception {
        int oid = Integer.parseInt(request.getParameter("oid"));
        orderinfoService.deleteOrderinfo(oid);
        Orderitem item = new Orderitem();
        item.setOid(oid);
        List<Orderitem> ilist = orderitemService.queryOrderitemList(item, null);
        if (ilist != null && ilist.size() > 0) {
            for (Orderitem orderitem : ilist) {
                orderitemService.deleteOrderitem(orderitem.getId());
            }
        }
        return "redirect:index_myorders.action";
    }

    /**
     * 查询分类信息放到Session中
     *
     * @param request
     * @throws Exception
     */
    private void initCategory(HttpServletRequest request) throws Exception {
        Category category = new Category();
        // 获取所有分类
        List<Category> clist = categoryService.queryCategoryList(category, null);
        // 将类别信息放到session中
        request.getSession().setAttribute("clist", clist);
    }

    /**
     * 查询最新上架商品放到request
     *
     * @param request
     */
    private void initNewsGoods(HttpServletRequest request) throws Exception {
        PageBean page = new PageBean(0, 5);
        Goods goods = new Goods();
        goods.setDelflag("1"); // 未删除
        goods.setSaleflag("1");// 上架
        List<Goods> goodslist = goodsService.queryGoodsList(goods, page);
        request.setAttribute("newgoods", goodslist);
    }

    /**
     * 客户反馈信息列表
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_liuyanlist")
    public String liuyanlist(HttpServletRequest request) throws Exception {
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
        // 将分页相关参数放到request中
        request.setAttribute("itemSize", counts);
        int page_count = counts % PageBean.PAGE_IETM == 0 ? counts / PageBean.PAGE_IETM : counts / PageBean.PAGE_IETM + 1;
        request.setAttribute("pageItem", PageBean.PAGE_IETM);
        request.setAttribute("pageTotal", page_count);
        request.setAttribute("indexmenu", "在线分享");
        return "/qiantai/liuyanlist.jsp";
    }

    /**
     * 保存客户反馈
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/index_liuyan")
    public String liuyan(HttpServletRequest request) throws Exception {
        // 先判断用户是否登录，没有登录直接跳转到登录界面
        if (request.getSession().getAttribute("userinfo") == null) {
            return "redirect:qiantai/login.jsp";
        } else {
            Userinfo userinfo = (Userinfo) request.getSession().getAttribute("userinfo");
            String liuyan = request.getParameter("liuyan");
            Liuyan lyinfo = new Liuyan();
            lyinfo.setLiuyan(liuyan);
            lyinfo.setUid(userinfo.getId());
            lyinfo.setLysj(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            liuyanService.insertLiuyan(lyinfo);
        }
        return "redirect:index_liuyanlist.action";
    }

    @RequestMapping(value = "/")
    public String home(HttpServletRequest request, HttpServletResponse response) throws Exception {
        return "/index_home.action";
    }
}
