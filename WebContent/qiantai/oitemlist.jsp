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
 
 
   
            <div class="order-md">
             
               
                <div class="md-info">
                     <table style="text-align: center;width: 100%;" border="0" cellpadding="0" cellspacing="0" class="yyy">
                      <tr>
                          <th style="width:15%;text-align: center;" >商品图片</th>
                          <th>商品名称</th>
                          <th style="width:10%;">数量</th>
                          <th style="width:15%;">单价</th>
                          <th style="width:10%;">总金额</th>
                        
                       </tr>
                       <c:forEach items="${olist}" var="oinfo">
                       <tr>
                          <td style="text-align: center;">
                              <img style="width:50px;height: 50px;display:inline-block;" src="<%=path%>/${oinfo.goodsVO.goodsimg}" />        
                          </td>
                          <td> ${oinfo.goodsVO.name}
                             </br>
                           ${oinfo.msinfo}
                          </td>
                          <td>${oinfo.quantity}</td>
                          <td>${oinfo.price}</td>
                          <td>${oinfo.total}</td>
                          
                       </tr>
                        </c:forEach>
                     </table>
                    
                     
                </div>
               
                
 
            </div>
            
     
 
</body>
 
</html>
