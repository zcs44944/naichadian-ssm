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
<base target="_self" />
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
                	<h3>收货地址</h3>
                </div>
               
                <div class="md-info">
                     <table style="text-align: center;width: 100%;" border="0" cellpadding="0" cellspacing="0" class="yyy">
                      <tr>
                          <th style="width:15%;">收货人</th>
                          <th >收货地址</th>
                          <th style="width:15%;">联系电话</th>
                          <th style="width:15%;">别名</th>
     
                          <th style="width:20%;">操作</th>
                       </tr>
                       <c:forEach items="${list}" var="addressinfo">
                       <tr>
                          <td>${addressinfo.uname}</td>
                          <td>${addressinfo.address}</td>
                          <td>${addressinfo.tel}</td>
                          <td>${addressinfo.aliasname}</td>
                          <td>
                              <a modifyaddress="${addressinfo.id}">修改</a>
                              <a href="#" deladdress="${addressinfo.id}">删除</a>
                              <c:if test="${addressinfo.defaults==1}">
                                 <span style="color: red;">默认地址</span>
                              </c:if>
                              <c:if test="${addressinfo.defaults==0}">
                                  <a href="#" setdefault="${addressinfo.id}" >设为默认</a>
                              </c:if>
                          </td>
                       </tr>
                        </c:forEach>
                     </table>
                </div>
                
               
 
            </div>
              <button class="btn-address" id="addAddress">添加新地址</button>
        </div>
        <div style="clear:both;"></div>
    </div>
  
   
   
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
 
</html>
