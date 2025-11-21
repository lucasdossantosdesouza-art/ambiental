<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>


<xfweb:template>
<xfweb:security type="request" action="VIEWIMOVEIS"  notification="yes">
<xfweb:method name="items" method="Imovel.findAllPlus" sort="nome" pagesize="10">
	<xfweb:filter name="fkPessoa" value="${sessionScope['FLORESTAL.PESSOA'].pkPessoa}"/>
	<xfweb:filter name="nome" value="${param.nome}"/>	
	<xfweb:filter name="tipo" value="${param.tipoIdentificacao}" type="Integer"/>
	<xfweb:filter name="cpf" value="${param.cpf}"/>
	<xfweb:filter name="passaporte" value="${param.passaporte}"/>
	<xfweb:filter name="cnpj" value="${param.cnpj}"/>
	<xfweb:filter name="identificacaoEstrangeira" value="${param.identificacaoEstrangeira}"/>
	<xfweb:filter name="pais" value="${param.fkPais}" type="Integer" />
	<xfweb:filter name="municipio" value="<%=request.getParameter("municipio.pkMunicipio")%>" type="Integer" />
	<xfweb:filter name="cidade" value="${param.cidade}" />
	<xfweb:filter name="estado" value="<%=request.getParameter("estado.pkEstado")%>" type="Integer" />
	<xfweb:filter name="provincia" value="${param.provincia}"/>
</xfweb:method>
<HTML>
<head>
	<title> Im&oacute;vel</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>
<script>
function edit() {
	xFWeb.callFacadeWithRecord(800, 510, 'FacadeBeforeUpdateImovel', 'florestal/Imovel/Edit.jsp', 'items', '', '', 1);
}
</script>


<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing="0">
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing="0">
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>
        <xfweb:security type="request" action="INSERTIMOVELEXTERNO"  notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Novo"/>
			<xfweb:attribute name="description" value="Novo Imovel"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(800,490,'New.jsp?ModId='+request.getQueryString('ModId'));"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		  </xfweb:security>
		</td>
        <td>
		<xfweb:security type="request" action="UPDATEIMOVELEXTERNO"  notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEdit"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Imovel"/>			
			<xfweb:attribute name="action" value="edit();"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		  </xfweb:security>
		</td>
        <td>
		<xfweb:security type="request" action="DELETEIMOVELEXTERNO"  notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDelete"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Imovel"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp?ModId='+request.getQueryString('ModId'),'items')"/>		
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		  </xfweb:security>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<td><xfweb:xfaces name="menu.button">
            <xfweb:attribute name="name" value="btnSearch"/>
            <xfweb:attribute name="caption" value="Localizar"/>
            <xfweb:attribute name="description" value="Localizar"/>
            <xfweb:attribute name="icon"  value="icon_search.svg"/>
            <xfweb:attribute name="action" value="location.href='Search.jsp?ModId='+request.QueryString('ModId')+'&title='+request.QueryString('title')"/>
            </xfweb:xfaces>
        </td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
            <xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
			<xfweb:attribute name="icon"  value="icon_update.svg"/>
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
	<xfweb:attribute name="title" value="Imóveis"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="60%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="nome"/>
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>
	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="areaTotal"/>
			<xfweb:attribute name="caption" value="&Aacute;rea Total (ha)"/>					
		</xfweb:xfaces>
	</td>
	<td width="25%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Cidade (UF)"/>					
		</xfweb:xfaces>
	</td>
  </tr>

</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items">
    <tr onDblClick="selectLine(this,'items');edit();" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkImovel"/>">  
      <td width="60%" nowrap><nobr><xfweb:objectAttribute name="nome"/></nobr></td>
      <td width="15%" nowrap><nobr><xfweb:objectAttribute name="areaTotal"/></nobr></td>
      <td width="25%" nowrap><nobr><xfweb:objectAttribute name="nomeCidade"/></nobr></td>
    </tr>
	<tr>
		<td height="1" width="100%" colspan="5" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
    <xfweb:method-no-result method="items">
	  <TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
		<TR>
			<TD align="center" height="50" width="100%">
				N&atilde;o existem itens cadastrados.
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
<script>    
//	xFWeb.Tab(tabAba,tabDados,1);
	setCookie("ckramos"," ",1);
</script>
