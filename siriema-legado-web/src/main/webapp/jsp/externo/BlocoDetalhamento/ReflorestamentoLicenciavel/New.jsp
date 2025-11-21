<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ReflorestamentoLicenciavel/js/reflorestamentoLicenciavel.jsp?ModId=${ModId}"></script>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
<tr>
	<td colspan="2" nowrap="nowrap"><h3>Reflorestamento em Áreas do Pantanal</h3></td>
</tr>

<fmt:formatNumber var="areaProjetoReflorestamento" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.ReflorestamentoLicenciavel.areaProjetoReflorestamento}"></fmt:formatNumber>
<tr>
	<td width="16%" nowrap>
	<div align="right">Área do Projeto (ha)&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavel_areaProjetoReflorestamento"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe a área do Projeto de Reflorestamento (ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="20" />
		<xfweb:attribute name="value" value="${areaProjetoReflorestamento}" />
	</xfweb:field></td>
</tr>

<fmt:formatNumber var="volumetriaPrevista" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.ReflorestamentoLicenciavel.volumetriaPrevista}"></fmt:formatNumber>
<tr>
	<td width="16%" nowrap>
	<div align="right">Volumetria Prevista (m3)&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavel_volumetriaPrevista"
		type="text" load="no">
		<xfweb:attribute name="validationmsg" value="Informe a Volumetria Total Prevista (m3)" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="value" value="${volumetriaPrevista}" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap>
	<div align="right">Quantidade de Mudas do Projeto&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavel_numeroMudaProjeto" type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe a Quantidade de Mudas do Projeto." />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="21" />
		<xfweb:attribute name="size" value="21" />
		<xfweb:attribute name="value" value="${detalhe.ReflorestamentoLicenciavel.numeroMudaProjeto}" />
	</xfweb:field></td>
</tr>

<fmt:formatDate var="dataInicioPlantio" value="${detalhe.ReflorestamentoLicenciavel.dataInicioPlantio}" pattern="dd/MM/yyyy" />
<fmt:formatDate var="dataFimPlantio" value="${detalhe.ReflorestamentoLicenciavel.dataFimPlantio}" pattern="dd/MM/yyyy" />
<tr>
	<td width="16%" nowrap><div align="right">Data Início Plantio:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field	name="ReflorestamentoLicenciavel_dataInicioPlantio" load="no" type="date">
		<xfweb:attribute name="validationmsg" value="Informe a Data de Início do Plantio" />
		<xfweb:attribute name="mask" value="DATE" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${dataInicioPlantio}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Data Fim Plantio:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field	name="ReflorestamentoLicenciavel_dataFimPlantio" load="no" type="date">
		<xfweb:attribute name="validationmsg" value="Informe a Data de Término do Plantio" />
		<xfweb:attribute name="mask" value="DATE" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${dataFimPlantio}" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap><div align="right">Tipo de Exploração:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavel_tipoExploracao" load="no" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe o tipo de exploração" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="optiontitle" value="Informe o tipo de exploração" />
		<xfweb:attributes-enum enumClass="ReflorestamentoLicenciavel.TipoExploracao" text="nome"/>
		<c:if test="${detalhe.ReflorestamentoLicenciavel.tipoExploracao == 'DESBASTE_SELETIVO'}">
			<xfweb:attribute name="value" value="<%=String.valueOf(ReflorestamentoLicenciavel.TipoExploracao.DESBASTE_SELETIVO.ordinal())%>"/>	
		</c:if>
		<c:if test="${detalhe.ReflorestamentoLicenciavel.tipoExploracao == 'DESBASTE_SISTEMATICO'}">
			<xfweb:attribute name="value" value="<%=String.valueOf(ReflorestamentoLicenciavel.TipoExploracao.DESBASTE_SISTEMATICO.ordinal())%>"/>	
		</c:if>
		<c:if test="${detalhe.ReflorestamentoLicenciavel.tipoExploracao == 'CORTE_RASO'}">
			<xfweb:attribute name="value" value="<%=String.valueOf(ReflorestamentoLicenciavel.TipoExploracao.CORTE_RASO.ordinal())%>"/>	
		</c:if>
		</xfweb:field>
	</td>
</tr>

<fmt:formatNumber var="porcentagemCorte" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.ReflorestamentoLicenciavel.porcentagemCorte}"/>
<tr>
	<td width="16%" nowrap><div align="right">Porcent.de Corte (quando Desbaste)(%):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavel_porcentagemCorte" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Porcentagem de Corte quando o Tipo de Exploração for Desbaste(%)" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="6" />
		<xfweb:attribute name="size" value="6" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="value" value="${porcentagemCorte}" />
		</xfweb:field>
	</td>
</tr>

<tr>
	<td width="16%" nowrap><div align="right">Dist.do Órgão Ambiental ao Imóvel(km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavel_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.ReflorestamentoLicenciavel.distanciaImasul}" />
	</xfweb:field></td>
</tr>

<tr> 
    <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Objetivo:&nbsp;</div></td>
    <td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavel_objetivo" type="textarea" load="no"> 
        <xfweb:attribute name="validationmsg" value="Descreva os Objetivos do Projeto de Reflorestamento"/>
        <xfweb:attribute name="mask" value="TEXT"/>
        <xfweb:attribute name="required" value="no"/>
        <xfweb:attribute name="cols" value="64"/>
        <xfweb:attribute name="rows" value="7"/>
        <xfweb:attribute name="value" value="${detalhe.ReflorestamentoLicenciavel.objetivo}" />
    </xfweb:field></td>
</tr>

<tr> 
    <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Principais Técnicas a Utilizar:&nbsp;</div></td>
    <td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavel_tecnicaUtilizada" type="textarea" load="no"> 
        <xfweb:attribute name="validationmsg" value="Descreva as Principais Técnicas a Serem Utilizadas"/>
        <xfweb:attribute name="mask" value="TEXT"/>
        <xfweb:attribute name="required" value="no"/>
        <xfweb:attribute name="cols" value="64"/>
        <xfweb:attribute name="rows" value="7"/>
        <xfweb:attribute name="value" value="${detalhe.ReflorestamentoLicenciavel.tecnicaUtilizada}" />
    </xfweb:field></td>
</tr>

<tr>
	<td colspan="6">
	<table width="100%" border="0" cellspacing="0" cellpadding="0"
		align="center">
		<tr>
			<td align="left" nowrap
				background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
			<table width="194" border="0" align="left" cellpadding="0"
				cellspacing="0" class="tabData"
				style="Filter: Alpha(opacity =100)">
				<tr id="tabAbaPlantio" class="tabDataDivActive">
					<td width="3%"><img
						src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"
						height="24" width="16"></td>
					<td width="91%" align="center"
						>
					Dados do Plantio</td>
					<td width="3%"><img
						src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif"
						height="24" width="16"></td>
				</tr>
			</table>
			</td>
		</tr>
	</table>
	<table class="tabrunner" width="100%" border="0" cellspacing="0"
		cellpadding="0" align="center">
		<tr>
			<%--<td
				background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif"
				height="7" colspan="3"></td>--%>
		</tr>
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0"
		cellpadding="0" align="center">
		<tr>
			<%--<td
				background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
				height="4"></td>--%>
		</tr>
	</table>
	</td>

</tr>

<tr>
	<td width="16%" nowrap valign="center">	<div align="right">Espécies&nbsp;&nbsp;</div> 

	<td width="10%">&nbsp; <xfweb:field	name="ReflorestamentoLicenciavelPlantio_essencia" type="select-one" active="no">
		<xfweb:attribute name="validationmsg" value="Informe a Espécie a ser Cultivada." />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico"
			method="Essencia.findAll" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="5%" nowrap>
	<div align="right">Área Efetivo Plantio (ha)&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field	name="ReflorestamentoLicenciavelPlantio_areaEfetivoPlantio" type="text" active="no">
		<xfweb:attribute name="validationmsg" value="Informe a Área de Efetivo Plantio (ha)." />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="21" />
		<xfweb:attribute name="size" value="21" />
	</xfweb:field></td>
	<td width="10%" nowrap>
	<div align="right">Qtde de Muda/ha&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="ReflorestamentoLicenciavelPlantio_numeroMudaHectare" type="text" active="no">
		<xfweb:attribute name="validationmsg" value="Informe a Quantidade de Mudas por Hectares (ha)." />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="21" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="5%" nowrap>
	<div align="right">Sistema Silvicultural:&nbsp;</div></td>
	<td width="10%">&nbsp; <xfweb:field name="ReflorestamentoLicenciavelPlantio_sistemaSilvicultural" active="no" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe o sistema silvicultural" />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="optiontitle" value="Informe o sistema silvicultural" />
		<xfweb:attributes-enum enumClass="ReflorestamentoLicenciavelPlantio.SistemaSilvicultural" text="nome"/>
		<c:if test="${detalhe.ReflorestamentoLicenciavelPlantio.sistemaSilvicultural == 'MONOCULTURA'}">
			<xfweb:attribute name="value" value="<%=String.valueOf(ReflorestamentoLicenciavelPlantio.SistemaSilvicultural.MONOCULTURA.ordinal())%>"/>	
		</c:if>
		<c:if test="${detalhe.ReflorestamentoLicenciavelPlantio.sistemaSilvicultural == 'SILVIPASTORIL'}">
			<xfweb:attribute name="value" value="<%=String.valueOf(ReflorestamentoLicenciavelPlantio.SistemaSilvicultural.SILVIPASTORIL.ordinal())%>"/>	
		</c:if>
		<c:if test="${detalhe.ReflorestamentoLicenciavelPlantio.sistemaSilvicultural == 'AGROSILVIPASTORIL'}">
			<xfweb:attribute name="value" value="<%=String.valueOf(ReflorestamentoLicenciavelPlantio.SistemaSilvicultural.AGROSILVIPASTORIL.ordinal())%>"/>	
		</c:if>
	</xfweb:field></td>
	<td width="10%" nowarp>
	<div align="right">Ciclo de Corte (ano)&nbsp;</div>
	</td>
 	<td>&nbsp;<xfweb:field	name="ReflorestamentoLicenciavelPlantio_cicloCorte" type="text" active="no">
		<xfweb:attribute name="validationmsg" value="Informe o Ciclo de Corte (anos)." />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="7" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="5%" nowrap>
	<div align="right">Clone&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field	name="ReflorestamentoLicenciavelPlantio_clone" type="text" active="no">
		<xfweb:attribute name="validationmsg" value="Informe o clone" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="60" />
		<xfweb:attribute name="value" value="${detalhe.ReflorestamentoLicenciavelPlantio.clone}" />
	</xfweb:field></td>
	<td width="10%" nowrap>
	<div align="right">Semente&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field	name="ReflorestamentoLicenciavelPlantio_semente" type="checkbox" active="no" load="no">
		<xfweb:attribute name="validationmsg" value="Informe se Será Utilizado Semente." />
		<xfweb:attribute name="value" value="1" />
		<xfweb:attribute name="id" value="ReflorestamentoLicenciavelPlantio_semente" />
		<c:if test="${detalhe.ReflorestamentoLicenciavelPlantio.semente == 1}">
			<xfweb:attribute name="checked" value="checked" />
		</c:if>
	</xfweb:field></td>
</tr>

<tr>
	<td>&nbsp;</td>
	<td>&nbsp;
	<div align="center">
	<table width="50%" border="0">
		<tr>
			<td width="20%"><xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnSavePlantio" />
				<xfweb:attribute name="caption" value="Adicionar Dados do Plantio" />
				<xfweb:attribute name="description" value="Adicionar Espécie" />
				<xfweb:attribute name="icon"  value="icon_save.svg" />
				<xfweb:attribute name="action" value="adicionaPlantio()" />
			</xfweb:xfaces></td>
		</tr>
	</table>
	</div>
	</td>
</tr>
<tr>
	<td colspan="6">
	<iframe width="100%" id="iframePlantio" frameborder="0"
		src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ReflorestamentoLicenciavel/Plantio.jsp"></iframe>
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

<!-- / TABs -->
</table>