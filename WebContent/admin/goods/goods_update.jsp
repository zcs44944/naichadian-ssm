<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	String path = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>修改</title>
<link href="<%=path%>/css/bootstrap/css/bootstrap.css" rel="stylesheet" type="text/css">
<script src="<%=path%>/js/jquery-3.4.1.min.js"></script>
<script src="<%=path%>/css/bootstrap/js/bootstrap.min.js"></script>
<script src="<%=path%>/js/jquery.validate.min.js"></script>
<script src="<%=path%>/js/jquery.validate.extend.js"></script>
<script src="<%=path%>/js/jquery.validate.method.js"></script>
<script type="text/javascript" src="<%=path%>/js/popup.js"></script>
<script type="text/javascript" charset="utf-8" src="<%=path%>/js/ueditor/ueditor.config.js"></script>
<script type="text/javascript" charset="utf-8" src="<%=path%>/js/ueditor/ueditor.all.min.js"> </script>
<script type="text/javascript" charset="utf-8" src="<%=path%>/js/ueditor/lang/zh-cn/zh-cn.js"></script>
<script language="javascript" type="text/javascript" src="<%=path%>/js/My97DatePicker/WdatePicker.js"></script>
<link href="<%=path%>/css/pdmcontent01.css" rel="stylesheet">
</head>
<body>
	<div class="page-content">
		<div class="panel panel-default">
			<div class="panel-heading">修改</div>
			<div class="panel-body">
				<form action="<%=path%>/goods_update.action" method="post" id="addForm">
					<input name="id" type="hidden" value="${goods.id}" />
					<input id="saleflag" name="saleflag" type="hidden" value="${goods.saleflag}" />
					<input id="delflag" name="delflag" type="hidden" value="${goods.delflag}" />
					<div class="container-fluid">
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">
										<font color="red">*</font>
										商品编号
									</label>
									<div class="col-sm-9 form-inline">
										<input id="bianhao" name="bianhao" readonly="readonly" size="35" class="form-control" type="text" value="${goods.bianhao}" tip="请输入商品编号" />
									</div>
								</div>
							</div>
						</div>
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">
										<font color="red">*</font>
										商品名称
									</label>
									<div class="col-sm-9 form-inline">
										<input id="name" name="name" size="35" class="form-control" type="text" value="${goods.name}" tip="请输入商品名称" />
									</div>
								</div>
							</div>
						</div>
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">
										<font color="red">*</font>
										商品分类
									</label>
									<div class="col-sm-9 form-inline">
										  <select name="cid" id="cid" class="form-control" onchange="changeSelect();">
									        <option value="0">请选择</option>
									         <c:forEach items="${categoryList}" var="cinfo">
											        <option <c:if test="${goods.cid == cinfo.id}">selected</c:if>  value="${cinfo.id}">${cinfo.name}</option>
											  </c:forEach>
									    </select>
									    
									    
									   
									</div>
								</div>
							</div>
						</div>
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">
										<font color="red">*</font>
										中杯
									</label>
									<div class="col-sm-9 form-inline">
										<input id="origprice" name="origprice" size="35" class="form-control" type="text" value="${goods.origprice}" tip="请输入中杯" />
									</div>
								</div>
							</div>
						</div>
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">
										<font color="red">*</font>
										大杯
									</label>
									<div class="col-sm-9 form-inline">
										<input id="nowprice" name="nowprice" size="35" class="form-control" type="text" value="${goods.nowprice}" tip="请输入大杯" />
									</div>
								</div>
							</div>
						</div>
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">
										<font color="red">*</font>
										商品图片
									</label>
									<div class="col-sm-9 form-inline">
										<input id="goodsimg" readonly="readonly" name="goodsimg" value="${goods.goodsimg}" size="35" class="form-control" type="text" tip="请上传文件" />
										<input type="button" value="上传" onclick="up('goodsimg',0)" />
									</div>
								</div>
							</div>
						</div>
						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">商品详情 </label>
									<div class="col-sm-9 form-inline">
										<script id="container" type="text/plain" style="width:850px;height:300px;"></script>
										<input id="gooddes" name="gooddes" type="hidden" />
									</div>
								</div>
							</div>
						</div>


						<div class="row rowmargin">
							<div class="col-sm-7">
								<div class="form-group">
									<label class="col-sm-3 control-label">
										<font color="red">*</font>
										库存
									</label>
									<div class="col-sm-9 form-inline">
										<input id="kucun" name="kucun" size="35" class="form-control" type="text" value="${goods.kucun}" tip="请输入库存" />
									</div>
								</div>
							</div>
						</div>
						<div class="row">
							<div class="col-sm-2"></div>
							<div class="col-sm-4" style="margin-left: 20px;">
								<button type="submit" class="btn btn-primary" style="margin-top: 40px;">提交</button>
								<button type="button" id="rebackBtn" class="btn btn-default" style="margin-top: 40px; margin-left: 20px;">返回</button>
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</body>
<script type="text/javascript">
$(document).ready(function(){
        var ue = UE.getEditor('container');
    ue.ready(function() {
        //设置编辑器的内容
        ue.setContent('${goods.gooddes}');
    });
	$("#rebackBtn").click(function(){
	    window.history.go(-1); 
	});
    $("#addForm").validate({
        submitHandler:function(form){//验证通过后的执行方法
                var htmlv = ue.getContent();
                if (htmlv== null || htmlv == '') {
                    alert("内容不能为空");
                    return false;
                }
                document.getElementById("gooddes").value = htmlv;
                form.submit();
        },
        rules: { 
	            bianhao : {
					required : true,
				},
				name : {
					required : true,
				},
				origprice : {
					required : true,
					decimal : true,
				},
				nowprice : {
					required : true,
					decimal : true,
				},
				goodsimg : {
					required : true,
				},
				kucun : {
					required : true,
					digits : true,
				},
			},
			messages : {
				bianhao : {
					required : '商品编号不能为空',
					remote : '商品编号已存在',
				},
				name : {
					required : '商品名称不能为空',
				},
				origprice : {
					required : '中杯不能为空',
					decimal : '中杯格式错误',
				},
				nowprice : {
					required : '大杯不能为空',
					decimal : '大杯格式错误',
				},
				goodsimg : {
					required : '商品图片不能为空',
				},
				kucun : {
					required : '库存不能为空',
					digits : '库存必须为整数',
				},
			}
		});
	});
	var pop;
	function up(fname, type) {
		pop = new Popup({
			contentType : 1,
			isReloadOnClose : false,
			width : 400,
			height : 200
		});
		pop.setContent("contentUrl", "<%=path%>/upload/upload.jsp?fname="+ fname + "&pt=" + type);
		pop.setContent("title", "文件上传");
		pop.build();
		pop.show();
	}
	function popupClose() {
		pop.close();
	}
	
	function changeSelect(){
        var fids = $("#fid").val();
        if(fids!=0){
            $.post("<%=path%>/getCategoryList.action", { fid: fids},
			   function(data){
			         var datas = eval(data);
			         $("#cid").empty();
			         $("#cid").append("<option value=''>请选择</option>");
			         for(var i=0;i<datas.length;i++){
			             var cinfo = datas[i];
			              $("#cid").append("<option value='"+cinfo.id+"'>"+cinfo.name+"</option>");
			         }
			   });
        }
     }
</script>
</html>