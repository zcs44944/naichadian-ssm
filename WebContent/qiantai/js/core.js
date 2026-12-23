$(function() {
     
	
     /**
      * 用户修改个人资料
      */
	 $("#uinfoEditBtn").click(function(event) {
		 $('#uinfoForm').submit();
	});
	
	/**
	  *  加入购物车
	 */
	$("[addcart]").click(function(event) {
		var goodsid = $(this).attr("addcart");
		var nums = $(this).data("nums");
		if(nums==-1){ //详情页面加入购物车
			nums = $('#nums').val();
		}
		var url = $('#contextPath').val() + "/cartitem_add.action?goodsid=" + goodsid + "&nums=" + nums;
		$(location).attr('href',url);
	});
	
	/**
	  * 增加购物车商品数量
	 */
	$("[numsadd]").click(function(event) {
		var goodsid = $(this).attr("numsadd");
		var price = $(this).data("price");
		var tspan = $(this).data("tspan");
		var numsText = $(this).prev();
		var nums = parseInt(numsText.val()) + 1;
		numsText.val(nums);
		var total = (price * nums).toFixed(1);
		var url = $('#contextPath').val() + "/cartitem_modifynums.action";
		$.post(url, { goodsid: goodsid, nums:nums},
		   function(data){
		      $('#'+tspan).text(total);
		      $('#total').text(data);
		   }
		);
			
			
		
	});
	
     /**
	  * 减少购物车商品数量
	 */
	$("[numssubtract]").click(function(event) {
		var goodsid = $(this).attr("numssubtract");
		var price = $(this).data("price");
		var tspan = $(this).data("tspan");
		var numsText = $(this).next();
		var nums = parseInt(numsText.val()) - 1;
		if(nums>=1){
			numsText.val(nums);
			var total = (price * nums).toFixed(1);
			var url = $('#contextPath').val() + "/cartitem_modifynums.action";
			$.post(url, { goodsid: goodsid, nums:nums},
			   function(data){
				  $('#'+tspan).text(total);
				  $('#total').text(data);
			   }
			);
		}
	});
	
	/**
	 * 选中或取消购物车中的商品
	 */
	$("[checkcart]").click(function(event) {
		var goodsid = $(this).attr("checkcart");
		var checked = 0;
		if($(this).is(':checked')){
			checked = 1; //选中
			var allchecked = true; //商品列表是否所有的都选中
			 $("[checkcart]").each(function(){
				  if(!$(this).is(':checked')){
					  allchecked = false;
					  return false;
				  }
			 });
			 if(allchecked){  //如果列表中的都选中了
				//如果全选没有选中则选中全选
				if(!$("#allchecked").is(':checked')){
					$("#allchecked").prop('checked',true);
				}
			 }else{
				//如果全选选中则取消全选
				if($("#allchecked").is(':checked')){
					$("#allchecked").prop('checked',false);
				}
			 }
			 
		}else{
			//如果全选选中则取消全选
			if($("#allchecked").is(':checked')){
				$("#allchecked").prop('checked',false);
			}
		}
		var url = $('#contextPath').val() + "/cartitem_checked.action";
		$.post(url, { goodsid: goodsid, checked:checked},
		   function(data){
			  $('#total').text(data);
		   }
		);
	});
	 
	/**
	 * 购物车全选
	 */
	$("#allchecked").click(function(event) {
		var item = $("[checkcart]");
		var checked = 1;
		if($(this).is(':checked')){
			checked = 1;
			item.prop('checked',true);
		}else{
			checked = 0;
			item.prop('checked',false);
		}
		
		var url = $('#contextPath').val() + "/cartitem_allchecked.action";
		$.post(url, {checked:checked},
		   function(data){
			  $('#total').text(data);
		   }
		);
		
		 
	});
	
	/**
	 * 删除购物车中商品 
	 */
	$("[delitem]").click(function(event) {
		var item = $(this);
		var cartid = $(this).attr("delitem");
		var url = $('#contextPath').val() + "/cartitem_del.action";
		$.post(url, {cartid:cartid},
		   function(data){
			  item.parents("[name='cartitem']").remove();
			  $('#total').text(data);
		   }
		);
	});
	
	/**
	 * 清空购物车 
	 */
	$("#clearCart").click(function(event) {
		var url = $('#contextPath').val() + "/cartitem_clear.action";
		$.post(url, 
		   function(data){
			  $('[name="cart"]').remove();
			  $('#total').text(data);
			  $("#allchecked").prop('checked',false);
		   }
		);
	});
	
	
	
	var index;
	/**
	 * 打开添加新地址
	 */
	$('#addAddress').click(function(){
		var from = $(this).data("from");
		var url = $('#contextPath').val() + "/qiantai/addaddress.jsp";
		if("submitorder" == from){ //在结算页面新增地址
			url = url + "?from=submitorder";
		}
		
		index = layer.open({
         type: 2,
         title: '添加收货地址',
         maxmin: false,
         resize:false,
         shadeClose: true, //点击遮罩关闭层
         area : ['600px' , '450px'],
         content: url
       });
	});
	
	
	/**
	 * 新增收货地址
	 */
	$("#addaddressForm").validate({
		submitHandler : function(form) {//验证通过后的执行方法
			layer.close(index);
			form.submit();
		},
		rules : {
			uname : {
				required : true
			},
			address : {
				required : true
			},
			tel : {
				required : true,
				telphone : true
			}
		},
		messages : {
			uname : {
				required : '收货人不能为空'
			},
			address : {
				required : '&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;收货地址不能为空'
			},
			tel : {
				required : '联系电话不能为空',
				telphone : '联系电话格式错误'
			}
		}
	});
	
   /**
	 * 删除地址
	 */
	$("[deladdress]").click(function(event) {
		var id = $(this).attr("deladdress");
		var url = $('#contextPath').val() + "/addressinfo_delete.action?id=" + id;
		layer.confirm('确认删除吗？', {
			        title:'操作提示',
					btn : ['确定', '取消']
						// 按钮
					}, function() {
		             window.location.href = url;
				}, function() {
					 
	    });
	});
	
	
	/**
	 * 跳转到修改界面
	 */
	$("[modifyaddress]").click(function(event) {
		var id = $(this).attr("modifyaddress");
		var url = $('#contextPath').val() + "/addressinfo_toUpdate.action?id=" + id;
		index = layer.open({
         type: 2,
         title: '修改收货地址',
         maxmin: false,
         resize:false,
         shadeClose: true, //点击遮罩关闭层
         area : ['600px' , '450px'],
         content: url
       });
	});
	
	/**
	 * 修改收货地址
	 */
	$("#updateaddressForm").validate({
		submitHandler : function(form) {//验证通过后的执行方法
			layer.close(index);
			form.submit();
		},
		rules : {
			uname : {
				required : true
			},
			address : {
				required : true
			},
			tel : {
				required : true,
				telphone : true
			}
		},
		messages : {
			uname : {
				required : '收货人不能为空'
			},
			address : {
				required : '&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;收货地址不能为空'
			},
			tel : {
				required : '联系电话不能为空',
				telphone : '联系电话格式错误'
			}
		}
	});
	
	
	/**
	 * 设置为默认地址
	 */
	$("[setdefault]").click(function(event) {
		var id = $(this).attr("setdefault");
		var url = $('#contextPath').val() + "/addressinfo_default.action?id=" + id;
	    window.location.href = url; 
	});
	
	
	
	
	
	/**
	  * 增加商品数量  详情页面
	 */
	$("[numsaddview]").click(function(event) {
		var goodsid = $(this).attr("numsadd");
		var price = $(this).data("price");
		var numsText = $(this).prev();
		var nums = parseInt(numsText.val()) + 1;
		numsText.val(nums);
	});
	
     /**
	  * 减少商品数量 详情页面
	 */
	$("[numssubtractview]").click(function(event) {
		var goodsid = $(this).attr("numssubtract");
		var price = $(this).data("price");
		var numsText = $(this).next();
		var nums = parseInt(numsText.val()) - 1;
		if(nums>=1){
			numsText.val(nums);
		}
	});
	
	/**
	 * 结算
	 */
	$("#jiesuan").click(function(event) {
		 var nums = 0;
		 $("[checkcart]").each(function(){
			  if($(this).is(':checked')){
				 nums = nums + 1;
			  }
		});
		if(nums==0){
			layer.msg("请至少选择一个商品哟");
		}else{
			var url = $('#contextPath').val() + "/index_jiesuan.action";
			window.location.href = url;
		}
	});
	
	/**
	 * 结算
	 */
	$("#submitorder").click(function(event) {
		 var citem = $(".pay-dz .current");
		 if(citem.length==0){
		 	layer.msg('请先选择收货地址');
		 }else{
		 	var url = $('#contextPath').val() + "/index_checkkucun.action";
		 	$.post(url, 
			      function(data){
				      if(data=='true'){
				      		var aid = citem.data("ainfoid");
						 	var paytype = $("input[name='paytype']:checked").val();
						 	var url = $('#contextPath').val() + "/index_submitorder.action?aid="+aid + "&paytype="+paytype;
						    window.location.href = url;
				      }else{
				      	   layer.msg('订单商品库存不足');
				      }
				   }
			);
		 
		 }
	  
	});
	
	/**
	 * 查看订单明细
	 */
	$('[oitems]').click(function(){
		var oid = $(this).attr("oitems");
		var url = $('#contextPath').val() + "/index_orderitemlist.action?oid=" + oid;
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
	 * 跳转到支付界面
	 */
	$("[topay]").click(function(event) {
		var oid = $(this).attr("topay");
	 	var url = $('#contextPath').val() + "/index_topay.action?oid="+oid;
	    window.location.href = url;
	});
	
	/**
	 * 完成支付
	 */
	$("#completePay").click(function(event) {
		var oid = $("#completePay").data("oid");
	 	var url = $('#contextPath').val() + "/index_pay.action?oid="+oid;
	    window.location.href = url;
	});
	
	/**
	* 物流信息
	*/
	$('[wuliu]').click(function(){
		var oid = $(this).attr("wuliu");
		var url = $('#contextPath').val() + "/orderinfo_wuliu.action?oid=" + oid;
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
	
	
	/**
	* 确认收货
	*/
	$('[shouhuo]').click(function(){
		var oid = $(this).attr("shouhuo");
		var url = $('#contextPath').val() + "/index_shouhuo.action?oid=" + oid;
		window.location.href = url; 
	});
	
	/**
	* 删除订单
	*/
	$('[delorder]').click(function(){
		var oid = $(this).attr("delorder");
		var url = $('#contextPath').val() + "/index_orderdelete.action?oid=" + oid;
		window.location.href = url; 
	});
	
	

	/**
	* 跳转到评价页面
	*/
	$('[pingjia]').click(function(){
		var oid = $(this).attr("pingjia");
		var url = $('#contextPath').val() + "/orderinfo_topingjia.action?oid=" + oid;
		index = layer.open({
		   type: 2,
		   title: '评价',
		   maxmin: false,
		   resize:false,
		   shadeClose: true, //点击遮罩关闭层
		   area : ['700px' , '550px'],
		   content: url
	   });
	});
 
	
});

 