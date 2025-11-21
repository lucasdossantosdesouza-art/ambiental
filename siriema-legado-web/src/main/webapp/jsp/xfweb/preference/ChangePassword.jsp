<%@ page language="java" import="java.text.*,java.util.*,br.com.nexen.xfweb.security.*,br.com.nexen.xfweb.util.*" %>
<%@ page import="br.com.nexen.xfweb.model.Action" %>
<%@ page import="br.com.nexen.xfweb.model.ActionSystem" %>
<%@ page import="br.com.nexen.xfweb.model.Audit" %>
<%@ page import="br.com.nexen.xfweb.model.Controller" %>
<%@ page import="br.com.nexen.xfweb.model.Facade" %>
<%@ page import="br.com.nexen.xfweb.model.Group" %>
<%@ page import="br.com.nexen.xfweb.model.GroupModule" %>
<%@ page import="br.com.nexen.xfweb.model.GroupModuleAction" %>
<%@ page import="br.com.nexen.xfweb.model.Model" %>
<%//@ page import="//br.com.nexen.xfweb.model.ModelAssociation" %>
<%@ page import="br.com.nexen.xfweb.model.ModelFactory" %>
<%@ page import="br.com.nexen.xfweb.model.Module" %>
<%@ page import="br.com.nexen.xfweb.model.ModuleConfiguration" %>
<%//@ page import="br.com.nexen.xfweb.model.Notification" %>
<%@ page import="br.com.nexen.xfweb.model.Report" %>
<%@ page import="br.com.nexen.xfweb.model.Sequence" %>
<%//@ page import="br.com.nexen.xfweb.model.System" %>
<%@ page import="br.com.nexen.xfweb.model.SystemConfiguration" %>
<%@ page import="br.com.nexen.xfweb.model.User" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<%
	  Login login = (Login)session.getAttribute("XFWEB_LOGIN");
%>
<html>
<head>
	<title>Alterar Senha do Usuário</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="User" facade="PreferencePasswordUpdate" destiny="xfweb/preference/ChangePasswordOk.jsp">
<!-- MENU -->
<table id="toolbar" cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Salvar"/>
						<xfweb:attribute name="description" value="Salvar e Fechar"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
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
            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center">Alterar Senha do Usu&aacute;rio</td>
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
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                      <td width="16%"> <div align="right">Usuário:&nbsp;</div></td>
                      <td>&nbsp;&nbsp;<b><%=login.getUser().getName()%> </b>
					  </td>
                    </tr>
                    <tr> 
                      <td width="16%"> <div align="right"> Senha Atual:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="oldPassword" type="password" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe sua senha atual."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="25"/>
                          <xfweb:attribute name="size" value="25"/>
                        </xfweb:field> 
					  </td>
                    </tr>					
                    <tr> 
                      <td width="16%"> <div align="right">Nova Senha:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="password" type="password" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe sua nova senha."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="25"/>
                          <xfweb:attribute name="size" value="25"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Confirme a senha:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="confirmedPassword" type="password" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Confirme sua nova senha."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="25"/>
                          <xfweb:attribute name="size" value="25"/>
                        </xfweb:field> 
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
	</div>
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
