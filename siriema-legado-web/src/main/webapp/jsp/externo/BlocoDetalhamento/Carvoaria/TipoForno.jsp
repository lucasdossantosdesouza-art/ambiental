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
	<c:if test="${not empty param.nome }">
		<c:set var="fornos" value="${sessionScope.baterias[param.nome].carvoariaTiposFornos }" />
	</c:if>
	<c:if test="${empty param.nome }">
		<c:set var="fornos" value="${tipoFornos }" />
	</c:if>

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
							<td width="11%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Tipo de Forno" />
							</xfweb:xfaces></td>
							<td width="12%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Qtde. de Fornos" />
							</xfweb:xfaces></td>
							<td width="13%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="&Aacute;rea do Forno(m2)" />
							</xfweb:xfaces></td>
							<td width="13%"><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Prod. por Forno(mdc)" />
							</xfweb:xfaces></td>
							<td width="12%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="N. Fornadas/mês" />
							</xfweb:xfaces></td>
							<td width="7%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="mdc/mês" />
							</xfweb:xfaces></td>
							<td width="6%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="mdc/ano" />
							</xfweb:xfaces></td>
							<c:if test="${empty param.nome }">	
								<td width="6%" nowrap><xfweb:xfaces name="grid.header">
									<xfweb:attribute name="caption" value="Remover" />
								</xfweb:xfaces></td>
							</c:if>
						</tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM --> <c:if
						test="${fornos!=null and not empty fornos}">
						<!-- REGISTROS -->
						<table class="List" width="100%" border="0" cellspacing="0"
							cellpadding="0">
							<c:if test="${empty param.nome }">
							<c:forEach items="${fornos}" var="item">
								<tr class="line" height="20">
									<td width="14%">${item.tipoForno.nome}</td>
									<td width="15%" align="center" nowrap>&nbsp;${item.qtdeForno}</td>
									<td width="15%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.areaFornos}" /></td>
									<td width="16%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.producaoForno}" /></td>
									<td width="15%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.qtdeFornada}" /></td>
									<td width="9%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.capacidadeMes}" /></td>
									<td width="8%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.capacidadeAno}" /></td>
									<td width="8%" nowrap align="center" 
										onclick="removeTipoForno(${item.tipoForno.pkTipoForno});">&nbsp;<img
										src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif" /></td>
								</tr>
								<tr>
									<td height="1" colspan="9" width="100%" class="separatorLine"></td>
								</tr>
							</c:forEach>	
							</c:if>	
							<c:if test="${not empty param.nome }">
							<c:forEach items="${fornos}" var="item">
								<tr class="line" height="20">
									<td width="15%">${item.tipoForno.nome}</td>
									<td width="16%" align="center" nowrap>&nbsp;${item.qtdeForno}</td>
									<td width="18%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.areaFornos}" /></td>
									<td width="18%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.producaoForno}" /></td>
									<td width="16%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.qtdeFornada}" /></td>
									<td width="9%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.capacidadeMes}" /></td>
									<td width="10%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.capacidadeAno}" /></td>
										<td width="4%" nowrap align="center" 
											onclick="removeTipoForno(${item.tipoForno.pkTipoForno});">&nbsp;<img
											src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif" /></td>
								</tr>
								<tr>
									<td height="1" colspan="9" width="100%" class="separatorLine"></td>
								</tr>
							</c:forEach>	
							</c:if>	
						</table>
						<!-- / REGISTROS -->
					</c:if> <c:if test="${empty fornos}">
						<!-- SEM REGISTRO -->
						<table border=0 cellpadding=0 cellspacing=0 width=100%>
							<tr>
								<td align="center" height="50" width="100%">N&atilde;o
								existem tipos de forno associadas.</td>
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