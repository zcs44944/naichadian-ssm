<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://jsptags.com/tags/navigation/pager" prefix="pg"%>
<%
	String path = request.getContextPath();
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
	<pg:pager url="index_liuyanlist.action" items="${itemSize}" maxPageItems="${pageItem}" maxIndexPages="${pageItem}" isOffset="${true}" export="offset,currentPageNumber=pageNumber" scope="request">
		<div class="zl-info w1200">
	<div class="zl-info w1200">
		<div class="if2-r-box3">
			<span class="rope">客户反馈</span>
            
		  <c:forEach items="${list}" var="lyinfo">	
			<dl>
				<dd>
					<a href="#">反馈人：${lyinfo.userinfoVO.uname}</a>
					<p class="b3-p1">${lyinfo.liuyan}</p>
					<p class="b3-p2">反馈时间：${lyinfo.lysj}</p>
					<div style="clear: both;"></div>
					
				 
				</dd>
				<div style="clear: both;"></div>
			</dl>
			</c:forEach>
		</div>

		<pg:index>
			<jsp:include page="/qiantai/common/paging.jsp"></jsp:include>
		</pg:index>
	</pg:pager>
     <form action="<%=path%>/index_liuyan.action" method="post">
		<div class="in-tit" style="margin-top: 15px;">
			<h3>我要反馈</h3>
		</div>
		<div class="liuyan">
			<div class="p-ip">
				<p>反馈内容</p>
				 <textarea name="liuyan" rows="5" cols="80" required="required"></textarea>
				<div style="clear: both;"></div>
			</div>
			<br/>
			<br/>
			<br/>
			<br/>
			<button type="submit">提交</button>
		</div>
     </form>
	</div>
	<!-- 底部版权信息 -->
	<jsp:include page="/qiantai/common/footer.jsp"></jsp:include>
</body>
 
</html>
