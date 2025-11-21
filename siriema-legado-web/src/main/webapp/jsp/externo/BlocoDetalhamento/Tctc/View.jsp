<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
  <td width="16%" nowrap><div align="right"><h3>Termo de Compensação por Título de Cotas - TCTC</h3></div></td>
  <td></td>
</tr>

<c:choose>
	<c:when test="${!empty detalhe.Tctc}">
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tctc.distanciaImasul}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Área Existente para Reserva Legal (ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Tctc.areaReservaLegal}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Área Inexistente para Reserva Legal (ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Tctc.areaInexistenteReservaLegal}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Nº do TCT p/Compensação da Res.Legal:&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tctc.tct}</td>
	</tr>
		<tr>
			<td height="20" width="16%" nowrap>	<div align="right">Validade:&nbsp;</div></td>
			<c:if test="${detalhe.Tctc.validade == null}">
				<td class="bold">&nbsp; Perpétuo</td>
			</c:if>
			<c:if test="${detalhe.Tctc.validade != null}">
				<td style="font-weight: bold">&nbsp;${detalhe.Tctc.validade} anos</td>
			</c:if>
		</tr>

	</c:when>
	<c:otherwise>
		<tr> 
		  <td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
</table>