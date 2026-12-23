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
<link href="<%=webpath%>/css/pdmstyle01.css" rel="stylesheet" type="text/css">
    
<title>用户注册</title>
</head>
<body>

    <div class="logo-search w1200">
    	<div class="logo-box f-l">
        	<div class="logo f-l">
            	<a href="<%=path%>/index_home.action"><img src="<%=webpath%>/images/nclogo.png" /> </a>
            </div>
            <div class="f-l register" style="margin-left:100px;">用户注册</div>
        </div>
      
        <div style="clear:both;"></div>
    </div>
    <form action="<%=path%>/quserinfo_register.action" id="regForm" method="post">
    <input id="errinfo" type="hidden" value="${errinfo}"/>
    <!--内容开始-->
    <div class="password-con user_content">
    	<div class="psw">
        	<p class="psw-p1">用户名</p>
            <input type="text" name="uname" id="uname" value="${userinfo.uname}"  placeholder="请输入用户名" />
            
        </div>
    	<div class="psw">
        	<p class="psw-p1">输入密码</p>
            <input type="password" name="upwd" id="upwd" value="${userinfo.upwd}"  placeholder="请输入密码" />
            
        </div>
    	<div class="psw">
        	<p class="psw-p1">确认密码</p>
            <input type="password" name="upwd1" id="upwd1"  placeholder="请再次确认密码" />
        </div>
        
        <div class="psw">
        	<p class="psw-p1">联系电话</p>
            <input type="text" name="tel" id="tel"  placeholder="请输入联系电话" />
        </div>
 
    	 
   
        <button class="psw-btn">立即注册</button>
        <p class="sign-in">已有账号？请<a href="<%=path%>/qiantai/login.jsp">登录</a></p>
    </div>
    </form>
    <!--底部一块-->
    <div class="footer-box"> 
        <div class="footer-info3 w1200">
         
        	<p>
            	<a href="#">京ICP备68686868号</a><span>|</span>
                <a href="#">京字B1.B2-20190004</a><span>|</span>
                <a href="#">营业执照</a><span>|</span>
                <a href="#">互联网信息服务资格证</a><span>|</span>
                <a href="#">互联网交易服务资格证</a>
            </p>
            <div class="ft-if3-tu1">
            	<a href="#"><img src="<%=webpath%>/images/zs01.gif"/></a>
            	<a href="#"><img src="<%=webpath%>/images/zs02.gif" /></a>
            	<a href="#"><img src="<%=webpath%>/images/zs03.gif" /></a>
            </div>
        </div>
    </div>
    
</body>
<script type="text/javascript">
$(document).ready(function() {
 
	
	var errinfo = $('#errinfo').val();
	if(errinfo){
		alert(errinfo);
		$('#errinfo').val('');
	}
	
	$("#regForm").validate({
		submitHandler : function(form) {//验证通过后的执行方法
			form.submit();
		},
		rules : {
			uname : {
				required : true,
				remote : {
					url: "<%=path%>/userinfo_unameExist.action",
					type : "post",
					dataType : "json",
					data : {
						uname : function() {
							return $("#uname").val();
						}
					},
					dataFilter : function(data) {
						return data;
					}
				}
			},
			upwd : {
				required : true,
			},
			upwd1 : {
				required : true,
				equalTo: "#upwd"
			},
			tel : {
				required : true,
				telphone:true,
			},
 
		},
		messages : {
			uname : {
				required : '用户名不能为空',
				remote : '用户名已存在',
			},
			upwd : {
				required : '密码不能为空',
			},
			upwd1 : {
				required : '确认密码不能为空',
				equalTo : '两次密码输入不一致',
			},
			tel : {
				required : '联系电话不能为空',
				telphone : '请输入正确的手机号码',
			},
		 
		}
	});
	 
});
    
</script>
</html>
