<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,br.com.nexen.florestal.model.detalhe.*, java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<xfweb:template>
<html>
<head>
	<title></title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/AproveitamentoLenhosoPequenoVolume/js/aproveitamentoLenhosoPequenoVolume.jsp?ModId=${param.ModId}"></script>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0"
				cellpadding="3" align="center">
				<tr>
					<td><!-- CABEÇALHO LISTAGEM -->
					<table id=ListHeader border="0" cellspacing="0" cellpadding="0"
						width="60%" align="center">
						<tr>
							<td width="36%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Espécie" />
							</xfweb:xfaces></td>
							<td width="17%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Volume Exploravel" />
							</xfweb:xfaces></td>
							<td width="7%"nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Remover" />
							</xfweb:xfaces></td>
						</tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM --> <c:if
						test="${essencias!=null and not empty essencias}">
						<!-- REGISTROS -->
						<table class="List" width="60%" border="0" cellspacing="0"
							cellpadding="0" align="center">
							<c:forEach items="${essencias}" var="item">
								<tr class="line" height="20">
									<c:set var="totalEspecie" value="${item.volumeExploravel}"/>   
									<td width="36%">${item.essencia.nome}</td>
									<td width="17%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.volumeExploravel}" /></td>
									<td width="7%" nowrap align="center" 
										onclick="removeEssencia(${item.essencia.pkEssencia});">&nbsp;<img
										src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif" /></td>
								</tr>
								<tr>
									<td height="1" colspan="3" width="60%" class="separatorLine" align="center"></td>
								</tr>
								<c:set var="totalGeral" value="${totalGeral + totalEspecie}"/>   
							</c:forEach>
							<table width="100%" border="0" cellspacing="0"	cellpadding="0">
								<tr>
									<td width="40%" align="center" nowrap><strong>Total Geral (m3) = <fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${totalGeral}"/></strong></td>
								</tr>
							</table>
						</table>
						<!-- / REGISTROS -->
					</c:if> <c:if test="${empty essencias}">
						<!-- SEM REGISTRO -->
						<table border=0 cellpadding=0 cellspacing=0 width=100%>
							<tr>
								<td align="center" height="50" width="100%">N&atilde;o
								existem Espécies associadas.</td>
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