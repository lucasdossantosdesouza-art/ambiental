<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ page import="br.com.nexen.florestal.model.*, java.util.*"%>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="REQUEST" action="VIEW" notification="yes">
<xfweb:method name="items" method="Produto.findAll" sort="nome" pagesize="10">
	<xfweb:filter name="nome" value="${param.nome}" criteria="likeplus"/>
</xfweb:method>
<HTML>
<head>
	<title>Produto</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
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
		<xfweb:security type="REQUEST" action="INSERT">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Novo"/>
			<xfweb:attribute name="description" value="Novo Produto"/>			
			<xfweb:attribute name="action" value="<%="xFWeb.openWindow(600,400,'New.jsp?ModId="+request.getParameter("ModId")+"');"%>"/>	
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
        </xfweb:security>
		<xfweb:security type="REQUEST" action="UPDATE">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEdit"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Produto"/>			
			<xfweb:attribute name="action" value="<%="xFWeb.openWindowDefaultWithRecord(600,400,\'Edit.jsp?ModId="+request.getParameter("ModId")+"\',\'items\')"%>"/>
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<xfweb:security type="REQUEST" action="DELETE">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDelete"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Produto"/>			
			<xfweb:attribute name="action" value="<%="xFWeb.openWindowWithRecord(380,150,'Delete.jsp?ModId="+request.getParameter("ModId")+"\','items')"%>"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<xfweb:security type="REQUEST" action="HABILITARPRODUTO">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnHabilitar"/>
            <xfweb:attribute name="caption" value="Habilitar/Desabilitar"/>
			<xfweb:attribute name="description" value="Habilitar/Desabilitar Produto"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'HabilitacaoProduto.jsp','items')"/>			
			<xfweb:attribute name="icon" value="button_yes.gif"/>						
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<xfweb:security type="REQUEST" action="VIEW">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnSearch"/>
			<xfweb:attribute name="caption" value="Localizar"/>
			<xfweb:attribute name="description" value="Localizar Produto"/>			
			<xfweb:attribute name="action" value="<%="location.href='Search.jsp?ModId="+request.getParameter("ModId")+"&title="+request.getParameter("title")+"'"%>"/>			
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
		  </xfweb:xfaces>
		</td>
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
	<td width="35%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="nome"/>
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>
    <td width="40%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="stringUnidades"/>
			<xfweb:attribute name="caption" value="Unidades de Medida Poss&iacute;veis"/>					
		</xfweb:xfaces>
	</td>
    <td width="12%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="tipo"/>
			<xfweb:attribute name="caption" value="Tipo"/>					
		</xfweb:xfaces>
	</td>
    <td width="13%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="status"/>
			<xfweb:attribute name="caption" value="Status"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList"> 
<!-- REGISTROS -->
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items" variableName="produto"> 
    <tr onDblClick="xFWeb.openWindow(600,400,'Edit.jsp?OId=<xfweb:objectAttribute name="pkProduto"/>&ModId=<%=request.getParameter("ModId")%>');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkProduto"/>"> 
      <td width="37%" nowrap><nobr>${produto.nome}</nobr></td>
      <td width="40%" nowrap><nobr>
        <c:set var="virgula" value="false" />
      	<c:forEach var="unidade" items="${produto.unidades}">
      		<c:if test="${virgula}">,</c:if>${unidade.nome}<c:set var="virgula" value="true"/>
      	</c:forEach>
      </nobr></td>
	  <td width="12%" nowrap align="center"><nobr>${produto.tipo}</nobr></td>
	  <td width="11%" align="center" nowrap><nobr>${produto.status}</nobr></td>
    </tr>
	<tr>
		<td height="1" colspan="4" width="100%" class="separatorLine"></td>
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