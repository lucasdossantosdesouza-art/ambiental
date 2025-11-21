<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="REQUEST" action="VIEW" notification="yes">
<xfweb:method name="items" method="Fluxo.findAll" sort="nome" pagesize="10">
	<xfweb:filter name="ativo" value="1" type="integer"/>
</xfweb:method>
<HTML>
<head>
	<title> Fluxo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
	<script>
		function openMaxWindow( aURL,search,aWinName )
		{
			
		   var OId = xFWebSearch.getRecordId(search);
		   var wOpen;
		   var sOptions; 
		   sOptions = 'toolbar=0,location=0,directories=0,status=0,menuBar=0,scrollBars=1,screenX=0,screenY=0,resizable=0';
		   sOptions = sOptions + ',width=' + (screen.availWidth - 10).toString();
		   sOptions = sOptions + ',height=' + (screen.availHeight - 122).toString();
		   sOptions = sOptions + ',screenX=0,screenY=0,left=0,top=0';
		   if(OId==''){
			 util.WindowExclamation("Selecione um item para essa operação.");	 
		   }else{
			 wOpen = window.open( '', aWinName, sOptions );
			 wOpen.location = aURL+"?OId="+OId;
			 wOpen.focus();
			 wOpen.moveTo( 0, 0 );
			 wOpen.resizeTo( screen.availWidth, screen.availHeight );
			 window.href=wOpen;
		   } 
		   
		}

	</script>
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
			<xfweb:security type="REQUEST" action="INSERT">
			  <xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnNew"/>
				<xfweb:attribute name="caption" value="Novo"/>
				<xfweb:attribute name="description" value="Novo Fluxo"/>			
				<xfweb:attribute name="action" value="xFWeb.openWindow(500,200,'New.jsp?ModId='+request.QueryString('ModId'));"/>			
				<xfweb:attribute name="icon" value="icon_new.svg"/>
			  </xfweb:xfaces>
			</xfweb:security>
		</td>
        <td>
			<xfweb:security type="REQUEST" action="UPDATE">
			  <xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnEdit"/>
				<xfweb:attribute name="caption" value="Editar"/>
				<xfweb:attribute name="description" value="Editar Fluxo"/>			
				<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(500,200,'Edit.jsp?ModId='+request.QueryString('ModId'),'items')"/>
				<xfweb:attribute name="icon" value="icon_edit.svg"/>
			  </xfweb:xfaces>
			</xfweb:security>
		</td>
		<td>
			<xfweb:security type="REQUEST" action="CONFIGURARFLUXO">
			  <xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnConfigurar"/>
				<xfweb:attribute name="caption" value="Configurar Fluxo"/>
				<xfweb:attribute name="description" value="Configurar Fluxo"/>			
				<xfweb:attribute name="action" value="openMaxWindow('/tools/workflow/designer.xhtml','items','WorkFlow')"/>			
				<xfweb:attribute name="icon" value="button_config_style.svg"/>
			  </xfweb:xfaces>
			</xfweb:security>
		</td>
        <td>
			<xfweb:security type="REQUEST" action="DELETE">
			  <xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnDelete"/>
				<xfweb:attribute name="caption" value="Excluir"/>
				<xfweb:attribute name="description" value="Excluir Fluxo"/>			
				<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp?ModId='+request.QueryString('ModId'),'items')"/>			
				<xfweb:attribute name="icon" value="icon_disable.svg"/>
			  </xfweb:xfaces>
			</xfweb:security>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        <td>
			<xfweb:security type="REQUEST" action="VIEW">
			  <xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnRefresh"/>
				<xfweb:attribute name="caption" value="Atualizar"/>
				<xfweb:attribute name="description" value="Atualizar Página"/>			
				<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
				<xfweb:attribute name="icon"  value="icon_update.svg"/>
			  </xfweb:xfaces>
			</xfweb:security>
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
	<xfweb:attribute name="title" value="REQUEST.title"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr> 
	<td width="40%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>	
			<xfweb:attribute name="column" value="nome"/>			
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>
	<td width="60%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="caption" value="Descrição"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items"> 
    <tr ondblclick="xFWeb.openWindow(500,200,'Edit.jsp?OId=<xfweb:objectAttribute name="pkFluxo"/>&ModId='+request.getQueryString('ModId'));" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkFluxo"/>"> 
      <td width="40%" nowrap><nobr><xfweb:objectAttribute name="nome"/></nobr></td>
	  <td width="60%" nowrap><nobr><xfweb:objectAttribute name="descricao"/></nobr></td>
    </tr>
	<tr>
		<td height="1" colspan="2" width="100%" class="separatorLine"></td>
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
