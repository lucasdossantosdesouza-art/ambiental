<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
  <td width="16%" nowrap>
  <div align="right"><h3>Termo de Compromisso de Restauração</h3></div></td>
</tr>
<tr>
  <td><h3>em Condomínio - TCRC</h3></td>
  <td></td>
</tr>

<c:choose>
	<c:when test="${!empty detalhe.Tcrc}">
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Área a Ser Restaurada para Reserva Legal (ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Tcrc.areaInexistenteReservaLegal}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Duração Prevista p/Executar o Proj.Técnico (anos):&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tcrc.periodoProjetoTecnico}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Tcrc.distanciaImasul}</td>
	</tr>
	</c:when>
	<c:otherwise>
		<tr> 
		  <td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
</table>