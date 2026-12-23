<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	String path = request.getContextPath();
	String webpath = path + "/qiantai";
%>
<!DOCTYPE HTML>
<html>
<head>
<title>云音韵茶线上奶茶销售管理系统</title>
<style type="text/css">
.li {
	margin-bottom: 3px;
	line-height: 32px;
	display: inline-block;
	display: block;
}

.li:after {
	content: ".";
	display: block;
	height: 0;
	clear: both;
	visibility: hidden;
}

.itemInfo-wrap .dt {
	float: left;
	padding-left: 10px;
	font-family: simsun;
	color: #999;
}

.itemInfo-wrap .dd {
	margin-left: 70px;
}

.li .item {
	float: left;
	color: #666;
	background-color: #fff;
	margin-right: 7px;
	margin-bottom: 4px;
}

.li .item.hover a, .li .item.selected a, .li .item:hover a {
	border: 1px solid #e3393c;
	color: #666;
}

.li .item a {
	border: 1px solid #ccc;
	padding: 0 13px;
	display: block;
	white-space: nowrap;
	*display: inline;
	*zoom: 1;
}
</style>
</head>
<body>
	<!-- 头部菜单 -->
	<jsp:include page="/qiantai/common/header.jsp"></jsp:include>


	<script src="<%=path%>/js/raty/jquery.raty.js"></script>
	<!--内容开始-->
	<div class="details w1200">
		<div class="deta-info1">
			<div class="dt-if1-l f-l">
				<div class="dt-if1-datu">
					<a href="#">
						<img src="<%=path%>/${goods.goodsimg}" style="width: 380px; height: 351px;" />
				</div>


			</div>
           <form action="<%=path%>/cartitem_add.action" method="post">
			<div class="dt-if1-m f-l">
				<div class="dt-ifm-hd">
					<h3>
						<a href="#">${goods.name}</a>
					</h3>

				</div>
				<div class="dt-ifm-gojia">
					<dl>
						<dt>价格</dt>
						<dd>
							<p class="p1">
								<span id="sprice" class="sp1">¥${goods.origprice}</span>
							 
							</p>

						</dd>
						<div style="clear: both;"></div>
					</dl>
				</div>
				<c:if test="${goods.id==-1}">
				<dl class="dt-ifm-box3" style="margin-top: 16px;">
					<dt>类型</dt>

					<div id="choose-attr-0" class="li p-choose" >
						<div class="dd">
							<div class="item  selected" data-value="奶茶"  data-price="2">
								<b></b>
								<a href="#none"  >奶茶 </a>
							</div>
							<div class="item"  data-value="果茶"   data-price="2">
								<b></b>
								<a href="#none" >果茶</a>
							</div>
							<div class="item"  data-value="水"   data-price="1">
								<b></b>
								<a href="#none" >水</a>
							</div>
						</div>
					</div>
					<div style="clear: both;"></div>
				</dl>
				</c:if>
				
				
				
				<dl class="dt-ifm-box3" style="margin-top: 16px;">
					<dt>杯型</dt>

					<div id="choose-attr-1" class="li p-choose" >
						<div class="dd">
							<div class="item  selected" data-value="中杯"  data-price="${goods.origprice}">
								<b></b>
								<a href="#none"  >中杯 </a>
							</div>
							<div class="item"  data-value="大杯"   data-price="${goods.nowprice}">
								<b></b>
								<a href="#none" >大杯</a>
							</div>
						</div>
					</div>
					<div style="clear: both;"></div>
				</dl>
				

				<dl class="dt-ifm-box3" style="margin-top: 16px;">
					<dt>加料</dt>

					<div id="choose-attr-2" class="li p-choose" >
						<div class="dd">
							<div class="item"  data-value="仙草冻 "  data-price="1" >
								<b></b>
								<a href="#none" > 仙草冻 1￥  </a>
							</div>
							<div class="item"  data-value="椰果 "  data-price="1" >
								<b></b>
								<a href="#none" > 椰果 1￥    </a>
							</div>
							<div class="item"  data-value="珍珠 "  data-price="1" >
								<b></b>
								<a href="#none" > 珍珠 1￥   </a>
							</div>
						</div>
					</div>
					<div style="clear: both;"></div>
				</dl>

               <dl class="dt-ifm-box3" style="margin-top: 16px;">
					<dt>温度</dt>

					<div id="choose-attr-3" class="li p-choose" >
						<div class="dd">
							<div class="item  selected"  data-value="正常冰"  >
								<b></b>
								<a href="#none" > 正常冰  </a>
							</div>
							<div class="item"  data-value="少冰" >
								<b></b>
								<a href="#none" > 少冰   </a>
							</div>
							<div class="item" data-value="热 "  >
								<b></b>
								<a href="#none" > 热    </a>
							</div>
						</div>
					</div>
					<div style="clear: both;"></div>
				</dl>
				
				
				
				  <dl class="dt-ifm-box3" style="margin-top: 16px;">
					<dt>糖度</dt>
                    
					<div id="choose-attr-4" class="li p-choose" >
						<div class="dd">
							<div class="item  selected"  data-value="正常糖" >
								<b></b>
								<a href="#none" > 正常糖  </a>
							</div>
							<div class="item"  data-value="少糖" >
								<b></b>
								<a href="#none" > 少糖    </a>
							</div>
							<div class="item"  data-value="无糖">
								<b></b>
								<a href="#none" > 无糖    </a>
							</div>
						</div>
					</div>
					<div style="clear: both;"></div>
				</dl>
				
				






				<dl class="dt-ifm-box3" style="margin-top: 16px;">
					<dt>数量</dt>
					<dd>
						<a class="box3-left" id="sla" style="cursor: pointer;" numssubtractview="${goods.id}" data-price="${goods.origprice}">-</a>
						<input type="text" name="nums" id="nums" value="1" oninput="value=value.replace(/[^\d]/g,'')">
						<a class="box3-right" id="slj" style="cursor: pointer;" numsaddview="${goods.id}" data-price="${goods.origprice}">+</a>
					</dd>
					<div style="clear: both;"></div>
				</dl>
				<div class="dt-ifm-box4">
					<button  onclick="addcar()" class="btn1">加入购物车</button>

				</div>
			</div>

			<div class="dt-if1-r f-r"></div>
			<div style="clear: both;"></div>
		</div>
		<input type="hidden" name="lx" id="lx" value="奶茶"/>
		<input type="hidden" name="bx" id="bx" value="中杯"/>
		<input type="hidden" name="jl" id="jl"/>
		<input type="hidden" name="wd" id="wd" value="正常冰"/>
		<input type="hidden" name="td" id="td" value="正常糖"/>
		<input type="hidden" name="dprice" id="dprice" value="${goods.origprice}"/>
		<input type="hidden" name="goodsid" id="goodsid" value="${goods.id}"/>
</form>
		<div class="deta-info2">

			<div class="dt-if2-r f-r" style="width: 100%">
				<ul class="if2-tit2" style="width: 100%">
					<li class="current" com-det="dt1">
						<a href="JavaScript:;">产品信息</a>
					</li>
				 <li com-det="dt2"><a href="JavaScript:;">商品评论 </a></li>
					<div style="clear: both;"></div>
				</ul>
				<div style="border: 1px solid #DBDBDB; padding-left: 10px; padding-top: 10px;" com-det-show="dt1">${goods.gooddes}</div>
			  <div style="display:none;" com-det-show="dt2">
                	 
                	<div class="if2-r-box3">
                      <c:forEach items="${plist}" var="pinfo" varStatus="status">
                    <dl>
                        <dd>
                           <div>
                              <div style="float: left"><a href="#">${pinfo.userinfoVO.uname}</a></div>
                              <div>
                              <div style="margin-top:5px;" id="df${status.index}"></div>
					 
						<script type="text/javascript">
							var df = '#df${status.index}';
							$(df).raty({
								score : ${pinfo.fs},readOnly:true
							});
						</script>
                              </div>
                           </div>
                        	
                        	
                        	
                            <p class="b3-p1">${pinfo.plnr}</p>
                            <p class="b3-p2">${pinfo.plsj}</p>
                            <div style="clear:both;"></div>
                            
                        </dd>
            			<div style="clear:both;"></div>
                    </dl>
                    </c:forEach>
                    
                    
                    
                </div>
                </div>
              
            </div>
            <div style="clear:both;"></div>
        </div>
    </div>
   




	<!-- 底部版权信息 -->
	<jsp:include page="/qiantai/common/footer.jsp"></jsp:include>
</body>
<script type="text/javascript">
	$(document).ready(function() {

		var errinfo = $('#errinfo').val();
		if (errinfo) {
			alert(errinfo);
			$('#errinfo').val('');
		}
		
		
		 
		$("#choose-attr-0").children(".dd").children(".item").click(function(){
			var value = $(this).data('value');
			var price = $(this).data('price');
			 $("#choose-attr-0").children(".dd").children(".item").each(function(){
				   $(this).attr("class","item")
			 });
			  $(this).attr("class","item selected")
			  
			  $("#lx").val(value);
		});
		
		
		
		$("#choose-attr-1").children(".dd").children(".item").click(function(){
			var value = $(this).data('value');
			var price = $(this).data('price');
			 $("#choose-attr-1").children(".dd").children(".item").each(function(){
				   $(this).attr("class","item")
			 });
			  $(this).attr("class","item selected")
			  
			  var gprice = $("#choose-attr-2").children(".dd").children(".selected").data('price');
				 if(!gprice){
					 gprice = 0;
				 }
				 var tprice = parseInt(price) + parseInt(gprice);
			  
			  $("#sprice").text("¥" + tprice)
			  $("#bx").val(value);
			  $("#dprice").val(tprice)
		});
		
		
		$("#choose-attr-2").children(".dd").children(".item").click(function(){
			 
			var value = $(this).data('value');
			var price = $(this).data('price');
			var flag = false;
			 if($(this).hasClass("selected")){
				 flag = true;
			 } 
			 $("#choose-attr-2").children(".dd").children(".item").each(function(){
				   $(this).attr("class","item")
			 });
			 var bprice = $("#choose-attr-1").children(".dd").children(".selected").data('price');
			 
			 if(flag){
				 $(this).attr("class","item")
			 }else{
				 $(this).attr("class","item selected")
			 }
			 var gprice = $("#choose-attr-2").children(".dd").children(".selected").data('price');
			 if(!gprice){
				 gprice = 0;
			 }
			 var tprice = parseInt(bprice) + parseInt(gprice);
			  $("#sprice").text("¥" + tprice)
			  $("#jl").val(value);
			  $("#dprice").val(tprice)
			  
			 
			  
		});
		
		
		$("#choose-attr-3").children(".dd").children(".item").click(function(){
			var value = $(this).data('value');
			var price = $(this).data('price');
			 $("#choose-attr-3").children(".dd").children(".item").each(function(){
				   $(this).attr("class","item")
			 });
			  $(this).attr("class","item selected")
			  $("#wd").val(value);
		});
		
		
		$("#choose-attr-4").children(".dd").children(".item").click(function(){
			var value = $(this).data('value');
			var price = $(this).data('price');
			 $("#choose-attr-4").children(".dd").children(".item").each(function(){
				   $(this).attr("class","item")
			 });
			  $(this).attr("class","item selected")
			  $("#td").val(value);
		});
		
		
		
	});
	
	function addcar(){
 
		var nums = $(this).data("nums");
		if(nums==-1){ //详情页面加入购物车
			nums = $('#nums').val();
		}
		document.forms[0].submit();
	}
 
</script>
</html>
