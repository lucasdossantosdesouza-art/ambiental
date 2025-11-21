<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>

<fmt:formatNumber var="areaProjetoReflorestamento" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Ccrf.areaProjetoReflorestamento}"/>
<fmt:formatNumber var="areaVegetacaoRemanescente" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Ccrf.areaVegetacaoRemanescente}"/>
<fmt:formatNumber var="numeroArvoreHectare" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Ccrf.numeroArvoreHectare}"/>
<fmt:formatNumber var="numeroArvoreProjeto" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Ccrf.numeroArvoreProjeto}"/>
<fmt:formatDate var="dataInicioPlantio" value="${detalhe.Ccrf.dataInicioPlantio}" pattern="dd/MM/yyyy" />
<fmt:formatDate var="dataFimPlantio" value="${detalhe.Ccrf.dataFimPlantio}" pattern="dd/MM/yyyy" />
<fmt:formatNumber var="numeroArvoreDesbaste" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Ccrf.numeroArvoreDesbaste}"/>
<fmt:formatNumber var="tempoRotacao" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Ccrf.tempoRotacao}"/>
<fmt:formatNumber var="volumetriaCCRF" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Ccrf.volumetriaCCRF}"/>


<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
	<td colspan="2" nowrap="nowrap"><h3>Plantio (Reflorestamento) c/Finalidade de CCRF/PSS</h3></td>
</tr>

<tr>
	<td colspan="6">
	<table width="100%" border="0" cellspacing="0" cellpadding="0"	align="center">
		<tr>
			<td align="left" nowrap	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
			<table width="194" border="0" align="left" cellpadding="0"	cellspacing="0" class="tabData"	style="Filter: Alpha(opacity = 100)">
				<tr id="tabAbaAreaVolumesAutorizados" class="tabDataDivActive">
					<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"	height="24" width="16"></td>
					<td width="91%" align="center"	>Área/Volumes Solicit./Autoriz.</td>
					<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
				</tr>
			</table>
			</td>
		</tr>
	</table>
	<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<%--<td	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
		</tr>
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<%--<td	background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
		</tr>
	</table>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Volumetria Total Solicitada/Aprovada do CCRF(m3):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_volumetriaCCRF" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Volumetria Total a ser Aprovada do CCRF(m3)" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="12" />
		<xfweb:attribute name="size" value="12" />
		<xfweb:attribute name="value" value="${volumetriaCCRF}" />
	</xfweb:field></td>
</tr>
<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>


<tr>
	<td colspan="6">
	<table width="100%" border="0" cellspacing="0" cellpadding="0"	align="center">
		<tr>
			<td align="left" nowrap	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
			<table width="194" border="0" align="left" cellpadding="0"	cellspacing="0" class="tabData"	style="Filter: Alpha(opacity = 100)">
				<tr id="tabAbaDadosCcrf" class="tabDataDivActive">
					<%--<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"	height="24" width="16"></td>--%>
					<td width="91%" align="center"	>Dados do Plantio</td>
					<%--<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
				</tr>
			</table>
			</td>
		</tr>
	</table>
	<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<%--<td	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
		</tr>
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<%--<td	background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
		</tr>
	</table>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Espécie Florestal:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_especieFlorestal.pkEssencia" load="no" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe a espécie florestal" />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="optiontitle" value="Informe a espécie florestal" />
		<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico" method="Essencia.findAll"/>
		<xfweb:attribute name="value" value="${detalhe.Ccrf.especieFlorestal.pkEssencia}" />
	</xfweb:field></td>
</tr>

<c:if test="${processo.empreendimento.tipoEmpreendimento.item eq '9.12.2'}">

	<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${processo.empreendimento.areaInformada}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
			<div align="right">Área do Projeto de Reflorestamento(ha):&nbsp;</div>
		</td>
		<td width="10%">&nbsp;
			<c:out value="${areaAutorizada}"></c:out>
		</td>
	</tr>
</c:if>
<c:if test="${!(processo.empreendimento.tipoEmpreendimento.item eq '9.12.2')}">
	<tr>
		<td width="16%" nowrap><div align="right">Área do Projeto de Reflorestamento(ha):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Ccrf_areaProjetoReflorestamento" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a área do projeto de reflorestamento(ha)" />
			<xfweb:attribute name="mask" value="FOURDECIMAL" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="16" />
			<xfweb:attribute name="size" value="14" />
			<xfweb:attribute name="value" value="${areaProjetoReflorestamento}" />
		</xfweb:field></td>
	</tr>
</c:if>

<tr> 
	<td width="16%" nowrap> <div align="right">&Aacute;rea de Vegetação Remanescente (ha):&nbsp;</div></td>
	<td>&nbsp; 	<xfweb:field name="Ccrf_areaVegetacaoRemanescente" load="no" type="text"> 
	    <xfweb:attribute name="validationmsg" value="Informe a Área de Vegetação Remanescente do Imóvel (ha)."/>
		<xfweb:attribute name="mask" value="FOURDECIMAL"/>
		<xfweb:attribute name="required" value="yes"/>
		<xfweb:attribute name="maxlength" value="16"/>
		<xfweb:attribute name="size" value="14"/>
		<xfweb:attribute name="value" value="${areaVegetacaoRemanescente}" />
	</xfweb:field> 
	</td>
</tr>         
<tr>
	<td width="16%" nowrap><div align="right">Número Árvore/ha:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_numeroArvoreHectare" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o número de árvores por hectare" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="value" value="${numeroArvoreHectare}" />
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Número Árvore/Área do Projeto:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_numeroArvoreProjeto" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o número de árvores por área do projeto" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="value" value="${numeroArvoreProjeto}" />
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap valign="top" style="padding-top: 3px;"><div align="right">Objetivo:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_objetivo" load="no" type="textarea">
		<xfweb:attribute name="validationmsg" value="Informe o obejtivo" />
        <xfweb:attribute name="mask" value="TEXT"/>
        <xfweb:attribute name="required" value="no"/>
        <xfweb:attribute name="cols" value="80"/>
        <xfweb:attribute name="rows" value="4"/>
        <xfweb:attribute name="value" value="${detalhe.Ccrf.objetivo}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Sistema Silvicultural:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_sistemaSilvicultural" load="no" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe o sistema silvicultural" />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="optiontitle" value="Informe o sistema silvicultural" />
		<xfweb:attributes-enum enumClass="Ccrf.SistemaSilvicultural" text="nome"/>
		<xfweb:attribute name="value" value="${detalhe.Ccrf.sistemaSilvicultural}"/>	
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Data Início Plantio:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field	name="Ccrf_dataInicioPlantio" load="no" type="date">
		<xfweb:attribute name="validationmsg" value="Informe a data de início do Plantio" />
		<xfweb:attribute name="mask" value="DATE" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${dataInicioPlantio}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Data Fim Plantio:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field	name="Ccrf_dataFimPlantio" load="no" type="date">
		<xfweb:attribute name="validationmsg" value="Informe a data de término do Plantio" />
		<xfweb:attribute name="mask" value="DATE" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${dataFimPlantio}" />
	</xfweb:field></td>
</tr>
<tr>
	<td colspan="2" style="padding-top: 5px;"><h5>Mudas (procedência)</h5></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Clone(s):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_clone" load="no" type="checkbox">
		<xfweb:attribute name="validationmsg" value="Informe se a muda é clone" />
		<xfweb:attribute name="value" value="1" />
		<c:if test="${detalhe.Ccrf.clone == 1}">
			<xfweb:attribute name="checked" value="checked" />
		</c:if>
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Procedência clone:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_procedenciaClone" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o clone e a procedência" />
		<xfweb:attribute name="maxlength" value="500" />
		<xfweb:attribute name="value" value="${detalhe.Ccrf.procedenciaClone}" />
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Sementes:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_semente" load="no" type="checkbox">
		<xfweb:attribute name="validationmsg" value="Informe se a muda é semente" />
		<xfweb:attribute name="value" value="1" />
		<c:if test="${detalhe.Ccrf.semente == 1}">
			<xfweb:attribute name="checked" value="checked" />
		</c:if>
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Procedência/Melhoramento:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_procedenciaMelhoramento" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a procedência e nível de melhoramento genético" />
		<xfweb:attribute name="maxlength" value="500" />
		<xfweb:attribute name="value" value="${detalhe.Ccrf.procedenciaMelhoramento}" />
		</xfweb:field>
	</td>
</tr>
<tr>
	<td colspan="2" style="padding-top: 5px;"><h5>Será realizado desbaste?</h5></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Sim:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_desbaste" load="no" type="radio">
		<xfweb:attribute name="validationmsg" value="Será realizado desbaste" />
		<xfweb:attribute name="value" value="1" />
		<c:if test="${detalhe.Ccrf.desbaste == '1'}">
			<xfweb:attribute name="checked" value="yes" />
		</c:if>
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Nº Árvores:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_numeroArvoreDesbaste" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o número de arvores para desbaste" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="value" value="${numeroArvoreDesbaste}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Não:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_desbaste" load="no" type="radio">
		<xfweb:attribute name="validationmsg" value="Não será realizado desbaste" />
		<xfweb:attribute name="value" value="0" />
		<c:if test="${detalhe.Ccrf.desbaste == '0'}">
			<xfweb:attribute name="checked" value="yes" />
		</c:if>
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Tempo rotação(anos):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_tempoRotacao" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o tempo de rotação em anos" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${tempoRotacao}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap>
	<div align="right">Nº do Informativo de Plantio:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_numeroInformativoPlantio"	type="text" load="no">
		<xfweb:attribute name="validationmsg" value="Informe o Número do Informativo de Plantio Protocolado no Órgão Ambiental como Etapa Obrigatória para Solicitar o Certificado de Crédito de Reposição Florestal/PSS" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${detalhe.Ccrf.numeroInformativoPlantio}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Ccrf_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.Ccrf.distanciaImasul}" />
	</xfweb:field></td>
</tr>
<tr> 
    <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares&nbsp;</div></td>
    <td>&nbsp; <xfweb:field name="Ccrf_informacaoComplementar" type="textarea" load="no"> 
        <xfweb:attribute name="validationmsg" value="Descreva as informações complementares que julgue necessário"/>
        <xfweb:attribute name="mask" value="TEXT"/>
        <xfweb:attribute name="required" value="no"/>
        <xfweb:attribute name="cols" value="80"/>
        <xfweb:attribute name="rows" value="10"/>
        <xfweb:attribute name="value" value="${detalhe.Ccrf.informacaoComplementar}" />
    </xfweb:field></td>
</tr>

<tr>
	<td colspan="2">
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
		<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
	</tr>
	</table>
	</td>
</tr>
</table>