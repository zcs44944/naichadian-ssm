<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://jsptags.com/tags/navigation/pager" prefix="pg"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="<%=path%>/css/bootstrap/css/bootstrap.css" rel="stylesheet" type="text/css">
<link href="<%=path%>/css/left.css" rel="stylesheet" type="text/css">
<link href="<%=path%>/css/pdmcontent01.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=path%>/js/jquery-3.4.1.min.js"></script>
<script language="javascript" type="text/javascript" src="<%=path%>/js/My97DatePicker/WdatePicker.js"></script>
<script src="<%=path%>/css/bootstrap/js/bootstrap.min.js"></script>
<script type="text/javascript" src="<%=path%>/js/jquery-pdm.js"></script>
<title>菜单栏</title>
</head>
<body>
	<div class="page-content">
		<form action="<%=path%>/goods_list.action" class="form-inline" method="post">
			<div class="panel panel-default">
				<div class="panel-heading">商品信息列表</div>
				<div class="panel-body">
					<div class="pull-left">
						<div class="form-group qinfo">
							<label>商品编号：</label>
							<input name="bianhao" value="${bianhao}" class="form-control">
						</div>
						<div class="form-group qinfo">
							<label>商品名称：</label>
							<input name="name" value="${name}" class="form-control">
						</div>
						 
						<button type="submit" class="btn btn-default">查询</button>
					</div>
				</div>
				<pg:pager url="goods_list.action" items="${itemSize}" maxPageItems="${pageItem}" maxIndexPages="${pageItem}" isOffset="${true}" export="offset,currentPageNumber=pageNumber" scope="request">
					<pg:param name="bianhao" value="${bianhao}" />
					<pg:param name="name" value="${name}" />
 
					<div class="table-responsive">
						<table class="table table-striped table-hover" style="text-align: center;">
							<thead>
								<tr>
									<td>商品编号</td>
									<td>商品名称</td>
									<td>商品分类</td>
									<td>中杯</td>
									<td>大杯</td>
									<td>上下架</td>
									<td>库存</td>
									<th width="18%">操作</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${list}" var="info">
									<tr>
										<td>
											<a style="color: #000000" target="_blank" href="<%=path%>/index_goodsview.action?id=${info.id}">${info.bianhao}</a>
										</td>
										<td>${info.name}</td>
										<td>${info.categoryVO.name}</td>
										<td>${info.origprice}</td>
										<td>${info.nowprice}</td>
										<td> 
										  <c:if test="${info.saleflag=='1'}">上架</c:if>
										  <c:if test="${info.saleflag=='-1'}">下架</c:if>
										</td>
										<td>${info.kucun}</td>
										<td>
										
										   <c:if test="${info.saleflag=='1'}">
										    <a href="<%=path%>/goods_saleflag.action?id=${info.id}&saleflag=-1" class="btn btn-success btn-xs">
												<span class="glyphicon glyphicon-chevron-down"></span>
												下架
											</a>
											</c:if>
											 <c:if test="${info.saleflag=='-1'}">
										    <a href="<%=path%>/goods_saleflag.action?id=${info.id}&saleflag=1" class="btn btn-success btn-xs">
												<span class="glyphicon glyphicon-chevron-up"></span>
												上架
											</a>
											</c:if>
											
											<a href="<%=path%>/goods_toUpdate.action?id=${info.id}" class="btn btn-info btn-xs">
												<span class="glyphicon glyphicon-edit"></span>
												编辑
											</a>
											<a href="javascript:void();" onclick="delInfo('${info.id}');" class="btn btn-danger btn-xs">
												<span class="glyphicon glyphicon-trash"></span>
												删除
											</a>
											<!--a href="#" class="btn btn-success btn-xs"><span class="glyphicon glyphicon-eye-open"></span> 查看</a-->
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
						<div class="panel-footer clearfix">
							<div class="pull-left">
								<button type="button" id="addBtn" class="btn btn-info">新增</button>
							</div>
							<nav class="pull-right"> <pg:index>
								<jsp:include page="/common/pagination_tag.jsp" flush="true" />
							</pg:index> </nav>
						</div>
					</div>
				</pg:pager>
			</div>
		</form>
	</div>
</body>
</html>
<script type="text/javascript">
$(document).ready(function(){
   $("#addBtn").click(function(){
        window.location.href = '<%=path%>/goods_toAdd.action';
   });
});
function delInfo(id){
   if(confirm("是否确认删除？")){
	 window.location.href = '<%=path%>/goods_delete.action?id=' + id;
   }
}
</script>