<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template> 
<head>
<title>Localizar Unidade de Medida</title>
<style>
	BODY { border: 0; margin: 0; cursor: default; }
</style>
<script>
function upperCase(obj){
	obj.value = obj.value.toUpperCase();
}
</script>
<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<form name="frmSearch" action="Default.jsp" method="get" onSubmit="return Validation.isValid(this);"> 
  <input type="hidden" name="ModId" value="<%=request.getParameter("ModId")%>"> 
  <input type="hidden" name="title" value="<%=request.getParameter("title")%>"> 

<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
		<xfweb:security module="#1004" action="VIEW" notification="no">
        <td>
		  <xfweb:xfaces name="menu.submit">
		  	<xfweb:attribute name="name" value="btnSearch"/>
			<xfweb:attribute name="caption" value="Localizar"/>
			<xfweb:attribute name="description" value="Pesquisar Pessoa..."/>			
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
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
        </tbody>
      </table>
    </td>
  </tr>
  </tbody>
</table>
<!-- / MENU SUB MÓDULO -->
<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="<%="Pesquisa de "+request.getParameter("title")%>"/>
	<xfweb:attribute name="icon" value="../../core/theme/Default/ModIcons/icon_so_search.svg"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
  <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
    <tr> 
      <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td> 
    </tr> 
    <tr> 
      <td width="10">&nbsp;</td> 
      <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center"> 
          <tr> 
            <td align="left" nowrap><table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
                <tr> 
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                  <td width="91%" align="center">Dados do Produto</td>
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
    <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
      <tr> 
        <td width="10">&nbsp;</td> 
        <td> <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center"> 
            <tr> 
              <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left"> 
                  <tr> 
                    <td width="125" nowrap> <div align="right">Nome:</div></td> 
                    <td>&nbsp;
				  	    <xfweb:field name="nome" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Favor informar o nome da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
						   <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 
					</td> 
                  </tr> 
                  <tr> 
                    <td width="125" nowrap> <div align="right">Simbolo:</div></td> 
                    <td>&nbsp;
				  	    <xfweb:field name="simbolo" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Favor informar o nome da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="20"/>
						   <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 
					</td> 
                  </tr> 
                </table></td> 
            </tr> 
          </table> 
          <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center"> 
            <tr> 
              <%--<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
            </tr> 
          </table></td> 
        <td width="10">&nbsp;</td> 
      </tr> 
    </table> 
          <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center"> 
            <tr> 
              <%--<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
            </tr> 
          </table></td> 
        <td width="10">&nbsp;</td> 
      </tr> 
    </table>
</form> 
</body>
</html>
</xfweb:template>