<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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

    <title>用户登录</title>
</head>
<body>

<div class="sign-logo w1200">
    <h1 class="pdm-h11"><a href="<%=path%>/index_home.action"><img src="<%=webpath%>/images/nclogo.png"/></a></h1>
</div>
<form action="<%=path%>/quserinfo_login.action" method="post" id="loginForm">
    <input name="errinfo" type="hidden" id="errinfo" value="${errinfo}"/>
    <div class="sign-con w1200">
        <img src="<%=webpath%>/images/login-wel.gif" class="sign-contu f-l"/>
        <div class="sign-ipt f-l" style="width: 320px">
            <p>用户名</p>
            <input type="text" name="uname" placeholder="请输入用户名" required="required"/>
            <p>密码</p>
            <input type="password" name="upwd" placeholder="请输入密码" required="required"/>
            <br/>
            <p>验证码:</p>
            <div>
                <input type="text" name="code" class="form-control" required="required"
                       style="width: 45%;height:40px;float: left">
                <img src="<%=path%>/img_code.action" id="img" style="float: left;height: 40px;width: 30%;"/>
            </div>
            <button class="slig-btn" type="submit">登录</button>
            <p>
                <a href="<%=webpath%>/register.jsp">立即注册</a>
                <!--a href="#" class="wj">忘记密码？</a-->
            </p>
        </div>
        <div style="clear: both;"></div>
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
            <a href="#"><img src="<%=webpath%>/images/zs02.gif"/></a>
            <a href="#"><img src="<%=webpath%>/images/zs03.gif"/></a>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(function () {
        $("#img").click(function () {
            var src = "<%=path%>/img_code.action?time=" + Math.random();
            $(this).attr("src", src);

        });
        var errinfo = $('#errinfo').val();
        if (errinfo) {
            alert(errinfo);
            $('#errinfo').val('');
        }
    })
</script>
</body>
</html>
