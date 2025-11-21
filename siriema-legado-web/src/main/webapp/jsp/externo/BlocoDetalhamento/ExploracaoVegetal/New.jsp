<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ExploracaoVegetal/js/exploracaoVegetal.jsp?ModId=${ModId}"></script>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>

	<td width="16%" nowrap>
	<div align="left">
		<table>
			<h3>Corte de Árvores Nativas</h3>
		</table>
	</div>
	</td>
	<td></td>

</tr>

<c:if test="${processo.empreendimento.tipoEmpreendimento.item eq '9.8.2'}">


<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${processo.empreendimento.areaInformada}"></fmt:formatNumber>

<tr>
	<td width="16%" nowrap>
		<div align="right">Área Solicitada/Autorizada (ha):&nbsp;</div>
	</td>
	<td width="10%">&nbsp;
		<c:out value="${areaAutorizada}"></c:out>
	</td>
</tr>
</c:if>

<c:if test="${!(processo.empreendimento.tipoEmpreendimento.item eq '9.8.2')}">

	<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.ExploracaoVegetal.areaAutorizada}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
			<div align="right">Área Solicitada/Autorizada (ha):&nbsp;</div>
		</td>
		<td>&nbsp; <xfweb:field name="ExploracaoVegetal_areaAutorizada"
								type="text" load="no">
			<xfweb:attribute name="validationmsg"
							 value="Informe a Área Solicitada/Autorizada para a Exploração Vegetal (ha)" />
			<xfweb:attribute name="mask" value="FOURDECIMAL" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="80" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="value" value="${areaAutorizada}" />
		</xfweb:field></td>
	</tr>

</c:if>

<fmt:formatNumber var="volumeTotalAutorizado" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.ExploracaoVegetal.volumeTotalAutorizado}"></fmt:formatNumber>
<tr>
	<td width="16%" nowrap>
	<div align="right">Volume Total Solicitado/Autorizado (m3):&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="ExploracaoVegetal_volumeTotalAutorizado" type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume Total Solicitado/Autorizado para a Exploração Vegetal (m3)" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="value" value="${volumeTotalAutorizado}" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
</tr>
<c:if test="${empty detalhe.ExploracaoVegetal.processo.empreendimento.car_id  && not empty detalhe.ExploracaoVegetal.pkExploracaoVegetal}">
	<fmt:formatNumber var="areaRemanescente" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.ExploracaoVegetal.areaRemanescente}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
		<div align="right">Área Remanescente (ha):&nbsp;</div>
		</td>
		<td>&nbsp; <xfweb:field name="ExploracaoVegetal_areaRemanescente"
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

	<fmt:formatNumber var="outrasAreas" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.ExploracaoVegetal.outrasAreas}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
		<div align="right">Outras Áreas (ha):&nbsp;</div>
		</td>
		<td>&nbsp; <xfweb:field name="ExploracaoVegetal_outrasAreas"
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


<tr>
	<td width="16%" nowrap>
	<div align="right">Formação Vegetal:&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="ExploracaoVegetal_formacaoVegetalAutorizada"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Descreva o Tipo de Formação Vegetal a ser Explorada. Não Confundir com Bioma!!!" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="50" />
		<xfweb:attribute name="value" value="${detalhe.ExploracaoVegetal.formacaoVegetalAutorizada}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="ExploracaoVegetal_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.ExploracaoVegetal.distanciaImasul}" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap><div align="right">Número da ART:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="ExploracaoVegetal_numeroArt" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Número da ART" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="15" />
		<xfweb:attribute name="size" value="15" />
		<xfweb:attribute name="value" value="${detalhe.ExploracaoVegetal.numeroArt}" />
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
<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
<tr>
	<td colspan="6">
	  <xfweb:xfaces name="section.header">
		<xfweb:attribute name="title" value="Espécies e Volumes Solicitados" />
	  </xfweb:xfaces>
	</td>
</tr>

<tr>
	<td colspan="6">

		<table width="100%" border="0" cellspacing="4" cellpadding="0" align="left" class="tabbox-inner">
		<tr>
			<td width="16%" nowrap>
			<div align="right">Espécies&nbsp;</div>
			</td>
			<td width="40%">&nbsp; <xfweb:field
				name="ExploracaoVegetalDestinoMaterial_essencia" type="select-one" active="no">
				<xfweb:attribute name="validationmsg" value="Informe a Espécie a ser Explorada." />
				<xfweb:attribute name="mask" value="SELECTED" />
				<xfweb:attribute name="required" value="no" />
				<xfweb:attribute name="style" value="width:220px;" />
				<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico"
					method="Essencia.findAll" />
			</xfweb:field></td>
			<td width="16%" nowrap>
			<div align="left">Serraria (m3)&nbsp;</div>
			</td>
			<td width="28%">&nbsp; <xfweb:field
				name="ExploracaoVegetalDestinoMaterial_serraria" type="text" active="no">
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
				name="ExploracaoVegetalDestinoMaterial_palanquesMouroes" type="text" active="no">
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
				name="ExploracaoVegetalDestinoMaterial_postesLascas" type="text" active="no">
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
				name="ExploracaoVegetalDestinoMaterial_esticadoresFirmes" type="text" active="no">
				<xfweb:attribute name="validationmsg"
					value="Informe o Volume do Material a ser Utilizado para Esticadores Firmes (m3)." />
				<xfweb:attribute name="mask" value="REAL" />
				<xfweb:attribute name="required" value="no" />
				<xfweb:attribute name="maxlength" value="14" />
				<xfweb:attribute name="size" value="10" />
			</xfweb:field></td>
			<td width="16%" nowrap>
			<div align="left">Lenha (m3)&nbsp;</div>
			</td>
			<td width="25%">&nbsp; <xfweb:field
				name="ExploracaoVegetalDestinoMaterial_lenha" type="text" active="no">
				<xfweb:attribute name="validationmsg"
					value="Informe o Volume do Material a ser Utilizado para Lenha (m3)." />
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
			src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ExploracaoVegetal/Essencia.jsp"></iframe>
		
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
		</table>
	</td>
</tr>

<!-- / TABs -->
</table>