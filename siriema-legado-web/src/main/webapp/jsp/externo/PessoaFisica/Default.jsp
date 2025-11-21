<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*" %>
<xfweb:template>
<xfweb:security type="request" action="ATUALIZARDADOSPESSOAIS"  notification="yes">
<%
	
	Pessoa pessoaSession = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	PessoaFisica pessoa = PessoaFisica.findByPrimaryKey(pessoaSession.getPkPessoa());
%>

<c_rt:set var="pessoa" scope="page" value="${sessionScope['FLORESTAL.PESSOA']}"/>

<HTML>
<head>
	<title> Pessoa F&iacute;sica</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>

<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="Pessoa Física"/>
</xfweb:xfaces>

<!-- /TÍTULO MÓDULO -->

<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td > 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEdit"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Pessoa Fisica"/>			
			<xfweb:attribute name="action" value="<%="xFWeb.openWindow(760,500,'Edit.jsp?OId="+pessoaSession.getPkPessoa()+"')"%>"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
        </tr>
        </tbody>
      </table>
    </td>
  </tr>
  </tbody>
</table>
<!-- / MENU SUB MÓDULO -->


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
			<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabAba_4"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center"> Ramo de Atividade </td> 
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
	<%@ include file="ViewDadosPessoais.jsp"%>
</div>
<!-- / DIV TAB - DADOS PESSOAIS-->

<!-- DIV TAB - CONTATOS-->
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="../Pessoa/ViewContatos.jsp"%>
</div>
<!-- / DIV TAB - CONTATOS-->

<!-- DIV TAB - ENDERECO-->
<div id="tabDados_3" class="tabDataDiv">
	<%@ include file="../Pessoa/ViewEndereco.jsp"%>
</div>
<!-- / DIV TAB - ENDERECO-->

<!-- DIV TAB - RAMOATIVIDADE-->
<div id="tabDados_4" class="tabDataDiv">
			<iframe width="100%" name="iRamoAtividade" height="100%" frameborder="0" src="../Pessoa/ViewRamoAtividade.jsp"></iframe>
</div>
<!-- / DIV TAB - RAMOATIVIDADE-->


<script>    
	xFWeb.Tab('tabAba','tabDados',1);
	setCookie("ckramos"," ",1);
</script>
</body>
</HTML>
</xfweb:security>
</xfweb:template>

