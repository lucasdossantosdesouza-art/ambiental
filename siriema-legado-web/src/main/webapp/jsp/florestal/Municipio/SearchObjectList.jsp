<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*, org.apache.commons.lang.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:method name="items" method="Municipio.findAll" pagesize="10">
	<xfweb:filter name="nome" value="%${param.nome}%" criteria="like"/>
	<xfweb:filter name="estado.pkEstado" value="${param['estado.pkEstado']}" type="Integer"/>
</xfweb:method>
<html>

<script language="javascript">
	var textNome = "";
	function selectObjectSearch(search,field,text){
		if(textNome == ""){
			util.WindowExclamation("Selecione um Item para essa operação");
		}else{	
		var OId = getRecordId(search);
		opener.document.getElementById(field).value = OId;
		opener.document.all["SearchObject"+field].value = text;
		window.close();
		}
	}
	
	function getRecordId(searchName){
		if (document.all["XFWEB_SEARCH_"+searchName.toUpperCase()+"_SELECTED"]!=undefined){
			return document.all["XFWEB_SEARCH_"+searchName.toUpperCase()+"_SELECTED"].value;
		}
		return "";
	}	
</script>

<head>
	<title> Munic&iacute;pio </title>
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
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnRetornar"/>
			<xfweb:attribute name="caption" value="Retornar"/>
			<xfweb:attribute name="description" value="Retornar"/>			
			<xfweb:attribute name="icon" value="button_arrowleft.gif"/>						
			<xfweb:attribute name="action" value="history.back()"/>		
		  </xfweb:xfaces>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>		
  	    <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnSelecionar"/>
			<xfweb:attribute name="caption" value="Selecionar"/>
			<xfweb:attribute name="description" value="Selecionar município"/>			
			<xfweb:attribute name="action" value="selectObjectSearch('items','searchMunicipio',textNome);"/>
			<xfweb:attribute name="icon" value="button_yes.gif"/>						
		  </xfweb:xfaces>
		</td>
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
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnCancel"/>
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
	<xfweb:attribute name="title" value="REQUEST.title"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
    <tr> 
      <td width="65%" nowrap> <xfweb:xfaces name="grid.header"> 
          <xfweb:attribute name="search" value="items"/> 
          <xfweb:attribute name="caption" value="Nome"/> 
        </xfweb:xfaces> </td> 
      <td width="35%" nowrap> <xfweb:xfaces name="grid.header"> 
          <xfweb:attribute name="search" value="items"/> 
          <xfweb:attribute name="caption" value="Estado"/> 
        </xfweb:xfaces> </td> 
    </tr> 
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items"> 
      <tr onDblClick="selectObjectSearch('items','searchMunicipio','<xfweb:objectAttribute name="nome"/> - <xfweb:objectAttribute name="estado.uf"/>');window.close()" class="line" height="20" onClick="selectLine(this,'items');textNome='<xfweb:objectAttribute name="nome"/> - <xfweb:objectAttribute name="estado.uf"/>';" id="LN-<xfweb:objectAttribute name="pkMunicipio"/>"> 
		<td width="67%" nowrap><nobr><xfweb:objectAttribute name="nome"/></nobr></td>
        <td width="33%" nowrap><nobr><xfweb:objectAttribute name="estado.nome"/></nobr></td> 
        </tr> <tr> 
          <td colspan="2" height="1" width="100%" class="separatorLine"></td> 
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
</xfweb:template>
