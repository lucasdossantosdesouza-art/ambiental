<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*, java.util.HashMap" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>

<fmt:formatNumber var="areaReservaLegal" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tcp.areaReservaLegal}"/>
<fmt:formatNumber var="areaInexistenteReservaLegal" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tcp.areaInexistenteReservaLegal}"/>
<fmt:formatNumber var="areaPosse" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tcp.areaPosse}"/>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

<tr>
	<td colspan="2" nowrap="nowrap"><h3>Termo de Compromisso de Possuídor - TCP</h3></td>
</tr>

<tr>
	<td width="16%" nowrap><div align="right">Área Total da Posse (ha):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcp_areaPosse" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Área Total da Posse do Imóvel(ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaPosse}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcp_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.Tcp.distanciaImasul}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Área Existente para Reserva Legal (ha):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Tcp_areaReservaLegal" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Área que será Averbada para Constituição da Reserva Legal(ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaReservaLegal}" />
	</xfweb:field></td>
</tr>
<xfweb:security type="REQUEST" action="VISUALIZARCAMPOSBLOCODETALHAMENTO" notification="NO">
	<tr>
		<td width="16%" nowrap><div align="right">Tipo Documento da Posse:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Tcp_tipoPosse" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o Tipo de Documento que Comprove a Posse do Imóvel" />
			<xfweb:attribute name="mask" value="TEXT" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="200" />
			<xfweb:attribute name="size" value="90" />
			<xfweb:attribute name="value" value="${detalhe.Tcp.tipoPosse}" />
		</xfweb:field></td>
	</tr>
</xfweb:security>
	<tr>
		<td width="16%" nowrap><div align="right">Área Inexistente da Reserva Legal (ha):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Tcp_areaInexistenteReservaLegal" load="no" type="text">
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
		<td>&nbsp; <xfweb:field name="Tcp_uc" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o Nome da Unidade de Conservação que foi Beneficiada pela Doação de Área" />
			<xfweb:attribute name="mask" value="TEXT" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="80" />
			<xfweb:attribute name="size" value="80" />
			<xfweb:attribute name="value" value="${detalhe.Tcp.uc}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Matrícula da Doação:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Tcp_ucMatricula" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o Número da Matrícula de Doação à Unidade de Conservação que foi Beneficiada" />
			<xfweb:attribute name="mask" value="TEXT" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="25" />
			<xfweb:attribute name="size" value="25" />
			<xfweb:attribute name="value" value="${detalhe.Tcp.ucMatricula}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Folha:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Tcp_ucFolha" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o Número da Folha da Matrícula de Doação à Unidade de Conservação que foi Beneficiada" />
			<xfweb:attribute name="mask" value="TEXT" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="15" />
			<xfweb:attribute name="size" value="15" />
			<xfweb:attribute name="value" value="${detalhe.Tcp.ucFolha}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Livro:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Tcp_ucLivro" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o Número do Livro da Matrícula de Doação à Unidade de Conservação que foi Beneficiada" />
			<xfweb:attribute name="mask" value="TEXT" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="15" />
			<xfweb:attribute name="size" value="15" />
			<xfweb:attribute name="value" value="${detalhe.Tcp.ucLivro}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Comarca:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Tcp_ucComarca" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o Município da Comarca da Matrícula de Doação à Unidade de Conservação que foi Beneficiada" />
			<xfweb:attribute name="mask" value="TEXT" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="50" />
			<xfweb:attribute name="size" value="50" />
			<xfweb:attribute name="value" value="${detalhe.Tcp.ucComarca}" />
		</xfweb:field></td>
	</tr>
<tr>
	<td colspan="2"><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /></td>
</tr>
</table>