<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	String path = request.getContextPath();
	String webpath = path + "/qiantai";
%>
<!DOCTYPE HTML>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>云音韵茶线上奶茶销售管理系统</title>
<jsp:include page="/qiantai/common/common.jsp"></jsp:include>
</head>
<body>
	<form action="<%=path%>/addressinfo_update.action" id="updateaddressForm" target="_parent" method="post">
	<input name="id" type="hidden" value="${addressinfo.id}"/>
	<input name="uid" type="hidden" value="${addressinfo.uid}"/>
	<input name="defaults" type="hidden" value="${addressinfo.defaults}"/>
		<div class="tanchuang-con">
			<ul class="tc-con2" style="margin-top: 20px;">
				<li class="tc-li1">
					<p class="l-p">
						详细地址
						<span>*</span>
					</p>
					<textarea name="address" id="address" required="required" class="textarea1" placeholder="请如实填写您的详细信息，如街道名称、门牌号、楼层号和房间号。">${addressinfo.address}</textarea>
					<div style="clear: both;"></div>
				</li>

				<li class="tc-li1">
					<p class="l-p">
						收货人姓名
						<span>*</span>
					</p>
					<input name="uname" id="uname" type="text" value="${addressinfo.uname}" required="required" />
					<div style="clear: both;"></div>
				</li>
				<li class="tc-li1">
					<p class="l-p">
						联系电话
						<span>*</span>
					</p>
					<input name="tel" id="tel" type="text"  value="${addressinfo.tel}" required="required" />
					<div style="clear: both;"></div>
				</li>
				<li class="tc-li1">
					<p class="l-p">
						别名
						<span></span>
					</p>
					<input name="aliasname" id="aliasname" value="${addressinfo.aliasname}"  type="text" />
					<div style="clear: both;"></div>
				</li>
			</ul>
			<button class="btn-pst2" type="submit" id="saveAddress">保存</button>
		</div>
	</form>
</body>
</html>

