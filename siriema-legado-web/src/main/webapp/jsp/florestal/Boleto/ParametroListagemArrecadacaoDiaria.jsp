<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags"	prefix="ajax"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<xfweb:template>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script src="../../js/prototype.maskedinput.js"></script>
<head>
<title>Localizar</title>

<xfweb:xfaces name="template.head" />
</head>
<% 
	String idRelatorio;
	idRelatorio = XContext.VariableModule.getVariableByName("BOLETO.RELATORIO.LISTAGEM_ARRECADACAO_DIARIA");
%>

<script>
	function checkKeycode(e) {
		var code = (e.keyCode ? e.keyCode : e.which);
		if (code == 13) {
			alert("");
			gerarRelatorio();
		}
	}

	function validaData(){
		var dataIni = document.getElementById("dataInicioCredito").value;
		var dataFim = document.getElementById("dataFimCredito").value;
		var dataIniMovimento = document.getElementById("dataInicioMovimento").value;
		var dataFimMovimento = document.getElementById("dataFimMovimento").value;

		if (dataIni != "" && dataFim != "") {
			var dtIni = new Date();
			dtIni.setDate(parseInt(dataIni.substring(0,2)));
			dtIni.setMonth(parseInt(dataIni.substring(3,5))-1);
			dtIni.setFullYear(parseInt(dataIni.substring(6,10)));
			var dtFim = new Date();
			dtFim.setDate(parseInt(dataFim.substring(0,2)));
			dtFim.setMonth(parseInt(dataFim.substring(3,5))-1);
			dtFim.setFullYear(parseInt(dataFim.substring(6,10)));
			if (dtIni > dtFim){
				util.WindowExclamation("A data final deve ser maior ou igual a data de início para período de emissão.");
				return false;
			}
		}
		
		if (dataIniMovimento != "" && dataFimMovimento != "") {
			var dtIniMovimento = new Date();
			dtIniMovimento.setDate(parseInt(dataIniMovimento.substring(0,2)));
			dtIniMovimento.setMonth(parseInt(dataIniMovimento.substring(3,5)));
			dtIniMovimento.setFullYear(parseInt(dataIniMovimento.substring(6,10)));
			var dtFimMovimento = new Date();
			dtFimMovimento.setDate(parseInt(dataFimMovimento.substring(0,2)));
			dtFimMovimento.setMonth(parseInt(dataFimMovimento.substring(3,5)));
			dtFimMovimento.setFullYear(parseInt(dataFimMovimento.substring(6,10)));
			if (dtIniMovimento > dtFimMovimento) {
				util.WindowExclamation("A data final deve ser maior ou igual a data de início para o período de movimento.");
				return false;
			}
		}
		
		return true;
	}

	function gerarRelatorio(){
		var datainicio = document.getElementById("dataInicioCredito").value;
		var datafim    = document.getElementById("dataFimCredito").value;
		var dataInicioMovimento = document.getElementById("dataInicioMovimento").value; 
		var dataFimMovimento    = document.getElementById("dataFimMovimento").value;
		var pkBoleto = document.getElementById("numeroGuia").value;
		var formaPagamento = document.getElementById("formaPagamento").value;
		if (validaData()){
			xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId=<%=idRelatorio %>&dataInicioCredito_on='+datainicio+'&dataFimCredito_on='+datafim+'&dataInicioMovimento_on='+dataInicioMovimento+'&dataFimMovimento_on='+dataFimMovimento+'&numeroGuia_on='+pkBoleto+'&formaPagamento_on='+formaPagamento);
		}
	}
	
 </script>

	<body bgcolor="#FFFFFF" text="#000000"
		 leftmargin="0"
		topmargin="0" marginwidth="0" marginheight="0">

	<xfweb:form model="Report" facade="facadeInsert"
		controller="xreportcontroller" destiny="core/CloseWindow.jsp">


		<form action="" method="get" onsubmit="return false;"><input
			type="hidden" name="title" value="<%=request.getParameter("title")%>">
		<input type="hidden" name="ModId"
			value="<%=request.getParameter("ModId")%>"> <!-- MENU -->
		<table id=toolbar cellspacing="0">
			<tr>
				<td>
				<table cellspacing="0">
					<tr>
						<td><xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnImprimir" />
							<xfweb:attribute name="caption" value="Imprimir" />
							<xfweb:attribute name="description"	value="Imprimir Relatório de Listagem de Boleto" />
							<xfweb:attribute name="action" value="gerarRelatorio()" />
							<xfweb:attribute name="icon"  value="icon_print.svg" />
						</xfweb:xfaces></td>
						<td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle"></td>
						<td><xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnRefresh" />
							<xfweb:attribute name="caption" value="Atualizar" />
							<xfweb:attribute name="description" value="Atualizar Página" />
							<xfweb:attribute name="action" value="xFWeb.refreshPage()" />
							<xfweb:attribute name="icon"  value="icon_update.svg" />
						</xfweb:xfaces></td>
						<td><xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnVoltar" />
							<xfweb:attribute name="caption" value="Voltar" />
							<xfweb:attribute name="description" value="Voltar" />
							<xfweb:attribute name="action"
								value="location.href='Default.jsp?ModId=${param.ModId}&title=${param.title}'" />
							<xfweb:attribute name="icon" value="icon_circle_triangle_left.svg" />
						</xfweb:xfaces></td>
					</tr>
				</table>
				</td>
			</tr>
		</table>
		<!-- / MENU --> <!-- TÍTULO SUB MÓDULO --> <!-- /TÍTULO MÓDULO --> <!-- TABs -->
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
					height="5"></td>
			</tr>
			<tr>
				<td width="10">&nbsp;</td>
				<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0"
					align="center">
					<tr>
						<td width="4%" align="left" nowrap
							background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><img
							src="${pageContext.request.contextPath}/jsp/core/theme/Default/ModIcons/icon_so_search.svg" width="32"
							height="32" hspace="5"></td>
						<td width="96%" align="left" nowrap
							background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span
							class="titleSubModule">Listagem de Arrecadação Diária</span><br>
						Informe o Período Inicial e Final para Imprimir o Relatório de
						Listagem de Arrecadação Diária.<br>
						</td>
					</tr>
				</table>
				<table class="tabrunner" width="100%" border="0" cellspacing="0"
					cellpadding="0" align="center">
					<tr>
						<%--<td background="../../core/theme/Default/Tabs/tabrunner.gif"--%>
							<%--height="7" colspan="3"></td>--%>
					</tr>
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0"
					cellpadding="0" align="center">
					<tr>
						<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif"--%>
							<%--height="4"></td>--%>
					</tr>
				</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table>
		<!-- / TABs --> <!-- DIV TAB -->
		<div id="tabDados">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td width="10">&nbsp;</td>
				<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0"
					cellpadding="12" align="center">
					<tr>
						<td>

						<table width="100%" border="0" cellspacing="0" cellpadding="0"
							align="left">

							<tr>
								<td width="14%" nowrap>
								<div align="right">Período de Crédito</div>
								</td>
								<td>&nbsp; <xfweb:field name="dataInicioCredito" type="date"
									active="no" load="no">
									<xfweb:attribute name="validationmsg"
										value="Informe a data de cadastro inicial" />
									<xfweb:attribute name="id" value="dataInicioCredito" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="mask" value="DATE" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);" />
								</xfweb:field> &nbsp; a &nbsp; <xfweb:field name="dataFimCredito" type="date"
									active="no" load="no">
									<xfweb:attribute name="id" value="dataFimCredito" />
									<xfweb:attribute name="validationmsg"
										value="Informe a data de crédito final" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="mask" value="DATE" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);" />
									<xfweb:attribute name="onkeypress" value="checkKeycode(event)" />
								</xfweb:field></td>
							</tr>
							<tr>
								<td width="14%" nowrap>
								<div align="right">Período de Movimento</div>
								</td>
								<td>&nbsp; <xfweb:field name="dataInicioMovimento"
									type="date" active="no" load="no">
									<xfweb:attribute name="validationmsg"
										value="Informe a data de movimento inicial" />
									<xfweb:attribute name="id" value="dataInicioMovimento" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="mask" value="DATE" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);" />
								</xfweb:field> &nbsp; a &nbsp; <xfweb:field name="dataFimMovimento" type="date"
									active="no" load="no">
									<xfweb:attribute name="id" value="dataFimMovimento" />
									<xfweb:attribute name="validationmsg"
										value="Informe a data de movimento final" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="mask" value="DATE" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);" />
									<xfweb:attribute name="onkeypress" value="checkKeycode(event)" />
								</xfweb:field></td>
							</tr>
							<tr>
								<td width="14%" nowrap>
								<div align="right">Situa&ccedil;&atilde;o</div>
								</td>
								<td>&nbsp; <xfweb:field name="formaPagamento"
									type="select-one" active="no">
									<xfweb:attribute name="validationmsg"
										value="Informe a forma de pagamento." />
									<xfweb:attribute name="mask" value="SELECTED" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="id" value="formaPagamento" />
									<xfweb:attribute name="optiontitle"
										value="Selecione a forma de pagamento" />
									<xfweb:attributes-options>
										<xfweb:option
											value="<%=new Integer(MovimentoArquivoRetorno.FormaPagamento.Dinheiro.ordinal()).toString()%>"
											text="<%=MovimentoArquivoRetorno.FormaPagamento.Dinheiro.name()%>" />
										<xfweb:option
											value="<%=new Integer(MovimentoArquivoRetorno.FormaPagamento.Cheque.ordinal()).toString()%>"
											text="<%=MovimentoArquivoRetorno.FormaPagamento.Cheque.name()%>" />
										<xfweb:option
											value="<%=new Integer(MovimentoArquivoRetorno.FormaPagamento.NaoInformado.ordinal()).toString()%>"
											text="<%=MovimentoArquivoRetorno.FormaPagamento.NaoInformado.name()%>" />
									</xfweb:attributes-options>
								</xfweb:field></td>
							</tr>
							<tr>
								<td width="14%" nowrap>
								<div align="right">Número da guia</div>
								</td>
								<td>&nbsp; <xfweb:field name="numeroGuia" type="text"
									active="no" load="no">
									<xfweb:attribute name="validationmsg" value="" />
									<xfweb:attribute name="id" value="numeroGuia" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);" />
									<xfweb:attribute name="onkeypress" value="checkKeycode(event)" />
									<xfweb:attribute name="mask" value="Integer" />
								</xfweb:field></td>
							</tr>
							

						</table>
						</td>
					</tr>
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0"
					cellpadding="0" align="center">
					<tr>
						<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif"--%>
							<%--height="4"></td>--%>
					</tr>
				</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table>
		</div>
		<!-- / DIV TAB --> <input
			style="width: 0px; height: 0px; position: absolute; left: -10px; top: -10px;"
			name="tmpSubmitOculto" value="" align="left" type="submit"></form>
	</xfweb:form>
	</body>
	</html>


</xfweb:template>