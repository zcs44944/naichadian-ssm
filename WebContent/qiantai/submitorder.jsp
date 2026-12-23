<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% String path = request.getContextPath();
   String webpath = path + "/qiantai";
%>
<!DOCTYPE HTML>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<script type="text/javascript" src="<%=path%>/js/jquery-3.4.1.min.js"></script>
<script src="<%=path%>/css/bootstrap/js/bootstrap.min.js"></script>
<script src="<%=path%>/js/jquery.validate.min.js"></script>
<script src="<%=path%>/js/jquery.validate.extend.js"></script>
<script src="<%=path%>/js/jquery.validate.method.js"></script>
<script type="text/javascript" src="<%=path%>/js/jquery-pdm.js"></script>
<script type="text/javascript" src="<%=webpath%>/js/menu.js"></script>
<link href="<%=webpath%>/css/pdmstyle01.css" rel="stylesheet" type="text/css">
    
<title>确认订单</title>
</head>
<body>
   <!-- 头部菜单 -->
   <jsp:include page="/qiantai/common/header.jsp"></jsp:include>
       
      <!--内容开始-->
    <div class="payment-interface w1200">
    	<div class="pay-info">
        	<div class="info-tit">
            	<h3>选择收货地址</h3>
            </div>
            <ul class="pay-dz">
            
            <c:forEach items="${alist}" var="ainfo">
            	<li data-ainfoid="${ainfo.id}"  <c:if test="${ainfo.defaults==1}">class="current"</c:if>>
                	<h3><span class="sp1">${ainfo.uname}</span>（<span class="sp3">${ainfo.aliasname}</span>） </h3>
                    <p><span class="sp1">${ainfo.address}</span><span class="sp2">${ainfo.tel}</span></p>
                    <!--a href="JavaScript:;" xiugai="">修改</a-->
                </li>
            </c:forEach>
                
                <div style="clear:both;"></div>
            </ul>
            <P class="pay-xgdz">&nbsp;&nbsp;&nbsp;</P>
            <button class="pay-xdz-btn" data-from="submitorder" id="addAddress">使用新地址</button>
        </div>

        <div class="pay-info">
        	<div class="info-tit">
            	<h3>支付方式</h3>
            </div>
            <ul class="pay-yh">
            	<li>
                	<input type="radio" value="alipay" id="zfbpay" checked="checked" name="paytype"></input>
                	<label for="zfbpay">
                    <img src="<%=webpath%>/images/zfb_pay.png" style="width:100px;height:30px;" />
                    </label>
                	<div style="clear:both;"></div>
                </li>
                <li>
                	<input type="radio" id="wxpay" value="wxpay" name="paytype"></input>
                	
                	<label for="wxpay">
                    <img src="<%=webpath%>/images/wx_pay.png" style="width:100px;height:30px;" />
                    </label>
                	<div style="clear:both;"></div>
                </li>
                
                <div style="clear:both;"></div>
            </ul>
        </div>
        
        
        
        <div class="pay-info">
        	<div class="info-tit" style="border-bottom:0;">
            	<h3>订单信息</h3>
            </div>
        </div>
        <div class="cart-con-info">
        	<div class="cart-con-tit" style="margin:20px 0 5px;">
                <p class="p1" style="width:400px;text-align: center;">
                     
                    <span>商品名称 </span>
                </p>
     
                <p class="p4" style="width:150px;text-align: center;">数量</p>
 
                <p class="p5">单价（元）</p>
                <p class="p6" style="width:173px;">金额（元）</p>
      
            </div>
            
          <c:forEach items="${clist}" var="cinfo">
           <div class="info-mid">
                <div class="mid-tu f-l">
                	<a href="#"><img style="width:80px;height: 80px;" src="<%=path%>/${cinfo.goodsVO.goodsimg}" /></a>
                </div>
                <div class="mid-font f-l" style="width:320px;">
                	<a target="_blank" href="<%=path%>/index_goodsview.action?id=${cinfo.gid}">${cinfo.goodsVO.name}</a>
                    <span>${cinfo.msinfo}  </span>
                </div>
                <!--  div class="mid-guige f-l">
                	<p>  </p>
                    <p> </p>
                </div-->
                <div class="mid-sl f-l">
                 ${cinfo.nums}
                </div>
                <p class="mid-dj f-l">&nbsp;&nbsp;&nbsp;&nbsp;¥ <span>${cinfo.price}</span></p>
                <p class="mid-je f-l">&nbsp;&nbsp;&nbsp;&nbsp;¥ <span>${cinfo.total}</span></p>
                
                <div style="clear:both;"></div>
            </div>
            </c:forEach>  
            
              
            <div class="info-heji">
                <p class="f-r">合计：<span>¥${total}</span></p>
            	<h3 class="f-r"> </h3>
            </div>
            <div class="info-tijiao">
            	<p class="p1">实付款：<span>¥${total}</span></p>
                <button id="submitorder" class="btn">提交订单</button>
            </div>
        </div>
    </div>
   
 
   
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
 
  
</body>
 
</html>
