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
    <div class="fuwu w1200" style="font-size: 15px;">
    	<h2>${newsinfo.title}</h2>
        ${newsinfo.contents}
    </div>
   
 
   
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
 
</html>
