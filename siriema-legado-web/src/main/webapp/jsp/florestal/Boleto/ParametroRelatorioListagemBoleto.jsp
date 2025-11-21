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
	<style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
	<xfweb:xfaces name="template.head" />
	</head>
	<% 
	String idRelatorio;
	idRelatorio = XContext.VariableModule.getVariableByName("BOLETO.RELATORIO.LISTAGEM_BOLETO");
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
		var dataIni = document.getElementById("dtInicio").value;
		var dataFim = document.getElementById("dtFim").value;
		var dataIniPagamento = document.getElementById("dtInicioPagamento").value;
		var dataFimPagamento = document.getElementById("dtFimPagamento").value;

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
		
		if (dataIniPagamento != "" && dataFimPagamento != "") {
			var dtIniPagamento = new Date();
			dtIniPagamento.setDate(parseInt(dataIniPagamento.substring(0,2)));
			dtIniPagamento.setMonth(parseInt(dataIniPagamento.substring(3,5)));
			dtIniPagamento.setFullYear(parseInt(dataIniPagamento.substring(6,10)));
			var dtFimPagamento = new Date();
			dtFimPagamento.setDate(parseInt(dataFimPagamento.substring(0,2)));
			dtFimPagamento.setMonth(parseInt(dataFimPagamento.substring(3,5)));
			dtFimPagamento.setFullYear(parseInt(dataFimPagamento.substring(6,10)));
			if (dtIniPagamento > dtFimPagamento) {
				util.WindowExclamation("A data final deve ser maior ou igual a data de início para o período de movimento.");
				return false;
			}
		}
		
		return true;
	}

	function gerarRelatorio(){
		var datainicio = document.getElementById("dtInicio").value;
		var datafim    = document.getElementById("dtFim").value;
		var dataInicioPagamento = document.getElementById("dtInicioPagamento").value; 
		var dataFimPagamento = document.getElementById("dtFimPagamento").value;
		var pkBoleto =document.getElementById("codigoBoleto").value;
		var numeroCpfCnpj = "";
		var situacaoBoleto =document.getElementById("situacaoBoleto").value;
		if (parseInt(document.getElementById("requerente").value) == 0 ) {
			numeroCpfCnpj = document.getElementById("cpf").value;
			numeroCpfCnpj = numeroCpfCnpj.substring(0,14);
		} else {
			numeroCpfCnpj = document.getElementById("cnpj").value;
			numeroCpfCnpj = numeroCpfCnpj.substring(0,18); 
		}
		if (validaData()){
			xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId=<%=idRelatorio %>&dtInicio_on='+datainicio+'&dtFim_on='+datafim+'&dtInicioPagamento_on='+dataInicioPagamento+'&dtFimPagamento_on='+dataFimPagamento+'&pkBoleto_on='+pkBoleto+'&numeroCpfCnpj_on='+numeroCpfCnpj+'&situacaoBoleto_on='+situacaoBoleto);
		}
	}
	
	function changeRequerente() {
		var tipo = document.getElementById('requerente').value;
		if (tipo == '0') { // CPF
			document.getElementById('trCpf').style.display = '';
			document.getElementById('trCnpj').style.display = 'none';
			//document.getElementById('cnpj').value = '';
		} else if (tipo == '2') { // CNPJ
			document.getElementById('trCpf').style.display = 'none';
			document.getElementById('trCnpj').style.display = '';
			//document.getElementById('cpf').value = '';
		} else if (tipo == '') {
			document.getElementById('trCpf').style.display = 'none';
			document.getElementById('trCnpj').style.display = 'none';
			//document.getElementById('cpf').value = '';
			//document.getElementById('cnpj').value = '';
		}
	}
	
	function hideRequerente() {
		document.getElementById('trRequerente').style.display = '';
		document.getElementById('trCpf').style.display = 'none';
		document.getElementById('trCnpj').style.display = 'none';
	}
	
 </script>

	<body onload="hideRequerente();" bgcolor="#FFFFFF" text="#000000"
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
							class="titleSubModule">Listagem de Boletos</span><br>
						Informe o Período Inicial e Final para Imprimir o Relatório de
						Listagem de Boletos.<br>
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
								<div align="right">Período de Emissão</div>
								</td>
								<td>&nbsp; <xfweb:field name="dtInicio" type="date"
									active="no" load="no">
									<xfweb:attribute name="validationmsg"
										value="Informe a data de cadastro inicial" />
									<xfweb:attribute name="id" value="dtInicio" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="mask" value="DATE" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);" />
								</xfweb:field> &nbsp; a &nbsp; <xfweb:field name="dtFim" type="date"
									active="no" load="no">
									<xfweb:attribute name="id" value="dtFim" />
									<xfweb:attribute name="validationmsg"
										value="Informe a data de cadastro final" />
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
								<td>&nbsp; <xfweb:field name="dtInicioPagamento"
									type="date" active="no" load="no">
									<xfweb:attribute name="validationmsg"
										value="Informe a data de cadastro inicial" />
									<xfweb:attribute name="id" value="dtInicioPagamento" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="mask" value="DATE" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);" />
								</xfweb:field> &nbsp; a &nbsp; <xfweb:field name="dtFimPagamento" type="date"
									active="no" load="no">
									<xfweb:attribute name="id" value="dtFimPagamento" />
									<xfweb:attribute name="validationmsg"
										value="Informe a data de cadastro final" />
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
								<td>&nbsp; <xfweb:field name="situacaoBoleto"
									type="select-one" active="no">
									<xfweb:attribute name="validationmsg"
										value="Informe a situação do boleto." />
									<xfweb:attribute name="mask" value="SELECTED" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="id" value="situacaoBoleto" />
									<xfweb:attribute name="optiontitle"
										value="Selecione a Situação" />
									<xfweb:attributes-options>
										<xfweb:option
											value="<%=new Integer(Boleto.SituacaoBoleto.EMITIDO.ordinal()).toString()%>"
											text="<%=Boleto.SituacaoBoleto.EMITIDO.name()%>" />
										<xfweb:option
											value="<%=new Integer(Boleto.SituacaoBoleto.PAGO.ordinal()).toString()%>"
											text="<%=Boleto.SituacaoBoleto.PAGO.name()%>" />
										<xfweb:option
											value="<%=new Integer(Boleto.SituacaoBoleto.VENCIDO.ordinal()).toString()%>"
											text="<%=Boleto.SituacaoBoleto.VENCIDO.name()%>" />
										<xfweb:option
											value="<%=new Integer(Boleto.SituacaoBoleto.CANCELADO.ordinal()).toString()%>"
											text="<%=Boleto.SituacaoBoleto.CANCELADO.name()%>" />
										<xfweb:option
											value="<%=new Integer(Boleto.SituacaoBoleto.RESTITUIDO.ordinal()).toString()%>"
											text="<%=Boleto.SituacaoBoleto.RESTITUIDO.name()%>" />
										<xfweb:option
											value="<%=new Integer(Boleto.SituacaoBoleto.DUPLICADO.ordinal()).toString()%>"
											text="<%=Boleto.SituacaoBoleto.DUPLICADO.name()%>" />
										<xfweb:option
											value="<%=new Integer(Boleto.SituacaoBoleto.IMPRESSO.ordinal()).toString()%>"
											text="<%=Boleto.SituacaoBoleto.IMPRESSO.name()%>" />
									</xfweb:attributes-options>
								</xfweb:field></td>
							</tr>
							<tr>
								<td width="14%" nowrap>
								<div align="right">Código do Movimento</div>
								</td>
								<td>&nbsp; <xfweb:field name="codigoBoleto" type="text"
									active="no" load="no">
									<xfweb:attribute name="validationmsg" value="" />
									<xfweb:attribute name="id" value="codigoBoleto" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);" />
									<xfweb:attribute name="onkeypress" value="checkKeycode(event)" />
									<xfweb:attribute name="mask" value="Integer" />
								</xfweb:field></td>
							</tr>

							<xfweb:field name="requerente.pkPessoa" type="hidden">
								<xfweb:attribute name="id" value="requerente.pkPessoa" />
							</xfweb:field>

							<tr id="trRequerente">
								<td align="right" class="spc5" height="25">Tipo Documento:</td>
								<td>&nbsp; <xfweb:field name="tipoRequerente"
									type="select-one" active="no">
									<xfweb:attribute name="validationmsg"
										value="Informe o tipo de identificação." />
									<xfweb:attribute name="mask" value="SELECTED" />
									<xfweb:attribute name="onchange" value="changeRequerente();" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="maxlength" value="20" />
									<xfweb:attribute name="id" value="requerente" />
									<xfweb:attribute name="size" value="20" />
									<xfweb:attribute name="optiontitle"
										value="Selecione o Tipo de Identificação" />
									<xfweb:attributes-options>
										<xfweb:option value="0" text="CPF" />
										<xfweb:option value="2" text="CNPJ" />
									</xfweb:attributes-options>
								</xfweb:field></td>
							</tr>
							<tr id="trCpf">
								<td align="right" class="spc5" height="25">CPF:</td>
								<td>&nbsp; <xfweb:field name="cpf" type="text" active="no">
									<xfweb:attribute name="validationmsg"
										value="Informe o CPF da pessoa" />
									<xfweb:attribute name="mask" value="CPF_AJAX" />
									<xfweb:attribute name="maxlength" value="100" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="size" value="50" />
									<xfweb:attribute name="id" value="cpf" />
									<xfweb:attribute name="onkeypress" value="checkKeycode(event)" />
								</xfweb:field> <span id="indicator" class="indicator" style="display: none;"></span>
								<ajax:autocomplete
									baseUrl="${pageContext.request.contextPath}/requerenteAjax"
									source="cpf" target="requerente.pkPessoa"
									parameters="cpf={cpf},tipo={requerente}"
									className="autocomplete" indicator="indicator"
									minimumCharacters="14" /></td>
							</tr>
							<tr id="trCnpj">
								<td align="right" class="spc5" height="25">CNPJ:</td>
								<td>&nbsp; <xfweb:field name="cnpj" type="text" active="no">
									<xfweb:attribute name="validationmsg"
										value="Informe o CNPJ da empresa" />
									<xfweb:attribute name="mask" value="CNPJ_AJAX" />
									<xfweb:attribute name="maxlength" value="100" />
									<xfweb:attribute name="required" value="no" />
									<xfweb:attribute name="size" value="50" />
									<xfweb:attribute name="id" value="cnpj" />
									<xfweb:attribute name="onkeypress" value="checkKeycode(event)" />
								</xfweb:field> <span id="indicatorCNPJ" class="indicator"
									style="display: none;"></span> <ajax:autocomplete
									baseUrl="${pageContext.request.contextPath}/requerenteAjax"
									source="cnpj" target="requerente.pkPessoa"
									parameters="cnpj={cnpj},tipo={requerente}"
									className="autocomplete" indicator="indicatorCNPJ"
									minimumCharacters="17" /></td>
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