<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template>
<xfweb:security type="request" action="VIEW" notification="yes">
<xfweb:method name="items" method="Cte.findAllPlus" pagesize="10" sort="dataRegistro">
      <xfweb:filter name="tipo" value="${param.tipo}"/>
      <xfweb:filter name="nome" value="${param.nome}" criteria="like"/>
      <xfweb:filter name="razaoSocial" value="${param.razaoSocial}" criteria="like"/>
      <xfweb:filter name="cpf" value="${param.cpf}"/>
	  <xfweb:filter name="passaporte" value="${param.passaporte}"/>
	  <xfweb:filter name="cnpj" value="${param.cnpj}"/>
	  <xfweb:filter name="identificacaoEstrangeira" value="${param.identificacaoEstrangeira}"/>
      <xfweb:filter name="numero" value="${param.numero}"/>
</xfweb:method>

<HTML>
<head>
	<title></title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>
<script language="javascript">
function historicoFinanceiro() {
	xFWeb.callFacadeWithRecord(700,375,'FacadePreHistoricoCTE','${pageContext.request.contextPath}/florestal/PagamentoCTE/Default.jsp?ModId='+request.QueryString('ModId'),'items','','',1);
}
</script>

<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll="no" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id="toolbar" cellspacing="0">
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing="0">
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="../../core/theme/Default/pix.gif" width="3" height="1"></td>
       <xfweb:security type="request" action="VIEW" notification="no">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnView"/>
			<xfweb:attribute name="caption" value="Detalhes"/>
			<xfweb:attribute name="description" value="Detalhes do CTE"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(650,550,'View.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')"/>			
			<xfweb:attribute name="icon" value="icon_details.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>   
       <xfweb:security type="request" action="APROVARCTE" notification="no">
		<td>
		<xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnAprovar"/>
			<xfweb:attribute name="caption" value="Aprovar CTE"/>
			<xfweb:attribute name="description" value="Aprovar CTE"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(580,580,'Aprovar.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')"/>			
			<xfweb:attribute name="icon" value="button_yes.gif"/>						
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		
		<xfweb:security type="request" action="VIEWHISTORICOFINANCEIROCTE" notification="no">
		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnHistorico"/>
				<xfweb:attribute name="caption" value="Histórico Financeiro"/>
				<xfweb:attribute name="description" value="Histórico Financeiro"/>			
				<xfweb:attribute name="action" value="historicoFinanceiro();"/>
				<xfweb:attribute name="icon" value="icon_details.svg"/>
			</xfweb:xfaces>
		</td>
		</xfweb:security>

		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnSearch"/>
			<xfweb:attribute name="caption" value="Localizar"/>
			<xfweb:attribute name="description" value="Localizar"/>			
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
			<xfweb:attribute name="action" value="location.href='Search.jsp?ModId='+request.QueryString('ModId')+'&title='+request.QueryString('title')"/>		
		  </xfweb:xfaces>
        </td>
        <td><img height="20" src="../../core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle"></td>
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
	<xfweb:attribute name="title" value="Cadastro T&eacute;cnico Estadual"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id="ListHeader" border="0" cellspacing="0" cellpadding="0">
  <tr> 
	<td width="37%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>	
			<xfweb:attribute name="caption" value="Nome da Pessoa"/>					
		</xfweb:xfaces>
	</td>
	<td width="14%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Tipo Identifica&ccedil;&atilde;o"/>					
		</xfweb:xfaces>
	</td>
	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>	
			<xfweb:attribute name="caption" value="Número Identifica&ccedil;&atilde;o"/>					
		</xfweb:xfaces>
	</td>
	<td width="11%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="dataRegistro"/>
			<xfweb:attribute name="caption" value="Data de Registro"/>					
		</xfweb:xfaces>
	</td>
	<td width="12%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="dataValidade"/>
			<xfweb:attribute name="caption" value="Data de Validade"/>					
		</xfweb:xfaces>
	</td>
	<td width="11%" nowrap>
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
  <xfweb:method-result method="items"> 
    <tr onDblClick="xFWeb.openWindowWithRecord(650,550,'View.jsp?ModId='+request.QueryString('ModId'),'items');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkCte"/>"> 
      <td width="37%" nowrap="nowrap"><nobr><xfweb:objectAttribute name="pessoa.nomePessoa"/></nobr></td>
      <td width="14%" align="center" nowrap><nobr><xfweb:objectAttribute name="pessoa.nomeTipoIdentificacao"/></nobr></td>
      <td width="15%" align="center" nowrap><nobr><xfweb:objectAttribute name="pessoa.numeroIdentificacao"/></nobr></td>
	  <td width="11%" align="center" nowrap><nobr><xfweb:objectAttribute name="stringDataRegistroFormatada"/></nobr></td>
	  <td width="12%" align="center" nowrap><nobr><xfweb:objectAttribute name="stringDataValidadeFormatada"/></nobr></td>
	  <td width="10%" align="center" nowrap><nobr><xfweb:objectAttribute name="nomeStatus"/></nobr></td>
    </tr>
	<tr>
		<td height="1" colspan="7" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result>
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
<xfweb:method-no-result method="items">
  <table border="0" cellpadding="0" cellspacing="0" width="100%">
	<TR>
	  <TD align="center" height="50" width="100%"> Não existem registros associados. </TD>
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
