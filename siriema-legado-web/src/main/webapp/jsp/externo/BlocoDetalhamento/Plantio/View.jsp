<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
	<td colspan="2" nowrap="nowrap"><h3>Informativo de Plantio de Reflorestamento</h3></td>
</tr>
<c:choose>
	<c:when test="${!empty detalhe.Plantio}">
	<tr>
	<tr>
		<td colspan="6">
		<table width="100%" border="0" cellspacing="0" cellpadding="0"	align="center">
			<tr>
				<td align="left" nowrap	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
				<table width="200" border="0" align="left" cellpadding="0"	cellspacing="0" class="tabData"	style="Filter: Alpha(opacity = 100)">
					<tr id="tabAbaDadosPlantio class="tabDataDivActive">
						<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"	height="24" width="16"></td>
						<td width="91%" align="center"	>Dados do Plantio</td>
						<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
					</tr>
				</table>
				</td>
			</tr>
		</table>
		<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<%--<td	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
			</tr>
		</table>
		<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<%--<td	background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
			</tr>
		</table>
		</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Espécie Florestal:&nbsp;</div></td>
		<td class="bold">&nbsp; ${detalhe.Plantio.especieFlorestal.nome_Cientifico}</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Área do Projeto de Reflorestamento(ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Plantio.areaProjetoReflorestamento}" /></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap>
			<div align="right">
				<c:if test="${detalhe.Plantio.unidadeMedida == 'METROS_CUBICOS'}">
					Volumetria Prevista(${detalhe.Plantio.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Plantio.unidadeMedida == 'ESTIRPE'}">
					Quantidade Prevista(${detalhe.Plantio.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Plantio.unidadeMedida == 'QUILOGRAMA'}">
					Quantidade Prevista(${detalhe.Plantio.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Plantio.unidadeMedida == 'LITRO'}">
					Volumetria Prevista(${detalhe.Plantio.unidadeMedida.nome}):&nbsp;
				</c:if>
			</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Plantio.volumetriaPrevista}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Área de Vegetação Remanescente(ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Plantio.areaVegetacaoRemanescente}" /></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Número Árvore/ha:&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Plantio.numeroArvoreHectare}" /></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Número Árvore/Área do Projeto:&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Plantio.numeroArvoreProjeto}" /></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"><div align="right">Objetivo:&nbsp;</div></td>
		<td class="bold">&nbsp; ${detalhe.Plantio.objetivo}</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Sistema Silvicultural:&nbsp;</div></td>
		<td class="bold">&nbsp; ${detalhe.Plantio.sistemaSilvicultural.nome}</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Data Início Plantio:&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatDate value="${detalhe.Plantio.dataInicioPlantio}"  pattern="dd/MM/yyyy"/></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Data Fim plantio:&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatDate value="${detalhe.Plantio.dataFimPlantio}"  pattern="dd/MM/yyyy"/></td>
	</tr>
	<tr>
		<td colspan="2" height="20" bgcolor="#FFFFFF" class="bold">&nbsp;MUDAS (PROCEDÊNCIA)</td>
	</tr>
	<c:if test="${detalhe.Plantio.clone == 1}">
		<tr>
			<td height="20" width="16%" nowrap><div align="right">Clone(s):&nbsp;</div></td>
			<td class="bold">&nbsp; Sim</td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap><div align="right">Procedência clone:&nbsp;</div></td>
			<td class="bold">&nbsp; ${detalhe.Plantio.procedenciaClone}</td>
		</tr>
	</c:if>
	<c:if test="${detalhe.Plantio.semente == 1}">
		<tr>
			<td height="20" width="16%" nowrap><div align="right">Sementes:&nbsp;</div></td>
			<td class="bold">&nbsp; Sim</td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap><div align="right">Procedência/Melhoramento:&nbsp;</div></td>
			<td class="bold">&nbsp; ${detalhe.Plantio.procedenciaMelhoramento}</td>
		</tr>
	</c:if>
	<tr>
		<td colspan="2" height="20" bgcolor="#FFFFFF" class="bold">&nbsp;SERÁ REALIZADO DESBASTE?</td>
	</tr>
	<c:if test="${detalhe.Plantio.desbaste == 1}">
		<tr>
			<td height="20" align="right">Resposta: &nbsp;</td>
			<td class="bold">&nbsp; Sim</td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap><div align="right">Nº Árvores:&nbsp;</div></td>
			<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Plantio.numeroArvoreDesbaste}" /></td>
		</tr>
	</c:if>
	<c:if test="${detalhe.Plantio.desbaste != 1}">
		<tr>
			<td height="20" align="right">Resposta: &nbsp;</td>
			<td class="bold">&nbsp; Não</td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap><div align="right">Tempo rotação(anos):&nbsp;</div></td>
			<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Plantio.tempoRotacao}" /></td>
		</tr>
	</c:if>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Plantio.distanciaImasul}</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"><div align="right">Informações Complementares:&nbsp;</div></td>
		<td class="bold">&nbsp; ${detalhe.Plantio.informacaoComplementar}</td>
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
	</c:when>
	<c:otherwise>
		<tr> 
		  <td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
</table>