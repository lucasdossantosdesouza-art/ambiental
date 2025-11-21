<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*, br.com.nexen.xfweb.util.XContext; " %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>

<%
	//**RECUPERA PESSOA
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Cte cte = Cte.findByPessoa(pessoa.getPkPessoa());
%>	

<% if (cte != null) {%>

<xfweb:method name="items" method="CteAtividadePotencialmentePoluidora.findAll" sort="pkCteAtividadePotencialmentePoluidora" pagesize="10">
	<xfweb:filter name="fkCte" value="<%=cte.getPkCte().toString()%>"/>
</xfweb:method>

<%} else {%>
<xfweb:method name="items" method="CteAtividadePotencialmentePoluidora.findAll" sort="pkCteAtividadePotencialmentePoluidora" pagesize="10"/>
<%}%>
<head>
	<title>Situação CTE</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="Situação CTE"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->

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
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center"> CTE </td> 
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

<!-- DIV TAB - CAF -->
<div id="tabDados_1" class="tabDataDiv">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">


				<tr> 
				  <td width="16%" nowrap> <div align="right">N&uacute;mero:&nbsp;</div></td>
				  <td>&nbsp;<strong> <%if (cte != null && cte.getNumero() != null) {
					out.print(cte.getNumero());}%><strong>
				 
				  </td>
				</tr>
				
				<tr></tr><tr></tr><tr></tr>
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">Valor:&nbsp;</div></td>
				  <td>&nbsp;<strong> <%if (cte != null && cte.getValor() != null) {
					out.print(cte.getValor());}%><strong>
				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Data de Registro:&nbsp;</div></td>
				  <td>&nbsp;<strong> <%if (cte != null && cte.getDataRegistro() != null) {
					out.print(cte.getDataRegistro().substring(0,cte.getDataRegistro().indexOf(" ")));}%><strong>
				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Data de Validade:&nbsp;</div></td>
				  <td>&nbsp;<strong> <%if (cte != null && cte.getDataValidade() != null) {
					out.print(cte.getDataValidade().substring(0,cte.getDataValidade().indexOf(" ")));}%><strong>
				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Data da &Uacute;ltima Revalida&ccedil;&atilde;o:&nbsp;</div></td>
				  <td>&nbsp;<strong> <%if (cte != null && cte.getDataUltimaRevalidacao() != null) {
					out.print(cte.getDataUltimaRevalidacao().substring(0,cte.getDataUltimaRevalidacao().indexOf(" ")));}%><strong>
				 
				  </td>
				</tr>

			  </table>
			</td>
		</tr>	
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table> 

<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
	<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr>
	<td width="10">&nbsp;</td>
	<td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
		  <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
			<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
			  <tr  >
				<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
				<td width="91%" align="center" >Atividades</td>
				<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
			  </tr>
			</table>            </td>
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


		<table width="98%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
			<td width="10">&nbsp;</td>
			<td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>				  
				  <td><!-- CABEÇALHO LISTAGEM -->
					<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
					  <tr>
						<td width="50%" nowrap>
							<xfweb:xfaces name="grid.header">
								<xfweb:attribute name="search" value="items"/>
		                        <xfweb:attribute name="caption" value="Atividade"/>
							</xfweb:xfaces>
						</td>
						<td width="50%" nowrap>
							<xfweb:xfaces name="grid.header">
								<xfweb:attribute name="search" value="items"/>
		                        <xfweb:attribute name="caption" value="Potencial Poluidor"/>
							</xfweb:xfaces>
						</td>
					  </tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM -->

					<!-- REGISTROS -->
					  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
						  <xfweb:method-result method="items">
							<tr class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkCteAtividadePotencialmentePoluidora"/>"> 
							  <td width="50%" nowrap><nobr><xfweb:objectAttribute name="atividadePotencialmentePoluidora.nomeCompleto"/></nobr></td>
							  <td width="49%" nowrap><nobr><xfweb:objectAttribute name="atividadePotencialmentePoluidora.nomePotencialPoluidor"/></nobr></td>
							</tr>
							<tr>
								<td height="1" width="100%" class="separatorLine"></td>
							</tr>
						  </xfweb:method-result> 
					  </table>  
					<!-- / REGISTROS -->

					<!-- SEM REGISTRO -->
						<xfweb:method-no-result method="items"> 
							<TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
								<TR>
									<TD align="center" height="50" width="100%">
										N&atilde;o existem itens cadastrados.
									</TD>
								</TR>
							</table>
						</xfweb:method-no-result> 		
					<!-- / SEM REGISTRO -->			
				</div>
			  </td>
			</tr>


              </table></td>
          </tr>
		  
        </table>		

</div>
<!-- / DIV TAB - CAF-->

    <!-- SELECIONA O PRIMEIRO TAB -->
    <script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
	
	</script>
    <!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
