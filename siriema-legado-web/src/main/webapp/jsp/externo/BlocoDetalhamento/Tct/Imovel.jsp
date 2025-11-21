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
	<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
	<xfweb:xfaces name="template.head"/>
</head>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Tct/js/tct.jsp?ModId=${param.ModId}"></script>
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
							<td width="40%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Proprietário" />
							</xfweb:xfaces></td>
							<td width="41%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Imóvel" />
							</xfweb:xfaces></td>
							<td width="12%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Cotas" />
							</xfweb:xfaces></td>
							<td width="7%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Remover" />
							</xfweb:xfaces></td>
						</tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM -->
   					<c:if test="${imoveis!=null and not empty imoveis}">
						<!-- REGISTROS -->
						<table class="List" width="100%" border="0" cellspacing="0"
							cellpadding="0">
							<c:forEach items="${imoveis}" var="item">
								<tr class="line" height="20">
									<td width="40%">${item.imovel.pessoa.nomePessoa}</td>
									<td width="41%">${item.imovel.nome}</td>
									<td width="12%"><fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${item.cotas}"/></td>
									<td width="7%" nowrap align="center" 
										onclick="removeTctImovelBeneficiado(${item.imovel.pkImovel});">&nbsp;<img
										src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif" /></td>
								</tr>
								<tr>
									<td height="1" colspan="3" width="100%" class="separatorLine"></td>
								</tr>
							</c:forEach>
						</table>
						<!-- / REGISTROS -->
					</c:if> <c:if test="${empty imoveis}">
						<!-- SEM REGISTRO -->
						<table border=0 cellpadding=0 cellspacing=0 width=100%>
							<tr>
								<td align="center" height="50" width="100%">N&atilde;o
								existem Imovéis Beneficiados.</td>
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