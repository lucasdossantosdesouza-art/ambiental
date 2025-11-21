<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>

<style>
 .divMensagem{
		padding:12px;
		margin: 4px 0;
		background-color: #CDD9F7;
	    border: 1px solid #3c6ffa;
	    font-weight: bold;
	 }
</style>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/js/carvoaria.jsp?ModId=${ModId}"></script>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

<tr>  
	<td colspan="2" >
		<div class="divMensagem" align="left" id="divMensagem" >Uma bateria de fornos é um agrupamento de fornos em um determinado local. Toda carvoaria é composta de ao menos uma bateria, podendo conter várias baterias a depender do projeto técnico da mesma.</div>
	</td>
</tr>
<tr>  
	<td colspan="2" >&nbsp;
	</td>
</tr>
<tr>
	<td colspan="6">
	<xfweb:xfaces name="section.header">
		<xfweb:attribute name="title" value="Carvoaria" />
	</xfweb:xfaces>
	</td>

</tr>

<fmt:formatNumber var="areaCarvoaria" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Carvoaria.areaCarvoaria}"></fmt:formatNumber>
<tr>
	<td width="1%" nowrap>
	<div align="left">Área Total (ha):&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field name="Carvoaria_areaCarvoaria"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe a área total da carvoaria" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaCarvoaria}" />
	</xfweb:field></td>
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
	<td>&nbsp;</td>
	<td>&nbsp;
	<div align="center">
	<table width="50%" border="0">
		<tr>
			<td width="20%"><xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnNovaBateriaForno" />
				<xfweb:attribute name="caption" value="Adicionar Bateria de Forno" />
				<xfweb:attribute name="description" value="Adicionar Bateria de Forno" />
				<xfweb:attribute name="icon"  value="icon_save.svg" />
				<xfweb:attribute name="action" value="adicionaBateriaForno()" />
			</xfweb:xfaces></td>			
		</tr>
	</table>
	</div>
	</td>
</tr>
<tr>
	<td colspan="6">

<iframe width="100%" id="iframeTipoForno" frameborder="0"
	src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/DefaultBateria.jsp?random=${random}"></iframe>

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
<script language="JavaScript">
	xFWeb.Tab('tabAbaTipoForno','tabDados',1);
</script>

<!-- / TABs -->
</table>