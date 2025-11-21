<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
	<tr>
		<td colspan="2" nowrap>
			<h3>Aproveitamento Lenhoso Oriundo de AA Vencida ou Para Uso
				Externo à Propriedade</h3>
		</td>
	</tr>
	<c:choose>
	<c:when test="${!empty detalhe.AproveitamentoLenhosoAAVencida}">
	<tr>
		<td height="20" width="16%" nowrap>
			<div align="right">Área Solicitada (ha):&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;<fmt:formatNumber
				type="number" minFractionDigits="4" maxFractionDigits="4"
				value="${detalhe.AproveitamentoLenhosoAAVencida.areaAutorizada}" /></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap>
			<div align="right">Volume Solicitado (m3):&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;<fmt:formatNumber
				type="number" minFractionDigits="2" maxFractionDigits="2"
				value="${detalhe.AproveitamentoLenhosoAAVencida.volumeTotalAutorizado}" /></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap>
			<div align="right">Área Remanescente (ha):&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;<fmt:formatNumber
				type="number" minFractionDigits="4" maxFractionDigits="4"
				value="${detalhe.AproveitamentoLenhosoAAVencida.areaRemanescente}" /></td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap>
			<div align="right">Outras Áreas	(ha):&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;<fmt:formatNumber
				type="number" minFractionDigits="4" maxFractionDigits="4"
				value="${detalhe.AproveitamentoLenhosoAAVencida.outrasAreas}" /></td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Distância
				da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.AproveitamentoLenhosoAAVencida.distanciaImasul}</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap>
			<div align="right">Formação Vegetal:&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;${detalhe.AproveitamentoLenhosoAAVencida.formacaoVegetalAutorizada}</td>
	</tr>
	<tr>
		<td colspan="2">&nbsp;</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap valign="top"
			style="padding-top: 3px;">
			<div align="right">Tipo de Aproveitamento Pretendido:&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;${detalhe.AproveitamentoLenhosoAAVencida.tipoAproveitamento}</td>
	</tr>
	<tr>
		<td colspan="2">&nbsp;</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap valign="top"
			style="padding-top: 3px;">
			<div align="right">Metodologia/Cálculo da Estimativa do
				Volume:&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;${detalhe.AproveitamentoLenhosoAAVencida.metodoCalculoVolume}</td>
	</tr>
	<tr>
		<td colspan="2">&nbsp;</td>
	</tr>
	<tr>
		<td height="20" width="16%" nowrap valign="top"
			style="padding-top: 3px;">
			<div align="right">Objetivo da Atividade:&nbsp;</div>
		</td>
		<td style="font-weight: bold">&nbsp;${detalhe.AproveitamentoLenhosoAAVencida.objetivo}</td>
	</tr>
	<tr>
		<td width="16%" height="20" nowrap><div align="right">Número da ART:&nbsp;</div></td>
		<td class="bold">&nbsp;${detalhe.AproveitamentoLenhosoAAVencida.numeroArt}</td>
	</tr>
	<tr>
		<td colspan="2">&nbsp;</td>
	</tr>

	<tr>
		<td colspan="2">
			<xfweb:xfaces name="section.header">
				<xfweb:attribute name="title" value="Espécies e Volumes Solicitados" />
			</xfweb:xfaces>

			<table width="100%" border="0" cellspacing="0" cellpadding="0" class="tabbox-inner">
				<tr>
					<td>
						<table width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
							<tr>
								<td>
									<!-- CABEÇALHO LISTAGEM -->
									<table id=ListHeader border="0" cellspacing="0" cellpadding="0" width="100%">
										<tr>
											<td width="20%" nowrap><xfweb:xfaces
													name="grid.header">
													<xfweb:attribute name="caption" value="Espécie" />
												</xfweb:xfaces></td>
											<td width="10%" nowrap><xfweb:xfaces
													name="grid.header">
													<xfweb:attribute name="caption" value="Serraria" />
												</xfweb:xfaces></td>
											<td width="13%" nowrap><xfweb:xfaces
													name="grid.header">
													<xfweb:attribute name="caption" value="Palanques/Mourões" />
												</xfweb:xfaces></td>
											<td width="12%" nowrap><xfweb:xfaces
													name="grid.header">
													<xfweb:attribute name="caption" value="Postes/Lascas" />
												</xfweb:xfaces></td>
											<td width="13%"><xfweb:xfaces name="grid.header">
													<xfweb:attribute name="caption"
														value="Esticadores Firmes" />
												</xfweb:xfaces></td>
											<td width="10%" nowrap><xfweb:xfaces
													name="grid.header">
													<xfweb:attribute name="caption" value="Lenha" />
												</xfweb:xfaces></td>
											<td width="11%" nowrap><xfweb:xfaces
													name="grid.header">
													<xfweb:attribute name="caption" value="Total (m3)" />
												</xfweb:xfaces></td>
										</tr>
									</table>
									<c:set var="essencias" value="${detalhe.AproveitamentoLenhosoAAVencida.aproveitamentoLenhosoAAVencidaDestinosMateriais}"></c:set>
									<!-- / CABEÇALHO LISTAGEM -->
									<c:if test="${essencias!=null and not empty essencias}">
									<!-- REGISTROS -->
									<table class="List" width="100%" border="0" cellspacing="0" cellpadding="0">
										<c:forEach items="${essencias}" var="item">
										<tr class="line" height="20">
											<c:set var="totalEspecie" value="${item.serraria+item.palanquesMouroes+item.postesLascas+item.esticadoresFirmes+item.lenha}" />
											<td width="20%">${item.essencia.nome}</td>
											<td width="10%" align="center" nowrap>&nbsp;<fmt:formatNumber
													maxFractionDigits="2" minFractionDigits="2"
													value="${item.serraria}" /></td>
											<td width="13%" align="center" nowrap>&nbsp;<fmt:formatNumber
													maxFractionDigits="2" minFractionDigits="2"
													value="${item.palanquesMouroes}" /></td>
											<td width="12%" align="center" nowrap>&nbsp;<fmt:formatNumber
													maxFractionDigits="2" minFractionDigits="2"
													value="${item.postesLascas}" /></td>
											<td width="13%" align="center" nowrap>&nbsp;<fmt:formatNumber
													maxFractionDigits="2" minFractionDigits="2"
													value="${item.esticadoresFirmes}" /></td>
											<td width="10%" align="center" nowrap>&nbsp;<fmt:formatNumber
													maxFractionDigits="2" minFractionDigits="2"
													value="${item.lenha}" /></td>
											<td width="11%" align="center" nowrap>&nbsp;<fmt:formatNumber
													maxFractionDigits="2" minFractionDigits="2"
													value="${totalEspecie}" /></td>
										</tr>
										<tr>
											<td height="1" colspan="7" width="100%"
												class="separatorLine"></td>
										</tr>
										<c:set var="totalGeral" value="${totalGeral + totalEspecie}" />
										</c:forEach>
										<tr>
											<td colspan="7">
												<table width="100%" border="0" cellspacing="0" cellpadding="0">
													<tr>
														<td width="30%" align="left" nowrap><strong>Total
																Geral (m3) = <fmt:formatNumber maxFractionDigits="2"
																	minFractionDigits="2" value="${totalGeral}" />
														</strong></td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
									<!-- / REGISTROS -->
									</c:if>
									<c:if test="${empty essencias}">
									<!-- SEM REGISTRO -->
									<table width="100%" border="0" cellspacing="0" cellpadding="0">
										<tr>
											<td align="center" height="50" width="100%">N&atilde;o
												existem Espécies associadas.</td>
										</tr>
										<tr>
											<td align="center" height="50" width="100%">&nbsp;</td>
										</tr>
									</table>
									<!-- / SEM REGISTRO -->
									</c:if>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</td>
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