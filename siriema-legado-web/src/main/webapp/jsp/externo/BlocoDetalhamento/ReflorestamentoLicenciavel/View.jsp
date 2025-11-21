<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
	<td width="16%" nowrap>
	<div align="right">
	<h3>Reflorestamento em Áreas do Pantanal</h3>
	</div>
	</td>
	<td></td>
</tr>
<c:choose>
	<c:when test="${!empty detalhe.ReflorestamentoLicenciavel}">

		<tr>
			<td height="20" width="16%" nowrap>
			<div align="right">Área do Projeto (ha):&nbsp;</div>
			</td>
			<td style="font-weight: bold">&nbsp;<fmt:formatNumber
				type="number" minFractionDigits="4" maxFractionDigits="4"
				value="${detalhe.ReflorestamentoLicenciavel.areaProjetoReflorestamento}" /></td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap>
			<div align="right">Volumetria Prevista (m3):&nbsp;</div>
			</td>
			<td style="font-weight: bold">&nbsp;<fmt:formatNumber
				type="number" minFractionDigits="4" maxFractionDigits="4"
				value="${detalhe.ReflorestamentoLicenciavel.volumetriaPrevista}" /></td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap>
			<div align="right">Quantidade de Mudas do Projeto:&nbsp;</div>
			</td>
			<td style="font-weight: bold">&nbsp;<fmt:formatNumber
				type="number" minFractionDigits="0" maxFractionDigits="0"
				value="${detalhe.ReflorestamentoLicenciavel.numeroMudaProjeto}" /></td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap><div align="right">Data Início Plantio:&nbsp;</div></td>
			<td class="bold">&nbsp; <fmt:formatDate value="${detalhe.ReflorestamentoLicenciavel.dataInicioPlantio}"  pattern="dd/MM/yyyy"/></td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap><div align="right">Data Fim plantio:&nbsp;</div></td>
			<td class="bold">&nbsp; <fmt:formatDate value="${detalhe.ReflorestamentoLicenciavel.dataFimPlantio}"  pattern="dd/MM/yyyy"/></td>
		</tr>
		<tr>
		<tr>
			<td width="16%" height="20" nowrap><div align="right">Tipo de Exploração:&nbsp;</div></td>
			<td class="bold">&nbsp; ${detalhe.ReflorestamentoLicenciavel.tipoExploracao.nome}</td>
		</tr>
		<tr>
			<td height="20" width="16%" nowrap>
			<div align="right">Porcent.de Corte (quando Desbaste)(%):&nbsp;</div>
			</td>
			<td style="font-weight: bold">&nbsp;<fmt:formatNumber
				type="number" minFractionDigits="2" maxFractionDigits="2"
				value="${detalhe.ReflorestamentoLicenciavel.porcentagemCorte}" /></td>
		</tr>
		<tr>
			<td width="16%" height="20" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
			<td class="bold">&nbsp;${detalhe.ReflorestamentoLicenciavel.distanciaImasul}</td>
		</tr>
		<tr> 
			<td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Objetivo:&nbsp;</div></td>
		  	<td style="font-weight: bold">&nbsp;${detalhe.ReflorestamentoLicenciavel.objetivo}</td>
		</tr>
			<td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Principais Técnicas a Utilizar:&nbsp;</div></td>
		  	<td style="font-weight: bold">&nbsp;${detalhe.ReflorestamentoLicenciavel.tecnicaUtilizada}</td>
		</tr>
		<tr>
			<td colspan="2">&nbsp;</td>
		</tr>

		<tr>

			<td colspan="6">
			<table width="100%" border="0" cellspacing="0" cellpadding="0"
				align="center">
				<tr>
					<td align="left" nowrap
						background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
					<table width="194" border="0" align="left" cellpadding="0"
						cellspacing="0" class="tabData"
						style="Filter: Alpha(opacity =           100)">
						<tr id="tabAbaTipoForno" class="tabDataDivActive">
							<td width="3%"><img
								src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"
								height="24" width="16"></td>
							<td width="91%" align="center"
								>
							Dados do Plantio</td>
							<td width="3%"><img
								src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif"
								height="24" width="16"></td>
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

			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td>
					<table width="100%" border="0" cellspacing="0" cellpadding="12"
						align="center">
						<tr>
							<td><!-- CABEÇALHO LISTAGEM -->
							<table id=ListHeader border="0" cellspacing="0" cellpadding="0"
								width="100%">
								<tr>
									<td width="23%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Espécie" />
									</xfweb:xfaces></td>
									<td width="12%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Área Ef.Plantio" />
									</xfweb:xfaces></td>
									<td width="12%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Muda/ha" />
									</xfweb:xfaces></td>
									<td width="8%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="C.Corte" />
									</xfweb:xfaces></td>
									<td width="12%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Sistema Silv." />
									</xfweb:xfaces></td>
									<td width="8%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Semente" />
									</xfweb:xfaces></td>
									<td width="22%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Clone" />
									</xfweb:xfaces></td>
								</tr>
							</table>
	
							<!-- / CABEÇALHO LISTAGEM -->
						<c:if test="${essenciasPlantio!=null and not empty essenciasPlantio}">
						<!-- REGISTROS -->
						<table class="List" width="100%" border="0" cellspacing="0"
							cellpadding="0">
							<c:forEach items="${essenciasPlantio}" var="item">
								<tr class="line" height="20">
									<c:set var="totalAreaPlantio" value="${item.areaEfetivoPlantio}"/>   
									<c:set var="totalMudasHa" value="${item.numeroMudaHectare}"/>   
									<td width="23%" nowrap>${item.especieFlorestal.nomeCientifico}</td>
									<td width="12%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${item.areaEfetivoPlantio}" /></td>
									<td width="12%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${item.numeroMudaHectare}" /></td>
									<td width="8%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="0" minFractionDigits="0" value="${item.cicloCorte}" /></td>
									<c:if test="${item.sistemaSilvicultural == 'MONOCULTURA'}">
										<td width="12%" align="center" nowrap>&nbsp;monocultura</td>
									</c:if>
									<c:if test="${item.sistemaSilvicultural == 'SILVIPASTORIL'}">
										<td width="12%" align="center" nowrap>&nbsp;silvipastoril</td>
									</c:if>
									<c:if test="${item.sistemaSilvicultural == 'AGROSILVIPASTORIL'}">
										<td width="12" align="center" nowrap>&nbsp;agrosilvipastoril</td>
									</c:if>
									<c:if test="${item.semente == 0}">
										<td width="8%" align="center" nowrap>Não</td>
									</c:if>
									<c:if test="${item.semente == 1}">
										<td width="8%" align="center" nowrap>Sim</td>
									</c:if>
									<td width="22%" align="center" nowrap>&nbsp;${item.clone}</td>
								</tr>
								<tr>
									<td height="1" colspan="7" width="100%" class="separatorLine"></td>
								</tr>
								<c:set var="totalGeralAreaPlantio" value="${totalGeralAreaPlantio + totalAreaPlantio}"/>   
								<c:set var="totalGeralMudasHa" value="${totalGeralMudasHa + totalMudasHa}"/>   
							</c:forEach>
							<table width="100%" border="0" cellspacing="0"	cellpadding="0">
								<tr>
									<td width="40%" align="left" nowrap><strong>Total Área Efetivo Plantio (ha) = <fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${totalGeralAreaPlantio}"/></strong></td>
									<td width="40%" align="right" nowrap><strong>Total Mudas/ha = <fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${totalGeralMudasHa}"/></strong></td>
								</tr>
							</table>
						</table>
						<!-- / REGISTROS -->
					</c:if> <c:if test="${empty essenciasPlantio}">
						<!-- SEM REGISTRO -->
						<table border=0 cellpadding=0 cellspacing=0 width=100%>
							<tr>
								<td align="center" height="50" width="100%">N&atilde;o
								existem Espécies associadas.</td>
							</tr>
							<tr>
								<td align="center" height="50" width="100%">&nbsp;</td>
							</tr>
						</table>
						<!-- / SEM REGISTRO -->
					</c:if></td>
				</tr>
			</table>

	</c:when>
	<c:otherwise>
		<tr>
			<td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
</table>