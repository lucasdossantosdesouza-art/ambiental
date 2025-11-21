<%@ page language="java" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="request" action="VIEW">

<xfweb:method name="items" sort="dateTime" method="Audit.findAll" pagesize="10">
	<xfweb:filter name="pkAudit" value="<%=Integer.valueOf(request.getParameter(\"OId\")) %>"/>
</xfweb:method>


  <head>
  <title>Detalhes do Evento</title>
  <style>
BODY { border: 0; margin: 0; cursor: default; }
</style>
  <xfweb:xfaces name="template.head"/>
  </head>
  <script language="JavaScript" src="js/Pericia.js"></script>
  <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:method-result method="items"> 
  <!-- MENU --> 
  <table width="100%" cellspacing="0" id=toolbar>
    <tr> 
      <td><table cellspacing="0" > 
          <tr> 
            <td> <xfweb:xfaces name="menu.button"> 
                <xfweb:attribute name="name" value="btnPrint"/> 
                <xfweb:attribute name="caption" value="Imprimir"/> 
                <xfweb:attribute name="description" value="Imprimir Detalhes do Evento"/> 
                <xfweb:attribute name="action" value="print()"/> 
                <xfweb:attribute name="icon"  value="icon_print.svg"/>
              </xfweb:xfaces> </td> 
            <td> <xfweb:xfaces name="menu.button"> 
                <xfweb:attribute name="name" value="btnClose"/> 
                <xfweb:attribute name="caption" value="Fechar"/> 
                <xfweb:attribute name="description" value="Fechar"/> 
                <xfweb:attribute name="action" value="xFWeb.closeWindow()"/>
                <xfweb:attribute name="icon"  value="icon_close.svg"/>
              </xfweb:xfaces> </td> 
          </tr> 
        </table></td> 
      <td align="right">&nbsp;</td> 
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
            <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> <table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive"> 
                <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                  <td width="91%" align="center" >Detalhes do Evento</td>
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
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
  <!-- DIV TAB --> 
  <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
    <tr> 
      <td width="10">&nbsp;</td> 
      <td> <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr> 
            <td> <table width="100%" border="0" align="left" cellpadding="0" cellspacing="0"> 
                <tr> 
                  <td height="1" colspan="2"  class="linedetailfield"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 
                <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">ID:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;#<xfweb:objectAttribute name="pkAudit"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 
                <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">Tipo:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<img align="absmiddle" src="imgs/<xfweb:objectAttribute name="type"/>.gif" alt="<xfweb:objectAttribute name="type"/>" border="0"> - <script>var type = "<xfweb:objectAttribute name="type"/>";
					document.open();
					if (type=="insert") {
						document.write("Inserção de Novo Objeto");
					}else if (type=="update"){
						document.write("Atualiza de Dados do Objeto");
					}else if (type=="delete"){
						document.write("Exclusão de Objeto");
					}else if (type=="login"){
						document.write("Autenticação de Usuário");
					}else if (type=="report"){
						document.write("Geração de Relatório");
					}else{
						document.write("Ação não definida");
					}
					document.close();
				  </script></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 				
                <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">Data/Hora:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="dateTime"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 
                <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">Computador (IP):&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="clientHost"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 
                <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">Usu&aacute;rio:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="userName"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 		
                <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">A&ccedil;&atilde;o:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="facade"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 				
                <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">Objeto:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="model"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 				
                <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">ID do Objeto:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="OId"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 			
               <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">M&oacute;dulo:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="fkModule"/> - <xfweb:objectAttribute name="moduleName"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 	
               <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">P&aacute;gina Requisitante:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="pageOrigin"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 	
               <tr> 
                  <td width="20%" nowrap class="labeldetailfield"> <div align="right">&nbsp;Dados da Opera&ccedil;&atilde;o:&nbsp;</div></td> 
                  <td  class="detailfield" style="background-color:#FFFFFF">&nbsp;<b><xfweb:objectAttribute name="fields"/></b></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 	
               <tr> 
                  <td width="20%" class="labeldetailfield"> <div align="right">Coment&aacute;rios:&nbsp;</div></td> 
                  <td  class="detailfield">&nbsp;<xfweb:objectAttribute name="comment"/></td> 
                </tr> 
                <tr> 
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td> 
                </tr> 																																								
              </table></td> 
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
  <!-- / DIV TAB -->
 </xfweb:method-result>
  </body>
  </html>
  </xfweb:security>
  </xfweb:template>
