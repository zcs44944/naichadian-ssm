<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
    	<form action="<%=path%>/quserinfo_update.action" id="uinfoForm" method="post">
    	<div class="personal-r f-r">
        	<div class="personal-right">
                <div class="personal-r-tit">
                    <h3>个人资料</h3>
                </div>
                <div class="data-con">
                    <div class="dt1">
                    	<p class="dt-p f-l">用户名：</p>
                        <input type="text" name="uname" value="${sessionScope.userinfo.uname}" readonly="readonly" />
                        <div style="clear:both;"></div>
                    </div>
                    <div class="dt1">
                    	<p class="dt-p f-l">密码：</p>
                        <input type="password"  name="upwd" value="${sessionScope.userinfo.upwd}" required="required"/>
                        <div style="clear:both;"></div>
                    </div>
                    <div class="dt1">
                    	<p class="dt-p f-l">手机号：</p>
                        <input type="text" name="tel"  value="${sessionScope.userinfo.tel}" required="required" />
                        <div style="clear:both;"></div>
                    </div>
                    <button class="btn-pst" id="uinfoEditBtn">保存</button>
                </div>
            </div>
        </div>
        </form>
        <div style="clear:both;"></div>
    </div>
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
 
</html>
