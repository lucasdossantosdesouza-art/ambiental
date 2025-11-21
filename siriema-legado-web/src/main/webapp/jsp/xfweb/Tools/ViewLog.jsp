<%@ page import="java.util.*,java.io.*,br.com.nexen.xfweb.util.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#9" action="LOGVISUALIZAR" notification="yes">
    <head>
    	<title></title>
    	<style>
    	BODY { border: 0; margin: 0; cursor: default; }
		pre { 
		overflow: auto; 
		white-space: pre; 
		font-family:arial;
		font-size: 8pt;
		} 

    	</style>
    	<xfweb:xfaces name="template.head"/>
    </head>
    <body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <!-- MENU -->
    <table id=toolbar cellspacing="0" width="100%">
    	<tr>
    		<td>
    			<table cellspacing="0" width="100%">
    				<tr>
						<td>
						  <xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnRefresh"/>
							<xfweb:attribute name="caption" value="Atualizar"/>
							<xfweb:attribute name="description" value="Atualizar Página"/>
							<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>
							<xfweb:attribute name="icon"  value="icon_update.svg"/>
						  </xfweb:xfaces>
						</td>
    				</tr>
    			</table>
    		</td>
    	</tr>
    </table>
    <!-- / MENU -->
    <!-- TÍTULO SUB MÓDULO -->
    <xfweb:xfaces name="submodule.title">
    	<xfweb:attribute name="title" value="Visualização do Log da Aplicação"/>
    </xfweb:xfaces>
    <!-- /TÍTULO MÓDULO -->
	<table bgcolor="white" width="100%" height="100%" border="0" cellspacing="2" cellpadding="2" align="center">
	<tr><td valign="top"><pre><%@ include file="../../WEB-INF/logs/xfweb.log" %></pre></td></tr>
	</table>

</xfweb:security>
</xfweb:template>
