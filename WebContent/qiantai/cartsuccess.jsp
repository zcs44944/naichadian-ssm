<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
       
    
   
   <!--内容开始-->
    <div class="zl2-cgjr w1200">
    	<div class="zl2-cgjrl f-l">
        	<h3>商品已成功加入购物车！</h3>
            <p>商品数量有限，请您尽快下单并付款！</p>
        </div>
        <div class="zl2-cgjrr f-l">
        	<a href="<%=path%>/cartitem_list.action" class="zl2-goto">去购物车结算</a>
            <p>您还可以<a href="<%=path%>/index_home.action">继续购物</a></p>
        </div>
        <div style="clear:both;"></div>
    </div>
   
   
   
   
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
 
</html>
