<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ page
	import="java.util.*,br.com.nexen.florestal.model.*,br.com.nexen.florestal.model.detalhe.*,java.util.Date,java.util.Calendar,org.apache.commons.lang.*"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<xfweb:template>
	<html>
	<head>
	<title></title>
	<style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
	<xfweb:xfaces name="template.head" />
	</head>
	<script language="javascript"
		src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/js/carvoaria.jsp?ModId=${param.ModId}"></script>
	<c:if test="${not empty param.nome }">
		<c:set var="fontes" value="${sessionScope.baterias[param.nome].carvoariaFontesMateriaPrimaCarvoaria }" />
	</c:if>
	<c:if test="${empty param.nome }">
		<c:set var="fontes" value="${fontesMateriaPrima }" />
	</c:if>
		
	<body bgcolor="#FFFFFF" text="#000000"

		leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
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
							<td width="92%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Fonte de Materia Prima" />
							</xfweb:xfaces></td>
							<c:if test="${empty param.nome }">
							<td width="8%" nowrap><xfweb:xfaces name="grid.header">
								<xfweb:attribute name="caption" value="Remover" />
							</xfweb:xfaces></td>
							</c:if>
						</tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM --> <c:if
						test="${not empty fontes}">
						<!-- REGISTROS -->
						<table class="List" width="100%" border="0" cellspacing="0"
							cellpadding="0">
							<c:if test="${not empty param.nome }">
								<c:forEach items="${fontes}" var="item">
									<tr class="line" height="20">
										<td width="100%">${item.fonteMateriaPrimaCarvoaria.nome}</td>
									</tr>
									<tr>
										<td height="1" colspan="2" width="100%" class="separatorLine"></td>
									</tr>
								</c:forEach>
							</c:if>
							<c:if test="${empty param.nome }">
								<c:forEach items="${fontes}" var="item">
									<tr class="line" height="20">
										<td width="92%">${item.fonteMateriaPrimaCarvoaria.nome}</td>
											<td width="8%" nowrap
												onclick="removeFonteMateriaPrima(${item.fonteMateriaPrimaCarvoaria.pkFonteMateriaPrimaCarvoaria});"
												align="center">&nbsp;<img
												src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif" /></td>
									</tr>
									<tr>
										<td height="1" colspan="2" width="100%" class="separatorLine"></td>
									</tr>
								</c:forEach>
							</c:if>
						</table>
						<!-- / REGISTROS -->
					</c:if> <c:if test="${empty fontes}">
						<!-- SEM REGISTRO -->
						<table border=0 cellpadding=0 cellspacing=0 width=100%>
							<tr>
								<td align="center" height="50" width="100%">N&atilde;o
								existem fontes de materia prima associadas.</td>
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