<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>评价</title>

<script src="<%=path%>/js/jquery-3.4.1.min.js"></script>
 
 
<script src="<%=path%>/js/raty/jquery.raty.js"></script>
<style type="text/css">
.body {
	margin-left: 0px;
	margin-top: 2px;
	margin-right: 0px;
	margin-bottom: 2px;
}
</style>
</head>
<body class="body" leftmargin="0" rightmargin="0">
	<form action="<%=path%>/pinglun_add.action" method="post" target="_parent" name="pinglunForm">
		<table cellspacing="1" cellpadding="0" width="98%" border="0" bgcolor="#F7F3F7">
			<input type="hidden" name="gsize" value="${gsize}" />
            <input type="hidden" name="oid" value="${oid}" />
			<c:forEach items="${olist}" var="orderItem" varStatus="status">
				<tr class="text" bgcolor="#FFFFFF">

					<td width="20%" align="center">商品名称:</td>
					<td>${orderItem.goodsVO.name}</td>
					<input type="hidden" name="gid${status.index}" value="${orderItem.gid}" />
				</tr>
				<tr class="text" bgcolor="#FFFFFF">

					<td align="center">评论内容</td>
					<td>
						<textarea name="plnr${status.index}" rows="5" cols="60">默认好评</textarea>
					</td>

				</tr>
				<tr class="text" bgcolor="#FFFFFF">
					<td align="center">得分</td>
					<td>
						<div id="df${status.index}"></div>
						<input type="hidden" name="fs${status.index}" id="fs${status.index}" value="" />
						<script type="text/javascript">
							var df = '#df${status.index}';
							$(df).raty({
								score : 5
							});
						</script>
					</td>

				</tr>
			</c:forEach>
		</table>
		<table cellspacing="1" cellpadding="0" width="100%" border="0" bgcolor="#F7F3F7">


			<tr class="text" align="center" bgcolor="#FFFFFF">

				<td>
					<input value="提交" type="button" onclick="sub();" />
				</td>

			</tr>

		</table>
	</form>
</body>
<script type="text/javascript">
   function sub(){
        <c:forEach items="${requestScope.olist}" var="orderItem" varStatus="status">
              var df = '#df${status.index}';
			  var score =  $(df).raty('score');
			  var fs = '#fs${status.index}';
			  $(fs).val(score);
			  
       </c:forEach>
       
	   var index = parent.layer.getFrameIndex(window.name); //先得到当前iframe层的索引
	   parent.layer.close(index); //再执行关闭   
       document.forms['pinglunForm'].submit();
   }
</script>
</html>