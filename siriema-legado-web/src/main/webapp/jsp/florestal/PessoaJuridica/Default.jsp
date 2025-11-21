<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#1013" action="VIEW" notification="yes">
<xfweb:method name="items" method="PessoaJuridica.findAll" sort="razaoSocial" pagesize="10">
	<xfweb:filter name="razaoSocial" value="${param.razaoSocial}" criteria="likeplus"/>
	<xfweb:filter name="cnpj" value="${param.cnpj}"/>
	<xfweb:filter name="identificacaoEstrangeira" value="${param.identificacaoEstrangeira}"/>
	<xfweb:filter name="numero" value="${param.numero}" criteria="likeplus" />
</xfweb:method>

<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>

<HTML>
<head>
	<title> Pessoa Jur&iacute;dica</title>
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
        <td><img src="../../core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>
		<xfweb:security module="#1013" action="INSERTPESSOAJURIDICA" notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Nova"/>
			<xfweb:attribute name="description" value="Nova Pessoa Jurídica"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(750,550,'New.jsp');"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</xfweb:security> 
		</td>
        <td>
		<xfweb:security module="#1013" action="UPDATEPESSOAJURIDICA" notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEdit"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Pessoa Jurídica"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(750,500,'Edit.jsp','items')"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</xfweb:security> 
		</td>
        <td>
		<xfweb:security module="#1013" action="VIEW" notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnView"/>
			<xfweb:attribute name="caption" value="Detalhes"/>
			<xfweb:attribute name="description" value="Detalhes Pessoa Fisica"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(750,500,'View.jsp','items')"/>			
			<xfweb:attribute name="icon" value="button_view.gif"/>						
		  </xfweb:xfaces>
		</xfweb:security> 
		</td>
        <td>
		<xfweb:security module="#1013" action="DELETEPESSOA" notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDelete"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Pessoa Jurídica"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp','items')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</xfweb:security>
		<xfweb:security module="#1013" action="REENVIARSENHAPJ" notification="no">
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnReenviarSenha"/>
			<xfweb:attribute name="caption" value="Reenviar Senha"/>
			<xfweb:attribute name="description" value="Reenviar Senha"/>
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(350,150,'SendMail.jsp','items')"/>
			<xfweb:attribute name="icon" value="button_forwardmail.gif"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		</td>
        <td><img height=20 src="../../core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        <td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnSearch"/>
				<xfweb:attribute name="caption" value="Localizar"/>
				<xfweb:attribute name="description" value="Pesquisar Usuário.."/>			
				<xfweb:attribute name="action" value="location.href='Search.jsp?ModId='+request.getQueryString('ModId')+'&title='+request.getQueryString('title')"/>			
				<xfweb:attribute name="icon"  value="icon_search.svg"/>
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
	<xfweb:attribute name="title" value="REQUEST.title"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="30%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="razaoSocial"/>
			<xfweb:attribute name="caption" value="Raz&atilde;o Social"/>					
		</xfweb:xfaces>
	</td>
	<td width="20%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Tipo Identifica&ccedil;&atilde;o"/>					
		</xfweb:xfaces>
	</td>
	<td width="14%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="N&uacute;mero Identifica&ccedil;&atilde;o"/>					
		</xfweb:xfaces>
	</td>
	<td width="11%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="numeroIMASUL"/>				
			<xfweb:attribute name="caption" value="N&uacute;merÓRGÃO AMBIENTAL"/>
		</xfweb:xfaces>
	</td>
	<td width="13%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>	
			<xfweb:attribute name="column" value="municipio.nome"/>			
			<xfweb:attribute name="caption" value="Cidade (UF)"/>					
		</xfweb:xfaces>
	</td>
	<td width="10%" nowrap>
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
    <tr onDblClick="xFWeb.openWindow(750,500,'Edit.jsp?OId=<xfweb:objectAttribute name="pkPessoa"/>');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkPessoa"/>"> 
	  <td width="30%" nowrap><nobr><xfweb:objectAttribute name="razaoSocial"/></nobr></td>
  	  <td width="20%" nowrap><nobr><xfweb:objectAttribute name="nomeTipoIdentificacao"/></nobr></td>
	  <td width="14%" nowrap><nobr><xfweb:objectAttribute name="numeroIdentificacao"/></nobr></td>
	  <td width="11%" align="center" nowrap><nobr><xfweb:objectAttribute name="numeroIMASUL" default="--"/></nobr></td>
	  <td width="13%" nowrap><nobr><xfweb:objectAttribute name="nomeCidade"/></nobr></td>
	  <td width="9%" align="center" nowrap><nobr><xfweb:objectAttribute name="nomeStatus"/></td>
    </tr>
	<tr>
		<td height="1" colspan="6" width="100%" class="separatorLine"></td>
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
	setCookie("ckramos"," ",1);
</script>