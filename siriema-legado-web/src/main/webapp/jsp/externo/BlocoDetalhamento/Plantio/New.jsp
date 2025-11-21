<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>

<fmt:formatNumber var="areaProjetoReflorestamento" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Plantio.areaProjetoReflorestamento}"/>
<fmt:formatNumber var="areaVegetacaoRemanescente" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Plantio.areaVegetacaoRemanescente}"/>
<fmt:formatNumber var="numeroArvoreHectare" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Plantio.numeroArvoreHectare}"/>
<fmt:formatNumber var="numeroArvoreProjeto" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Plantio.numeroArvoreProjeto}"/>
<fmt:formatDate var="dataInicioPlantio" value="${detalhe.Plantio.dataInicioPlantio}" pattern="dd/MM/yyyy" />
<fmt:formatDate var="dataFimPlantio" value="${detalhe.Plantio.dataFimPlantio}" pattern="dd/MM/yyyy" />
<fmt:formatNumber var="numeroArvoreDesbaste" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Plantio.numeroArvoreDesbaste}"/>
<fmt:formatNumber var="tempoRotacao" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Plantio.tempoRotacao}"/>
<fmt:formatNumber var="volumetriaPrevista" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Plantio.volumetriaPrevista}"/>


<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
	<td colspan="2" nowrap="nowrap"><h3>Informativo de Plantio de Reflorestamento</h3></td>
</tr>
<tr>
	<td colspan="6">
	<table width="100%" border="0" cellspacing="0" cellpadding="0"	align="center">
		<tr>
			<td align="left" nowrap	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
			<table width="194" border="0" align="left" cellpadding="0"	cellspacing="0" class="tabData"	style="Filter: Alpha(opacity = 100)">
				<tr id="tabAbaDadosPlantio" class="tabDataDivActive">
					<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"	height="24" width="16"></td>
					<td width="91%" align="center"	>Dados do Plantio</td>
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
	<td width="16%" nowrap><div align="right">Espécie Florestal:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_especieFlorestal.pkEssencia" load="no" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe a espécie florestal" />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="optiontitle" value="Informe a espécie florestal" />
		<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico" method="Essencia.findAll"/>
		<xfweb:attribute name="value" value="${detalhe.Plantio.especieFlorestal.pkEssencia}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Área do Projeto de Reflorestamento(ha):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_areaProjetoReflorestamento" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a área do projeto de reflorestamento(ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="value" value="${areaProjetoReflorestamento}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div id="labelVolumetria" align="right">
		<c:choose>
		    <c:when test="${detalhe.Plantio.unidadeMedida == 'METROS_CUBICOS'}">
		       Volumetria Prevista(${detalhe.Plantio.unidadeMedida.nome}):&nbsp;
		    </c:when>
		    <c:when test="${detalhe.Plantio.unidadeMedida == 'ESTIRPE'}">
		        Quantidade Prevista(${detalhe.Plantio.unidadeMedida.nome}):&nbsp;
		    </c:when>
		    <c:when test="${detalhe.Plantio.unidadeMedida == 'QUILOGRAMA'}">
		    	Quantidade Prevista(${detalhe.Plantio.unidadeMedida.nome}):&nbsp;
		    </c:when>
		    <c:when test="${detalhe.Plantio.unidadeMedida == 'LITRO'}">
		    	Volumetria Prevista(${detalhe.Plantio.unidadeMedida.nome}):&nbsp;
		    </c:when>
		    <c:otherwise>
		        Volumetria Prevista(m3):&nbsp;
		    </c:otherwise>
		</c:choose>
	</div></td>
	<td>
		&nbsp; 
		<xfweb:field name="Plantio_volumetriaPrevista" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a Volumetria Total Prevista (m3)" />
			<xfweb:attribute name="mask" value="REAL" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="16" />
			<xfweb:attribute name="size" value="16" />
			<xfweb:attribute name="value" value="${volumetriaPrevista}" />
		</xfweb:field>
		&nbsp;
		&nbsp;
		&nbsp;
		Unidade de Medida:
		&nbsp;
		<xfweb:field name="Plantio_unidadeMedida" load="no" type="select-one">
			<xfweb:attribute name="validationmsg" value="Informe a Unidade de Medida" />
			<xfweb:attribute name="id" value="unidadeMedidaPlantio"/>
			<xfweb:attribute name="mask" value="SELECTED" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attributes-enum enumClass="Plantio.UnidadeMedida" text="nome"/>
			<xfweb:attribute name="onchange" value="changeUnidadeL();"/>
			<c:if test="${detalhe.Plantio.unidadeMedida == 'METROS_CUBICOS'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Plantio.UnidadeMedida.METROS_CUBICOS.ordinal())%>"/>	
			</c:if>
			<c:if test="${detalhe.Plantio.unidadeMedida == 'ESTIRPE'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Plantio.UnidadeMedida.ESTIRPE.ordinal())%>"/>	
			</c:if>
			<c:if test="${detalhe.Plantio.unidadeMedida == 'QUILOGRAMA'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Plantio.UnidadeMedida.QUILOGRAMA.ordinal())%>"/>	
			</c:if>
			<c:if test="${detalhe.Plantio.unidadeMedida == 'LITRO'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Plantio.UnidadeMedida.LITRO.ordinal())%>"/>	
			</c:if>
		</xfweb:field>	
	</td>
</tr>
<tr> 
	<td width="16%" nowrap> <div align="right">&Aacute;rea de Vegetação Remanescente (ha):&nbsp;</div></td>
	<td>&nbsp; 	<xfweb:field name="Plantio_areaVegetacaoRemanescente" load="no" type="text"> 
	    <xfweb:attribute name="validationmsg" value="Informe a Área de Vegetação Remanescente do Imóvel (ha)."/>
		<xfweb:attribute name="mask" value="FOURDECIMAL"/>
		<xfweb:attribute name="required" value="yes"/>
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="value" value="${areaVegetacaoRemanescente}" />
	</xfweb:field> 
	</td>
</tr>         
<tr>
	<td width="16%" nowrap><div align="right">Número Árvore/ha:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_numeroArvoreHectare" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o número de árvores por hectare" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="value" value="${numeroArvoreHectare}" />
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Número Árvore/Área do Projeto:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_numeroArvoreProjeto" load="no" type="text">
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
	<td>&nbsp; <xfweb:field name="Plantio_objetivo" load="no" type="textarea">
		<xfweb:attribute name="validationmsg" value="Informe o objetivo" />
        <xfweb:attribute name="mask" value="TEXT"/>
        <xfweb:attribute name="required" value="yes"/>
        <xfweb:attribute name="cols" value="80"/>
        <xfweb:attribute name="rows" value="4"/>
        <xfweb:attribute name="value" value="${detalhe.Plantio.objetivo}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Sistema Silvicultural:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_sistemaSilvicultural" load="no" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe o sistema silvicultural" />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="optiontitle" value="Informe o sistema silvicultural" />
		<xfweb:attributes-enum enumClass="Plantio.SistemaSilvicultural" text="nome"/>
		<xfweb:attribute name="value" value="${detalhe.Plantio.sistemaSilvicultural}"/>	
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Data Início plantio:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field	name="Plantio_dataInicioPlantio" load="no" type="date">
		<xfweb:attribute name="validationmsg" value="Informe a data de início do plantio" />
		<xfweb:attribute name="mask" value="DATE" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${dataInicioPlantio}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Data Fim plantio:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field	name="Plantio_dataFimPlantio" load="no" type="date">
		<xfweb:attribute name="validationmsg" value="Informe a data de término do plantio" />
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
	<td>&nbsp; <xfweb:field name="Plantio_clone" load="no" type="checkbox">
		<xfweb:attribute name="validationmsg" value="Informe se a muda é clone" />
		<xfweb:attribute name="value" value="1" />
		<c:if test="${detalhe.Plantio.clone == 1}">
			<xfweb:attribute name="checked" value="checked" />
		</c:if>
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Procedência clone:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_procedenciaClone" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o clone e a procedência" />
		<xfweb:attribute name="maxlength" value="500" />
		<xfweb:attribute name="value" value="${detalhe.Plantio.procedenciaClone}" />
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Sementes:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_semente" load="no" type="checkbox">
		<xfweb:attribute name="validationmsg" value="Informe se a muda é semente" />
		<xfweb:attribute name="value" value="1" />
		<c:if test="${detalhe.Plantio.semente == 1}">
			<xfweb:attribute name="checked" value="checked" />
		</c:if>
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Procedência/Melhoramento:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_procedenciaMelhoramento" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a procedência e nível de melhoramento genético" />
		<xfweb:attribute name="maxlength" value="500" />
		<xfweb:attribute name="value" value="${detalhe.Plantio.procedenciaMelhoramento}" />
		</xfweb:field>
	</td>
</tr>
<tr>
	<td colspan="2" style="padding-top: 5px;"><h5>Será realizado Desbaste?</h5></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Sim:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_desbaste" load="no" type="radio">
		<xfweb:attribute name="validationmsg" value="Será realizado desbaste" />
		<xfweb:attribute name="value" value="1" />
		<c:if test="${detalhe.Plantio.desbaste == '1'}">
			<xfweb:attribute name="checked" value="yes" />
		</c:if>
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Nº Árvores:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_numeroArvoreDesbaste" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o número de arvores para desbaste" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="value" value="${numeroArvoreDesbaste}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Não:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_desbaste" load="no" type="radio">
		<xfweb:attribute name="validationmsg" value="Não será realizado desbaste" />
		<xfweb:attribute name="value" value="0" />
		<c:if test="${detalhe.Plantio.desbaste == '0'}">
			<xfweb:attribute name="checked" value="yes" />
		</c:if>
		</xfweb:field>
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Tempo rotação(anos):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_tempoRotacao" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o tempo de rotação em anos" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="maxlength" value="16" />
		<xfweb:attribute name="size" value="16" />
		<xfweb:attribute name="value" value="${tempoRotacao}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="Plantio_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.Plantio.distanciaImasul}" />
	</xfweb:field></td>
</tr>
<tr> 
    <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares&nbsp;</div></td>
    <td>&nbsp; <xfweb:field name="Plantio_informacaoComplementar" type="textarea" load="no"> 
        <xfweb:attribute name="validationmsg" value="Descreva as informações complementares que julgue necessário"/>
        <xfweb:attribute name="mask" value="TEXT"/>
        <xfweb:attribute name="required" value="no"/>
        <xfweb:attribute name="cols" value="80"/>
        <xfweb:attribute name="rows" value="10"/>
        <xfweb:attribute name="value" value="${detalhe.Plantio.informacaoComplementar}" />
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