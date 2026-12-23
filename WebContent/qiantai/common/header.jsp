<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% String path = request.getContextPath();
   String webpath = path + "/qiantai";
%>
<!DOCTYPE HTML>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>云音韵茶线上奶茶销售管理系统</title>
 <jsp:include page="/qiantai/common/common.jsp"></jsp:include>
</head>
     <input id="contextPath" type="hidden" value="<%=path%>"/>
     <div class="pdm-header">
    	<div class="pdm-hd w1200">
        	<p class="hd-p1 f-l">
        	    <c:if test="${sessionScope.userinfo==null}">
        	               欢迎来到云音韵茶线上奶茶销售管理系统，请 <a href="<%=webpath%>/login.jsp">登录</a>  <a href="<%=webpath%>/register.jsp">【免费注册】</a>
        	    </c:if>
        	    
        	     <c:if test="${sessionScope.userinfo!=null}">
        	               欢迎来到云音韵茶线上奶茶销售管理系统 ${sessionScope.userinfo.uname}
        	    </c:if>
            	
            </p>
             <c:if test="${sessionScope.userinfo!=null}">
        	<p class="hd-p2 f-r">
            	<a href="<%=path%>/quserinfo_info.action">个人中心</a><span>|</span>
                <a href="<%=path%>/cartitem_list.action">购物车</a><span>|</span>
                <a href="<%=path%>/index_myorders.action">我的订单</a>
                </c:if>
            </p>
            <div style="clear:both;"></div>
        </div>
    </div>
    
    
    
      <!--logo search weweima-->
    <div class="logo-search w1200">
    	<div class="logo-box f-l">
        	<div class="logo f-l">
            	<a href="<%=path%>/index_home.action"><img src="<%=webpath%>/images/nclogo.png" /></a>
            </div>
    
            
            <div style="clear:both;"></div>
        </div>
        <form action="<%=path%>/index_goodscategory.action" method="post">
        <div class="search f-r" style="margin-right: 150px;">
        	<div class="search-info">
            	<input type="text" name="qname" value="${qname}" required="required" placeholder="请输入商品名称" />
                <button type="submit">搜索</button>
                <div style="clear:both;"></div>
            </div>
        </div>
        </form>
        <div style="clear:both;"></div>
    </div>
    
    
    
    
    
    
    	<!--nav-->
    <div class="nav-box">
    	<div class="nav-kuai w1200">
        	<div id="nav-kuaijieDIV" class="nav-kuaijie yjp-hover1 f-l">
        		
            	<a href="JavaScript:;" class="kj-tit1">商品分类</a>
                <div  id="kuaijie-boxDIV"   class="kuaijie-box yjp-show1" style="display:none;">
                   
                 <c:forEach items="${sessionScope.clist}" var="cateinfo">   
                	<div class="kuaijie-info ">
                    	<dl class="kj-dl1">
                        	<dt><img src="<%=webpath%>/images/zl2-07.gif" /><a href="<%=path%>/index_goodscategory.action?cid=${cateinfo.id}">${cateinfo.name}</a></dt>
                        </dl>
                       
                    </div>
                 </c:forEach>  
                 
                    	<div class="kuaijie-info ">
                    	<dl class="kj-dl1">
                        	<dt><img src="<%=webpath%>/images/zl2-07.gif" /><a href="<%=path%>/index_goodsview.action?id=-1">定制奶茶</a></dt>
                        </dl>
                       
                    </div>
                 
                	 
                	 
                </div>
            </div>
            <ul class="nav-font f-l">
            	<li><a <c:if test="${indexmenu=='首页'}">class="current"</c:if>  href="<%=path%>/index_home.action">首页</a></li>
            	<li><a <c:if test="${indexmenu=='网站公告'}">class="current"</c:if> href="<%=path%>/index_newsinfolist.action?gtype=1">网站公告</a></li>
            		<li><a <c:if test="${indexmenu=='系统帮助'}">class="current"</c:if> href="<%=path%>/index_newsinfolist.action?gtype=2">系统帮助</a></li>
            		
             <li><a <c:if test="${indexmenu=='客户反馈'}">class="current"</c:if> href="<%=path%>/index_liuyanlist.action">客户反馈</a></li>
                <div style="clear:both;"></div>
            </ul>
            <div style="clear:both;"></div>
        </div>
    </div>
    
    
    
    
    
    
    
    
    
</html>
