<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
  <td width="16%" nowrap><div align="right"><h3>AA p/Corte em Reflorest.Licenciado ou</h3></div></td>
</tr>
<tr>
  <td><h3>Informativo de Corte</h3></td>
  <td></td>
</tr>
<c:choose>
	<c:when test="${!empty detalhe.Reflorestamento}">
	<tr>
		<td colspan="6">
		<table width="100%" border="0" cellspacing="0" cellpadding="0"	align="center">
			<tr>
				<td align="left" nowrap	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
				<table width="194" border="0" align="left" cellpadding="0"	cellspacing="0" class="tabData"	style="Filter: Alpha(opacity = 100)">
					<tr id="tabAbaAreaVolumesAutorizados" class="tabDataDivActive">
						<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"	height="24" width="16"></td>
						<td width="91%" align="center"	>Área/Volumes Solicit./Autoriz.</td>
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
		<td width="16%" height="20" nowrap><div align="right">Área Solicitada/Autorizada do Corte(ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Reflorestamento.areaAutorizadaCorte}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap>
			<div align="right">
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'METROS_CUBICOS'}">
					Volumetria Total do Corte(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'ESTIRPE'}">
					Quantidade Total do Corte(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'QUILOGRAMA'}">
					Quantidade Total do Corte(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'LITRO'}">
					Volumetria Total do Corte(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:if>
			</div>
		</td>
		<td class="bold">
			&nbsp; 
			<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Reflorestamento.volumetriaCorte}"></fmt:formatNumber>
		</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Volumetria Total Aprovada do CCRF(m3):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Reflorestamento.volumetriaCCRF}"></fmt:formatNumber></td>
	</tr>
	<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
	
	<tr>
		<td colspan="6">
		<table width="100%" border="0" cellspacing="0" cellpadding="0"	align="center">
			<tr>
				<td align="left" nowrap	background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
				<table width="194" border="0" align="left" cellpadding="0"	cellspacing="0" class="tabData"	style="Filter: Alpha(opacity = 100)">
					<tr id="tabAbaDadosFlorestaPlantada" class="tabDataDivActive">
						<td width="3%"><img	src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"	height="24" width="16"></td>
						<td width="91%" align="center"	>Dados da Floresta Plantada</td>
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
		<td width="16%" height="20" nowrap><div align="right">Espécie Florestal:&nbsp;</div></td>
		<td class="bold">&nbsp; ${detalhe.Reflorestamento.especieFlorestal.nome_Cientifico}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Área do Projeto de Reflorestamento(ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Reflorestamento.areaProjetoReflorestamento}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap><div align="right">Área de Vegetação Remanescente(ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Reflorestamento.areaVegetacaoRemanescente}" /></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Área de Corte(ha):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Reflorestamento.areaCorte}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Sistema Silvicultural:&nbsp;</div></td>
		<td class="bold">&nbsp; ${detalhe.Reflorestamento.sistemaSilvicultural.nome}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Número Árvore/ha:&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Reflorestamento.numeroArvoreHectare}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Número Árvore/Área de Corte:&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Reflorestamento.numeroArvoreAreaCorte}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap>
			<div align="right">
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'METROS_CUBICOS'}">
					Volume Mensurado(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'ESTIRPE'}">
					Quantidade Mensurada(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'QUILOGRAMA'}">
					Quantidade Mensurada(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'LITRO'}">
					Volume Mensurado(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:if>
		 	</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Reflorestamento.volumeMensurado}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">DAP Médio(m):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Reflorestamento.dapMedio}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Altura Média(m):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Reflorestamento.alturaMedia}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Tipo de Exploração:&nbsp;</div></td>
		<td class="bold">&nbsp; ${detalhe.Reflorestamento.tipoExploracao.nome}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Porcentagem de Corte (quando Desbaste)(%):&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${detalhe.Reflorestamento.porcentagemCorte}"></fmt:formatNumber></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Data Início Corte:&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatDate value="${detalhe.Reflorestamento.dataInicioCorte}"  pattern="dd/MM/yyyy"/></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Data Fim Corte:&nbsp;</div></td>
		<td class="bold">&nbsp; <fmt:formatDate value="${detalhe.Reflorestamento.dataFimCorte}"  pattern="dd/MM/yyyy"/></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Nº Informativo Plantio:&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;${detalhe.Reflorestamento.numeroInformativoPlantio}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.Reflorestamento.distanciaImasul}</td>
	</tr>
	<tr> 
		<td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares:&nbsp;</div></td>
	  	<td style="font-weight: bold">&nbsp;${detalhe.Reflorestamento.informacaoComplementar}</td>
	</tr>
	</c:when>
	<c:otherwise>
		<tr> 
		  <td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
</table>