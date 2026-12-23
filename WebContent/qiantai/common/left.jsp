<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% String path = request.getContextPath();
   String webpath = path + "/qiantai";
%>
<div class="personal-left f-l">
	<div class="personal-l-tit">
    	<h3>个人中心</h3>
    </div>
    <ul>
    	<li class="<c:if test="${menu=='个人资料'}">current-li</c:if> per-li2"><a href="<%=path%>/quserinfo_info.action">个人资料<span>></span></a></li>
    	<li class="<c:if test="${menu=='管理收货地址'}">current-li</c:if> per-li6"><a href="<%=path%>/addressinfo_list.action">管理收货地址<span>></span></a></li>
    	<li class="<c:if test="${menu=='我的订单'}">current-li</c:if> per-li8"><a href="<%=path%>/index_myorders.action">我的订单<span>></span></a></li>
        <li class="per-li9"><a href="<%=path%>/quserinfo_loginout.action">退出登录<span>></span></a></li>
    </ul>
</div>