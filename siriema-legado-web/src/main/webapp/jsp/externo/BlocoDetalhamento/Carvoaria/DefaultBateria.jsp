<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,br.com.nexen.florestal.model.detalhe.*, java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<xfweb:template>
<html>
<head>
	<title></title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/js/carvoaria.jsp?ModId=${param.ModId}"></script>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0"
				cellpadding="12" align="center">
				<tr>
					<td><!-- CABEÇALHO LISTAGEM -->
					<table id=ListHeader border="0" cellspacing="0" cellpadding="0"
						width="100%">
						<tr>
							<td width="43%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Bateria" />
							</xfweb:xfaces></td>
							<td width="11%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Área (ha)" />
							</xfweb:xfaces></td>
							<td width="6%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Visualizar" />
							</xfweb:xfaces></td>
							<td width="6%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Remover" />
							</xfweb:xfaces></td>
						</tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM -->
					 <c:if test="${baterias!=null and not empty baterias}">
						<!-- REGISTROS -->
						<table class="List" width="100%" border="0" cellspacing="0"
							cellpadding="0">
							<c:forEach items="${baterias}" var="item">
								<tr class="line" height="20">
									<td width="62%">${item.value.nome}</td>
									<td width="22%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${item.value.areaBateria}" /></td>
									<td width="8%" nowrap align="center" 
										onclick="visualizaBateria('${item.value.nome}');">&nbsp;<img
										src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_search.gif" /></td>
									<td width="8%" nowrap align="center" 
										onclick="removeBateriaForno('${item.value.nome}');">&nbsp;<img
										src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif" /></td>
								</tr>
								<tr>
									<td height="1" colspan="9" width="100%" class="separatorLine"></td>
								</tr>
							</c:forEach>	
						</table>
						<!-- / REGISTROS -->
					</c:if> <c:if test="${empty baterias}">
						<!-- SEM REGISTRO -->
						<table border=0 cellpadding=0 cellspacing=0 width=100%>
							<tr>
								<td align="center" height="50" width="100%">N&atilde;o
								existem baterias de fornos associadas.</td>
							</tr>
							<tr>
								<td align="center" height="50" width="100%">&nbsp;</td>
							</tr>
						</table>
						<!-- / SEM REGISTRO -->
					</c:if></td>
				</tr>
			</table>

			</td>

		</tr>
	</table>
</body>
</html>
</xfweb:template>