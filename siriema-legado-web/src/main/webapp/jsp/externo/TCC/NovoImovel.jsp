<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="request" action="INSERTIMOVELEXTERNO" notification="yes">

<%	//** ATUALIZA A ABA ULTILIZADA
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Imovel imovel = null;
	String aba = "1";
	if (request.getParameter("aba") != null && !request.getParameter("aba").equalsIgnoreCase("")) { 
		aba = request.getParameter("aba");
	}
%>
<c_rt:set var="pessoa" scope="page" value="${sessionScope['FLORESTAL.PESSOA']}"/>

<head>
	<title>Novo Im&oacute;vel</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript" type="text/javascript" src="../Imovel/js/Imovel.js"></script>
<script language="JavaScript" type="text/javascript" src="../Pais/js/Pais.js"></script>


<script language="JavaScript">

function verificaEndereco(){
	if (document.getElementById('estado').options.selectedIndex == 0){
		util.WindowExclamation("Informe o Estado.");	
		return false;
	}
	if (document.getElementById('municipio').options.selectedIndex == 0){
		util.WindowExclamation("Informe o Município.");	
		return false;
	}	
}


//** VERIFICAÇÕES ANTES DE SUBMETER O FACADE
function salvar(){

	var valido = verificaRamo();

	if (valido != false){

		valido = verificaEndereco();
		if (valido != false){
			xFWeb.formSubmit('FacadeInsertImovel');
		}
	}

}
</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">



<xfweb:form model="Imovel" facade="FacadeInsertImovel" destiny="core/CloseWindow.jsp" controller="cUPLOAD" type="MULTIPART">

<xfweb:field name="fkPessoa" type="hidden" active="no">
  <xfweb:attribute name="value" value="${pessoa.pkPessoa}"/> 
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
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Dados Im&oacute;vel </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>        
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Endereço </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>       
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Dados Cartoriais </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>    
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabAba_4"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Arquivos Shape </td>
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
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB -->
<div id="tabDados_1" class="tabDataDiv">
	<%@ include file="DadosImovel.jsp"%>
</div>
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="EnderecoImovel.jsp"%>
</div>
<div id="tabDados_3" class="tabDataDiv">
	<%@ include file="../Imovel/DadosCartoriais.jsp"%>
</div>
<div id="tabDados_4" class="tabDataDiv">
	<%@ include file="../Imovel/ArquivosShape.jsp"%>
</div>
<!-- / DIV TAB -->

</xfweb:form>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',<%=aba%>);

	//**AO DISPARAR ALGUMA EXCEÇÃO OS CAMPOS DE PAIS/ESTADO/MUNICIPIO DEVEM CARREGAR 
	<%if ((request.getParameter("OId")) != null && request.getParameter("OId").equals("null")){%>
		changePais(document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].value);
	<%}%>
	
	
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->

</body>
</html>
</xfweb:security>
</xfweb:template>
