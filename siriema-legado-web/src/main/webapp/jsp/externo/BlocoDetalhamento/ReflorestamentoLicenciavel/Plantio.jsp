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

<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ReflorestamentoLicenciavel/js/reflorestamentoLicenciavel.jsp?ModId=${param.ModId}"></script>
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
							<td width="19%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Espécie" />
							</xfweb:xfaces></td>
							<td width="12%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Área Plantio" />
							</xfweb:xfaces></td>
							<td width="10%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Muda/ha" />
							</xfweb:xfaces></td>
							<td width="6%"><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="C.Corte" />
							</xfweb:xfaces></td>
							<td width="12%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Sistema Silv." />
							</xfweb:xfaces></td>
							<td width="7%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Semente" />
							</xfweb:xfaces></td>
							<td width="21%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Clone" />
							</xfweb:xfaces></td>
							<td width="7%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Remover" />
							</xfweb:xfaces></td>
						</tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM --> <c:if
						test="${essenciasPlantio!=null and not empty essenciasPlantio}">
						<!-- REGISTROS -->
						<table class="List" width="100%" border="0" cellspacing="0"
							cellpadding="0">
							<c:forEach items="${essenciasPlantio}" var="item">
								<tr class="line" height="20">
									<c:set var="totalAreaPlantio" value="${item.areaEfetivoPlantio}"/>   
									<c:set var="totalMudasHa" value="${item.numeroMudaHectare}"/>   
									<td width="19%">${item.especieFlorestal.nomeCientifico}</td>
									<td width="12%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${item.areaEfetivoPlantio}" /></td>
									<td width="10%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${item.numeroMudaHectare}" /></td>
									<td width="6%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="0" minFractionDigits="0" value="${item.cicloCorte}" /></td>
									<c:if test="${item.sistemaSilvicultural == 'MONOCULTURA'}">
										<td width="12%" align="center" nowrap>&nbsp;monocultura</td>
									</c:if>
									<c:if test="${item.sistemaSilvicultural == 'SILVIPASTORIL'}">
										<td width="12%" align="center" nowrap>&nbsp;silvipastoril</td>
									</c:if>
									<c:if test="${item.sistemaSilvicultural == 'AGROSILVIPASTORIL'}">
										<td width="12%" align="center" nowrap>&nbsp;agrosilvipastoril</td>
									</c:if>
									<c:if test="${item.semente == 0}">
										<td width="7%" align="center" nowrap>Não</td>
									</c:if>
									<c:if test="${item.semente == 1}">
										<td width="7%" align="center" nowrap>Sim</td>
									</c:if>
									<td width="21%" align="center" nowrap>&nbsp;${item.clone}</td>
									<td width="7%" nowrap align="center" 
										onclick="removePlantio(${item.especieFlorestal.pkEssencia});">&nbsp;<img
										src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif" /></td>
								</tr>
								<tr>
									<td height="1" colspan="8" width="100%" class="separatorLine"></td>
								</tr>
								<c:set var="totalGeralAreaPlantio" value="${totalGeralAreaPlantio + totalAreaPlantio}"/>   
								<c:set var="totalGeralMudasHa" value="${totalGeralMudasHa + totalMudasHa}"/>   
							</c:forEach>
							<table width="100%" border="0" cellspacing="0"	cellpadding="0">
								<tr>
									<td width="15%" align="left" nowrap><strong>Total Área Efet.Plantio (ha) = <fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${totalGeralAreaPlantio}"/></strong></td>
									<td width="30%" align="right" nowrap><strong>Total Mudas/ha = <fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${totalGeralMudasHa}"/></strong></td>
								</tr>
							</table>
						</table>
						<!-- / REGISTROS -->
					</c:if> <c:if test="${empty essenciasPlantio}">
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