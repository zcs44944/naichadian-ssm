<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib uri="http://jsptags.com/tags/navigation/pager" prefix="pg"%>
<% String path = request.getContextPath();
   String webpath = path + "/qiantai";
%>
<!DOCTYPE HTML>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>云音韵茶线上奶茶销售管理系统</title>

<style type="text/css">
a:link {
	text-decoration: none;
}
</style>
</head>
    <!--div style="text-align: center;" >
        <div class="paging" >
            	<div class="pag-left" style="margin-left: 21%;"  >
                	<a href="#" class="about left-r f-l"><</a>
                    <ul class="left-m f-l">
                    	<li><a href="#">1</a></li>
                        <li class="current"><a href="#">2</a></li>
                        <li><a href="#">3</a></li>
                        <li><a href="#">4</a></li>
                        <li><a href="#">5</a></li>
                        <li><a href="#">6</a></li>
                        <li><a href="#">...</a></li>
                        <li><a href="#">100</a></li>
                        <div style="clear:both;"></div>
                    </ul>
                	<a href="#" class="about left-l f-l">></a>
                    <div style="clear:both;"></div>
                </div>
            </div>
     </div-->
     
     
      <div style="text-align: center;" >
        <div class="paging" >
            	<div class="pag-left" style="margin-left: 21%;"  >
            	<pg:first export="pageUrl">
            	    <c:if test="${pageUrl!=null }">
                	   <a href="${pageUrl}" class="about left-r f-l"><</a>
                	</c:if>
                	<c:if test="${pageUrl==null }">
                	   <a href="#" class="about left-r f-l"><</a>
                	</c:if>
                </pg:first>
                
                
                    <ul class="left-m f-l">
                    
                    
                    <pg:pages>
			<c:choose>
				<c:when test="${currentPageNumber eq pageNumber }">
					 <li class="current"><a href="#">${pageNumber }</a></li>
				</c:when>
				<c:otherwise>

					<li>
						<a href="${pageUrl }">${pageNumber }</a>
					</li>

				</c:otherwise>
			</c:choose>
		</pg:pages>
                    
                   
                        <div style="clear:both;"></div>
                    </ul>
                    
                    
                    <pg:last export="pageUrl">
                        <c:if test="${pageUrl!=null }">
                    	  <a href="${pageUrl}" class="about left-l f-l">></a>
                    	</c:if>
                    	<c:if test="${pageUrl==null }">
                    	  <a href="#" class="about left-l f-l">></a>
                    	</c:if>
                	</pg:last>
                    <div style="clear:both;"></div>
                </div>
            </div>
     </div>
     
     
</html>
