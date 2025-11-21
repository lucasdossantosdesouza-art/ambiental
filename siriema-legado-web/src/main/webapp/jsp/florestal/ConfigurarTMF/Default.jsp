<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="REQUEST" action="VIEW" notification="yes">
	<xfweb:method name="items" method="ConfiguracaoTMF.findAll" sort="produtoUnidade.produto.nome" pagesize="10"/>
<HTML>
<head>
	<title>Configuração da TMF</title>
	<style>BODY { border: 0; margin: 0; cursor: pointer; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>
<body text="#000000"  style="cursor:default;  margin:0px;" scroll="no" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id="toolbar" cellspacing="0">
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing="0">
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
		<xfweb:security type="REQUEST" action="INSERTCONFIGTMF">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Nova"/>
			<xfweb:attribute name="description" value="Nova Configuração da TMF"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(640,220,'New.jsp?ModId='+request.QueryString('ModId'));"/>
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
        </xfweb:security>
		<xfweb:security type="REQUEST" action="UPDATECONFIGTMF">
	        <td>
			  <xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnEdit"/>
				<xfweb:attribute name="caption" value="Editar"/>
				<xfweb:attribute name="description" value="Editar Configuração da TMF"/>
				<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(640,200,'Edit.jsp?ModId='+request.QueryString('ModId'),'items');"/>
				<xfweb:attribute name="icon" value="icon_edit.svg"/>
			  </xfweb:xfaces>
			</td>
	    </xfweb:security>
		<xfweb:security type="REQUEST" action="DELETE">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDelete"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Configuração da TMF"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp?ModId='+request.QueryString('ModId'),'items')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<xfweb:security type="REQUEST" action="CONFIGURARVARIAVEL">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnConfigurar"/>
            <xfweb:attribute name="caption" value="Configurar Variáveis"/>
			<xfweb:attribute name="description" value="Configurar Variáveis da Configuração da TMF"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(600,200,'Variaveis.jsp?ModId='+request.QueryString('ModId'))"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</td>
		<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		</xfweb:security>
	    <xfweb:security type="REQUEST" action="VIEW">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
            <xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
			<xfweb:attribute name="icon"  value="icon_update.svg"/>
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
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="REQUEST.title"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id="ListHeader" border="0" cellspacing="0" cellpadding="0">
  <tr> 
	<td width="34%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>	
			<xfweb:attribute name="column" value="produtoUnidade.produto.nome"/>			
			<xfweb:attribute name="caption" value="Produto"/>					
		</xfweb:xfaces>
	</td>
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>		
			<xfweb:attribute name="column" value="produtoUnidade.unidade.simbolo"/>		
			<xfweb:attribute name="caption" value="Unidade"/>					
		</xfweb:xfaces>
	</td>
	<td width="34%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="tipoOrigem"/>
			<xfweb:attribute name="caption" value="Tipo de Origem"/>					
		</xfweb:xfaces>
	</td>
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="valor"/>
			<xfweb:attribute name="caption" value="Valor (UFERMS)"/>					
		</xfweb:xfaces>
	</td>
	<td width="12%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="coeficienteTMFAtual"/>
			<xfweb:attribute name="caption" value="Coeficiente"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items">  
    <tr ondblclick="xFWeb.openWindow(640,200,'Edit.jsp?ModId='+request.QueryString('ModId')+'&OId=<xfweb:objectAttribute name="pkConfiguracaoTMF"/>');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkConfiguracaoTMF"/>"> 
      <td width="35%" nowrap><nobr><xfweb:objectAttribute name="produtoUnidade.produto.nome"/></nobr></td>
      <td width="10%" nowrap><nobr><xfweb:objectAttribute name="produtoUnidade.unidade.simbolo"/></nobr></td>
	  <td width="35%" nowrap><nobr><xfweb:objectAttribute name="tipoOrigem.nome"/></nobr></td>
	  <td width="10%" nowrap><nobr><xfweb:objectAttribute name="valor" mask="REAL"/></nobr></td>
	  <td width="10%" nowrap><nobr><xfweb:objectAttribute name="coeficienteTMFAtual" mask="REAL"/></nobr></td>
    </tr> 
	<tr>
		<td height="1" colspan="5" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
<xfweb:method-no-result method="items"> 
	  <TABLE border="0" cellpadding="0" cellspacing="0" width="100%">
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