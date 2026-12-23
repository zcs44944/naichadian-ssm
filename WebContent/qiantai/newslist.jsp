<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://jsptags.com/tags/navigation/pager" prefix="pg"%>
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
	<pg:pager url="index_newsinfolist.action" items="${itemSize}" maxPageItems="${pageItem}" maxIndexPages="${pageItem}" isOffset="${true}" export="offset,currentPageNumber=pageNumber" scope="request">
	  <pg:param name="gtype" value="${gtype}"/>
		<div class="zl-info w1200">
			<div class="pter">
				<span class="rope">${indexmenu}</span>

				<c:forEach items="${list}" var="ninfo">
					<dl style="margin: 5px 0;">
						<dd>
							<h3 class="f-l">
								<a href="<%=path%>/index_newsview.action?id=${ninfo.id}" target="_blank">${ninfo.title}</a>
							</h3>
							<div class="f-r" style="font-size: 16px; color: #888888; line-height: 35px;">发布日期：${ninfo.pdate}</div>
						</dd>
					</dl>
				</c:forEach>

				<!--dl>
    <dt>
     <a href="#" target="_blank"><img style="width:120px;height: 120px;" src="<%=webpath%>/images/goods.jpg" /></a>
    </dt>
    <dd>
     <h3><a href="#" target="_blank">标题</a></h3>
     <p>描述</p>
     <span><a rel="nofollow" href="#">标签</a><a rel="nofollow" href="#">标签</a><em>时间</em></span>
    </dd>
   </dl-->

			</div>
		</div>
		<pg:index>
			<jsp:include page="/qiantai/common/paging.jsp"></jsp:include>
		</pg:index>
	</pg:pager>
	<!-- 底部版权信息 -->
	<jsp:include page="/qiantai/common/footer.jsp"></jsp:include>
</body>

</html>
