<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
	<tr>
		<td width="16%" nowrap>
		<div align="right">	<h3> Assentamento de Reforma Agrária</h3></div>
		</td>
		<td></td>
	</tr>

    <tr> 
      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Projeto de Assentamento:&nbsp;</div></td>
      <td>&nbsp; 
		<xfweb:field name="AssentamentoAgrario_projetoAssentamento" type="text" load="no"> 
          <xfweb:attribute name="validationmsg" value="Informe o Projeto de Assentamento"/>
          <xfweb:attribute name="mask" value="TEXT"/>
          <xfweb:attribute name="required" value="no"/>
          <xfweb:attribute name="maxlength" value="80"/>
          <xfweb:attribute name="size" value="80"/>
		  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
          <xfweb:attribute name="value" value="${detalhe.AssentamentoAgrario.projetoAssentamento}" />
	    </xfweb:field> 
	  </td>
    </tr>

    <tr> 
      <td width="16%" nowrap> <div align="right">Número de Famílias:&nbsp;</div></td>
 	  <td>&nbsp; 
		<xfweb:field name="AssentamentoAgrario_numeroFamilia" type="text" load="no"> 
          <xfweb:attribute name="validationmsg" value="Informe o Número de Famílias a Serem Assentadas"/>
          <xfweb:attribute name="mask" value="INTEGER"/>
          <xfweb:attribute name="required" value="yes"/>
          <xfweb:attribute name="maxlength" value="8"/>
          <xfweb:attribute name="size" value="8"/>
          <xfweb:attribute name="value" value="${detalhe.AssentamentoAgrario.numeroFamilia}" />
        </xfweb:field> 
	  </td>
    </tr>

	<fmt:formatNumber var="areaRemanescente" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.AssentamentoAgrario.areaRemanescente}"></fmt:formatNumber>
	<tr>
		<td width="16%" nowrap>
		<div align="right">Área Remanescente (ha):&nbsp;</div>
		</td>
		<td>&nbsp; <xfweb:field name="AssentamentoAgrario_areaRemanescente"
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

	<tr>
		<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="AssentamentoAgrario_distanciaImasul" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
			<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="3" />
			<xfweb:attribute name="size" value="3" />
			<xfweb:attribute name="value" value="${detalhe.AssentamentoAgrario.distanciaImasul}" />
		</xfweb:field></td>
	</tr>
   <tr> 
 	  <td>&nbsp;</td>
	</tr>
<tr>
	<td colspan="2">
		<table class="tabshadow" width="100%" border="0" cellspacing="0"
			cellpadding="0" align="center">
			<tr>
				<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"	height="4"></td>--%>
			</tr>
		</table>
	</td>
</tr>
</table>