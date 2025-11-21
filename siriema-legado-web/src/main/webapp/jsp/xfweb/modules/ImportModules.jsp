<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.io.*,java.util.*,javax.servlet.http.*,javax.xml.parsers.*,org.w3c.dom.*,org.xml.sax.*,br.com.nexen.xfweb.exception.*,br.com.nexen.xfweb.servlet.*,br.com.nexen.xfweb.util.*,br.com.nexen.xfweb.security.*" %>
<%@ page import="br.com.nexen.xfweb.model.*" %>

<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#4" action="VIEW,MODULEIMPORTXML" notification="yes">
<%
//      String sFile = request.getSession(true).getAttribute("MODULE_IMPORT_XML").toString();
//	  sFile = response.encodeRedirectURL(sFile);
	  try {
	  String sFile = "/fieb-pcf/Recursos/1/1016/473bd38b32cecd7f001{Sistemas.xml}.xml";
		out.println(sFile+"<BR>");
		out.println(XContext.getRealUploadedPath(sFile));

      File xmlFile = new File(XContext.getRealUploadedPath(sFile));
//	  out.println(xmlFile);

	  DocumentBuilderFactory xmlFactory = DocumentBuilderFactory.newInstance();
      DocumentBuilder docBuilder = xmlFactory.newDocumentBuilder();
      Document xmlDoc = docBuilder.parse(xmlFile);
		if (false){
	  NodeList listSistemas = xmlDoc.getElementsByTagName("sistema");
%>
<head>
	<title>Importar XML
	</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Module" facade="ModuleImportXML" destiny="core/CloseWindow.jsp">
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
    <td>
	 <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
            <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
              <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              <td width="91%" align="center" nowrap>Sistemas em Pot&ecirc;ncial</td>
              <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
            </tr>
          </table></td>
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
                      <td colspan="2" width="100%" height="1" bgcolor="#999999"></td>
                    </tr>			
<%
        for (int j = 0; j < listSistemas.getLength(); j++) {
          Node eleSistema = listSistemas.item(j);
          String id = eleSistema.getAttributes().getNamedItem("id").getNodeValue();
          String name = eleSistema.getChildNodes().item(3).getFirstChild().getNodeValue();
%>
                    <tr>
                      <td width="4%"><input name="xmlId" type="checkbox" value="<%=id%>" checked></td>
                      <td width="96%">&nbsp;<%=name%></td>
                    </tr>
                    <tr>
                      <td colspan="2" width="100%" height="1" bgcolor="#999999"></td>
                    </tr>					
<%
        }
%>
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
<BR>
</body>
</html>
<%}
	  }catch(Exception ex){
		  XContext.logger.error(ex.getMessage(),ex);
	  }
%>
</xfweb:security>
</xfweb:template>
