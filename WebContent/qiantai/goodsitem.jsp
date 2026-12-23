<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<% String path = request.getContextPath();
   String webpath = path + "/qiantai";
 
%>
<li>
  
    <div class="li-top">
        <a target="_blank" href="<%=path%>/index_goodsview.action?id=${ngoods.id}" class="li-top-tu"><img src="<%=path%>/${ngoods.goodsimg}" /></a>
        <p class="jiage"><span class="sp1">￥${ngoods.origprice}</span> </p>
    </div>
    <p class="miaoshu">
       <a target="_blank" href="<%=path%>/index_goodsview.action?id=${ngoods.id}" > ${ngoods.name}</a>
    </p>
    <!--  div class="li-md"  style="text-align:center;">
    	<div class="md-r" align="right">
        	 
        </div>
        <div style="clear:both;"></div>
    </div-->
   
</li>
