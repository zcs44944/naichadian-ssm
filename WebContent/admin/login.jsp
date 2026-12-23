<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% String path = request.getContextPath(); %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="<%=path%>/css/bootstrap/css/bootstrap.css" rel="stylesheet" type="text/css">
    <script type="text/javascript" src="<%=path%>/js/jquery-3.4.1.min.js"></script>
    <script src="<%=path%>/css/bootstrap/js/bootstrap.min.js"></script>
    <script type="text/javascript" src="<%=path%>/js/jquery-pdm.js"></script>
    <link href="<%=path%>/css/style.min.css" rel="stylesheet">
    <link href="<%=path%>/css/login.min.css" rel="stylesheet">


    <title>云音韵茶线上奶茶销售管理系统后台管理系统</title>
</head>
<body class="signin">
<div class="signinpanel">
    <div class="row">
        <div class="col-sm-7">
            <div class="signin-info">
                <div class="logopanel m-b">
                    <h1>云音韵茶线上奶茶销售管理系统</h1>
                </div>
                <div class="m-b"></div>
                <h4>hi，你好，欢迎来到 <strong>云音韵茶线上奶茶销售管理系统。</strong></h4>


            </div>
        </div>
        <div class="col-sm-5">
            <form action="#" method="post">
                <h4 class="no-margins"></h4>
                <p class="m-t-md">登录后台管理系统</p>
                <div id="alert-error" class="alert alert-danger" style="padding:6px; display:none;">
                    用户名或密码错误
                </div>
                <input type="text" class="form-control uname" placeholder="用户名" id="uname" name="uname">
                <input type="password" class="form-control pword m-b" placeholder="密码" id="upwd" id="upwd">
                <input type="text" name="code" placeholder="验证码" id="codeId"
                       style="width: 45%;height:40px;float: left;color:black;">
                <img src="<%=path%>/img_code.action" id="img"
                     style="float: left;height: 40px;width: 30%;margin-left:30px;"/>
                <button class="btn btn-success btn-block" type="button" style="margin-top:60px"
                        onclick="return login();" id="btnSubmit">登录
                </button>
            </form>
        </div>
    </div>

</div>


</body>
<script type="text/javascript">
    $(function () {
        $("#img").click(function () {
            var src = "<%=path%>/img_code.action?time=" + Math.random();
            $(this).attr("src", src);

        });
    })

    function login() {
        var uname = $('#uname').val();
        var upwd = $('#upwd').val();
        var code = $("#codeId").val();
        if (!uname) {
            $('#alert-error').text("用户名不能为空");
            $('#alert-error').show();
            return false;
        }
        if (!upwd) {
            $('#alert-error').text("密码不能为空");
            $('#alert-error').show();
            return false;
        }
        if (!code) {
            $('#alert-error').text("验证码不能为空");
            $('#alert-error').show();
            return false;
        }
        $.post("<%=path%>/tadmin_login.action", {uname: uname, upwd: upwd, code: code},
            function (data) {
                var datas = eval(data);
                datas = $.trim(datas)
                if (datas == "1") {
                    $('#alert-error').text("验证码错误");
                    $('#alert-error').show();
                    return false;
                } else if (datas == "fasle") {
                    $('#alert-error').text("用户名密码错误");
                    $('#alert-error').show();
                    return false;
                } else {
                    window.location.href = '<%=path%>/admin/index.jsp';
                }

            });

    }

</script>
</html>
