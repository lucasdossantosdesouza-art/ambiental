<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar,org.apache.commons.lang.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">

<%
	//** ATUALIZA A ABA ULTILIZADA
	String aba = "1";
	if (request.getParameter("aba") != null && !request.getParameter("aba").equalsIgnoreCase("")) { 
		aba = request.getParameter("aba");
	}
%>	

<head>
	<title>Nova Pessoa Fisica</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript" type="text/javascript" src="js/Pais.js"></script>
<script language="JavaScript" type="text/javascript" src="js/PessoaFisica.js"></script>

<script>

function salvar() 
{	
	var valido = true;

	valido = checaCPF();

	if (valido != false){	
		
		valido = verificaPais();
		if (valido!=false){
			xFWeb.formSubmit('FacadeInsertPessoaFisica');
		}
	}
 }
</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="PessoaFisica" controller="cPUBLIC" facade="FacadeInsertPessoaFisica" destiny="main/pessoafisica/SearchObjectList.jsp?title=Localizar Pessoa" >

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
						<xfweb:attribute name="action" value="window.close()"/>			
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
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Dados Pessoais </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
            <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Contatos </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
			<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center"> Endere&ccedil;o </td> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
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
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB - DADOS PESOAIS-->
<div id="tabDados_1" class="tabDataDiv">
	<%@ include file="../../florestal/PessoaFisica/DadosPessoais.jsp"%>
</div>
<!-- / DIV TAB - DADOS PESSOAIS-->

<!-- DIV TAB - CONTATOS-->
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="../../florestal/Pessoa/Contatos.jsp"%>
</div>
<!-- / DIV TAB - CONTATOS-->

<!-- DIV TAB - ENDERECO-->
<div id="tabDados_3" class="tabDataDiv">
	<%@ include file="../../florestal/Pessoa/Endereco.jsp"%>
</div>
<!-- / DIV TAB - ENDERECO-->

</xfweb:form>

<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',<%=aba%>);
	//changeTipoCadastro();


	//**AO DISPARAR ALGUMA EXCEÇÃO OS CAMPOS DE PAIS/ESTADO/MUNICIPIO DEVEM CARREGAR 
	<%if ((request.getParameter("OId")) != null && request.getParameter("OId").equals("null")){%>
		changePais(document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].value);
	<%}%>

</script>

</body>
</html>
</xfweb:template>
