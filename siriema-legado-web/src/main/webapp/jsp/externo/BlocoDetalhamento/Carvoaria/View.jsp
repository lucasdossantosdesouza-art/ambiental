<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<link rel="stylesheet" href="http://code.jquery.com/ui/1.10.3/themes/smoothness/jquery-ui.css" />
<script src="http://code.jquery.com/jquery-1.9.1.js"></script>
<script src="http://code.jquery.com/ui/1.10.3/jquery-ui.js"></script>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/js/carvoaria.jsp?ModId=${ModId}"></script>
<c:choose>
	<c:when test="${!empty detalhe.Carvoaria}">

<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

<tr>
	<td colspan="6">
	<xfweb:xfaces name="section.header">
		<xfweb:attribute name="title" value="Carvoaria" />
	</xfweb:xfaces>
	</td>

</tr>
<tr><td colspan="6">&nbsp;</td></tr>
<tr>
	<td width="1%" nowrap>
	<div align="left">Área Total (ha):&nbsp;</div>
	</td>
	<td width="10%">&nbsp;<strong><fmt:formatNumber
				type="number" minFractionDigits="4" maxFractionDigits="4"
				value="${detalhe.Carvoaria.areaCarvoaria}" /></strong></td>
</tr>
<tr><td colspan="6">&nbsp;</td></tr>
<tr>
	<td colspan="6">
	<xfweb:xfaces name="section.header">
		<xfweb:attribute name="title" value="Baterias de Forno" />
	</xfweb:xfaces>
	</td>

</tr>
<tr>
	<td colspan="6">

<iframe width="100%" id="iframeTipoForno" frameborder="0"
	src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/ViewDefaultBateria.jsp?random=${random}"></iframe>

	</td>

</tr>


<tr>
	<td colspan="6">
	<table class="tabshadow" width="100%" border="0" cellspacing="0"
		cellpadding="0" align="center">
		<tr>
			<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
				height="4"></td>--%>
		</tr>
	</table>
	</td>
</tr>
</c:when>
	<c:otherwise>
		<tr>
			<td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
<script language="JavaScript">
	xFWeb.Tab('tabAbaTipoForno','tabDados',1);
</script>

<!-- / TABs -->
</table>