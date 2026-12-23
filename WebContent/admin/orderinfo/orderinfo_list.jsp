<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://jsptags.com/tags/navigation/pager" prefix="pg"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<base target="_self"/>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="<%=path%>/css/bootstrap/css/bootstrap.css" rel="stylesheet" type="text/css">
<link href="<%=path%>/css/left.css" rel="stylesheet" type="text/css">
<link href="<%=path%>/css/pdmcontent01.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=path%>/js/jquery-3.4.1.min.js"></script>
<script type="text/javascript" src="<%=path%>/js/layer/layer.js"></script>
<script language="javascript" type="text/javascript" src="<%=path%>/js/My97DatePicker/WdatePicker.js"></script>
<script src="<%=path%>/css/bootstrap/js/bootstrap.min.js"></script>
<script type="text/javascript" src="<%=path%>/js/jquery-pdm.js"></script>
<title>菜单栏</title>
</head>
<body>
	<div class="page-content">
		<form action="<%=path%>/orderinfo_list.action" class="form-inline" method="post">
			<div class="panel panel-default">
				<div class="panel-heading">订单信息列表</div>
				<div class="panel-body">
					<div class="pull-left">
						<div class="form-group qinfo">
							<label>订单编号：</label>
							<input name="orderno" value="${orderno}" class="form-control">
						</div>
						 
						<button type="submit" class="btn btn-default">查询</button>
					</div>
				</div>
				<pg:pager url="orderinfo_list.action" items="${itemSize}" maxPageItems="${pageItem}" maxIndexPages="${pageItem}" isOffset="${true}" export="offset,currentPageNumber=pageNumber" scope="request">
					<pg:param name="orderno" value="${orderno}" />
					<pg:param name="uid" value="${uid}" />
					<div class="table-responsive">
						<table class="table table-striped table-hover" style="text-align: center;">
							<thead>
								<tr>
									<td>订单编号</td>
									<td>收货人</td>
									<td>收货地址</td>
									<td>电话</td>
									<td>实际支付</td>
									<td>支付方式</td>
									<td>订单状态</td>
									
									
								 
									<td>下单时间</td>
									<th width="18%">操作</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${list}" var="info">
									<tr>
										<td>
											<a style="color: #000000" href="<%=path%>/orderinfo_toView.action?id=${info.id}">${info.orderno}</a>
										</td>
									    <td>${info.uname}</td>
										<td>${info.address}</td>
										<td>${info.tel}</td>
										
										 
										<td>${info.realmoney}</td>
										<td>${info.payStr}</td>
										<td>${info.stateStr}</td>
										<td>${info.shdate}</td>
										<td>
										
										    <a href="#" oitems="${info.id}" class="btn btn-success btn-xs">
											   <span class="glyphicon glyphicon-eye-open" ></span>明细
											</a>
											
											<c:if test="${info.orderstate==2}">
												<a href="#" fahuo="${info.id}" class="btn btn-info btn-xs">
													<span class="glyphicon glyphicon-edit"></span>
													发货
												</a>
											</c:if>
											
											<c:if test="${info.orderstate>2}">
												<a href="#" wuliu="${info.id}" class="btn btn-info btn-xs">
													<span class="glyphicon glyphicon-edit"></span>
													物流信息
												</a>
											</c:if>
											
											
											<a href="javascript:void();" onclick="delInfo('${info.id}');" class="btn btn-danger btn-xs">
												<span class="glyphicon glyphicon-trash"></span>
												删除
											</a>
											
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
						<div class="panel-footer clearfix">
			 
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
 
   /**
    * 查看订单明细
    */
   $('[oitems]').click(function(){
   	var oid = $(this).attr("oitems");
   	var url = "<%=path%>/index_orderitemlist.action?oid=" + oid;
   	index = layer.open({
        type: 2,
        title: '订单明细',
        maxmin: false,
        resize:false,
        shadeClose: true, //点击遮罩关闭层
        area : ['600px' , '450px'],
        content: url
      });
   });
   
   /**
         *   订单发货
    */
   $('[fahuo]').click(function(){
   	var oid = $(this).attr("fahuo");
   	var url = "<%=path%>/orderinfo_tofahuo.action?oid=" + oid;
   	index = layer.open({
        type: 2,
        title: '发货信息',
        maxmin: false,
        resize:false,
        shadeClose: true, //点击遮罩关闭层
        area : ['600px' , '450px'],
        content: url
      });
   });
   
   
	   /**
	    *   物流信息
	*/
	$('[wuliu]').click(function(){
		var oid = $(this).attr("wuliu");
		var url = "<%=path%>/orderinfo_wuliu.action?oid=" + oid;
		index = layer.open({
	   type: 2,
	   title: '物流信息',
	   maxmin: false,
	   resize:false,
	   shadeClose: true, //点击遮罩关闭层
	   area : ['600px' , '450px'],
	   content: url
	 });
	});
   
   
   
});
function delInfo(id){
	 if(confirm("是否确认删除？")){
	    window.location.href = '<%=path%>/orderinfo_delete.action?id=' + id;
	 }
}
	

</script>