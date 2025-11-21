<%@ page
	import="java.util.*, br.com.nexen.florestal.model.*, br.com.nexen.florestal.util.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*, br.com.nexen.xfweb.util.XContext, br.com.nexen.xfweb.util.DateUtil; "%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ taglib uri="/Florestal.tld" prefix="florestal"%>
<%@ include file="../../core/theme/Default/themeINI.jsp"%>

<xfweb:template showError="false">
	<xfweb:security type="request" action="VIEWSITUACAOIMASUL"
		notification="yes">

		<%
	/* RECUPERA PESSOA */
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	String numeroCpfCnpj = pessoa.getNumeroIdentificacao();
	Caf caf = pessoa.getCaf();
	Cte cte = pessoa.getCte();
	PessoaFisica pessoaFisica = null;
	PessoaJuridica pessoaJuridica = null;
	String idRelatorioCertificadoCAF; 
	String idRelatorioCertificadoCTE;
	String idRelatorioSolicitacaoCTE;
	
	if (pessoa.getTipo().intValue() == Pessoa.FISICA) {

		/* RECUPERA O IDENTIFICADOR DO RELATORIO DE CERTIFICADO DO CAF */
		idRelatorioCertificadoCAF = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.CERTIFICADO_CAF_PFISICA");

		/* RECUPERA O IDENTIFICADOR DO RELATORIO DE CERTIFICADO DO CTE */
		idRelatorioCertificadoCTE = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.CERTIFICADO_CTE_PFISICA");

		/* RECUPERA O IDENTIFICADOR DO RELATORIO DE SOLITICAÇÃO DO CTE */
		idRelatorioSolicitacaoCTE = 		
		XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.SOLICITA_CTE_PFISICA");
	} else {

		/* RECUPERA O IDENTIFICADOR DO RELATORIO DE CERTIFICADO DO CAF */
		idRelatorioCertificadoCAF = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.CERTIFICADO_CAF_PJURIDICA");		

		/* RECUPERA O IDENTIFICADOR DO RELATORIO DE CERTIFICADO DO CTE */		
		idRelatorioCertificadoCTE = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.CERTIFICADO_CTE_PJURIDICA");		

		/* RECUPERA O IDENTIFICADOR DO RELATORIO DE SOLICITAÇÃO DO CTE */
		idRelatorioSolicitacaoCTE = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.SOLICITA_CTE_PJURIDICA");
	}

	request.getSession(true).setAttribute("atividades",null);
%>


		<%if (cte != null) {%>
		<xfweb:method name="items"
			method="CteAtividadePotencialmentePoluidora.findAll"
			pagesize="999999" sort="pkCteAtividadePotencialmentePoluidora">
			<xfweb:filter name="fkCte" value="<%=cte.getPkCte()%>" />
			<xfweb:filter name="data" value="<%=new Date()%>" />
		</xfweb:method>

		<florestal:ctePendencias numerocpfcnpj="<%=numeroCpfCnpj%>" />
		<%}%>

		<head>

		<head>
		<title>SituaçãÓRGÃO AMBIENTAL</title>
		<style type="text/css">
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
		<xfweb:xfaces name="template.head" />
		</head>

		<body bgcolor="#FFFFFF" text="#000000"
			 leftmargin="0"
			topmargin="0" marginwidth="0" marginheight="0">

		<!-- TÍTULO SUB MÓDULO -->
		<xfweb:xfaces name="submodule.title">
			<xfweb:attribute name="title"
				value="Situa&ccedil;&atilde;o nÓRGÃO AMBIENTAL" />
		</xfweb:xfaces>
		<!-- /TÍTULO MÓDULO -->


		<!-- STATUS DA CONEXÃO COM O IBAMA -->
		<%if (cte != null) {%>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td width="10">&nbsp;</td>
				<td>
				<table class="tabbox" width="100%" border="0" cellspacing="2"
					cellpadding="0">
					<tr>
						<td colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
							height="2" alt=""></td>
					</tr>
					<tr>
						<td width="10">&nbsp;</td>
						<td valign="middle"><b> <%if (request.getSession(true).getAttribute("XFWEB_MESSAGE") != null){%>
						<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif"
							height="12" width="12" alt="">&nbsp;&nbsp;N&atilde;o foi
						poss&iacute;vel se comunicar com o IBAMA para
						atualiza&ccedil;&atilde;o dos dados. <%}else{%> <img
							src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/alert_green.gif" height="12"
							width="12" alt="">&nbsp;&nbsp;Os dados abaixo est&atilde;o
						sincronizados com o Cadastro T&eacute;cnico Federal - IBAMA. <%}%> </b></td>
					</tr>
					<tr>
						<td width="10">&nbsp;</td>
						<td align="right">Data da &Uacute;ltima
						Atualiza&ccedil;&atilde;o: <b> <%if (cte.getDataUltimaAtualizacao() != null){
					out.print(cte.getStringDataUltimaAtualizacaoFormatada()); 
				}else{
					out.print("--");
				}%> &nbsp;</b></td>
					</tr>
					<tr>
						<td colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
							height="5" alt=""></td>
					</tr>
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0"
					cellpadding="0" align="center">
					<tr>
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
							height="4"></td>--%>
					</tr>
				</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table>
		<%}%>
		<!-- / STATUS DA CONEXÃO COM O IBAMA -->

		<!-- TABs -->
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
					height="5" alt=""></td>
			</tr>
			<tr>
				<td width="10">&nbsp;</td>
				<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0"
					align="center">
					<tr>
						<td align="left" nowrap
							background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
						<%if (cte != null) {%>
						<table width="150" border="0" align="left" cellpadding="0"
							cellspacing="0" class="tabData">
							<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
									height="24" width="16" alt=""></td>
								<td width="91%" align="center">CTE</td>
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
									height="24" width="16" alt=""></td>
							</tr>
						</table>
						<%}%> <%if (caf != null) {%>
						<table width="150" border="0" align="left" cellpadding="0"
							cellspacing="0" class="tabData">
							<tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2">
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
									height="24" width="16" alt=""></td>
								<td width="91%" align="center">CAF</td>
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
									height="24" width="16" alt=""></td>
							</tr>
						</table>
						<%}%>
						</td>
					</tr>
				</table>
				<table class="tabrunner" width="100%" border="0" cellspacing="0"
					cellpadding="0" align="center">
					<tr>
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif"
							height="7" colspan="3"></td>--%>
					</tr>
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0"
					cellpadding="0" align="center">
					<tr>
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
							height="4"></td>--%>
					</tr>
				</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table>
		<!-- / TABs -->

		<%if (caf != null) {%>
		<div id="tabDados_2" class="tabDataDiv"><!-- MENU -->
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td width="10">&nbsp;</td>
				<td>
				<table id="toolbar" cellspacing="0">
					<tr>
						<td align="right">
						<table cellspacing="0">
							<tr>
								<td><xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnRenovarCAF" />
									<xfweb:attribute name="caption" value="Renovar CAF" />
									<xfweb:attribute name="description" value="Renovar CAF" />
									<xfweb:attribute name="action"
										value='<%="xFWeb.openWindow(380,150,'../CAF/ConfirmarRenovacao.jsp?ModId='+request.getQueryString('ModId')+'&OId="+caf.getPkCaf()+"')"%>' />
									<xfweb:attribute name="icon" value="icon_edit.svg" />
								</xfweb:xfaces></td>
								<td><xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnEditarCAF" />
									<xfweb:attribute name="caption" value="Editar CAF" />
									<xfweb:attribute name="description" value="Editar CAF" />
									<xfweb:attribute name="action"
										value='<%="xFWeb.openWindow(680,450,'../CAF/EditarCAF.jsp?ModId='+request.getQueryString('ModId')+'&OId="+caf.getPkCaf()+"')"%>' />
									<xfweb:attribute name="icon" value="icon_edit.svg" />
								</xfweb:xfaces></td>
								<td><img height="20"
									src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif"
									width="12" align="absMiddle" alt=""></td>
								<td>
								<% if (caf!= null && caf.getStatus().equals(Caf.ATIVO)){%> <xfweb:xfaces
									name="menu.button">
									<xfweb:attribute name="name" value="btnGerarCAF" />
									<xfweb:attribute name="caption" value="Gerar Certificado" />
									<xfweb:attribute name="description"
										value="Gerar Certificado do CAF" />
									<xfweb:attribute name="action"
										value='<%="xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId="+idRelatorioCertificadoCAF+"&pkPessoa_on="+pessoa.getPkPessoa()+"');"%>' />
									<xfweb:attribute name="icon" value="icon_details.svg" />
								</xfweb:xfaces> <%}%>
								</td>
								<td width="10">&nbsp;</td>
							</tr>
						</table>
						</td>
					</tr>
				</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table>
		<!-- / MENU --> <%@ include file="../CAF/View.jsp"%>
		</div>
		<%}%>

		<!-- / DIV TAB -->

		<!-- SELECIONA O PRIMEIRO TAB -->
		<script language="JavaScript" type="text/javascript">
		xFWeb.Tab('tabAba','tabDados',2);
		<%if (request.getSession(true).getAttribute("XFWEB_MESSAGE") != null && cte != null && cte.getStatus().equals(Cte.ATIVO)){%>
			document.getElementById("btnCertificacaoCTE").disabled = true;
		<%}%>
	</script>
		<!-- / SELECIONA O PRIMEIRO TAB -->
		</body>
		<html></html>
		</head>
	</xfweb:security>
</xfweb:template>



