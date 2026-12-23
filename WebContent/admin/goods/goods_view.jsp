<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% String path = request.getContextPath(); %>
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
                                    <label class="col-sm-3 control-label"><font color="red">*</font>商品编号   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="bianhao" name="bianhao" size="35" value="${goods.bianhao}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>商品名称   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="name" name="name" size="35" value="${goods.name}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>类别   </label>
                                    <div class="col-sm-9 form-inline" >
                                                    <input id="cid" name="cid" size="35" value="${goods.categoryVO.name}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>中杯   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="origprice" name="origprice" size="35" value="${goods.origprice}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>大杯   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="nowprice" name="nowprice" size="35" value="${goods.nowprice}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>商品图片   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="goodsimg" name="goodsimg" size="35" value="${goods.goodsimg}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>商品详情   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="gooddes" name="gooddes" size="35" value="${goods.gooddes}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>上下架   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="saleflag" name="saleflag" size="35" value="${goods.saleflag}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>删除标识   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="delflag" name="delflag" size="35" value="${goods.delflag}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
					                        <div class="row rowmargin">
                            <div class="col-sm-7">
                                <div class="form-group">
                                    <label class="col-sm-3 control-label"><font color="red">*</font>库存   </label>
                                    <div class="col-sm-9 form-inline" >
                                                                                    <input id="kucun" name="kucun" size="35" value="${goods.kucun}" readonly="readonly" class="form-control" type="text"  />
                                    </div>
                                </div>
                            </div>
                        </div>
                    <div class="row">
                        <div class="col-sm-2">
                        </div>
                        <div class="col-sm-4" style="margin-left: 20px;">
                            <button type="button" id="rebackBtn" class="btn btn-default" style="margin-top: 40px;margin-left: 20px;">返回</button>
                        </div>
                    </div>
                </div>
        </div>
    </div>
</div>
</body>
<script type="text/javascript">
    $(document).ready(function(){
        $("#rebackBtn").click(function(){
            window.history.go(-1);
        });
    });
</script>
</html>
