<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*, java.util.HashMap" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>

<fmt:formatNumber var="areaReservaLegal" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tadc.areaReservaLegal}"/>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

<tr>
	<td colspan="2" nowrap="nowrap"><h3>Termo de Averbação Definitiva em Condomínio - TADC</h3></td>
</tr>

<tr>
	<td width="16%" nowrap><div align="right">Área Existente para Reserva Legal (ha):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tadc_areaReservaLegal" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Área que será Averbada para Constituição da Reserva Legal(ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaReservaLegal}" />
	</xfweb:field></td>
</tr>
	<tr>
		<td width="16%" nowrap>
		<div align="right">Número do TAPC (se houver):&nbsp;</div></td>
		<td width="10%">&nbsp; <xfweb:field	name="Tadc_numeroTapc" type="text" load="no">
			<xfweb:attribute name="validationmsg"
				value="Informe o Número do Termo de Averbação Provisória em Condomínio (TAPC) caso esteja Solicitando um TADC para um TAPC já emitido pelo Órgão Ambiental" />
			<xfweb:attribute name="mask" value="TEXT" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="10" />
			<xfweb:attribute name="value" value="${detalhe.Tadc.numeroTapc}" />
			<xfweb:attribute name="size" value="10" />
		</xfweb:field></td>
	</tr>
<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tadc_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.Tadc.distanciaImasul}" />
	</xfweb:field></td>
</tr>
<tr>
	<td colspan="2"><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /></td>
</tr>
</table>