<%@ page import="br.com.nexen.xfweb.util.*,java.util.*"%>
<%@ page import="br.com.nexen.xfweb.model.*" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%try {%>
<xfweb:template model="Group">
  <xfweb:security module="#3" action="VIEW" notification="yes">

<xfweb:method name="itens" method="User.findAllUserByGroup" sort="name" pagesize="9999999">
	<xfweb:filter name="group" value="<%=Group.findByPrimaryKey(Integer.valueOf(request.getParameter(\"OId\"))) %>"/>
</xfweb:method> 
<html>
  <head>
  <title>Detalhes do Grupo de Usuários</title>
  <style>
BODY { border: 0; margin: 0; cursor: default; }
</style>
  <xfweb:xfaces name="template.head"/>
  </head>
  <script language="JavaScript" src="js/Pericia.js"></script>
  <body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
  <!-- MENU -->
  <table width="100%" cellspacing="0" id="toolbar">
    <tr>
      <td><table cellspacing="0" >
          <tr>
            <td> <xfweb:xfaces name="menu.button">
                <xfweb:attribute name="name" value="btnPrint"/>
                <xfweb:attribute name="caption" value="Imprimir"/>
                <xfweb:attribute name="description" value="Imprimir Detalhes do Grupo"/>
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
            <td align="left" nowrap> <table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
                <tr>
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                  <td width="91%" align="center">Dados do Grupo</td>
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
      <td> <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
          <tr>
            <td> <table width="100%" border="0" align="left" cellpadding="0" cellspacing="0">
                <tr>
                  <td height="1" colspan="2"  class="linedetailfield"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>
                </tr>
                <tr>
                  <td width="20%" class="labeldetailfield"> <div align="right">Nome:&nbsp;</div></td>
                  <td  class="detailfield">&nbsp;
                    <B><xfweb:getField name="name"/></B> </td>
                </tr>
                <tr>
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>
                </tr>
                <tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Descri&ccedil;&atilde;o:&nbsp;</div></td>
                  <td class="detailfield">&nbsp;
                    <xfweb:getField name="description"/> </td>
                </tr>
                <tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Membros:&nbsp;</div></td>
                  <td class="detailfield">&nbsp; <B><span id="divMembros"></span></B> </td>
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

  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
    </tr>
    <tr>
      <td width="10">&nbsp;</td>
      <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr>
            <td align="left" nowrap> <table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
                <tr>
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                  <td width="91%" align="center">Membros do Grupo</td>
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
            <td>


<table id="ListHeader" border="0" cellspacing="0" cellpadding="0">
  <tr>
	<td width="30%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="itens"/>
			<xfweb:attribute name="column" value="name"/>
			<xfweb:attribute name="caption" value="Nome"/>
		</xfweb:xfaces>
	</td>
	<td width="20%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="itens"/>
			<xfweb:attribute name="column" value="login"/>
			<xfweb:attribute name="caption" value="Login"/>
		</xfweb:xfaces>
	</td>
	<td width="50%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="itens"/>
			<xfweb:attribute name="column" value="description"/>
			<xfweb:attribute name="caption" value="Descrição"/>
		</xfweb:xfaces>
	</td>
  </tr>
</table>
        <!-- REGISTROS -->
        <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
			<%int count = 0;%>
		  <xfweb:method-result method="itens">
		  <%count=count+1;%>
            <tr class="line" height="20" onClick="selectLine(this,'itens')" id="LN-
            <xfweb:objectAttribute name="pkUser"/>
      ">
      <td width="30%" nowrap><nobr>
		  <xfweb:objectAttribute name="name"/>
        </nobr></td>
          <td width="20%" nowrap><nobr>
		    <xfweb:objectAttribute name="login"/>
          </nobr></td>
          <td width="51%" nowrap><nobr>
		    <xfweb:objectAttribute name="description"/>
          </nobr></td>
      </tr>
      <tr>
        <td colspan="4" height="1" width="100%" class="separatorLine"></td>
      </tr>
          </xfweb:method-result>
        </table>
        <!-- / REGISTROS -->
        <!-- SEM REGISTRO -->
        <xfweb:method-no-result method="itens">
          <TABLE border="0" cellpadding="0" cellspacing="0" width="100%">
            <TR>
              <TD align="center" height="25" width="100%"> N&atilde;o existem usu&aacute;rios para o grupo</TD>
            </TR>
          </table>
         </xfweb:method-no-result>
      <!-- / SEM REGISTRO -->

		    </td>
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
  <script>
	document.all['divMembros'].innerHTML = "<%=count%>";
  </script>
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
    </tr>
    <tr>
      <td width="10">&nbsp;</td>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr>
            <td align="left" nowrap>
              <table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
                <tr>
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                  <td width="91%" align="center">M&oacute;dulos / Permiss&otilde;es</td>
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
      <td>
        <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
          <tr>
            <td>
			<%
				Iterator <GroupModule> iModules = GroupModule.findGroupModulesByGroup(Integer.valueOf(request.getParameter("OId")),Integer.valueOf(1));

			%>
              <table width="100%" border="0" align="left" cellpadding="0" cellspacing="0">
                <tr>
                  <%--<td height="1" colspan="2"  class="linedetailfield"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>--%>
                </tr>
                <%
                while(iModules.hasNext()){
                  GroupModule groupModule = (GroupModule)iModules.next();
				  Iterator iGroupModuleActions = groupModule.getGroupModuleActions();
				  Collection mPermission = new ArrayList(4);
				  while(iGroupModuleActions.hasNext()){
					  GroupModuleAction groupModuleAction = (GroupModuleAction)iGroupModuleActions.next();
					  mPermission.add(groupModuleAction.getAction().getPkAction());
				  }
				  
				  Iterator iActionSystem = ActionSystem.findAllBySystem(groupModule.getModule().getSystem().getPkSystem());

                  Module module = groupModule.getModule();
                %>
                <tr>
                  <td width="2%" class="labeldetailfield">&nbsp;
                    <%
                    if (module.getSystem()==null){%>
                    <img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tree/icon_folder.svg" alt="Pasta">
                    <%}else{
                      if (module.getSystem().getIcone()!=null){%>
	                    <img src="<%=module.getSystem().getIcone()%>" width="16" height="20" alt="Módulo">
                      <%}else{%>
	                    <img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_module.svg" width="16" height="20" alt="Módulo">
                      <%}
                    }
                    %>
                    </td>
                  <td width="98%" class="labeldetailfield">&nbsp;<b><font size="2"> <%=module.getCode()+" - "+Module.getPathById(groupModule.getModule().getPkModule())%>
                  </font></b></td>
                </tr>
                <tr>
                  <%--<td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>--%>
                </tr>
                <%
                while(iActionSystem.hasNext()){
                  ActionSystem ActionSystem = (ActionSystem)iActionSystem.next();
                  Action action = ActionSystem.getAction();
                %>
                <tr>
                  <td class="detailfield">&nbsp;
                  </td>
                  <td class="detailfield">
                  <%
                  boolean bPermission = mPermission.contains(action.getPkAction());
                  if (bPermission){
                  %>
	                  <img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_check_table.png" align="absmiddle" alt="Regra de Segurança Permitida">
                  <%}else{%>
	                  <img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_disable.svg" align="absmiddle" alt="Regra de Segurança Não Permitida">
                  <%
                  }
                  out.println(action.getName());
                  if (action.getFacade()!=null){
                    out.print(" (<b><font color=\"gray\">"+action.getFacade()+"</font></b>)");
                  }
                  out.println(" - "+action.getDescription());
                  %>
                  </td>
                </tr>
                <%}%>
                <tr>
                  <%--<td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>--%>
                </tr>
                <%}%>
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
  </body>
  </html>
  </xfweb:security>
  </xfweb:template>
<%}catch(Exception ex){
	XContext.logger.error(ex.getMessage(),ex);
 }%>