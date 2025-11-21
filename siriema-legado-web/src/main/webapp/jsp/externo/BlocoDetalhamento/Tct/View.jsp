<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
	<tr>
		<td width="16%" nowrap>
			<div align="right">
				<h3>Título de Cotas - TCT</h3>
			</div>
		</td>
		<td></td>
	</tr>
	<c:choose>
		<c:when test="${!empty detalhe.Tct}">

			<tr>
				<td height="20" width="16%" nowrap>
					<div align="right">Área Requerida (NºCotas) (ha):&nbsp;</div>
				</td>
				<td style="font-weight: bold">&nbsp;<fmt:formatNumber
						type="number" minFractionDigits="0" maxFractionDigits="4"
						value="${detalhe.Tct.cotas}" /></td>
			</tr>
			<tr>
				<td height="20" width="16%" nowrap>
					<div align="right">Desmembramento ou Retificação do Título Nº:&nbsp;</div>
				</td>
				<td style="font-weight: bold">&nbsp;${detalhe.Tct.tituloDesmembramentoRetificacao} </td>
			</tr>
			<tr>
				<td height="20" width="16%" nowrap><div align="right">Regime:&nbsp;</div></td>
				<c:if test="${detalhe.Tct.regime == 'SERVIDAO_FLORESTAL'}">
					<td class="bold">&nbsp; Servidão Florestal</td>
				</c:if>
				<c:if test="${detalhe.Tct.regime == 'RESERVA_LEGAL'}">
					<td class="bold">&nbsp; Reserva Legal</td>
				</c:if>
			</tr>
			<tr>
				<td height="20" width="16%" nowrap>
					<div align="right">Tipologia(s) Vegetal(is):&nbsp;</div>
				</td>
				<td style="font-weight: bold">&nbsp;${detalhe.Tct.tipologiaVegetal}</td>
			</tr>
			<tr>
				<td height="20" width="16%" nowrap>
					<div align="right">Microbacia Hidrográfica:&nbsp;</div>
				</td>
				<td style="font-weight: bold">&nbsp;${detalhe.Tct.microbaciaImovel}</td>
			</tr>
			<tr>
				<td height="20" width="16%" nowrap>
					<div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div>
				</td>
				<td style="font-weight: bold">&nbsp;${detalhe.Tct.distanciaImasul}</td>
			</tr>
			<tr>
				<td height="20" width="16%" nowrap>	<div align="right">Validade:&nbsp;</div></td>
				<c:if test="${detalhe.Tct.validade == null}">
					<td class="bold">&nbsp; Perpétuo</td>
				</c:if>
				<c:if test="${detalhe.Tct.validade != null}">
					<td style="font-weight: bold">&nbsp;${detalhe.Tct.validade} anos</td>
				</c:if>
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
									   style="Filter: Alpha(opacity = 100)">
									<tr id="tabAbaImovel" class="tabDataDivActive">
										<td width="3%"><img
												src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"
												height="24" width="16"></td>
										<td width="91%" align="center"
										>
											Imóvel(is) Beneficiado(s)</td>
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
													<td width="40%" nowrap><xfweb:xfaces name="grid.header">
														<xfweb:attribute name="caption" value="Proprietário" />
													</xfweb:xfaces></td>
													<td width="48%" nowrap><xfweb:xfaces name="grid.header">
														<xfweb:attribute name="caption" value="Imóvel" />
													</xfweb:xfaces></td>
													<td width="12%" nowrap><xfweb:xfaces name="grid.header">
														<xfweb:attribute name="caption" value="Cotas" />
													</xfweb:xfaces></td>
												</tr>
											</table>
											<!-- / CABEÇALHO LISTAGEM -->
											<c:if test="${imoveis!=null and not empty imoveis}">
												<!-- REGISTROS -->
												<table class="List" width="100%" border="0" cellspacing="0"	cellpadding="0">
													<c:forEach items="${imoveis}" var="item">
														<tr class="line" height="20">
															<td width="40%">${item.imovel.pessoa.nomePessoa}</td>
															<td width="48%">${item.imovel.nome}</td>
															<td width="12%"><fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${item.cotas}"/></td>
														</tr>
														<tr>
															<td height="1" colspan="4" width="100%" class="separatorLine"></td>
														</tr>
													</c:forEach>
												</table>
												<!-- / REGISTROS -->
											</c:if> <c:if test="${empty imoveis}">
												<!-- SEM REGISTRO -->
												<table border=0 cellpadding=0 cellspacing=0 width=100%>
													<tr>
														<td align="center" height="50" width="100%">N&atilde;o
															existem Imovéis Beneficiados.</td>
													</tr>
													<tr>
														<td align="center" height="50" width="100%">&nbsp;</td>
													</tr>
												</table>
												<!-- / SEM REGISTRO -->
											</c:if></td>
									</tr>
								</table>

							</td>

						</tr>
					</table>
				</td>

			</tr>

			<td colspan="2">
				<table class="tabshadow" width="100%" border="0" cellspacing="0"
					   cellpadding="0" align="center">
					<tr>
							<%--<td
                                background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
                                height="4"></td>--%>
					</tr>
				</table>
			</td>
		</c:when>
		<c:otherwise>
			<tr>
				<td colspan="2">Nenhum registro encontrado!</td>
			</tr>
		</c:otherwise>
	</c:choose>
</table>