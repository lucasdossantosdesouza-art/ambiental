<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
  <td width="16%" nowrap><div align="right"><h3>Suinocultura</h3></div></td>
  <td></td>
</tr>
<c:choose>
	<c:when test="${!empty detalhe.Suinocultura}">
	
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Sistema de Produção:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="0" maxFractionDigits="0" value="${detalhe.Suinocultura.sistemaProducao}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área de Implantação da Atividade:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Suinocultura.areaImplantacaoAtividade}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área de Terra Própria:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Suinocultura.areaTerraPropria}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área Arrendada de Terceiro:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Suinocultura.areaArrendadaTerceiro}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área de Parceria com Terceiros (ha):&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Suinocultura.areaParceriaTerceiro}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área de Cultura Anual Perm.:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Suinocultura.areaCulturaAnualPermanente}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área de Pastagens (ha):&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Suinocultura.areaPastagem}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área de Reserva Nativa (ha):&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Suinocultura.areaReservaNativa}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área de Reflorestamento (ha):&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Suinocultura.areaReflorestamento}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Descrição da Compatibilidade do Entorno:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.Suinocultura.descricaoCompatibilidadeEntorno}</td>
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
