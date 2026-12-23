<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<% String path = request.getContextPath(); %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="<%=path%>/css/bootstrap/css/bootstrap.css" rel="stylesheet" type="text/css">
<link href="<%=path%>/css/left.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=path%>/js/jquery-3.4.1.min.js"></script>
<script src="<%=path%>/css/bootstrap/js/bootstrap.min.js"></script>
<script type="text/javascript" src="<%=path%>/js/jquery-pdm.js"></script>
<title>菜单栏</title>
</head>
<body>


	<!--main-->
	<div class="container-fluid mybody">
		<div class="main-wapper">
			<!--菜单-->
			<div id="siderbar" class="siderbar-wapper">

				<div class="panel-group menu" id="accordion" role="tablist" aria-multiselectable="true">

					<div class="panel panel-inner">
						<div class="panel-heading panel-heading-self" role="tab" id="headingOne">
							<h4 class="panel-title">
								<a data-toggle="collapse" data-parent="#accordion" href="#collapseOne" aria-expanded="true" aria-controls="collapseOne">
									<span class="glyphicon glyphicon-list-alt"></span>
									系统管理
								</a>
							</h4>
						</div>
						<div id="collapseOne" class="panel-collapse collapse in" role="tabpanel" aria-labelledby="headingOne">
							<div class="list-group list-group-self">
								<a href="<%=path%>/tadmin_list.action" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									管理员管理
								</a>
								<a href="<%=path%>/newsinfo_list.action?gtype=2" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
								         系统帮助管理
								</a>
								<a href="<%=path%>/admin/tadmin/tadmin_upwd.jsp" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									修改密码
								</a>

							</div>
						</div>
					</div>

					<div class="panel panel-inner">
						<div class="panel-heading panel-heading-self" role="tab" id="headingSeven">
							<h4 class="panel-title">
								<a class="collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseSeven" aria-expanded="false" aria-controls="collapseSeven">
									<span class="glyphicon glyphicon-th-large"></span>
									商品管理
								</a>
							</h4>
						</div>
						<div id="collapseSeven" class="panel-collapse collapse" role="tabpanel" aria-labelledby="headingSeven">
							<div class="list-group list-group-self">
								<a href="<%=path%>/category_list.action" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									商品分类管理
								</a>
								<a href="<%=path%>/goods_list.action" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									商品管理
								</a>
							</div>
						</div>
					</div>

					<div class="panel panel-inner">
						<div class="panel-heading panel-heading-self" role="tab" id="headingTwo">
							<h4 class="panel-title">
								<a class="collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo" aria-expanded="false" aria-controls="collapseTwo">
									<span class="glyphicon glyphicon-th"></span>
									客户管理
								</a>
							</h4>
						</div>
						<div id="collapseTwo" class="panel-collapse collapse" role="tabpanel" aria-labelledby="headingTwo">
							<div class="list-group list-group-self">
								<a href="<%=path%>/userinfo_list.action" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									客户管理
								</a>
								 
							</div>
						</div>
					</div>
	               
					<div class="panel panel-inner">
						<div class="panel-heading panel-heading-self" role="tab" id="headingThree">
							<h4 class="panel-title">
								<a class="collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseThree" aria-expanded="false" aria-controls="collapseThree">
									<span class="glyphicon glyphicon-user"></span>
									新闻公告
								</a>
							</h4>
						</div>
						<div id="collapseThree" class="panel-collapse collapse" role="tabpanel" aria-labelledby="headingThree">
							<div class="list-group list-group-self">
								<a href="<%=path%>/newsinfo_list.action?gtype=1" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									新闻公告
								</a>
								 
							</div>
						</div>
					</div>

					<div class="panel panel-inner">
						<div class="panel-heading panel-heading-self" role="tab" id="headingFour">
							<h4 class="panel-title">
								<a class="collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseFour" aria-expanded="false" aria-controls="collapseFour">
									<span class="glyphicon glyphicon-send"></span>
									订单管理 
								</a>
							</h4>
						</div>
						<div id="collapseFour" class="panel-collapse collapse" role="tabpanel" aria-labelledby="headingFour">
							<div class="list-group list-group-self">
								<a href="<%=path%>/orderinfo_list.action" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									订单管理
								</a>
 
							</div>
						</div>
					</div>
 

                    <div class="panel panel-inner">
						<div class="panel-heading panel-heading-self" role="tab" id="headingSix">
							<h4 class="panel-title">
								<a class="collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseSix" aria-expanded="false" aria-controls="collapseSix">
									<span class="glyphicon glyphicon-cog"></span>
									客户反馈
								</a>
							</h4>
						</div>
						<div id="collapseSix" class="panel-collapse collapse" role="tabpanel" aria-labelledby="headingSix">
							<div class="list-group list-group-self">
								<a href="<%=path%>/liuyan_list.action" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									客户反馈
								</a>
							</div>
						</div>
					</div>
					
					
					
						<div class="panel panel-inner">
						<div class="panel-heading panel-heading-self" role="tab" id="headingFourb">
							<h4 class="panel-title">
								<a class="collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseFourb" aria-expanded="false" aria-controls="collapseFourb">
									<span class="glyphicon glyphicon-send"></span>
									评论管理 
								</a>
							</h4>
						</div>
						<div id="collapseFourb" class="panel-collapse collapse" role="tabpanel" aria-labelledby="headingFourb">
							<div class="list-group list-group-self">
								<a href="<%=path%>/pinglun_list.action" target="appiframe" class="list-group-item">
									<span class="glyphicon glyphicon-menu-right"></span>
									评论管理 
								</a>
 
							</div>
						</div>
					</div>
					
					



				</div>

			</div>
			<!--菜单-->
			<!--内容-->
			<div id="content" class="main-content">
				<iframe src="<%=path%>/tadmin_list.action" style="width: 100%; height: 100%;" id="appiframe" name="appiframe" frameborder="0"></iframe>
			</div>
			<!--内容-->
		</div>

	</div>

	<!--main-->

</body>
</html>