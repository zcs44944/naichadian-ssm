<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>详情</title>
<link href="<%=path%>/css/bootstrap/css/bootstrap.css" rel="stylesheet" type="text/css">
<script src="<%=path%>/js/jquery-3.4.1.min.js"></script>
<script src="<%=path%>/css/bootstrap/js/bootstrap.min.js"></script>
<script src="<%=path%>/js/jquery.validate.min.js"></script>
<script src="<%=path%>/js/jquery.validate.extend.js"></script>
<link href="<%=path%>/css/pdmcontent01.css" rel="stylesheet">
</head>
<body>
	<div class="page-content">
		<div class="panel panel-default">
			<div class="panel-heading">详情</div>
			<div class="panel-body">
				<div class="container-fluid">
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									订单编号
								</label>
								<div class="col-sm-9 form-inline">
									<input id="orderno" name="orderno" size="35" value="${orderinfo.orderno}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									用户
								</label>
								<div class="col-sm-9 form-inline">
									<input id="uid" name="uid" size="35" value="${orderinfo.userinfoVO.uname}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									订单金额
								</label>
								<div class="col-sm-9 form-inline">
									<input id="totalmoney" name="totalmoney" size="35" value="${orderinfo.totalmoney}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									实际支付
								</label>
								<div class="col-sm-9 form-inline">
									<input id="realmoney" name="realmoney" size="35" value="${orderinfo.realmoney}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									订单状态
								</label>
								<div class="col-sm-9 form-inline">
									<input id="orderstate" name="orderstate" size="35" value="${orderinfo.stateStr}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									支付方式
								</label>
								<div class="col-sm-9 form-inline">
									<input id="paytype" name="paytype" size="35" value="${orderinfo.payStr}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									收货人
								</label>
								<div class="col-sm-9 form-inline">
									<input id="uname" name="uname" size="35" value="${orderinfo.uname}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									收货地址
								</label>
								<div class="col-sm-9 form-inline">
									<input id="address" name="address" size="35" value="${orderinfo.address}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									电话
								</label>
								<div class="col-sm-9 form-inline">
									<input id="tel" name="tel" size="35" value="${orderinfo.tel}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									快递单号
								</label>
								<div class="col-sm-9 form-inline">
									<input id="kdno" name="kdno" size="35" value="${orderinfo.kdno}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									快递公司
								</label>
								<div class="col-sm-9 form-inline">
									<input id="kdname" name="kdname" size="35" value="${orderinfo.kdname}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					 
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									发货时间
								</label>
								<div class="col-sm-9 form-inline">
									<input id="fhdate" name="fhdate" size="35" value="${orderinfo.fhdate}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row rowmargin">
						<div class="col-sm-7">
							<div class="form-group">
								<label class="col-sm-3 control-label">
									<font color="red">*</font>
									收货时间
								</label>
								<div class="col-sm-9 form-inline">
									<input id="shdate" name="shdate" size="35" value="${orderinfo.shdate}" readonly="readonly" class="form-control" type="text" />
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-sm-2"></div>
						<div class="col-sm-4" style="margin-left: 20px;">
							<button type="button" id="rebackBtn" class="btn btn-default" style="margin-top: 40px; margin-left: 20px;">返回</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</body>
<script type="text/javascript">
	$(document).ready(function() {
		$("#rebackBtn").click(function() {
			window.history.go(-1);
		});
	});
</script>
</html>
