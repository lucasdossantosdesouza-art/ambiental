<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
  <td width="16%" nowrap><div align="right"><h3>Termo de Compensação em UC - TCUC</h3></div></td>
  <td></td>
</tr>

<c:choose>
	<c:when test="${!empty detalhe.Tcuc}">
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tcuc.distanciaImasul}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Área Existente para Reserva Legal (ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Tcuc.areaReservaLegal}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Área Inexistente para Reserva Legal (ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Tcuc.areaInexistenteReservaLegal}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">UC Beneficiada pela Doação de Área Equivalente:&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tcuc.uc}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Matrícula da Doação:&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tcuc.ucMatricula}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Folha:&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tcuc.ucFolha}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Livro:&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tcuc.ucLivro}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Comarca:&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tcuc.ucComarca}</td>
	</tr>

	</c:when>
	<c:otherwise>
		<tr> 
		  <td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
</table>