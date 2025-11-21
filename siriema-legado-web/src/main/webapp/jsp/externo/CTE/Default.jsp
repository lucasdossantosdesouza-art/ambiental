<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	PessoaFisica pessoaFisica = null;
	PessoaJuridica pessoaJuridica = null;
	String identificacao = "";
	String nome = "";
	String numeroCpfCnpj = "";
	if(pessoa.getTipo().intValue() == Pessoa.FISICA){
		pessoaFisica = PessoaFisica.findByPrimaryKey(pessoa.getPkPessoa());
		numeroCpfCnpj = pessoaFisica.getCpf();
		identificacao = "CPF";
		nome = "Nome";
	}
	if(pessoa.getTipo().intValue() == Pessoa.JURIDICA){
		pessoaJuridica = PessoaJuridica.findByPrimaryKey(pessoa.getPkPessoa());
		numeroCpfCnpj = pessoaJuridica.getCnpj();
		identificacao = "CNPJ";
		nome = "Razão Social";
	}
	//"+numeroCpfCnpj+"
%>
<xfweb:template>
	<html>
	<head>
    	<title>Solicita&ccedil;&atilde;o do CTE</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
		<script type="text/javascript" language="javascript">
			function salvarSolicitacao(){
				document.getElementById('loading').style.display="";
				location.href=xFWeb.getFacadeURL('FacadePreSolicitacaoCTE','externo/CTE/ConfirmacaoCTE.jsp?numeroCpfCnpj=','','${param.ModId}');
			}
		</script>
    </head>
	<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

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
                  <xfweb:attribute name="name" value="btnSave"/>
                  <xfweb:attribute name="caption" value="Solicitar CTE"/>
                  <xfweb:attribute name="description" value="Solicitar CTE"/>
                  <xfweb:attribute name="icon" value="button_forward.gif"/>
				  <xfweb:attribute name="action" value="salvarSolicitacao()"/>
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
	                    <td width="91%" align="center"> Dados do Solicitante </td>
	                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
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
      <table width="100%" border="0" cellspacing="0" cellpadding="0">
        <tr>
          <td width="10">&nbsp;</td>
          <td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
              <tr>
                <td><table width="100%" border="0" cellspacing="4" cellpadding="4" align="left">
							<tr height="15" bgcolor="#E5E5E5">
								<td width="15%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong><%=nome%></strong>&nbsp;</div></td>
								<td width="85%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pessoaFisica != null ? pessoaFisica.getNome():pessoaJuridica.getRazaoSocial()%></td>
							</tr>
							<tr height="15" bgcolor="#E5E5E5">
								<td width="15%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong><%=identificacao%></strong>&nbsp;</div></td>
								<td width="85%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pessoaFisica != null ? pessoaFisica.getCpf():pessoaJuridica.getCnpj()%></td>
							</tr>
                  </table>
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
	  <div id="loading" align="center" style="padding:50px; left:500px; display:none"> <img src="../../core/imgs/hourglass.gif" width="32" height="32">&nbsp;&nbsp;Carregando, aguarde.... </div>
    </div>
  <!-- / DIV TAB -->
  <!-- SELECIONA O PRIMEIRO TAB -->
  <script language="JavaScript">
  	xFWeb.Tab('tabAba','tabDados',1);
  </script>
  <!-- / SELECIONA O PRIMEIRO TAB -->
  </body>
  </html></xfweb:template>
