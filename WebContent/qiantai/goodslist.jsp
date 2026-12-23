<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://jsptags.com/tags/navigation/pager" prefix="pg"%>
<% String path = request.getContextPath();
   String webpath = path + "/qiantai";
%>
<!DOCTYPE HTML>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>云音韵茶线上奶茶销售管理系统</title>
</head>
<body>
   <!-- 头部菜单 -->
   <jsp:include page="/qiantai/common/header.jsp"></jsp:include>
   <pg:pager url="index_goodscategory.action" items="${itemSize}" maxPageItems="${pageItem}" maxIndexPages="${pageItem}" isOffset="${true}" export="offset,currentPageNumber=pageNumber" scope="request">    
    <pg:param name="cid" value="${cid}"/>
     <pg:param name="qname" value="${qname}"/>
    <div class="zl-info w1200">
          <div class="screening-results w1200">
	    	<div class="results">
	        	<p class="re-p1 f-l">
	            	全部结果：“${qname}” 
	            </p>
	            <div style="clear:both;"></div>
	        </div>
         </div>
	     <div class="sp-con-info">
	           <ul class="sp-info-r m-act beaut">
	                 <c:forEach items="${list}" var="ngoods">
	                    <c:set var="ngoods" value="${ngoods}" scope="request"></c:set>
	                    <jsp:include page="/qiantai/goodsitem.jsp"></jsp:include> 
	                 </c:forEach>
	                <div style="clear:both;"></div>
	            </ul>
	     </div>
    </div>
   
     <pg:index>
			<jsp:include page="/qiantai/common/paging.jsp"></jsp:include>
		</pg:index>
	</pg:pager>
   
   
   <!-- 底部版权信息 -->
   <jsp:include page="/qiantai/common/footer.jsp"></jsp:include> 
</body>
<script type="text/javascript">
$(document).ready(function() {
 
	var errinfo = $('#errinfo').val();
	if(errinfo){
		alert(errinfo);
		$('#errinfo').val('');
	}
});
    
</script>
</html>
