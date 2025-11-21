<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/AproveitamentoLenhosoAAVencida/js/aproveitamentoLenhosoAAVencida.jsp?ModId=${ModId}"></script>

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
<tr>
	<td colspan="4" nowrap="nowrap"><table><h3>Aproveitamento Lenhoso Oriundo de AA Vencida ou Para Uso Externo à Propriedade</h3></table></td>
</tr>
</tr>

<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.AproveitamentoLenhosoAAVencida.areaAutorizada}"></fmt:formatNumber>
<tr>
	<td width="6%" nowrap>
	<div align="left">Área Solicitada (ha):&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field name="AproveitamentoLenhosoAAVencida_areaAutorizada"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe a área Solicitada para o Aproveitamento de Material Lenhoso (ha)" />
		<xfweb:attribute name="mask" value="FOURDECIMAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="14" />
		<xfweb:attribute name="value" value="${areaAutorizada}" />
	</xfweb:field></td>
</tr>

<fmt:formatNumber var="volumeTotalAutorizado" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.AproveitamentoLenhosoAAVencida.volumeTotalAutorizado}"></fmt:formatNumber>
<tr>
	<td width="6%" nowrap>
	<div align="left">Volume Solicitado (m3):&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field
		name="AproveitamentoLenhosoAAVencida_volumeTotalAutorizado" type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume Restante da Autorização Ambiental Vencida ou o que Será Utilizado para Uso Externo à Propriedade (m3)" />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="value" value="${volumeTotalAutorizado}" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
</tr>

<fmt:formatNumber var="areaRemanescente" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.AproveitamentoLenhosoAAVencida.areaRemanescente}"></fmt:formatNumber>
<tr>
	<td width="6%" nowrap>
	<div align="left">Área Remanescente (ha):&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field name="AproveitamentoLenhosoAAVencida_areaRemanescente"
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

<fmt:formatNumber var="outrasAreas" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.AproveitamentoLenhosoAAVencida.outrasAreas}"></fmt:formatNumber>
<tr>
	<td width="6%" nowrap>
	<div align="left">Outras Áreas (ha):&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field name="AproveitamentoLenhosoAAVencida_outrasAreas"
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
<tr>
	<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="AproveitamentoLenhosoAAVencida_distanciaImasul" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="3" />
		<xfweb:attribute name="size" value="3" />
		<xfweb:attribute name="value" value="${detalhe.AproveitamentoLenhosoAAVencida.distanciaImasul}" />
	</xfweb:field></td>
</tr>
<tr>
	<td width="6%" nowrap>
	<div align="left">Formação Vegetal:&nbsp;</div>
	</td>
	<td width="10%">&nbsp; <xfweb:field name="AproveitamentoLenhosoAAVencida_formacaoVegetalAutorizada"
		type="text" load="no">
		<xfweb:attribute name="validationmsg"
			value="Descreva o Tipo de Formação Vegetal atual. Não Confundir com Bioma!!!" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="80" />
		<xfweb:attribute name="size" value="50" />
		<xfweb:attribute name="value" value="${detalhe.AproveitamentoLenhosoAAVencida.formacaoVegetalAutorizada}" />
	</xfweb:field></td>
</tr>
<tr> 
  <td width="6%" nowrap valign="top" style="padding-top: 3px;"> <div align="left">Tipo de Aproveitamento Pretendido:&nbsp;</div></td>
  <td width="10%">&nbsp; 
	<xfweb:field name="AproveitamentoLenhosoAAVencida_tipoAproveitamento" type="textarea" load="no"> 
      <xfweb:attribute name="validationmsg" value="Informe o Tipo de Aproveitamento Pretendido"/>
      <xfweb:attribute name="mask" value="TEXT"/>
      <xfweb:attribute name="required" value="yes"/>
      <xfweb:attribute name="cols" value="52"/>
      <xfweb:attribute name="rows" value="3"/>
      <xfweb:attribute name="value" value="${detalhe.AproveitamentoLenhosoAAVencida.tipoAproveitamento}" />
    </xfweb:field> 
	</td>
</tr>
<tr> 
  <td width="6%" nowrap valign="top" style="padding-top: 3px;"> <div align="left">Metodologia/Cálculo da Estimativa do Volume:&nbsp;</div></td>
  <td width="10%">&nbsp; 
	<xfweb:field name="AproveitamentoLenhosoAAVencida_metodoCalculoVolume" type="textarea" load="no"> 
      <xfweb:attribute name="validationmsg" value="Informe a Metodologia/Cálculo para Obtenção da Estimativa do Volume"/>
      <xfweb:attribute name="mask" value="TEXT"/>
      <xfweb:attribute name="required" value="yes"/>
      <xfweb:attribute name="cols" value="52"/>
      <xfweb:attribute name="rows" value="3"/>
      <xfweb:attribute name="value" value="${detalhe.AproveitamentoLenhosoAAVencida.metodoCalculoVolume}" />
    </xfweb:field> 
	</td>
</tr>
<tr> 
  <td width="6%" nowrap valign="top" style="padding-top: 3px;"> <div align="left">Objetivo da Atividade:&nbsp;</div></td>
  <td width="10%">&nbsp; 
	<xfweb:field name="AproveitamentoLenhosoAAVencida_objetivo" type="textarea" load="no"> 
      <xfweb:attribute name="validationmsg" value="Informe o Objetivo da Atividade"/>
      <xfweb:attribute name="mask" value="TEXT"/>
      <xfweb:attribute name="required" value="yes"/>
      <xfweb:attribute name="cols" value="52"/>
      <xfweb:attribute name="rows" value="3"/>
      <xfweb:attribute name="value" value="${detalhe.AproveitamentoLenhosoAAVencida.objetivo}" />
    </xfweb:field> 
	</td>
</tr>
<tr>
	<td width="16%" nowrap><div align="right">Número da ART:&nbsp;</div></td>
	<td>&nbsp; <xfweb:field name="AproveitamentoLenhosoAAVencida_numeroArt" load="no" type="text">
		<xfweb:attribute name="validationmsg" value="Informe o Número da ART" />
		<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
		<xfweb:attribute name="required" value="yes" />
		<xfweb:attribute name="maxlength" value="15" />
		<xfweb:attribute name="size" value="15" />
		<xfweb:attribute name="value" value="${detalhe.AproveitamentoLenhosoAAVencida.numeroArt}" />
	</xfweb:field></td>
</tr>
<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
<tr>
	<td width="6%" nowrap>
	<div align="left"><i><strong>Obs: As Áreas de Preservação Permanente e</strong></i></div>
	<div align="left"><i><strong>     Reserva Legal Deverão ser Incluídas </strong></i></div>
	<div align="left"><i><strong>     no Cadastro de Imóveis!</strong></i></div>
	</td>
</tr>
<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
<tr>
	<td colspan="4">
		<xfweb:xfaces name="section.header">
			<xfweb:attribute name="title" value="Espécies e Volumes Solicitados" />
		</xfweb:xfaces>
	</td>
</tr>

<tr>
	<td width="6%" nowrap>
	<div align="right">Espécies&nbsp;</div>
	</td>
	<td width="3%">&nbsp; <xfweb:field
		name="AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia" type="select-one" active="no">
		<xfweb:attribute name="validationmsg" value="Informe a Espécie a ser Aproveitada." />
		<xfweb:attribute name="mask" value="SELECTED" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="onchange" value="exibeCampoLenha(this);" />
		<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico"
			method="Essencia.findAll" />
	</xfweb:field></td>
	<td width="1%" nowrap>
	<div align="left">Serraria (m3)&nbsp;</div>
	</td>
	<td width="5%">&nbsp; <xfweb:field
		name="AproveitamentoLenhosoAAVencidaDestinoMaterial_serraria" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Serraria (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>


</tr>
<tr>
	<td width="1%" nowrap>
	<div align="right">Palanques e Mourões (m3)&nbsp;</div>
	</td>
	<td width="1%">&nbsp; <xfweb:field
		name="AproveitamentoLenhosoAAVencidaDestinoMaterial_palanquesMouroes" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Palanque e Mourões (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
	<td width="1%" nowrap>
	<div align="left">Postes e Lascas (m3)&nbsp;</div>
	</td>
	<td width="1%">&nbsp; <xfweb:field
		name="AproveitamentoLenhosoAAVencidaDestinoMaterial_postesLascas" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Postes e Lascas (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="1%" nowrap>
	<div align="right">Esticadores Firmes (m3)&nbsp;</div>
	</td>
	<td width="1%">&nbsp; <xfweb:field
		name="AproveitamentoLenhosoAAVencidaDestinoMaterial_esticadoresFirmes" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume do Material a ser Utilizado para Esticadores Firmes (m3)." />
		<xfweb:attribute name="mask" value="REAL" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="14" />
		<xfweb:attribute name="size" value="10" />
	</xfweb:field></td>
	<td width="1%" nowrap>
	<div align="left"><span id="labelLenha" style="display:none;">Lenha (m3)&nbsp;</span></div>
	</td>
	<td width="1%"><span id="campoLenha" style="display:none;">&nbsp; <xfweb:field
		name="AproveitamentoLenhosoAAVencidaDestinoMaterial_lenha" type="text" active="no">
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
	<td colspan="7">

<iframe width="100%" id="iframeEssencia" frameborder="0"
	src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/AproveitamentoLenhosoAAVencida/Essencia.jsp"></iframe>

	</td>

</tr>


<tr>
	<td colspan="4">
	<table class="tabshadow" width="100%" border="0" cellspacing="0"
		cellpadding="0" align="left">
		<tr>
			<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
				height="4"></td>--%>
		</tr>
	</table>
	</td>
</tr>

<!-- / TABs -->
</table>