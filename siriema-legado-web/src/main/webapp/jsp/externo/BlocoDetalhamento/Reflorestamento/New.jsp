<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ page import="br.com.nexen.florestal.model.detalhe.*, java.util.HashMap" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>

<fmt:formatNumber var="areaProjetoReflorestamento" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Reflorestamento.areaProjetoReflorestamento}"/>
<fmt:formatNumber var="areaVegetacaoRemanescente" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Reflorestamento.areaVegetacaoRemanescente}"/>
<fmt:formatNumber var="areaCorte" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Reflorestamento.areaCorte}"/>
<fmt:formatNumber var="numeroArvoreHectare" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Reflorestamento.numeroArvoreHectare}"/>
<fmt:formatNumber var="numeroArvoreAreaCorte" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Reflorestamento.numeroArvoreAreaCorte}"/>
<fmt:formatNumber var="volumeMensurado" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Reflorestamento.volumeMensurado}"/>
<fmt:formatNumber var="dapMedio" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Reflorestamento.dapMedio}"/>
<fmt:formatNumber var="alturaMedia" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Reflorestamento.alturaMedia}"/>
<fmt:formatNumber var="porcentagemCorte" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Reflorestamento.porcentagemCorte}"/>
<fmt:formatDate var="dataInicioCorte" value="${detalhe.Reflorestamento.dataInicioCorte}" pattern="dd/MM/yyyy" />
<fmt:formatDate var="dataFimCorte" value="${detalhe.Reflorestamento.dataFimCorte}" pattern="dd/MM/yyyy" />
<fmt:formatNumber var="areaAutorizadaCorte" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Reflorestamento.areaAutorizadaCorte}"/>
<fmt:formatNumber var="volumetriaCCRF" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Reflorestamento.volumetriaCCRF}"/>
<fmt:formatNumber var="volumetriaCorte" maxFractionDigits="2" minFractionDigits="2" value="${detalhe.Reflorestamento.volumetriaCorte}"/>

<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

	<tr>
		<td colspan="2" nowrap="nowrap"><h3>AA p/Corte em Reflorest.Licenciado ou Informativo de Corte</h3></td>
	</tr>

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

	<c:if test="${processo.empreendimento.tipoEmpreendimento.item eq '9.9.0'
			or processo.empreendimento.tipoEmpreendimento.item eq '9.9.1'}">
		<fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${processo.empreendimento.areaInformada}"></fmt:formatNumber>
		<tr>
			<td width="16%" nowrap>
				<div align="right">Área Solicitada/Autorizada de Corte(ha):&nbsp;</div>
			</td>
			<td width="10%">&nbsp;
				<c:out value="${areaAutorizada}"></c:out>
			</td>
		</tr>
	</c:if>

	<c:if test="${!(processo.empreendimento.tipoEmpreendimento.item eq '9.9.0'
			or processo.empreendimento.tipoEmpreendimento.item eq '9.9.1')}">

		<tr>
			<td width="16%" nowrap><div align="right">Área Solicitada/Autorizada de Corte(ha):&nbsp;</div></td>
			<td>&nbsp; <xfweb:field name="Reflorestamento_areaAutorizadaCorte" load="no" type="text">
				<xfweb:attribute name="validationmsg" value="Informe a área a ser Autorizada de corte(ha)" />
				<xfweb:attribute name="mask" value="FOURDECIMAL" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="maxlength" value="23" />
				<xfweb:attribute name="size" value="23" />
				<xfweb:attribute name="value" value="${areaAutorizadaCorte}" />
			</xfweb:field></td>
		</tr>

	</c:if>

	<tr>
		<td width="16%" nowrap><div id="labelTotalCorte" align="right">
			<c:choose>
				<c:when test="${detalhe.Reflorestamento.unidadeMedida == 'METROS_CUBICOS'}">
					Volumetria Total do Corte(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:when>
				<c:when test="${detalhe.Reflorestamento.unidadeMedida == 'ESTIRPE'}">
					Quantidade Total do Corte(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:when>
				<c:when test="${detalhe.Reflorestamento.unidadeMedida == 'QUILOGRAMA'}">
					Quantidade Total do Corte(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:when>
				<c:when test="${detalhe.Reflorestamento.unidadeMedida == 'LITRO'}">
					Volumetria Total do Corte(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:when>
				<c:otherwise>
					Volumetria Total do Corte(m3):&nbsp;
				</c:otherwise>
			</c:choose>
		</div></td>
		<td width="34%">
			&nbsp;
			<xfweb:field name="Reflorestamento_volumetriaCorte" load="no" type="text">
				<xfweb:attribute name="validationmsg" value="Informe a Volumetria Total do Corte(m3)" />
				<xfweb:attribute name="mask" value="REAL" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="maxlength" value="21" />
				<xfweb:attribute name="size" value="21" />
				<xfweb:attribute name="value" value="${volumetriaCorte}" />
			</xfweb:field>
			&nbsp;
			&nbsp;
			&nbsp;
			Unidade de Medida:
			&nbsp;
			<xfweb:field name="Reflorestamento_unidadeMedida" load="no" type="select-one">
				<xfweb:attribute name="validationmsg" value="Informe a Unidade de Medida" />
				<xfweb:attribute name="id" value="unidadeMedidaReflorestamento"/>
				<xfweb:attribute name="mask" value="SELECTED" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="size" value="10" />
				<xfweb:attributes-enum enumClass="Reflorestamento.UnidadeMedida" text="nome"/>
				<xfweb:attribute name="onchange" value="changeUnidadeR();"/>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'METROS_CUBICOS'}">
					<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.UnidadeMedida.METROS_CUBICOS.ordinal())%>"/>
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'ESTIRPE'}">
					<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.UnidadeMedida.ESTIRPE.ordinal())%>"/>
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'QUILOGRAMA'}">
					<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.UnidadeMedida.QUILOGRAMA.ordinal())%>"/>
				</c:if>
				<c:if test="${detalhe.Reflorestamento.unidadeMedida == 'LITRO'}">
					<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.UnidadeMedida.LITRO.ordinal())%>"/>
				</c:if>
			</xfweb:field>
		</td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Total Aprovada do CCRF (m³)(*):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_volumetriaCCRF" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a Volumetria Total Aprovada do CCRF(m3)" />
			<xfweb:attribute name="mask" value="REAL" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="21" />
			<xfweb:attribute name="size" value="21" />
			<xfweb:attribute name="value" value="${volumetriaCCRF}" />
		</xfweb:field></td>
	</tr>
	<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
	<tr>
		<td width="16%" nowrap>
			<div align="left"><i><strong>Obs: A Volumetria Total Aprovada do CCRF é de</strong></i></div>
			<div align="left"><i><strong>     Preenchimento OBRIGATÓRIO caso a Solicitação</strong></i></div>
			<div align="left"><i><strong>     seja de AA p/Corte em Reflorest.Licenciado</strong></i></div>
		</td>
	</tr>
	<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>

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
		<td width="16%" nowrap><div align="right">Espécie Florestal:&nbsp;</div></td>
		<td>&nbsp;
			<xfweb:field name="Reflorestamento_especieFlorestal.pkEssencia" load="no" type="select-one">
				<xfweb:attribute name="validationmsg" value="Informe a espécie florestal" />
				<xfweb:attribute name="mask" value="SELECTED" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="size" value="10" />
				<xfweb:attribute name="optiontitle" value="Informe a espécie florestal" />
				<xfweb:attributes-model value="pkEssencia" text="nome_Cientifico" method="Essencia.findAll"/>
				<xfweb:attribute name="value" value="${detalhe.Reflorestamento.especieFlorestal.pkEssencia}" />
			</xfweb:field></td>
	</tr>

	<tr>
		<td width="16%" nowrap><div align="right">Área do Projeto de Reflorestamento(ha):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_areaProjetoReflorestamento" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a área do projeto de Reflorestamento(ha)" />
			<xfweb:attribute name="mask" value="FOURDECIMAL" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="23" />
			<xfweb:attribute name="size" value="23" />
			<xfweb:attribute name="value" value="${areaProjetoReflorestamento}" />
		</xfweb:field></td>
	</tr>

	<tr>
		<td width="16%" nowrap> <div align="right">&Aacute;rea de Vegetação Remanescente (ha):&nbsp;</div></td>
		<td>&nbsp; 	<xfweb:field name="Reflorestamento_areaVegetacaoRemanescente" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a Área de Vegetação Remanescente do Imóvel (ha)."/>
			<xfweb:attribute name="mask" value="FOURDECIMAL"/>
			<xfweb:attribute name="required" value="yes"/>
			<xfweb:attribute name="maxlength" value="23"/>
			<xfweb:attribute name="size" value="23"/>
			<xfweb:attribute name="value" value="${areaVegetacaoRemanescente}" />
		</xfweb:field>
		</td>
	</tr>

	<tr>
		<td width="16%" nowrap><div align="right">Área de Corte(ha):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_areaCorte" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a área de corte(ha)" />
			<xfweb:attribute name="mask" value="FOURDECIMAL" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="23" />
			<xfweb:attribute name="size" value="23" />
			<xfweb:attribute name="value" value="${areaCorte}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Sistema Silvicultural:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_sistemaSilvicultural" load="no" type="select-one">
			<xfweb:attribute name="validationmsg" value="Informe o sistema silvicultural" />
			<xfweb:attribute name="mask" value="SELECTED" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="optiontitle" value="Informe o sistema silvicultural" />
			<xfweb:attributes-enum enumClass="Reflorestamento.SistemaSilvicultural" text="nome"/>
			<c:if test="${detalhe.Reflorestamento.sistemaSilvicultural == 'MONOCULTURA'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.SistemaSilvicultural.MONOCULTURA.ordinal())%>"/>
			</c:if>
			<c:if test="${detalhe.Reflorestamento.sistemaSilvicultural == 'SILVIPASTORIL'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.SistemaSilvicultural.SILVIPASTORIL.ordinal())%>"/>
			</c:if>
			<c:if test="${detalhe.Reflorestamento.sistemaSilvicultural == 'AGROSILVIPASTORIL'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.SistemaSilvicultural.AGROSILVIPASTORIL.ordinal())%>"/>
			</c:if>
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Número Árvore/ha:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_numeroArvoreHectare" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o número de árvores por hectare" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="21" />
			<xfweb:attribute name="size" value="21" />
			<xfweb:attribute name="mask" value="REAL" />
			<xfweb:attribute name="value" value="${numeroArvoreHectare}" />
		</xfweb:field>
		</td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Número Árvore/Área de Corte:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_numeroArvoreAreaCorte" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o número de árvores por área de corte" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="21" />
			<xfweb:attribute name="size" value="21" />
			<xfweb:attribute name="mask" value="REAL" />
			<xfweb:attribute name="value" value="${numeroArvoreAreaCorte}" />
		</xfweb:field>
		</td>
	</tr>
	<tr>
		<td width="16%" nowrap><div id="labelVolumeMensurado" align="right">
			<c:choose>
				<c:when test="${detalhe.Reflorestamento.unidadeMedida == 'METROS_CUBICOS'}">
					Volume Mensurado(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:when>
				<c:when test="${detalhe.Reflorestamento.unidadeMedida == 'ESTIRPE'}">
					Quantidade Mensurada(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:when>
				<c:when test="${detalhe.Reflorestamento.unidadeMedida == 'QUILOGRAMA'}">
					Quantidade Mensurada(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:when>
				<c:when test="${detalhe.Reflorestamento.unidadeMedida == 'LITRO'}">
					Volume Mensurado(${detalhe.Reflorestamento.unidadeMedida.nome}):&nbsp;
				</c:when>
				<c:otherwise>
					Volume Mensurado(m3):&nbsp;
				</c:otherwise>
			</c:choose>
		</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_volumeMensurado" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o volume mensurado(m3)" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="21" />
			<xfweb:attribute name="size" value="21" />
			<xfweb:attribute name="mask" value="REAL" />
			<xfweb:attribute name="value" value="${volumeMensurado}" />
		</xfweb:field>
		</td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">DAP Médio(m):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_dapMedio" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe o DAP médio(m)" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="21" />
			<xfweb:attribute name="size" value="21" />
			<xfweb:attribute name="mask" value="REAL" />
			<xfweb:attribute name="value" value="${dapMedio}" />
		</xfweb:field>
		</td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Altura Média(m):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_alturaMedia" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a altura média(m)" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="12" />
			<xfweb:attribute name="size" value="12" />
			<xfweb:attribute name="mask" value="REAL" />
			<xfweb:attribute name="value" value="${alturaMedia}" />
		</xfweb:field>
		</td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Tipo de Exploração:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_tipoExploracao" load="no" type="select-one">
			<xfweb:attribute name="validationmsg" value="Informe o tipo de exploração" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="10" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="mask" value="SELECTED" />
			<xfweb:attribute name="optiontitle" value="Informe o tipo de exploração" />
			<xfweb:attributes-enum enumClass="Reflorestamento.TipoExploracao" text="nome"/>
			<c:if test="${detalhe.Reflorestamento.tipoExploracao == 'DESBASTE_SELETIVO'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.TipoExploracao.DESBASTE_SELETIVO.ordinal())%>"/>
			</c:if>
			<c:if test="${detalhe.Reflorestamento.tipoExploracao == 'DESBASTE_SISTEMATICO'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.TipoExploracao.DESBASTE_SISTEMATICO.ordinal())%>"/>
			</c:if>
			<c:if test="${detalhe.Reflorestamento.tipoExploracao == 'CORTE_RASO'}">
				<xfweb:attribute name="value" value="<%=String.valueOf(Reflorestamento.TipoExploracao.CORTE_RASO.ordinal())%>"/>
			</c:if>
		</xfweb:field>
		</td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Porcentagem de Corte (quando Desbaste)(%):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_porcentagemCorte" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a Porcentagem de Corte quando o Tipo de Exploração for Desbaste(%)" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="6" />
			<xfweb:attribute name="size" value="6" />
			<xfweb:attribute name="mask" value="REAL" />
			<xfweb:attribute name="value" value="${porcentagemCorte}" />
		</xfweb:field>
		</td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Data Início Corte:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field	name="Reflorestamento_dataInicioCorte" load="no" type="date">
			<xfweb:attribute name="validationmsg" value="Informe a data de início de corte" />
			<xfweb:attribute name="mask" value="DATE" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="10" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="value" value="${dataInicioCorte}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Data Fim Corte:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field	name="Reflorestamento_dataFimCorte" load="no" type="date">
			<xfweb:attribute name="validationmsg" value="Informe a data de término de corte" />
			<xfweb:attribute name="mask" value="DATE" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="10" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="value" value="${dataFimCorte}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap>
			<div align="right">Nº do Informativo de Plantio:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_numeroInformativoPlantio"	type="text" load="no">
			<xfweb:attribute name="validationmsg" value="Informe o Número do Informativo de Plantio Protocolado no Órgão Ambiental como Etapa Obrigatória para Solicitar o Corte de Reflorestamento" />
			<xfweb:attribute name="mask" value="TEXT" />
			<xfweb:attribute name="required" value="no" />
			<xfweb:attribute name="maxlength" value="10" />
			<xfweb:attribute name="size" value="10" />
			<xfweb:attribute name="value" value="${detalhe.Reflorestamento.numeroInformativoPlantio}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_distanciaImasul" load="no" type="text">
			<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
			<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
			<xfweb:attribute name="required" value="yes" />
			<xfweb:attribute name="maxlength" value="3" />
			<xfweb:attribute name="size" value="3" />
			<xfweb:attribute name="value" value="${detalhe.Reflorestamento.distanciaImasul}" />
		</xfweb:field></td>
	</tr>
	<tr>
		<td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares:&nbsp;</div></td>
		<td>&nbsp; <xfweb:field name="Reflorestamento_informacaoComplementar" type="textarea" load="no">
			<xfweb:attribute name="validationmsg" value="Descreva as informações complementares que julgue necessário"/>
			<xfweb:attribute name="mask" value="TEXT"/>
			<xfweb:attribute name="required" value="no"/>
			<xfweb:attribute name="cols" value="80"/>
			<xfweb:attribute name="rows" value="10"/>
			<xfweb:attribute name="value" value="${detalhe.Reflorestamento.informacaoComplementar}" />
		</xfweb:field></td>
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
		<td colspan="2"><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /><br /></td>
	</tr>
</table>