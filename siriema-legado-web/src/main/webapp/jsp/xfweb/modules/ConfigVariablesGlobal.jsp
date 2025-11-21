<%@ page import="java.util.*,br.com.nexen.xfweb.util.*,org.apache.commons.lang.*" %>
<%@ page import="br.com.nexen.xfweb.model.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#8" action="VIEW" notification="yes">
<%
	Integer pkModule = null;
	br.com.nexen.xfweb.model.System system = null;
	Integer pkSystem = null;
	if(!StringUtils.isEmpty(request.getParameter("ModId"))){
		pkModule = Integer.valueOf(request.getParameter("ModId"));
		Module module =  Module.findByPrimaryKey(pkModule);
		if(module != null){
			system = module.getSystem();
			if(system != null){
				pkSystem = system.getPkSystem();
			}
		}
	}
%>
<xfweb:method name="items" method="ModuleConfiguration.findAll" sort="systemConfiguration.name" pagesize="10">
	<xfweb:filter name="pkSystem" value="<%=pkSystem %>"/>
</xfweb:method>

<HTML>
<head>
	<title>Listagem de Sistemas</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript">
var globalSysId = "";
function editVariable() {
	var oid = xFWebSearch.getRecordId('items');
	oid = oid.substring(0,oid.indexOf("-"));
	if (oid==""){
		util.WindowExclamation("Selecione uma variável para editar.");
		return false;
	}
	if (oid!='0') {
		xFWeb.openWindow(480,170,'ConfigVariablesGlobalEdit.jsp?OId='+oid,'items')
	}else{
		xFWeb.openWindow(480,170,'ConfigVariablesGlobalNew.jsp?OId='+globalSysId+'&RefModId='+request.QueryString('ModId'),'items')
	}
}
</script>

<body text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody>
  <tr>
    <td>
      <table cellspacing=0>
        <tbody>
        <tr onselectstart="return false">
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
	  <xfweb:security module="#8" action="UPDATEMODULECONFIGURATION">
        <td>
	  <xfweb:xfaces name="menu.button">
		<xfweb:attribute name="name" value="btnEdit"/>
		<xfweb:attribute name="caption" value="Editar"/>
		<xfweb:attribute name="description" value="Editar Variável"/>
		<xfweb:attribute name="action" value="editVariable()"/>
		<xfweb:attribute name="icon" value="icon_edit.svg"/>
	  </xfweb:xfaces>
		</td>
	  </xfweb:security>
        </tr>
        </tbody>
      </table>
    </td>
  </tr>
	  </tbody>
</table>
<!-- / MENU SUB MÓDULO -->
<!-- TÍTULO SUB MÓDULO -->
<table height="33" cellpadding="0" cellspacing="0" border="0" width="100%" class="tblHeader">
<tr>
<td height="36" background="../../core/theme/Default/bg_title_submodule.gif" valign="middle" width="100%">
<table cellpadding="0" cellspacing="0" border="0" width="100%">
<tr>
<td style="border: 0px" width="1%" nowrap></td>
<td style="border: 0px" width="1%" nowrap><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_config_white.svg" width="20" height="22" align="left"></td>
<td style="border: 0px" width="98%" nowrap><span class="titleSubModule">
Configuração Geral de Variáveis
</span></td>
</tr>
</table>
</td>
</tr>
</table>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="name"/>
			<xfweb:attribute name="caption" value="Nome"/>
		</xfweb:xfaces>
	</td>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="value"/>
			<xfweb:attribute name="caption" value="Valor"/>
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <%int i = 0;%>
  <xfweb:method-result method="items">
  <%i = i+ 1;%>
    <tr ondblclick="editVariable();" class="line" height="20" onClick="globalSysId='<xfweb:objectAttribute name="systemConfiguration.pkSystemConfiguration"/>';selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkModuleConfiguration" default="0"/>-<%=i%>">
      <td nowrap><nobr><xfweb:objectAttribute name="systemConfiguration.name"/></nobr></td>
      <td nowrap><nobr><xfweb:objectAttribute name="value"/></nobr></td>
    </tr>
	<tr>
		<td colspan="4" height="1" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result>
  </table>
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="items"> 
	  <table border=0 cellpadding=0 cellspacing=0 width=100%>
		<TR>
			<TD align="center" height="50" width="100%">
				Não existem itens cadastrados.
			</TD>
		</TR>
	  </table>
  </xfweb:method-no-result>
<!-- / SEM REGISTRO -->
</div>
<!-- RODAPÉ -->
<xfweb:method-pagination method="items" caption="registro(s)"/>
<!-- / RODAPÉ -->
</body>
</HTML>
</xfweb:security>
</xfweb:template>
