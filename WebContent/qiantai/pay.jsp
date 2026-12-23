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
     
      <div class="payment w1200" style="text-align: center;">
        <div class="payment-hd" style="margin-top: 20px;">
        	<h3 style="padding-left:0px; ">扫码支付完成后，请点击已完成支付</h3>
        </div>
        
        <div align="center" style="display: inline-block;width:100%;">
            <img style="width: 200px;height:200px;display: inline-block;"  src="<%=webpath%>/images/alipaycode.png"/>
            <img style="width: 200px;height:200px;display: inline-block;"  src="<%=webpath%>/images/wxpaycode.png"/>
        </div>
         <button data-oid="${oid}" style="height:44px; background:#f99e2e; font-size:16px; color:#fff; border:none; cursor:pointer; margin:31px 0 0 0px;" id="completePay">已完成支付</button>
      </div>
        
 
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
<script type="text/javascript">
$(document).ready(function() {
 
	var errinfo = $('#errinfo').val();
	if(errinfo){
		alert(errinfo);
		$('#errinfo').val('');
	}
});
    
</script>
</html>
