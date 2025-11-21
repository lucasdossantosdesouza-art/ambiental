<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*, br.com.nexen.xfweb.util.XContext; " %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>

<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#1013" action="VIEW" notification="yes">

<script language="JavaScript" type="text/javascript" src="../Pais/js/Pais.js"></script>
<script language="JavaScript" type="text/javascript" src="js/PessoaFisica.js"></script>
<script language="JavaScript" type="text/javascript" src="../Pessoa/js/RamoAtividade.js"></script>
<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>

<%
	//**RECUPERA PESSOA
	PessoaJuridica pessoa = (PessoaJuridica) Pessoa.findPessoaByPrimaryKey(new Integer(request.getParameter("OId")));
	Integer tipoIdentificacao = pessoa.getTipoIdentificacao();
	String estado = (pessoa.getEstado() != null?pessoa.getEstado().getPkEstado().toString():"");
	String municipio = (pessoa.getMunicipio() != null?pessoa.getMunicipio().getPkMunicipio().toString():"");

	
	//** ATUALIZA A ABA ULTILIZADA
	String aba = "1";
	if (request.getParameter("aba") != null && !request.getParameter("aba").equalsIgnoreCase("")) { 
		aba = request.getParameter("aba");
	}
%>	
<c:set var="pessoa" value="<%=pessoa %>" scope="request"></c:set>

<head>
	<title>Visualizar Pessoa Juridica</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnFechar"/>
						<xfweb:attribute name="caption" value="Fechar"/>
						<xfweb:attribute name="description" value="Fechar"/>			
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
    <td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td> 
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Dados Pessoais </td>
                    <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
            <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Contatos </td>
                    <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
			<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3"> 
                <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td> 
                <td width="91%" align="center"> Endere&ccedil;o </td> 
                <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td> 
              </tr> 
            </table> 
			<table width="300" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabAba_4"> 
                <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td> 
                <td width="91%" align="center"> Ramo de Atividade (baseado no CNAE Fiscal)</td> 
                <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td> 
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
	<%@ include file="DadosPessoaisView.jsp"%>
</div>
<!-- / DIV TAB - DADOS PESSOAIS-->

<!-- DIV TAB - CONTATOS-->
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="../Pessoa/ContatosView.jsp"%>
</div>
<!-- / DIV TAB - CONTATOS-->

<!-- DIV TAB - ENDERECO-->
<div id="tabDados_3" class="tabDataDiv">
	<%@ include file="../Pessoa/EnderecoView.jsp"%>
</div>
<!-- / DIV TAB - ENDERECO-->

<!-- DIV TAB - RAMOATIVIDADE-->
<div id="tabDados_4" class="tabDataDiv">
	<%@ include file="../Pessoa/RamoAtividadeView.jsp"%>
</div>
<!-- / DIV TAB - RAMOATIVIDADE-->

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
</body>
</html>
</xfweb:security>
</xfweb:template>