<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/AproveitamentoLenhosoPequenoVolume/js/aproveitamentoLenhosoPequenoVolume.jsp?ModId=${ModId}"></script>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
<tr>
	<td colspan="2" nowrap="nowrap"><h3>Aproveitamento de Pequeno Volume de Material Lenhoso</h3></td>
</tr>

</tr>
<tr> 
  <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Descrição de Acesso ao Imóvel:&nbsp;</div></td>
  <td>&nbsp; 
	<xfweb:field name="AproveitamentoLenhosoPequenoVolume_descricaoAcessoImovel" type="textarea" load="no"> 
      <xfweb:attribute name="validationmsg" value="Descreva uma Rota de Acesso ao Imóvel"/>
      <xfweb:attribute name="mask" value="TEXT"/>
      <xfweb:attribute name="required" value="yes"/>
      <xfweb:attribute name="cols" value="73"/>
      <xfweb:attribute name="rows" value="8"/>
      <xfweb:attribute name="value" value="${detalhe.AproveitamentoLenhosoPequenoVolume.descricaoAcessoImovel}" />
    </xfweb:field> 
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
			<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr id="tabInterna"> 
                <td width="3%" class="tab-left"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                <td width="91%" align="center" class="tab-middle">Espécies e Volumes Solicitados</td>
                <td width="3%" class="tab-right"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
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
		name="AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia" type="select-one" active="no">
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
		name="AproveitamentoLenhosoPequenoVolumeQtdeExploravel_volumeExploravel" type="text" active="no">
		<xfweb:attribute name="validationmsg"
			value="Informe o Volume a ser Explorado (m3)." />
		<xfweb:attribute name="id" value="AproveitamentoLenhosoPequenoVolumeQtdeExploravel_volumeExploravel"/>	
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

<iframe width="100%" id="iframeEssencia"
	src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/AproveitamentoLenhosoPequenoVolume/Essencia.jsp" frameborder="0"></iframe>

	</td>

</tr>


<tr>
	<td colspan="6">
	<table class="tabshadow" width="100%" border="0" cellspacing="0"
		cellpadding="0" align="center">
		<tr>
			<td background="../../core/theme/Default/dg_bottom_shadow.gif"
				height="4"></td>
		</tr>
	</table>
	</td>
</tr>
<!-- / TABs -->
</table>