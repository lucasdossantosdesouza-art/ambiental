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
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/SupressaoVegetalFaixaServidao/js/supressaoVegetal.jsp?ModId=${param.ModId}"></script>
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
							<td width="20%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Espécie" />
							</xfweb:xfaces></td>
							<td width="10%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Serraria" />
							</xfweb:xfaces></td>
							<td width="13%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Palanques/Mourões" />
							</xfweb:xfaces></td>
							<td width="12%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Postes/Lascas" />
							</xfweb:xfaces></td>
							<td width="13%"><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Esticadores Firmes" />
							</xfweb:xfaces></td>
							<td width="10%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Lenha" />
							</xfweb:xfaces></td>
							<td width="11%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Total (m3)" />
							</xfweb:xfaces></td>
							<td width="7%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Remover" />
							</xfweb:xfaces></td>
						</tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM --> <c:if
						test="${essenciasFaixaServidao!=null and not empty essenciasFaixaServidao}">
						<!-- REGISTROS -->
						<table class="List" width="100%" border="0" cellspacing="0"
							cellpadding="0">
							<c:forEach items="${essenciasFaixaServidao}" var="item">
								<tr class="line" height="20">
									<c:set var="totalEspecie" value="${item.serraria+item.palanquesMouroes+item.postesLascas+item.esticadoresFirmes+item.lenha}"/>   
									<td width="20%">${item.essencia.nome}</td>
									<td width="10%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.serraria}" /></td>
									<td width="13%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.palanquesMouroes}" /></td>
									<td width="12%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.postesLascas}" /></td>
									<td width="13%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.esticadoresFirmes}" /></td>
									<td width="10%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.lenha}" /></td>
									<td width="11%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${totalEspecie}" /></td>
									<td width="7%" nowrap align="center" 
										onclick="removeEssencia(${item.essencia.pkEssencia});">&nbsp;<img
										src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif" /></td>
								</tr>
								<tr>
									<td height="1" colspan="8" width="100%" class="separatorLine"></td>
								</tr>
								<c:set var="totalGeral" value="${totalGeral + totalEspecie}"/>   
							</c:forEach>
							<table width="100%" border="0" cellspacing="0"	cellpadding="0">
								<tr>
									<td width="30%" align="left" nowrap><strong>Total Geral (m3) = <fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${totalGeral}"/></strong></td>
								</tr>
							</table>
						</table>
						<!-- / REGISTROS -->
					</c:if> <c:if test="${empty essenciasFaixaServidao}">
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
