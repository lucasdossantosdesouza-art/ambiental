<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.util.*,br.com.nexen.xfweb.util.*, org.apache.commons.lang.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<%
	Integer pkModule = null;
	if(!StringUtils.isEmpty(request.getParameter("RefModId"))){
		pkModule = Integer.valueOf(request.getParameter("RefModId"));		
	}
%>
<xfweb:method name="group" method="GroupModule.findGroups" sort="name" pagesize="10">
	<xfweb:filter name="pkModule" value="<%=pkModule %>"/>
	<xfweb:filter name="active" value="<%=1 %>"/>
</xfweb:method>
<HTML>
<head>
	<title>Listagem de Grupos</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript" src="js/Module.js"></script>
<body text="#000000" style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="GroupModule" facade="GroupModuleInsert" destiny="core/CloseWindow.jsp">
<xfweb:field name="pkModule" type="hidden">
	<xfweb:attribute name="value" value="REQUEST.RefModId"/>
</xfweb:field>
<xfweb:field name="pkGroup" type="hidden"/>
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody>
  <tr>
    <td>
      <table cellspacing=0>
        <tbody>
        <tr onselectstart="return false">
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>

                   	<xfweb:xfaces name="menu.button">
  		  	<xfweb:attribute name="name" value="btnSelect"/>
  			<xfweb:attribute name="caption" value="Adicionar"/>
  			<xfweb:attribute name="description" value="Adicionar Grupo(s)"/>
  			<xfweb:attribute name="action" value="selectGroups()"/>
  			<xfweb:attribute name="icon" value="plus.svg"/>
  		  	</xfweb:xfaces>


		</td>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnClose"/>
			<xfweb:attribute name="caption" value="Fechar"/>
			<xfweb:attribute name="description" value="Fechar e Cancelar"/>
			<xfweb:attribute name="action" value="xFWeb.closeWindow()"/>
			<xfweb:attribute name="icon"  value="icon_close.svg"/>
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
	<xfweb:attribute name="title" value="Adicionar Grupos ao Módulo"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr>
	<td width="40%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="group"/>
			<xfweb:attribute name="column" value="name"/>
			<xfweb:attribute name="caption" value="Nome"/>
		</xfweb:xfaces>
	</td>
	<td width="60%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="group"/>
			<xfweb:attribute name="column" value="description"/>
			<xfweb:attribute name="caption" value="Descrição"/>
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="group">
    <tr class="line" height="20" onClick="selectLine(this,'group','M')" id="LN-<xfweb:objectAttribute name="pkGroup"/>">
      <td nowrap><nobr><xfweb:objectAttribute name="name"/></nobr></td>
      <td nowrap><nobr><xfweb:objectAttribute name="description"/></nobr></td>
    </tr>
	<tr>
		<td colspan="4" height="1" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result>
  </table>
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="group"> 
	  <TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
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
<xfweb:method-pagination method="group" caption="registro(s)"/>
<!-- / RODAPÉ -->	
</xfweb:form>
</body>
</HTML>
</xfweb:template>
