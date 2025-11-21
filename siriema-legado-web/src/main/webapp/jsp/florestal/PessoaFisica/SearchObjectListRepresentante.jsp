<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
<xfweb:method name="items" method="PessoaFisica.findAllPlus" sort="nome" pagesize="10">
	<xfweb:filter name="nome" value="${param.nome}" criteria="likeplus"/>
	<xfweb:filter name="cpf" value="${param.cpf}"/>
	<xfweb:filter name="passaporte" value="${param.passaporte}"/>
</xfweb:method>
<html>
<head>
	<title>Pessoa Física</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>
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
<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<div id="divSearch" style="position:absolute; left:202px; top:40px; width:659px; height:20px; z-index:1000;">
  <table width="10%" height="100%"  border="0" cellpadding="0" cellspacing="0" bgcolor="#FFFFEC">
    <tr>
      <td width="1">
	  <img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/info.gif" hspace="0" vspace="0" align="left" alt="Listagem de periciando filtrado pelos parâmetros...">
	  </td>
	  <td  nowrap width="100%">
	  
	  &nbsp;Localizar - 
<%
	  String filtro = "";
	  if (request.getParameter("nome")!=null) {
		if (!request.getParameter("nome").equalsIgnoreCase("")) {
		  	filtro = "Nome: "+request.getParameter("nome");
		}
	  }

	  if (request.getParameter("cpf")!=null) {
  	  if (!request.getParameter("cpf").equalsIgnoreCase("")) {
	  	if (filtro!="") {
			filtro+=" e ";
		}
	  	filtro += "CPF: "+request.getParameter("cpf");
	  }
	  }
   	  if (filtro.equalsIgnoreCase("") ){
		filtro=" Nenhum Parâmetro Informado ";
	  }
   

	  out.println(filtro);
	  %>
	  &nbsp;
	  </font> 
	  </td>
	  <td width="1">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnClear"/>
			<xfweb:attribute name="caption" value="Limpar"/>
			<xfweb:attribute name="description" value="Limpar filtro"/>			
			<xfweb:attribute name="action" value="location.href=location.pathname+'?title='+request.QueryString('title')+'&field='+request.QueryString('field')+'&fieldText='+request.QueryString('fieldText');"/>			
			<xfweb:attribute name="icon" value="context_notask.gif"/>						
		  </xfweb:xfaces>
	  </td>
    </tr>
  </table>
</div>
<%//}%>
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
			<xfweb:attribute name="description" value="Selecionar Representate"/>			
			<xfweb:attribute name="action" value="selectObjectSearch('items','pessoa.pkPessoa',textNome);"/>
			<xfweb:attribute name="icon" value="button_yes.gif"/>						
		  </xfweb:xfaces>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>		
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Novo"/>
			<xfweb:attribute name="description" value="Nova Pessoa"/>			
			<xfweb:attribute name="action" value="<%="location.href='Adicionar.jsp?ModId="+request.getParameter("ModId")+"&title="+request.getParameter("title")+"'"%>"/>	
			<xfweb:attribute name="icon" value="icon_new.svg"/>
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
			<xfweb:attribute name="caption" value="Cancelar"/>
			<xfweb:attribute name="description" value="Cancelar"/>			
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
	<td width="30%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="nome"/>
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>
	<td width="25%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Tipo Identificação"/>					
		</xfweb:xfaces>
	</td>
	<td width="25%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Numero Identificação"/>					
		</xfweb:xfaces>
	</td>
	<td width="20%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Municipio"/>
		</xfweb:xfaces>
	</td>		
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items"> 
    <tr onDblClick="selectObjectSearch('items','pessoa.pkPessoa','<xfweb:objectAttribute name="nome"/>');window.close()" class="line" height="20" onClick="selectLine(this,'items');textNome='<xfweb:objectAttribute name="numCpfPassaporte"/> - <xfweb:objectAttribute name="nome"/>';" id="LN-<xfweb:objectAttribute name="pkPessoa"/>"> 
      <td width="31%" nowrap><nobr><xfweb:objectAttribute name="nome"/></nobr></td>
      <td width="26%" nowrap><nobr><xfweb:objectAttribute name="nomeTipoIdentificacao"/></nobr></td>
	  <td width="25%" nowrap><nobr><xfweb:objectAttribute name="numCpfPassaporte"/></nobr></td>
      <td width="18%" nowrap><nobr><xfweb:objectAttribute name="nomeCidade"/></nobr></td>	  	  
    </tr>
	<tr>
		<td colspan="4" height="1" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="items"> 
	  <TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
		<TR>
			<TD align="center" height="50" width="100%"><strong> Não existem pessoas cadastrados para a pesquisa informada. </strong></TD>
		</TR>
	  </table>
  </xfweb:method-no-result> 			
<!-- / SEM REGISTRO -->			
</div>
<!-- RODAPÉ -->
<xfweb:method-pagination method="items" caption="registro(s)"/>
<!-- / RODAPÉ -->
</xfweb:template>

<script>
	setCookie("ckramosrep"," ",1);
</script>
