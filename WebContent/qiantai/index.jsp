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
</head>
<body>
   <!-- 头部菜单 -->
   <jsp:include page="/qiantai/common/header.jsp"></jsp:include>
       
        <!--banner-->
    <div class="banner">
    	<ul class="ban-ul1">
        	<li><a href="JavaScript:;"><img src="<%=webpath%>/images/banner.png" /></a></li>
        	<li><a href="JavaScript:;"><img src="<%=webpath%>/images/banner1.png" /></a></li>
        	<li><a href="JavaScript:;"><img src="<%=webpath%>/images/banner2.png" /></a></li>
        	 
        </ul>
        <div class="ban-box w1200">
        	<ol class="ban-ol1">
            	<li class="current"></li>
            	<li></li>
            	<li></li>
               	<div style="clear:both;"></div>
            </ol>
        </div>
    </div>
    
     <!--最新上架-->
    <div class="zl-info w1200">
    	<div class="zl-title1">
        	<h3 class="title1-h3 f-l">为你推荐</h3>
            <div style="clear:both;"></div>
        </div>
        <div class="sp-con-info">
        <ul class="sp-info-r m-act beaut">
                 <c:forEach items="${tjlist}" var="tgoods" begin="0" end="4">
                  
                    <c:set var="ngoods" value="${tgoods}" scope="request"></c:set>
                    <jsp:include page="/qiantai/goodsitem.jsp"></jsp:include> 
                 </c:forEach>
                <div style="clear:both;"></div>
        </ul>
        </div>
    </div>


 <!--最新上架-->
    <div class="zl-info w1200">
    	<div class="zl-title1">
        	<h3 class="title1-h3 f-l">最新上架</h3>
            <div style="clear:both;"></div>
        </div>
        <div class="sp-con-info">
        <ul class="sp-info-r m-act beaut">
                 <c:forEach items="${newgoods}" var="ngoods" begin="0" end="4">
                    <c:set var="ngoods" value="${ngoods}" scope="request"></c:set>
                    <jsp:include page="/qiantai/goodsitem.jsp"></jsp:include> 
                 </c:forEach>
                <div style="clear:both;"></div>
        </ul>
        </div>
    </div>
    
    
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
<script type="text/javascript">
$(document).ready(function() {
 
	var errinfo = $('#errinfo').val();
	if(errinfo){
		alert(errinfo);
		$('#errinfo').val('');
	}
	
	$('#nav-kuaijieDIV').attr('class','nav-kuaijie  f-l');
	$('#kuaijie-boxDIV').attr('class','kuaijie-box');
	$('#kuaijie-boxDIV').show();
});
    
</script>
</html>
