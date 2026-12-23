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
    
<title>云音韵茶线上奶茶销售管理系统</title>
</head>
<body>
   <!-- 头部菜单 -->
   <jsp:include page="/qiantai/common/header.jsp"></jsp:include>
     
      <div class="payment w1200">
        <div class="payment-hd" style="margin-top: 20px;">
        	<h3 class="success">支付成功</h3>
        </div>
        </div>
          
       <!--猜你喜欢-->
       <div class="zl-info w1200">
         <div>
        	<div style="font-size: 16px;margin-left: 10px;" class="f-l">猜你喜欢</div>
           
            <div style="clear:both;"></div>
        </div>
        <div class="sp-con-info">
           <ul class="sp-info-r m-act beaut">
                 <c:forEach items="${glist}" var="ngoods">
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
 
</html>
