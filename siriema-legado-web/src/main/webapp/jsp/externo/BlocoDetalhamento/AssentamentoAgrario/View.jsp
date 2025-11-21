<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
  <td width="16%" nowrap><div align="right"><h3>Assentamento de Reforma Agrária</h3></div></td>
  <td></td>
</tr>
<c:choose>
	<c:when test="${!empty detalhe.AssentamentoAgrario}">
	
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Projeto de Assentamento:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.AssentamentoAgrario.projetoAssentamento}</td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Número de Famílias:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.AssentamentoAgrario.numeroFamilia}</td>
			</tr>
			<tr>
				<td width="16%" height="20" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
				<td class="bold">&nbsp;${detalhe.AssentamentoAgrario.distanciaImasul}</td>
			</tr>
			<tr>
				<td height="20" width="16%" nowrap>
				<div align="right">Área Remanescente (ha):&nbsp;</div>
				</td>
				<td style="font-weight: bold">&nbsp;<fmt:formatNumber
					type="number" minFractionDigits="0" maxFractionDigits="4"
					value="${detalhe.AssentamentoAgrario.areaRemanescente}" /></td>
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
			<tr>
			  <td colspan="2">&nbsp;</td>
			</tr>
	</c:when>
	<c:otherwise>
		<tr> 
		  <td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
</table>