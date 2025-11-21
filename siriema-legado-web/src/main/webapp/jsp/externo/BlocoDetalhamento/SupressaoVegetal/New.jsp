<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/SupressaoVegetal/js/supressaoVegetal.jsp?ModId=${ModId}"></script>

<script language="JavaScript">
	function exibeCampoLenha(combo){
		if (combo.options[combo.selectedIndex].value==604) {
			document.getElementById('labelLenha').style.display='block';
			document.getElementById('campoLenha').style.display='block';
		} else {
			document.getElementById('labelLenha').style.display='none';
			document.getElementById('campoLenha').style.display='none';
		}
		
	}
</script>

<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
	<td width="16%" nowrap>
	<div align="right">
	<h3>Supressão Vegetal</h3>
	</div>
	</td>
	<td></td>
</tr>

<c:if test="${processo.empreendimento.tipoEmpreendimento.item eq '9.10.3'
			or processo.empreendimento.tipoEmpreendimento.item eq '9.10.4'
			or processo.empreendimento.tipoEmpreendimento.item eq '9.10.5'
			or processo.empreendimento.tipoEmpreendimento.item eq '9.10.6'
			or processo.empreendimento.tipoEmpreendimento.item eq '9.10.7'}">

<fmt:formatNumber var="areaAutorizada" maxFractionDigits="4" minFractionDigits="4" value="${processo.empreendimento.areaInformada}"></fmt:formatNumber>

<tr>
	<td width="16%" nowrap>
		<div align="right">Área Solicitada/Autorizada (ha):&nbsp;</div>
	</td>
	<td width="10%">&nbsp;
		<input id="SupressaoVegetal_areaAutorizada_on" type="text" readonly="true" style="width: 88px;"  value="${areaAutorizada}"/>
	</td>
</tr>
</c:if>

<c:if test="${!(processo.empreendimento.tipoEmpreendimento.item eq '9.10.3'
				or processo.empreendimento.tipoEmpreendimento.item eq '9.10.4'
				or processo.empreendimento.tipoEmpreendimento.item eq '9.10.5'
				or processo.empreendimento.tipoEmpreendimento.item eq '9.10.6'
				or processo.empreendimento.tipoEmpreendimento.item eq '9.10.7')}">

	<fmt:formatNumber var="areaAutorizada" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.SupressaoVegetal.areaAutorizada}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
			<div align="right">Área Solicitada/Autorizada (ha):&nbsp;</div>
		</td>
		<td>&nbsp; <xfweb:field name="SupressaoVegetal_areaAutorizada"
								type="text" load="no">
			<xfweb:attribute name="validationmsg"
							 value="Informe a área Solicitada/Autorizada para Supressão Vegetal (ha)" />
			<xfweb:attribute name="mask" value="FOURDECIMAL" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="80" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="value" value="${areaAutorizada}" />
		</xfweb:field></td>
	</tr>

</c:if>

<fmt:formatNumber var="areaVegetacaoArborea" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.SupressaoVegetal.areaVegetacaoArborea}"></fmt:formatNumber>
<tr>
	<td width="16%" nowrap>
		<div align="right">Área de Vegetação Arbórea/Autorizada (ha):&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="SupressaoVegetal_areaVegetacaoArborea"
							type="text" load="no">
		<xfweb:attribute name="validationmsg"
						 value="Informe a área de Vegetação Arbórea/Autorizada (ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${areaVegetacaoArborea}" />
	</xfweb:field></td>
</tr>


<fmt:formatNumber var="areaSubstituicaoPastagem" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.SupressaoVegetal.areaSubstituicaoPastagem}"></fmt:formatNumber>
<tr>
	<td width="16%" nowrap>
		<div align="right">Área de Substituição de Pastagem/Autorizada (ha):&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="SupressaoVegetal_areaSubstituicaoPastagem"
							type="text" load="no">
		<xfweb:attribute name="validationmsg"
						 value="Informe a área de Substituição de Pastagem/Autorizada (ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${areaSubstituicaoPastagem}" />
	</xfweb:field></td>
</tr>



<fmt:formatNumber var="volumeTotalAutorizado" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.SupressaoVegetal.volumeTotalAutorizado}"></fmt:formatNumber>
<tr>
	<td width="16%" nowrap>
	<div align="right">Volume Total Solicitado/Autorizado (m3):&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="SupressaoVegetal_volumeTotalAutorizado" type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume Total Solicitado/Autorizado para Supressão Vegetal (m3)" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="value" value="${volumeTotalAutorizado}" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
</tr>

<fmt:formatNumber var="areaSapecagem" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.SupressaoVegetal.areaSapecagem}"></fmt:formatNumber>
<tr>
	<td width="16%" nowrap>
	<div align="right">Área de Sapecagem (ha):&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="SupressaoVegetal_areaSapecagem"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe a Área de Sapecagem (O Máximo Permitido é igual a Área do Projeto de Supressão)(ha)" />

		<xfweb:attribute name="validationexpression" value="areaDeSapecagemMaxima()"/>
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${areaSapecagem}" />
	</xfweb:field></td>
</tr>
<c:if test="${empty detalhe.SupressaoVegetal.processo.empreendimento.car_id  && not empty detalhe.SupressaoVegetal.pkSupressaoVegetal}">
	<fmt:formatNumber var="areaRemanescente" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.SupressaoVegetal.areaRemanescente}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
		<div align="right">Área Remanescente (ha):&nbsp;</div>
		</td>
		<td>&nbsp; <xfweb:field name="SupressaoVegetal_areaRemanescente"
			type="text" load="no">
			<xfweb:attribute name="validationmsg"
				value="Informe a área Remanescente (ha)" />
			<xfweb:attribute name="mask" value="FOURDECIMAL" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="80" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="value" value="${areaRemanescente}" />
		</xfweb:field></td>
	</tr>

	<fmt:formatNumber var="outrasAreas" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.SupressaoVegetal.outrasAreas}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
		<div align="right">Outras Áreas (ha):&nbsp;</div>
		</td>
		<td>&nbsp; <xfweb:field name="SupressaoVegetal_outrasAreas"
			type="text" load="no">
			<xfweb:attribute name="validationmsg"
				value="Informe o Somatório das Outras Áreas. DEVE SER EXCLUÍDO desse Somatório as Áreas de: APP, ARL, AVREM e da Área Solicitada(Área do Projeto) (ha)" />
			<xfweb:attribute name="mask" value="FOURDECIMAL" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="80" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="value" value="${outrasAreas}" />
		</xfweb:field></td>
	</tr>
</c:if>
<fmt:formatNumber var="areaSupressaoCincoAnos" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.SupressaoVegetal.areaSupressaoCincoAnos}"></fmt:formatNumber>
<tr>
	<td width="16%" nowrap>
	<div align="right">Área Sup.Vegetal nos Últimos 5 anos (ha):&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="SupressaoVegetal_areaSupressaoCincoAnos"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Somatório das Áreas de Supressão Vegetal Autorizadas nos Últimos 5 anos na mesma matrícula da propriedade (ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="value" value="${areaSupressaoCincoAnos}" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap>
	<div align="right">Formação Vegetal:&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="SupressaoVegetal_formacaoVegetalAutorizada"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Descreva o Tipo de Formação Vegetal a ser Suprimida. Não Confundir com Bioma!!!" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="50" />
		<xfweb:attribute name="value" value="${detalhe.SupressaoVegetal.formacaoVegetalAutorizada}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="SupressaoVegetal_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.SupressaoVegetal.distanciaImasul}" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap><div align="right">Número da ART:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="SupressaoVegetal_numeroArt" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Número da ART" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="15" />
		<xfweb:attribute name="size" value="15" />
		<xfweb:attribute name="value" value="${detalhe.SupressaoVegetal.numeroArt}" />
	</xfweb:field></td>
</tr>
<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
<tr>
	<td width="16%" nowrap>
	<div align="left"><i><strong>Obs: As Áreas de Preservação Permanente e</strong></i></div>
	<div align="left"><i><strong>     Reserva Legal Deverão ser Incluídas </strong></i></div>
	<div align="left"><i><strong>     no Cadastro de Imóveis!</strong></i></div>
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
	<div align="right">Espécies&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="SupressaoVegetalDestinoMaterial_essencia" type="select-one" active="no">
		<xfweb:attribute name="validationmsg" value="Informe a Espécie a ser Suprimida." />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="onchange" value="exibeCampoLenha(this);" />
		<xxxxfweb:attribute name="optiontitle" value="Selecione ..." />
		<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico"
			method="Essencia.findAll" />
	</xfweb:field></td>
	<td width="10%" nowrap>
	<div align="left">Serraria (m3)&nbsp;</div>
	</td>
	<td width="25%">&nbsp; <xfweb:field
		name="SupressaoVegetalDestinoMaterial_serraria" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Serraria (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>


</tr>
<tr>
	<td width="5%" nowrap>
	<div align="right">Palanques e Mourões (m3)&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="SupressaoVegetalDestinoMaterial_palanquesMouroes" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Palanque e Mourões (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
	<td width="16%" nowrap>
	<div align="left">Postes e Lascas (m3)&nbsp;</div>
	</td>
	<td width="25%">&nbsp; <xfweb:field
		name="SupressaoVegetalDestinoMaterial_postesLascas" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Postes e Lascas (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap>
	<div align="right">Esticadores Firmes (m3)&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="SupressaoVegetalDestinoMaterial_esticadoresFirmes" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Esticadores Firmes (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
	<td width="16%" nowrap>
	<div align="left"><span id="labelLenha" style="display:none;">Lenha (m3)&nbsp;</span></div>
	</td>
	<td width="25%"><span id="campoLenha" style="display:none;">&nbsp; <xfweb:field
		name="SupressaoVegetalDestinoMaterial_lenha" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Lenha (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></span></td>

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
				<xfweb:attribute name="action" value="adicionaEssencia()" />
			</xfweb:xfaces></td>
		</tr>
	</table>
	</div>
	</td>
</tr>
<tr>
	<td colspan="6">

<iframe width="100%" id="iframeEssencia" frameborder="0"
	src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/SupressaoVegetal/Essencia.jsp"></iframe>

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