<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*, java.util.HashMap" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>

<fmt:formatNumber var="areaReservaLegal" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tcuc.areaReservaLegal}"/>
<fmt:formatNumber var="areaInexistenteReservaLegal" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tcuc.areaInexistenteReservaLegal}"/>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

<tr>
	<td colspan="2" nowrap="nowrap"><h3>Termo de Compensação em UC - TCUC</h3></td>
</tr>

<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcuc_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.Tcuc.distanciaImasul}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Área Existente para Reserva Legal (ha):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcuc_areaReservaLegal" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Área que será Averbada para Constituição da Reserva Legal(ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaReservaLegal}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Área Inexistente da Reserva Legal (ha):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcuc_areaInexistenteReservaLegal" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Área Necessária para Complementar o Percentual Mínimo para Constituição da Reserva Legal(ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaInexistenteReservaLegal}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">UC Beneficiada pela Doação de Área Equivalente:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcuc_uc" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Nome da Unidade de Conservação que foi Beneficiada pela Doação de Área" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="80" />
		<xfweb:attribute name="value" value="${detalhe.Tcuc.uc}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Matrícula da Doação:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcuc_ucMatricula" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Número da Matrícula de Doação à Unidade de Conservação que foi Beneficiada" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="25" />
		<xfweb:attribute name="size" value="25" />
		<xfweb:attribute name="value" value="${detalhe.Tcuc.ucMatricula}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Folha:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcuc_ucFolha" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Número da Folha da Matrícula de Doação à Unidade de Conservação que foi Beneficiada" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="15" />
		<xfweb:attribute name="size" value="15" />
		<xfweb:attribute name="value" value="${detalhe.Tcuc.ucFolha}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Livro:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcuc_ucLivro" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Número do Livro da Matrícula de Doação à Unidade de Conservação que foi Beneficiada" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="15" />
		<xfweb:attribute name="size" value="15" />
		<xfweb:attribute name="value" value="${detalhe.Tcuc.ucLivro}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Comarca:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcuc_ucComarca" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Município da Comarca da Matrícula de Doação à Unidade de Conservação que foi Beneficiada" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="50" />
		<xfweb:attribute name="size" value="50" />
		<xfweb:attribute name="value" value="${detalhe.Tcuc.ucComarca}" />
	</xfweb:field></td>
</tr>
<tr>
	<td colspan="2"><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /></td>
</tr>
</table>