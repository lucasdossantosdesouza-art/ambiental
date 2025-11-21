<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../core/theme/Default/themeINI.jsp"%>
<%@ page
	import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute(
			"FLORESTAL.PESSOA");
	XContext.logger.debug("Pessoa: " + pessoa.getPkPessoa().toString());
	Integer pk = null;
	String OId = request.getParameter("OId");
	if (OId != null && !OId.equals("null")) {
		pk = new Integer(OId.toString());
	}
%>
<xfweb:template>
	<xfweb:security type="request"
		action="SOLICITARDECLARACAOATIVIDADEISENTAS" notification="yes">
		<html>
		<head>
		<title>Solicitação de Declaração Ambiental de Atividade Isenta
		de Licenciamento Ambiental</title>
		<style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
		<xfweb:xfaces name="template.head" />
		</head>

		<xfweb:form model="DeclaracaoAtividadeIsentas"
			facade="FacadeGerarDeclaracaoAtividadeIsentas"
			destiny="core/CloseWindow.jsp">
			<xfweb:field name="fkPessoa" type="hidden" load="no">
				<xfweb:attribute name="value"
					value="<%=pessoa.getPkPessoa().toString()%>" />
			</xfweb:field>

			<body bgcolor="#FFFFFF" text="#000000"

				leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

			<!-- MENU SUB MÓDULO -->
			<table id=toolbar cellspacing=0>
				<tbody>
					<tr>
						<td>
						<table cellspacing=0>
							<tbody>
								<tr>
									<td><img
										src="${pageContext.request.contextPath}core/theme/Default/pix.gif"
										width="3" height="1"></td>
									<td><xfweb:xfaces name="menu.submit">
										<xfweb:attribute name="name" value="btnSave" />
										<xfweb:attribute name="caption"
											value="Salvar e Gerar Declaração" />
										<xfweb:attribute name="description"
											value="Salvar e Gerar Declaração" />
										<xfweb:attribute name="icon"  value="icon_save.svg" />
									</xfweb:xfaces></td>
									<td><xfweb:xfaces name="menu.button">
										<xfweb:attribute name="name" value="btnCancel" />
										<xfweb:attribute name="caption" value="Cancelar" />
										<xfweb:attribute name="description" value="Cancelar e Fechar" />
										<xfweb:attribute name="action" value="window.close()" />
										<xfweb:attribute name="icon"  value="icon_close.svg" />
									</xfweb:xfaces></td>
								</tr>
							</tbody>
						</table>
						</td>
						<td width="10">&nbsp;</td>
					</tr>
				</tbody>
			</table>
			<!-- / MENU SUB MÓDULO -->

			<!-- TÍTULO SUB MÓDULO -->
			<xfweb:xfaces name="submodule.title">
				<xfweb:attribute name="title"
					value="Solicitar Declaração de Atividade Isenta de Licenciamento Ambiental" />
			</xfweb:xfaces>
			<!-- /TÍTULO MÓDULO -->

			<!-- TABs -->
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td>
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td height="6" colspan="3"><img
								src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
								height="5"></td>
						</tr>
						<tr>
							<td width="10">&nbsp;</td>
							<td>
							<table width="100%" border="0" cellspacing="0" cellpadding="0"
								align="center">
								<tr>
									<td align="left" nowrap
										background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
									<table width="180" border="0" align="left" cellpadding="0"
										cellspacing="0" class="tabData">
										<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
											<td width="3%"><img
												src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
												height="24" width="16"></td>
											<td width="91%" align="center">Atividades Isentas</td>
											<td width="3%"><img
												src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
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
							<table class="tabshadow" width="100%" border="0" cellspacing="0"
								cellpadding="0" align="center">
								<tr>
									<%--<td
										background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
										height="4"></td>--%>
								</tr>
							</table>
							</td>
							<td width="10">&nbsp;</td>
						</tr>
					</table>

					</td>
				</tr>
			</table>


			<div id="tabDados_1" class="tabDataDiv">
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td>
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td width="10">&nbsp;</td>
							<td>
							<table bgcolor="#eeeeee" width="100%" border="0" cellspacing="0"
								cellpadding="12" align="center">
								<tr>
									<td>
									<table width="100%" border="0" cellspacing="0" cellpadding="0"
										align="left">

										<tr>
											<td colspan="2">&nbsp;Selecione a Atividade Isenta de
											Licenciamento Ambiental.</td>
										</tr>
										<tr>
											<td colspan="2">&nbsp;</td>
										</tr>


										<tr>
											<td colspan="2"
												background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
												height="4"></td>
										</tr>
										<tr>
											<td colspan="2">&nbsp;</td>
										</tr>

										<tr>
											<td width="16%" nowrap>
											<div align="right">Atividade Isenta:&nbsp;</div>
											</td>
											<td>&nbsp; <xfweb:field name="searchAtividadeIsentas"
												type="arvore-atividadeIsentas" active="no" load="no">
												<xfweb:attribute name="validationmsg"
													value="Informe a Atividade Isenta de Licenciamento Ambiental." />
												<xfweb:attribute name="id" value="searchAtividadeIsentas" />
												<xfweb:attribute name="size" value="100" />
												<xfweb:attribute name="required" value="yes" />
												<c:if test="${sessionScope['XFWEB_MESSAGE'] == null}">
													<xfweb:attribute name="text"
														value="" />
													<xfweb:attribute name="value"
														value="" />
												</c:if>
												<c:if test="${sessionScope['XFWEB_MESSAGE'] != null}">
													<xfweb:attribute name="text"
														value="${modelForm.atividadeIsentas.nomeCompleto}" />
													<xfweb:attribute name="value"
														value="${modelForm.atividadeIsentas.pkAtividadeIsentas}" />
												</c:if>
											</xfweb:field></td>
										</tr>
										<tr>
											<td width="10">&nbsp;</td>
										</tr>
										<tr>
											<td colspan="2"
												background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
												height="4"></td>
										</tr>

									</table>
									</td>
								</tr>
							</table>
							</td>
							<td width="10">&nbsp;</td>
						</tr>
					</table>
					</td>
				</tr>
			</table>
			</div>
		</xfweb:form>

		<!-- SELECIONA O PRIMEIRO TAB -->
		<script language="JavaScript">
			xFWeb.Tab('tabAba', 'tabDados', 1);
		</script>
		<!-- / SELECIONA O PRIMEIRO TAB -->
		</html>
	</xfweb:security>
</xfweb:template>
