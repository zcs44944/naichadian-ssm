<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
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
       
     
  <!--内容开始-->
    <div class="personal w1200">
    	 <!-- 左边菜单 -->
    	<jsp:include page="/qiantai/common/left.jsp"></jsp:include> 
    	<div class="order-right f-r">
 
            <div class="order-md">
            	<div class="md-tit">
                	<h3>我的订单</h3>
                </div>
               
                <div class="md-info">
                     <table style="text-align: center;width: 100%;" border="0" cellpadding="0" cellspacing="0" class="yyy">
                      <tr>
                          <th style="width:15%;">订单编号</th>
                          <th style="width:10%;">收货人</th>
                          <th style="width:15%;">联系电话</th>
                          <th style="width:10%;">订单金额</th>
                          <th style="width:10%;">订单状态</th>
                          <th style="width:15%;">下单时间</th>
                          <th>操作</th>
                       </tr>
                       <c:forEach items="${olist}" var="oinfo">
                       <tr>
                          <td>${oinfo.orderno}</td>
                          <td>${oinfo.uname}</td>
                          <td>${oinfo.tel}</td>
                          <td>${oinfo.realmoney}</td>
                          <td>${oinfo.stateStr}</td>
                          <td>${oinfo.shdate}</td>
                          <td>
                               <c:if test="${oinfo.orderstate==3}">
                                  <a href="#" wuliu="${oinfo.id}">物流信息</a>
                               </c:if>
                               <c:if test="${oinfo.orderstate==3}">
                                  <a href="#" shouhuo="${oinfo.id}">确认收货</a>
                               </c:if>
                               
                     
                               
                               <a href="#" oitems="${oinfo.id}">订单明细</a>
	                              <c:if test="${oinfo.orderstate==1}">
	                                 <a href="#" topay="${oinfo.id}">支付</a>
	                              </c:if>
	                                <c:if test="${oinfo.orderstate==4 && oinfo.appraise==0}">
                                  <a href="#" pingjia="${oinfo.id}">评价</a>
                               </c:if>
	                          
                               <a href="#" delorder="${oinfo.id}">删除</a>
                          </td>
                       </tr>
                        </c:forEach>
                     </table>
                    
                     
                </div>
               
                
 
            </div>
            
        </div>
        <div style="clear:both;"></div>
    </div>
   
   
   
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
 
</html>
