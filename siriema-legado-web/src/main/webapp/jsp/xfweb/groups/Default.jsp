<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#3" action="VIEW" notification="yes">
<xfweb:method name="group" method="Group.findAll" sort="name" pagesize="10">
	<xfweb:filter name="active" value="<%=Integer.valueOf(1) %>"/> 
</xfweb:method>
<HTML>
<head>
	<title>Listagem de Grupos</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">  
	<xfweb:xfaces name="template.head"/>
</head>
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
        <td>
                  <xfweb:security module="#3" action="INSERT">
                   	<xfweb:xfaces name="menu.button">
  		  	<xfweb:attribute name="name" value="btnNew"/>
  			<xfweb:attribute name="caption" value="Novo"/>
  			<xfweb:attribute name="description" value="Novo Grupo"/>
  			<xfweb:attribute name="action" value="xFWeb.openWindow(480,210,'New.jsp');"/>
  			<xfweb:attribute name="icon"  value="icon_new.svg"/>
  		  	</xfweb:xfaces>
                  </xfweb:security>
		</td>
        <td>
		  <xfweb:security module="#3" action="UPDATE">
                   	<xfweb:xfaces name="menu.button">
  		  	<xfweb:attribute name="name" value="btnEdit"/>
  			<xfweb:attribute name="caption" value="Editar"/>
  			<xfweb:attribute name="description" value="Editar Grupo"/>
  			<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(480,210,'Edit.jsp','group')"/>
  			<xfweb:attribute name="icon"  value="icon_edit.svg"/>
			</xfweb:xfaces>
                  </xfweb:security>

		</td>
        <td>
		  <xfweb:security module="#3" action="VIEW">
                   	<xfweb:xfaces name="menu.button">
  		  	<xfweb:attribute name="name" value="btnView"/>
  			<xfweb:attribute name="caption" value="Detalhes"/>
  			<xfweb:attribute name="description" value="Detalhes do Grupo (Usuários, Módulos e Permissões)"/>
  			<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(640,400,'View.jsp','group','0',window,'1')"/>
  			<xfweb:attribute name="icon"  value="icon_details.svg"/>
  		  	</xfweb:xfaces>
                  </xfweb:security>

		</td>
        <td>
		  <xfweb:security module="#3" action="DELETE">
                  	 <xfweb:xfaces name="menu.button">
  		  	<xfweb:attribute name="name" value="btnDelete"/>
  			<xfweb:attribute name="description" value="Excluir Grupo"/>
  			<xfweb:attribute name="caption" value="Excluir"/>
  			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp','group')"/>
  			<xfweb:attribute name="icon"  value="icon_disable.svg"/>
  		  	</xfweb:xfaces>
                  </xfweb:security>

		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>
			<xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>
			<xfweb:attribute name="icon"  value="icon_update.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnPrint"/>
			<xfweb:attribute name="description" value="Imprimir Listagem"/>
			<xfweb:attribute name="caption" value="Imprimir"/>
			<xfweb:attribute name="action" value="print()"/>
			<xfweb:attribute name="icon"  value="icon_print.svg"/>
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
	<xfweb:attribute name="title" value="Grupos"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->

<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="group"/>
			<xfweb:attribute name="column" value="name"/>
			<xfweb:attribute name="caption" value="Nome"/>
		</xfweb:xfaces>
	</td>
	<td nowrap>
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
    <tr onDblClick="xFWeb.openWindow(480,210,'Edit.jsp?OId=<xfweb:objectAttribute name="pkGroup"/>');" class="line" height="20" onClick="selectLine(this,'group')" id="LN-<xfweb:objectAttribute name="pkGroup"/>">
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
</body>
</HTML>
</xfweb:security>
</xfweb:template>
