<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ManejoFlorestal/js/manejoFlorestal.jsp?ModId=${ModId}"></script>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>

	<td width="16%" nowrap>
	<div align="left">	
		<table>
			<h3>Manejo Florestal Sustentável</h3>
		</table>
	</div>
	</td>
	<td></td>			
	
</tr>
	<c:if test="${processo.empreendimento.tipoEmpreendimento.item eq '9.14.1'}">

	<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${processo.empreendimento.areaInformada}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
			<div align="right">Área do Plano de Manejo Florestal Sustentável (ha):&nbsp;</div>
		</td>
		<td width="10%">&nbsp;
			<c:out value="${areaAutorizada}"></c:out>
		</td>
	</tr>
	</c:if>
	<c:if test="${!(processo.empreendimento.tipoEmpreendimento.item eq '9.14.1')}">

		<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.ManejoFlorestal.areaAutorizada}"></fmt:formatNumber>
		<tr>
			<td width="16%" nowrap>
				<div align="right">Área do Plano de Manejo Florestal Sustentável (ha):&nbsp;</div>
			</td>
			<td>&nbsp; <xfweb:field name="ManejoFlorestal_areaAutorizada"
									type="text" load="no">
				<xfweb:attribute name="validationmsg"
								 value="Informe a Área a ser Autorizada para o Plano de Manejo Florestal Sustentável (ha)" />
				<xfweb:attribute name="mask" value="FOURDECIMAL" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="maxlength" value="14" />
				<xfweb:attribute name="size" value="14" />
				<xfweb:attribute name="value" value="${areaAutorizada}" />
			</xfweb:field></td>
		</tr>
	</c:if>

<tr>
	<td width="16%" nowrap>
	<div align="right">Número de Etapas/Talhões a ser Explorado:&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="ManejoFlorestal_numeroEtapa"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Número de Etapas/Talhões a ser Explorado no Plano de Manejo Florestal Sustentável" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="5" />
		<xfweb:attribute name="size" value="5" />
		<xfweb:attribute name="value" value="${detalhe.ManejoFlorestal.numeroEtapa}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="ManejoFlorestal_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.ManejoFlorestal.distanciaImasul}" />
	</xfweb:field></td>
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
				<tr id="tabAbaEssencia" class="tabDataDivActive">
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
		name="ManejoFlorestalVolumeExploravel_essencia" type="select-one" active="no">
		<xfweb:attribute name="validationmsg" value="Informe a Espécie a ser Explorada." />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico"
			method="Essencia.findAll" />
	</xfweb:field></td>
	<td width="10%" nowrap>
	<div align="left">Volume Explorável (m3)&nbsp;</div>
	</td>
	<td width="25%">&nbsp; <xfweb:field
		name="ManejoFlorestalVolumeExploravel_volumeExploravel" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume a ser Explorado (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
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
	src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ManejoFlorestal/Essencia.jsp"></iframe>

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