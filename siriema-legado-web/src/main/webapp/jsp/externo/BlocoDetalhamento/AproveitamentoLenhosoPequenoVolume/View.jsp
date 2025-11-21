<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
	<td colspan="2" nowrap="nowrap"><h3>Aproveitamento de Pequeno Volume de Material Lenhoso</h3></td>
</tr>
<c:choose>
	<c:when test="${!empty detalhe.AproveitamentoLenhosoPequenoVolume}">

		<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Descrição de Acesso ao Imóvel:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.AproveitamentoLenhosoPequenoVolume.descricaoAcessoImovel}</td>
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
						<tr id="tabAbaEssencia" class="tabDataDivActive">
							<td width="3%"><img
								src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"
								height="24" width="16"></td>
							<td width="91%" align="center"
								>
							Espécies e Volumes Solicitados</td>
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
					<table width="100%" border="0" cellspacing="0" cellpadding="2"
						align="center">
						<tr>
							<td><!-- CABEÇALHO LISTAGEM -->
							<table id=ListHeader border="0" cellspacing="0" cellpadding="0"
								width="100%">
								<tr>
									<td width="30%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Espécie" />
									</xfweb:xfaces></td>
									<td width="20%" nowrap><xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Volume Exploravel" />
									</xfweb:xfaces></td>
								</tr>
							</table>
							<c:set var="essencias"
								value="${detalhe.AproveitamentoLenhosoPequenoVolume.aproveitamentoLenhosoPequenoVolumeQtdeExploraveis}"></c:set> <!-- / CABEÇALHO LISTAGEM -->
							<c:if test="${essencias!=null and not empty essencias}">
								<!-- REGISTROS -->
								<table class="List" width="100%" border="0" cellspacing="0"
									cellpadding="0">
									<c:forEach items="${essencias}" var="item">
										<tr class="line" height="20">
											<c:set var="totalEspecie" value="${item.volumeExploravel}"/>   
											<td width="30%">${item.essencia.nome}</td>
											<td width="20%" align="center" nowrap>&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${item.volumeExploravel}" /></td>
										</tr>
										<tr>
											<td height="1" colspan="2" width="100%" class="separatorLine"></td>
										</tr>
										<c:set var="totalGeral" value="${totalGeral + totalEspecie}"/>   
									</c:forEach>
									<table width="100%" border="0" cellspacing="0"	cellpadding="0">
										<tr>
											<td width="30%" align="left" nowrap><strong>Total Geral (m3) = <fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${totalGeral}"/></strong></td>
										</tr>
									</table>
						</table>
						<!-- / REGISTROS -->
						</c:if> <c:if test="${empty essencias}">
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