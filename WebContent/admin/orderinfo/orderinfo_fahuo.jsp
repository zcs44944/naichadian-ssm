<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>发货</title>
<link href="<%=path%>/css/bootstrap/css/bootstrap.css" rel="stylesheet" type="text/css">
<script src="<%=path%>/js/jquery-3.4.1.min.js"></script>
<script src="<%=path%>/css/bootstrap/js/bootstrap.min.js"></script>
<script src="<%=path%>/js/jquery.validate.min.js"></script>
<script src="<%=path%>/js/jquery.validate.extend.js"></script>
<script src="<%=path%>/js/jquery.validate.method.js"></script>
<script language="javascript" type="text/javascript" src="<%=path%>/js/My97DatePicker/WdatePicker.js"></script>
<link href="<%=path%>/css/pdmcontent01.css" rel="stylesheet">
</head>
<body>
	<div class="page-content">
		<div class="panel panel-default">
			 
			<div class="panel-body">
				<form action="<%=path%>/orderinfo_fahuo.action" target="_parent"   method="post" id="addForm">
					<input name="id" type="hidden" value="${oid}" />
					<div class="container-fluid">
 
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">配送人员 </label>
									<div class="col-sm-9 form-inline">
										<select id="kdname" name="kdname" class="form-control">
											 
												<option <c:if test="${orderinfo.kdname=='UU跑腿'}">selected</c:if> value="UU跑腿">UU跑腿</option>
												<option <c:if test="${orderinfo.kdname=='同城速递'}">selected</c:if> value="同城速递">同城速递</option>
												<option <c:if test="${orderinfo.kdname=='美团'}">selected</c:if> value="美团">美团</option>
												<option <c:if test="${orderinfo.kdname=='饿了么'}">selected</c:if> value="饿了么">饿了么</option>
												 
											 
										</select>
									</div>
								</div>
							</div>
						</div>
							<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">配送人电话 </label>
									<div class="col-sm-9 form-inline">
										<input id="kdno" name="kdno" size="35" class="form-control" type="text" value="${orderinfo.kdno}" required="required"/>
									</div>
								</div>
							</div>
						</div>
						 
						<div class="row">
							<div class="col-sm-2"></div>
							<div class="col-sm-4" style="margin-left: 20px;">
								<button type="submit" class="btn btn-primary" style="margin-top: 40px;">提交</button>
					
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</body>
<script type="text/javascript">
	$(document).ready(function() {
		$("#rebackBtn").click(function() {
			window.history.go(-1);
		});
		$("#addForm").validate({
			submitHandler : function(form) {//验证通过后的执行方法
				var index = parent.layer.getFrameIndex(window.name); //先得到当前iframe层的索引
				parent.layer.close(index); //再执行关闭   
				form.submit();
			},
			rules : {
				kdno : {
						required : true
				 },
			},
			messages : {
				kdno : {
					required : '请输入快递单号'
			    }
			}
		});
	});
</script>
</html>