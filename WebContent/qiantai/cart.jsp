<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% String path = request.getContextPath();
   String webpath = path + "/qiantai";
%>
<!DOCTYPE HTML>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>购物车</title>
</head>
<body>
   <!-- 头部菜单 -->
   <jsp:include page="/qiantai/common/header.jsp"></jsp:include>
       
       <!--内容开始-->
    <div class="cart-content w1200">
     
        <div class="cart-con-tit">
        	<p class="p1">
            	<input type="checkbox" id="allchecked" <c:if test="${allchecked==1}">checked</c:if>  name="allchecked"></input>
				<span>全选</span>
            </p>
            <p class="p2">商品信息</p>
            <!--  p class="p3">规格</p-->
            <p class="p4">数量</p>
            <p class="p5">单价（元）</p>
            <p class="p6">金额（元）</p>
            <p class="p7">操作</p>
        </div>
        
      <c:forEach items="${list}" var="cart" varStatus="status">
        <div class="cart-con-info" name="cart">
        	<!--div class="info-top">
            	<input type="checkbox" value="" name="hobby"></input>
				<span>商家：</span>
            </div-->
            <div class="info-mid" name="cartitem">
            	<input type="checkbox" <c:if test="${cart.checked==1}">checked</c:if> value="" checkcart="${cart.gid}" class="mid-ipt f-l"></input>
                <div class="mid-tu f-l">
                	<a href="#"><img style="width:80px;height: 80px;" src="<%=path%>/${cart.goodsVO.goodsimg}" /></a>
                </div>
                <div class="mid-font f-l" style="width:320px;">
                	<a href="#">${cart.goodsVO.name}</a>
                    <span>${cart.msinfo}</span>
                </div>
              
                <div class="mid-sl f-l">
                	<a href="#" numssubtract="${cart.gid}" data-price="${cart.price}" data-tspan="itemTotal${status.index}" class="sl-left">-</a>
                    <input type="text"  oninput = "value=value.replace(/[^\d]/g,'')"  value="${cart.nums}" />
                    <a href="#" numsadd="${cart.gid}" data-price="${cart.price}" data-tspan="itemTotal${status.index}" class="sl-right">+</a>
                </div>
                <p class="mid-dj f-l">&nbsp;&nbsp;¥ <span>${cart.price}</span></p>
                <p class="mid-je f-l">&nbsp;&nbsp;¥ <span id="itemTotal${status.index}">${cart.total}</span></p>
                <div class="mid-chaozuo f-l">
                    <a href="#"  delitem="${cart.id}">&nbsp;&nbsp;&nbsp;&nbsp;删除</a>
                </div>
                <div style="clear:both;"></div>
            </div>
        </div>
     </c:forEach>
 
 
   
        
        
          	<div class="cart-con-footer">
        	<div class="quanxuan f-l">
                <a href="#" id="clearCart">清空购物车</a>
                <p> </p>
            </div>
           
            <div class="jiesuan f-r">
            	<div class="jshj f-l">
                	<p>合计</p>
                	<p class="jshj-p2">
                    	￥：<span id="total">${total}</span> 
                    </p>
                </div>
          
            	<a  href="#" id="jiesuan" class="js-a1 f-l">结算</a>
            	       <div style="clear:both;"></div>
               
            	 
                <div style="clear:both;"></div>
            </div>
            <div style="clear:both;"></div>
                   
        </div>
         
        </div>
       
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
 
</html>
