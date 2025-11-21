<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*, java.util.HashMap" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>

<fmt:formatNumber var="areaReservaLegal" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tctc.areaReservaLegal}"/>
<fmt:formatNumber var="areaInexistenteReservaLegal" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tctc.areaInexistenteReservaLegal}"/>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

<tr>
	<td colspan="2" nowrap="nowrap"><h3>Termo de Compensação por Título de Cotas - TCTC</h3></td>
</tr>

<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tctc_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.Tctc.distanciaImasul}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Área Existente para Reserva Legal (ha):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tctc_areaReservaLegal" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Área que será Utilizada como Parte da Constituição da Reserva Legal(ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaReservaLegal}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Área Inexistente da Reserva Legal (ha):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tctc_areaInexistenteReservaLegal" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Área Necessária para Complementar o Percentual Mínimo para Constituição da Reserva Legal(ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaInexistenteReservaLegal}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Nº do TCT p/Compensação da Res.Legal:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tctc_tct" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Número do Título de Cotas (TCT) que será Utilizado para a Compensação da Inexistência de Área de Reserva Legal" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${detalhe.Tctc.tct}" />
	</xfweb:field></td>
</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Validade (anos*):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Tctc_validade" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a Validade do Título em Anos. Para Título com Validade Perpétua, não preencha esse campo!" />
			<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="2" />
			<xfweb:attribute name="value" value="${detalhe.Tctc.validade}" />
			<xfweb:attribute name="size" value="5" />
			</xfweb:field>
		</td>
	</tr>
	<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
	<tr>
		<td width="16%" nowrap>
		<div align="left"><i><strong>(*) Para Título com Validade Perpétua,</strong></i></div>
		<div align="left"><i><strong>    não preencha o campo VALIDADE!</strong></i></div>
		</td>
	</tr>
<tr>
	<td colspan="2"><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /></td>
</tr>
</table>