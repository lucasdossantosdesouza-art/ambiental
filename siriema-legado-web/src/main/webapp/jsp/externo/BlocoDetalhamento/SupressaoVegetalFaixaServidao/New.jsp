<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/SupressaoVegetalFaixaServidao/js/supressaoVegetal.jsp?ModId=${ModId}"></script>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="right">
<tr>
<tr>
	<td colspan="4" nowrap="nowrap"><table><h3>Supressão Vegetal em Faixa de Servidão</h3></table></td>
</tr>
</tr>
<c:if test="${processo.empreendimento.tipoEmpreendimento.item eq '9.10.8'}">

	<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${processo.empreendimento.areaInformada}"></fmt:formatNumber>

	<tr>
		<td width="16%" nowrap>
			<div align="right">Área Total da Supressão (ha):&nbsp;</div>
		</td>
		<td width="10%">&nbsp;
			<c:out value="${areaAutorizada}"></c:out>
		</td>
	</tr>
</c:if>

	<c:if test="${!(processo.empreendimento.tipoEmpreendimento.item eq '9.10.8')}">

		<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.SupressaoVegetalFaixaServidao.areaAutorizada}"/>

		<tr>
			<td width="16%" nowrap> <div align="right" style="margin-top: 10px;">Área Total da Supressão (ha):&nbsp;</div></td>
			<td>&nbsp;
				<xfweb:field name="SupressaoVegetalFaixaServidao_areaAutorizada" type="text" load="no">
					<xfweb:attribute name="validationmsg" value="Informe a Estimativa da Área Total de Supressão Vegetal (ha)"/>
					<xfweb:attribute name="mask" value="FOURDECIMAL"/>
					<xfweb:attribute name="required" value="yes"/>
					<xfweb:attribute name="maxlength" value="16"/>
					<xfweb:attribute name="size" value="16"/>
					<xfweb:attribute name="style" value="margin-top:10px;" />
					<xfweb:attribute name="value" value="${areaAutorizada}" />
				</xfweb:field>
			</td>
		</tr>
	</c:if>

	<tr>
		<td width="16%" nowrap><div align="right" style="margin-top: 10px;">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="SupressaoVegetalFaixaServidao_distanciaImasul" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
			<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="3" />
			<xfweb:attribute name="size" value="3" />
			<xfweb:attribute name="value" value="${detalhe.SupressaoVegetalFaixaServidao.distanciaImasul}" />
		</xfweb:field></td>
	</tr>
 
    <tr> 
        <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Descrição Suscinta da Atividade:&nbsp;</div></td>
        <td>&nbsp; 
			<xfweb:field name="SupressaoVegetalFaixaServidao_descricaoAtividade" type="textarea" load="no"> 
               <xfweb:attribute name="validationmsg" value="Descreva Suscintamente os Trabalhos da Supressão Vegetal"/>
               <xfweb:attribute name="mask" value="TEXT"/>
               <xfweb:attribute name="required" value="yes"/>
               <xfweb:attribute name="cols" value="80"/>
               <xfweb:attribute name="rows" value="10"/>
               <xfweb:attribute name="value" value="${detalhe.SupressaoVegetalFaixaServidao.descricaoAtividade}" />
            </xfweb:field> 
		</td>
    </tr>
    
    <tr> 
        <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares&nbsp;</div></td>
        <td>&nbsp; 
			<xfweb:field name="SupressaoVegetalFaixaServidao_informacaoComplementar" type="textarea" load="no"> 
               <xfweb:attribute name="validationmsg" value="Descreva as informações complementares que julgue necessário"/>
               <xfweb:attribute name="mask" value="TEXT"/>
               <xfweb:attribute name="required" value="no"/>
               <xfweb:attribute name="cols" value="80"/>
               <xfweb:attribute name="rows" value="7"/>
               <xfweb:attribute name="value" value="${detalhe.SupressaoVegetalFaixaServidao.informacaoComplementar}" />
             </xfweb:field> 
		</td>
    </tr>
	<tr>
		<td width="16%" nowrap><div align="right">Número da ART:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="SupressaoVegetalFaixaServidao_numeroArt" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o Número da ART" />
			<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="15" />
			<xfweb:attribute name="size" value="15" />
			<xfweb:attribute name="value" value="${detalhe.SupressaoVegetalFaixaServidao.numeroArt}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td colspan="2">&nbsp;</td>
	</tr>
	<tr>
		<td colspan="2">
			<table class="tabshadow" width="100%" border="0" cellspacing="0"
				cellpadding="0" align="center">
				<tr>
					<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
						height="4"></td>--%>
				</tr>
			</table>
		</td>
	</tr>
	<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
<tr>
	<td colspan="6">
	<table width="100%" border="0" cellspacing="0" cellpadding="0"
		align="center">
		<tr>
			<td align="left" nowrap
				background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
			<table width="194" border="0" align="left" cellpadding="0"
				cellspacing="0" class="tabData"
				style="Filter: Alpha(opacity =     100)">
				<tr id="tabAbaTipoForno" class="tabDataDivActive">
					<td width="3%"><img
						src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"
						height="24" width="16"></td>
					<td width="91%" align="center"
						>
					Espécies e Volumes Solicitados</td>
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
	<td width="16%" nowrap>
	<div align="right" style="margin-top:10px;">Espécies&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="SupressaoVegetalFaixaServidao_essencia" type="select-one" active="no">
		<xfweb:attribute name="validationmsg" value="Informe a Espécie a ser Suprimida." />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="onchange" value="exibeCampoLenha(this);" />
		<xfweb:attribute name="optiontitle" value="Selecione ..." />
		<xfweb:attribute name="style" value="margin-top:10px;" />
		<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico"
			method="Essencia.findAll" />
	</xfweb:field></td>
	</tr>
	
	<tr>
	<td width="10%" nowrap>
	<div align="right" style="margin-top:10px;">Serraria (m3)&nbsp;</div>
	</td>
	<td width="25%">&nbsp; <xfweb:field
		name="SupressaoVegetalFaixaServidao_serraria" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Serraria (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="style" value="margin-top:10px;" />
	</xfweb:field></td>


</tr>
<tr>
	<td width="5%" nowrap>
	<div align="right" style="margin-top:10px;">Palanques e Mourões (m3)&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="SupressaoVegetalFaixaServidao_palanquesMouroes" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Palanque e Mourões (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="style" value="margin-top:10px;" />
	</xfweb:field></td>
	
</tr><tr>	
	<td width="16%" nowrap>
	<div align="right" style="margin-top:10px;">Postes e Lascas (m3)&nbsp;</div>
	</td>
	<td width="25%">&nbsp; <xfweb:field
		name="SupressaoVegetalFaixaServidao_postesLascas" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Postes e Lascas (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="style" value="margin-top:10px;" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap>
	<div align="right" style="margin-top:10px;">Esticadores Firmes (m3)&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="SupressaoVegetalFaixaServidao_esticadoresFirmes" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Esticadores Firmes (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="style" value="margin-top:10px;" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap>
	<div align="right" id="labelLenha" style="margin-top:10px;">Lenha (m3)&nbsp;</div>
	</td>
	<td width="25%"><xfweb:field
		name="SupressaoVegetalFaixaServidao_lenha" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Lenha (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="style" value="margin-top:10px;margin-left:5px;" />
	</xfweb:field></td>
</tr>

<tr>
	<td>&nbsp;</td>
	<td>&nbsp;
	<div align="center">
	<table width="50%" border="0">
		<tr>
			<td width="20%"><xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnSaveEssencia" />
				<xfweb:attribute name="caption" value="Adicionar Espécie" />
				<xfweb:attribute name="description" value="Adicionar Espécie" />
				<xfweb:attribute name="icon"  value="icon_save.svg" />
				<xfweb:attribute name="action" value="adicionaEssenciaFaixaServidao()" />
			</xfweb:xfaces></td>
		</tr>
	</table>
	</div>
	</td>
</tr>
<tr>
	<td colspan="6">

<iframe width="100%" id="iframeEssencia" frameborder="0"
	src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/SupressaoVegetalFaixaServidao/Essencia.jsp"></iframe>

	</td>

</tr>

</table>