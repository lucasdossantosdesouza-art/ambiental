<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#1012" action="INSERTPESSOAFISICA" notification="yes">
<%
	//** ATUALIZA A ABA ULTILIZADA
	String aba = "1";
	if (request.getParameter("aba") != null && !request.getParameter("aba").equalsIgnoreCase("")) { 
		aba = request.getParameter("aba");
	}
%>	
<head>
	<title>Nova Pessoa Física</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript" type="text/javascript" src="../Pais/js/Pais.js"></script>
<script language="JavaScript" type="text/javascript" src="js/PessoaFisica.js"></script>
<script language="JavaScript" type="text/javascript" src="../Pessoa/js/RamoAtividade.js"></script>
<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>

<script language="JavaScript">
function salvar(CPF) 
{	
	var valido = true;
	valido = checaCPF(CPF);	
	if (valido != false){
		valido = verificaPais();
		if(valido != false){
			valido = validaRG();
			if(valido != false){
				valido = validaConselhoProfissional();
				if (valido!=false){
					valido = validaRamos();
					if (valido!=false){
						selecionaRamos();
						xFWeb.formSubmit('FacadeInsertPessoaFisica');

					}
				}
			}
		}
	}
 }

function masktelefone(object) {
	numero=object.value;
	numero=numero.replace(/\D/g,""); 					//Remove tudo o que não é dígito
	numero=numero.replace(/^(\d\d)(\d)/g,"($1) $2");	//Coloca parênteses em volta dos dois primeiros dígitos
	numero=numero.replace(/(\d{4})(\d)/,"$1-$2");		//Coloca hífen entre o quarto e o quinto dígitos
	object.value=numero;
}

</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">


<xfweb:form model="PessoaFisica" facade="FacadeInsertPessoaFisica" destiny="core/CloseWindow.jsp">

<xfweb:field name="status" type="hidden">
  <xfweb:attribute name="value" value="1"/> 
</xfweb:field>

<xfweb:field name="tipo" type="hidden">
  <xfweb:attribute name="value" value="0"/> 
</xfweb:field>

<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
						<xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnSave"/>
							<xfweb:attribute name="caption" value="Salvar"/>
							<xfweb:attribute name="description" value="Salvar e Fechar"/>			
							<xfweb:attribute name="icon"  value="icon_save.svg"/>
							<xfweb:attribute name="action" value="salvar()"/>	
						</xfweb:xfaces>
		  			</td>
					<td>
						<xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnCancel"/>
							<xfweb:attribute name="caption" value="Cancelar"/>
							<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
							<xfweb:attribute name="action" value="limpaCookie()"/>			
							<xfweb:attribute name="icon"  value="icon_close.svg"/>
						</xfweb:xfaces>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->

<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
	</tr>
	<tr> 
		<td width="10">&nbsp;</td> 
		<td> 
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr> 
					<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
						<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
							<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabData_1"> 
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
								<td width="91%" align="center"> Dados Pessoais </td>
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
							</tr>
						</table>
						<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
							<tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabData_2"> 
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
								<td width="91%" align="center"> Contatos </td>
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
							</tr>
						</table>
						<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
							<tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabData_3"> 
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> 
								<td width="91%" align="center"> Endere&ccedil;o </td> 
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> 
							</tr> 
						</table> 
						<table width="300" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
							<tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabData_4">
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> 
								<td width="91%" align="center"> Ramo de Atividade (baseado no CNAE Fiscal)</td> 
								<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> 
							</tr> 
						</table>            
					</td>
				</tr>
			</table>
			<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr> 
					<%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
				</tr>
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr> 
					<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
				</tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB - DADOS PESOAIS-->
<div id="tabDados_1" class="tabDataDiv">
	<%@ include file="DadosPessoais.jsp"%>
</div>
<!-- / DIV TAB - DADOS PESSOAIS-->

<!-- DIV TAB - CONTATOS-->
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="../Pessoa/Contatos.jsp"%>
</div>
<!-- / DIV TAB - CONTATOS-->

<!-- DIV TAB - ENDERECO-->
<div id="tabDados_3" class="tabDataDiv">
	<%@ include file="../Pessoa/Endereco.jsp"%>
</div>
<!-- / DIV TAB - ENDERECO-->

<!-- DIV TAB - RAMOATIVIDADE-->
<div id="tabDados_4" class="tabDataDiv">
	<%@ include file="../Pessoa/RamoAtividade.jsp"%>
</div>
<!-- / DIV TAB - RAMOATIVIDADE-->

</xfweb:form>

<script language="JavaScript">
	xFWeb.Tab('tabData', 'tabDados', <%=aba%>);
	changeTipoCadastro();


	//**AO DISPARAR ALGUMA EXCEÇÃO OS CAMPOS DE PAIS/ESTADO/MUNICIPIO DEVEM CARREGAR 
	<%if ((request.getParameter("OId")) != null && request.getParameter("OId").equals("null")){%>
		changePais(document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].value);
	<%}%>

	//recuperaCookie();
</script>

</body>
</html>
</xfweb:security>
</xfweb:template>
