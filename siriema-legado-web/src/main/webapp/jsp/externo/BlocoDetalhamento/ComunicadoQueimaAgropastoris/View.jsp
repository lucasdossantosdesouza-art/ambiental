<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
  <td width="16%" nowrap><div align="right"><h3>Comunicado de Queima de Restos de Agropastoris</h3></div></td>
  <td></td>
</tr>
<c:choose>
	<c:when test="${!empty detalhe.ComunicadoQueima}">
	
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Tipo de Queima Controlada:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.ComunicadoQueima.tipoQueimaControlada.descricao}</td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área Total Queima Controlada (ha):&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.ComunicadoQueima.areaTotalQueimaControlada}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área da queima é limítrofe (vizinha) a alguma área de UC:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;
			    <c:if test="${detalhe.ComunicadoQueima.areaQueimaLimitrofe=='Sim'}">Sim</c:if>
			  	<c:if test="${detalhe.ComunicadoQueima.areaQueimaLimitrofe=='Não'}">Não</c:if>
			 </td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área contém restos de exploração florestal:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;
			  <c:if test="${detalhe.ComunicadoQueima.areaQueimaRestoExploracao=='Sim'}">Sim</c:if>
			  <c:if test="${detalhe.ComunicadoQueima.areaQueimaRestoExploracao=='Não'}">Não</c:if>
			  </td>
			</tr>
			<tr>
				<td width="16%" height="20" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
				<td class="bold">&nbsp;${detalhe.ComunicadoQueima.distanciaImasul}</td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Objetivo da Queima Controlada:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.ComunicadoQueima.objetivoQueimaControlada}</td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.ComunicadoQueima.informacaoComplementar}</td>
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