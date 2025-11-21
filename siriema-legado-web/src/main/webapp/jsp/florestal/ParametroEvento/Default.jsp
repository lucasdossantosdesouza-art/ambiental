<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="request" action="VIEWPARAMETROEVENTO" notification="yes">
<xfweb:method name="items" method="Parametro.findAll" sort="nome" pagesize="10">
	<xfweb:filter name="evento.pkEvento" value="${param.OId}" type="integer"/>
</xfweb:method>

<HTML>

<head>
	<title> Par&acirc;metros do Evento</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>

<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
		<xfweb:security type="request" action="INSERTPARAMETROEVENTO" notification="no">
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnNew"/>
					<xfweb:attribute name="caption" value="Novo"/>
					<xfweb:attribute name="description" value="Novo Parâmetro do Evento"/>			
					<xfweb:attribute name="action" value="xFWeb.openWindow(500,160,'New.jsp?ModId='+request.getQueryString('ModId')+'&evento.pkEvento='+request.getQueryString('OId'));"/>
					<xfweb:attribute name="icon" value="icon_new.svg"/>
				</xfweb:xfaces>
			</td>
		</xfweb:security> 
		<xfweb:security type="request" action="UPDATEPARAMETROEVENTO" notification="no">
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnEdit"/>
					<xfweb:attribute name="caption" value="Editar"/>
					<xfweb:attribute name="description" value="Editar Parâmetro do Evento"/>			
					<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(500,160,'Edit.jsp?ModId='+request.getQueryString('ModId')+'&evento.pkEvento='+request.getQueryString('OId'),'items')"/>			
					<xfweb:attribute name="icon" value="icon_edit.svg"/>
				</xfweb:xfaces>
			</td>
		</xfweb:security> 
		<xfweb:security type="request" action="DELETEPARAMETROEVENTO" notification="no">
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnDelete"/>
					<xfweb:attribute name="caption" value="Excluir"/>
					<xfweb:attribute name="description" value="Excluir Parâmetro do Evento"/>			
					<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp?ModId='+request.getQueryString('ModId'),'items')"/>			
					<xfweb:attribute name="icon" value="icon_disable.svg"/>
				</xfweb:xfaces>
			</td>
		
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		</xfweb:security> 
        <td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnRefresh"/>
				<xfweb:attribute name="caption" value="Atualizar"/>
				<xfweb:attribute name="description" value="Atualizar Página"/>			
				<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
				<xfweb:attribute name="icon"  value="icon_update.svg"/>
			</xfweb:xfaces>
		</td>
		<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnFechar"/>
				<xfweb:attribute name="caption" value="Fechar"/>
				<xfweb:attribute name="description" value="Fechar"/>			
				<xfweb:attribute name="action" value="window.close()"/>			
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
	<xfweb:attribute name="title" value=" Par&acirc;metros do Evento"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->

<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr> 
	<td width="100%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="nome"/>
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items"> 
    <tr ondblclick="xFWeb.openWindow(500,160,'Edit.jsp?OId=<xfweb:objectAttribute name="pkParametro"/>&ModId='+request.getQueryString('ModId'));" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkParametro"/>"> 
      <td width="100%" nowrap><nobr><xfweb:objectAttribute name="nome"/></nobr></td>
    </tr>
	<tr>
		<td height="1" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="items"> 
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
	<xfweb:method-pagination method="items" caption="registro(s)"/>
<!-- / RODAPÉ -->	
</body>
</HTML>
</xfweb:security>
</xfweb:template>
