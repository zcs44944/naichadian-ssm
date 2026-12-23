<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>物流信息</title>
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
				 
					 
					<div class="container-fluid">
 
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">配送人员 </label>
									<div class="col-sm-9 form-inline">
										<select id="kdname" name="kdname" disabled="disabled" class="form-control">
											 
												 
													<option <c:if test="${oinfo.kdname=='UU跑腿'}">selected</c:if> value="UU跑腿">UU跑腿</option>
												<option <c:if test="${oinfo.kdname=='同城速递'}">selected</c:if> value="同城速递">同城速递</option>
												<option <c:if test="${oinfo.kdname=='美团'}">selected</c:if> value="美团">美团</option>
												<option <c:if test="${oinfo.kdname=='饿了么'}">selected</c:if> value="饿了么">饿了么</option> 
											 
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
										<input id="kdno" name="kdno" readonly="readonly" size="35" class="form-control" type="text" value="${oinfo.kdno}" required="required"/>
									</div>
								</div>
							</div>
						</div>
						 
						 
					</div>
			 
			</div>
		</div>
	</div>
</body>
 
</html>