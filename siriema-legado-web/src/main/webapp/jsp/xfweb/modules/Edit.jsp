<%@ page import="br.com.nexen.xfweb.model.*" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#4" action="MODULEUPDATE" notification="yes">
<%
	Module module = Module.findByPrimaryKey(new Integer(request.getParameter("OId")));
	String father = null;
	if (module.getFatherModule()!=null){
		father = Module.getPathById(module.getFatherModule().getPkModule());
	}
%>
<head>
	<title>Editar Módulo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<script language="JavaScript" src="js/Module.js"></script>
<xfweb:form model="Module" facade="ModuleUpdate" destiny="core/CloseWindow.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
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
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnCancel"/>
						<xfweb:attribute name="caption" value="Cancelar"/>
						<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
						<xfweb:attribute name="action" value="xFWeb.closeWindow()"/>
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
    <%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap>
            <table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center">Dados do Módulo</td>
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
                      <td width="16%" class="labeldetailfield"> <div align="right">Código:&nbsp;</div></td>
                      <td class="detailfield">&nbsp; 
					  <font size="2"><b><xfweb:getField name="code"/> </b></font>
					  </td>
                    </tr>
                    <tr>
                      <%--<td colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="2"></td>--%>
                    </tr>
					<%if (father!=null){%>
                    <tr> 
                      <td width="16%" class="labeldetailfield"> <div align="right">Módulo Pai:&nbsp;</div></td>
                      <td class="detailfield">&nbsp; 
					  <font size="2"><b><%=father%></b></font>
					  </td>
                    </tr>
                    <tr>
                      <%--<td colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="2"></td>--%>
                    </tr>
					<%}%>
                    <tr> 
                      <td width="16%"> <div align="right">Nome:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="name" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o nome do módulo."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td width="16%"> <div align="right">Sistema:&nbsp;</div></td>
                      <td>&nbsp;
						<xfweb:field name="system.pkSystem" type="select-one">
							<xfweb:attribute name="optiontitle" value=""/>
	                        <xfweb:attribute name="mask" value="SELECTED"/>
		                    <xfweb:attribute name="required" value="yes"/>
							<xfweb:attributes-model method="System.getSystems" text="Name" value="pkSystem"/>
						</xfweb:field>
					  </td>
                    </tr>
                    <tr> 
                      <td width="16%"> <div align="right">Descri&ccedil;&atilde;o:&nbsp;</div></td>
                      <td>&nbsp;
					  	<xfweb:field name="description" type="textarea"> 
                          <xfweb:attribute name="validationmsg" value="Informe a descrição do módulo."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="rows" value="9"/>
                          <xfweb:attribute name="cols" value="70"/>						  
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
</xfweb:security>
</xfweb:template>
