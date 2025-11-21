<%@ page import="java.util.*,br.com.nexen.xfweb.util.*, org.apache.commons.lang.*" %>
<%@ page import="br.com.nexen.xfweb.model.*" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#4" action="VIEWPERMISSION,GROUPMODULEUPDATE">

<%
	Integer pkModule = null;
	if(!StringUtils.isEmpty(request.getParameter("RefModId"))){
		pkModule = Integer.valueOf(request.getParameter("RefModId"));		
	}
%>

<xfweb:method name="itens" method="GroupModule.findAll" sort="name" pagesize="10">
	<xfweb:filter name="pkModule" value="<%=pkModule %>"/>
	<xfweb:filter name="active" value="<%=1 %>"/>
</xfweb:method>
<head>
	<title>Permissões do Módulo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript">
function addGroup(){
	xFWeb.openWindow(520,260,'Group.jsp?RefModId=<%=request.getParameter("RefModId")%>');
}
</script>
<script language="JavaScript" src="js/Module.js"></script>
<script>
var GroupId;
var pageLoaded = false;
<%
	String fkGroup = request.getParameter("fkGroup");
	if (fkGroup!=null && !fkGroup.equalsIgnoreCase("")){
%>
		GroupId = "<%=fkGroup%>";
	<%}
%>

function setGroupId(Id){
	GroupId = Id;
}

function deleteGroup(){
	if (GroupId==""){
		util.WindowExclamation("Selecione um gropo para remover.");
	}else{
		xFWeb.openModalWindow(380,150,'DeleteGroup.jsp?RefModId=<%=request.getParameter("RefModId")%>&OId='+GroupId)
	}
}

function selectGroup(GId){
	if (!pageLoaded){
		setTimeout('selectGroup('+GId+')',3);
	}else{
		setGroupId(GId);
		if (btnAplicar.getEnabled()){
			util.WindowInformation("As permissões foram selecionadas mas não foram aplicadas.");
		}
		btnAplicar.setEnabled(false);
		document.all["iAction"].src="PermissionAction.jsp?RefModId=<%=request.getParameter("RefModId")%>&GroupId="+GroupId
	}
}
</script>
<body text="#000000" bgcolor="white" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="GroupModule" facade="GroupModuleUpdate" destiny="core/CloseWindow.jsp">
<xfweb:field name="fkModule" type="hidden"> 
	<xfweb:attribute name="value" value="REQUEST.RefModId"/>
</xfweb:field> 
<xfweb:field name="fkGroup" type="hidden"/> 
<xfweb:field name="permission" type="hidden"/> 
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					<xfweb:security module="#4" action="GROUPMODULEINSERT">
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnAddGroup"/>
						<xfweb:attribute name="caption" value="Adicionar Grupo ..."/>
						<xfweb:attribute name="description" value="Adicionar Grupo ao Módulo"/>
						<xfweb:attribute name="action" value="addGroup()"/>
						<xfweb:attribute name="icon" value="button_newmeeting.gif"/>
					  </xfweb:xfaces>
					  </xfweb:security>
					</td>
					<td>
					<xfweb:security module="#4" action="GROUPMODULEDELETE">
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnDelete"/>
						<xfweb:attribute name="caption" value="Excluir"/>
						<xfweb:attribute name="description" value="Excluir Grupo"/>			
						<xfweb:attribute name="action" value="deleteGroup()"/>			
						<xfweb:attribute name="icon" value="icon_disable.svg"/>
					  </xfweb:xfaces>
					  </xfweb:security>
					</td>
					<%--<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>--%>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
			<xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
			<xfweb:attribute name="icon"  value="icon_update.svg"/>
		  </xfweb:xfaces>
		</td>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnClose"/>
						<xfweb:attribute name="caption" value="Fechar"/>
						<xfweb:attribute name="description" value="Fechar"/>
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
<!-- TÍTULO SUB MÓDULO -->
<table height="33" cellpadding="0" cellspacing="0" border="0" width="100%" class="tblHeader">
<tr>
<td height="36" background="../../core/theme/Default/bg_title_submodule.gif" valign="middle" width="100%">
<table cellpadding="0" cellspacing="0" border="0" width="100%">
<tr>
<td style="border: 0px" width="1%" nowrap></td>
<td style="border: 0px" width="1%" nowrap><img style="max-width: 50px;" src="${pageContext.request.contextPath}/jsp/core/theme/Default/ModIcons/Users.gif" align="left"></td>
<td style="border: 0px" width="98%" nowrap><span class="titleSubModule">Gerenciamento de Permissões do Módulo:
<%
Module module = Module.findByPrimaryKey(new Integer(request.getParameter("RefModId")));
out.print(module.getName());
%>
</span></td>
</tr>
</table>
</td>
</tr>
</table>
<!-- /TÍTULO MÓDULO -->
<!-- TABs -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
    <%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
  </tr>
  <tr>
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr>
          <%--<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">--%>
            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
              <tr  >
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center">Grupos com Permiss&atilde;o no M&oacute;dulo</td>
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
<!-- / TABs -->

<!-- DIV TAB -->
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td>

			<!-- CABEÇALHO LISTAGEM -->
			<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
			  <tr>
				<td nowrap>
					<xfweb:xfaces name="grid.header">
						<xfweb:attribute name="caption" value="Nome"/>
					</xfweb:xfaces>
				</td>
				<td nowrap>
					<xfweb:xfaces name="grid.header">
						<xfweb:attribute name="caption" value="Descrição"/>
					</xfweb:xfaces>
				</td>
			  </tr>
			</table>
			<!-- / CABEÇALHO LISTAGEM -->

			<iframe width="100%" height="107" name="iGroup" src="PermissionGroup.jsp?RefModId=<%=request.getParameter("RefModId")%>"></iframe>
  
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
	<!-- /T&Iacute;TULO M&Oacute;DULO -->
    <!-- TABs -->
    <table style="margin-top: 10px" width="100%" border="0" cellspacing="0" cellpadding="0">
      <tr>
        <%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
      </tr>
      <tr>
        <td width="10">&nbsp;</td>
        <td>
          <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            <tr>
              <td align="left" nowrap>
                <table width="160" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
                  <tr  >
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                    <td width="91%" align="center">Regras de Seguran&ccedil;a</td>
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
    <!-- / TABs -->
    <!-- DIV TAB -->
      <table width="100%" border="0" cellspacing="0" cellpadding="0">
        <tr>
          <td width="10">&nbsp;</td>
          <td>
            <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
              <tr>
                <td>
                  <!-- CABE&Ccedil;ALHO LISTAGEM -->
                  <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
                    <tr>
                      <td nowrap>
                        <xfweb:xfaces name="grid.header">
                          <xfweb:attribute name="caption" value="Permissão"/>
                        </xfweb:xfaces>
                      </td>
                      <td nowrap>
                        <xfweb:xfaces name="grid.header">
                          <xfweb:attribute name="caption" value="Permitir"/>
                        </xfweb:xfaces>
                      </td>
                    </tr>
                  </table>
                  <!-- / CABE&Ccedil;ALHO LISTAGEM -->

				<iframe width="100%" name="iAction" height="149" src="PermissionNoAction.jsp"></iframe>

                </td>
              </tr>
              <tr>
                <td class="labeldetailfield"><table width="100%"  border="0" cellspacing="0" cellpadding="0">
                  <tr>
                    <td style="margin-top: 10px" width="2%" align="center"><input name="optPropagar_on" type="checkbox" onClick="checkPropagar(this)" id="optPropagar_on" value="1"></td>
                    <td><table width="100%"  border="0" cellspacing="0" cellpadding="0">
                      <tr>
                        <td width="39%" nowrap>Redefinir e propagar permiss&otilde;es a partir deste m&oacute;dulo para os m&oacute;dulos: </td>
                        <td width="2%" nowrap><input disabled name="radPropagar_on" type="radio" value="f" align="absmiddle"></td>
                        <td width="4%" nowrap> filhos </td>
                        <td width="2%" nowrap><input disabled name="radPropagar_on" type="radio" value="p" align="absmiddle"></td>
                        <td width="3%" nowrap> pais </td>
                        <td width="2%" nowrap><input disabled name="radPropagar_on" type="radio" value="a" align="absmiddle"></td>
                        <td width="46%" nowrap>ambos.</td>
                        <td>&nbsp;</td>
                      </tr>
                    </table></td>
                  </tr>
                </table></td>
              </tr>
              <tr>
                <td  align="right" id=toolbar>
				<table border="0" cellspacing="0" cellpadding="0" align="right">
                  <tr>
                    <td>
					<xfweb:security module="#4" action="GROUPMODULEUPDATE">
					<xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnAplicar"/>
						<xfweb:attribute name="caption" value="Aplicar"/>
						<xfweb:attribute name="description" value="Aplicar Permissões Selcionadas"/>
						<xfweb:attribute name="action" value="aplicar()"/>
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
					  </xfweb:xfaces>
					  </xfweb:security>
					  </td>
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
</xfweb:form>
<script>
	btnAplicar.setEnabled(false);
	pageLoaded = true;
</script>
</body>
</html>
</xfweb:security>
</xfweb:template>
