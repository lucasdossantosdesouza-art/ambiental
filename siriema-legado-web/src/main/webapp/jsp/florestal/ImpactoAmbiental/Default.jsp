<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<xfweb:template>
<xfweb:method name="items" method="ImpactoAmbiental.findAllPlus" pagesize="15" sort="dataCadastro" >
	<xfweb:filter name="tipoIdentificacao" value="${param.tipoIdentificacao}" />
	<xfweb:filter name="cpf" value="${param.cpf}"/>
	<xfweb:filter name="cnpj" value="${param.cnpj}"/>
	<xfweb:filter name="requerente" value="${param.requerente}"/>
	<xfweb:filter name="numeroProcesso" value="${param.numeroProcesso}"/>
	<xfweb:filter name="tipoEmpreendimento" value="${param.tipoEmpreendimento}" type="Integer"/>
	<xfweb:filter name="tecnico" value="${param.tecnico}"/>
</xfweb:method>	
<HTML>
<head>
	<title> Impacto Ambiental</title>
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
        <xfweb:security action="INSERT" type="request" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Novo"/>
			<xfweb:attribute name="description" value="Novo Impacto Ambiental"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(800,600,'New.jsp','','',1);"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
        <xfweb:security action="UPDATE" type="request" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEdit"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Impacto Ambiental"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(800, 600, 'Edit.jsp?ModId=${param.ModId}', 'items', '', '', 1)"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
        <xfweb:security action="VIEW" type="request" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnView"/>
			<xfweb:attribute name="caption" value="Visualizar"/>
			<xfweb:attribute name="description" value="Visualizar Impacto Ambiental"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(800, 600, 'View.jsp', 'items', '', '', 1)"/>			
			<xfweb:attribute name="icon" value="button_view.gif"/>						
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
        <xfweb:security action="DELETE" type="request" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDelete"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Impacto Ambiental"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp','items')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
        <xfweb:security action="VIEW" type="request" notification="no">
		<td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle"></td>
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnSearch"/>
			<xfweb:attribute name="caption" value="Localizar"/>
			<xfweb:attribute name="description" value="Localizar"/>			
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
			<xfweb:attribute name="action" value="location.href='Search.jsp?ModId='+request.QueryString('ModId')+'&title='+request.QueryString('title')"/>		
		  </xfweb:xfaces>
        </td>
		</xfweb:security>
        <xfweb:security action="VIEW" type="request" notification="no">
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
		<td><img height="20"
			src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif"
			width="12" align="absMiddle" alt=""></td>
		<td><xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnImpressaoImpactoAmbiental" />
			<xfweb:attribute name="caption"	value="Imprimir" />
			<xfweb:attribute name="description"	value="Imprimir" />
			<xfweb:attribute name="action"
				value="xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId=21&pkImpactoAmbiental_on='+xFWebSearch.getRecordId('items'))"/>
			<xfweb:attribute name="icon" value="button_vote.gif" />
		</xfweb:xfaces></td>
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
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr> 
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="pkImpactoAmbiental"/>
			<xfweb:attribute name="caption" value="Código pesquisa"/>					
		</xfweb:xfaces>
	</td>
	<td width="39%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="pessoa.user.name"/>
			<xfweb:attribute name="caption" value="Usuário de cadastro"/>					
		</xfweb:xfaces>
	</td>
	<td width="11%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="dataCadastro"/>
			<xfweb:attribute name="caption" value="Inclusão"/>					
		</xfweb:xfaces>
	</td>
	<td width="40%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="valorInvestimento"/>
			<xfweb:attribute name="caption" value="Valor Investimento do Empreendimento"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items" variableName="impactoAmbiental">
    <tr ondblclick="xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId=21&pkImpactoAmbiental_on=<xfweb:objectAttribute name="pkImpactoAmbiental"/>');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkImpactoAmbiental"/>">
      <td width="10%" align="center"><nobr><xfweb:objectAttribute name="pkImpactoAmbiental"/></nobr></td> 
      <td width="40%" nowrap><nobr><xfweb:objectAttribute name="pessoa.user.name"/></nobr></td>
	  <td width="11%" nowrap><nobr><fmt:formatDate value="${impactoAmbiental.dataCadastro}" pattern="dd/MM/yyyy hh:mm"/></nobr></td>
      <td width="40%" nowrap><nobr><xfweb:objectAttribute name="valorInvestimento" mask="REAL"/></nobr></td>
    </tr>
	<tr>
		<td height="1" width="100%" class="separatorLine" colspan="4"></td>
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
<xfweb:method-pagination method="items" caption="registro(s)" />
<!-- / RODAPÉ -->	
</body>
</HTML>
</xfweb:template>
