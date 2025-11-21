<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:method name="items" method="Imovel.findAll" sort="nome" pagesize="10">
	<xfweb:filter name="fkPessoa" value="REQUEST.OId"/>
</xfweb:method>
<HTML>
<head>
	<title> Solicitação do CAF - 2ª Etapa: Imóvel</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>

<script>

	function voltar(){
		location.href = '../PessoaAtividade/Default.jsp?OId='+request.QueryString('OId');
	}

</script>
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
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Novo"/>
			<xfweb:attribute name="description" value="Novo Imovel"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(585,300,'New.jsp');"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEdit"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Imovel"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(585,300,'Edit.jsp','items');"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDelete"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Imovel"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp','items')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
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
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<td> 
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnAnt"/>
				<xfweb:attribute name="caption" value="Anterior"/> 
				<xfweb:attribute name="description" value="Retornar à etapa anterior"/> 
				<xfweb:attribute name="action" value="voltar()"/>
				<xfweb:attribute name="icon" value="button_arrowleft.gif"/> 
			</xfweb:xfaces> 
		</td>
		<td> 
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnFin"/>
				<xfweb:attribute name="caption" value="Finalizar"/> 
				<xfweb:attribute name="description" value="Finalizar Solicitação"/> 
				<xfweb:attribute name="action" value="xFWeb.openWindow(380,150,'../CAF/ConfirmarSolicitacao.jsp')"/>			
				<xfweb:attribute name="icon" value="button_arrowright.gif"/> 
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
	<xfweb:attribute name="title" value="Solicitação do CAF - 2ª Etapa: Imóvel"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="25%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="nome"/>
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>

	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Tipo Identifica&ccedil;&atilde;o"/>					
		</xfweb:xfaces>
	</td>


	<td width="20%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="N&uacute;mero Identifica&ccedil;&atilde;o"/>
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
    <tr onDblClick="xFWeb.openWindow(585,300,'Edit.jsp?OId=<xfweb:objectAttribute name="pkImovel"/>');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkImovel"/>"> 
      <td width="25%" nowrap><nobr><xfweb:objectAttribute name="nome"/></nobr></td>
      <td width="15%" nowrap><nobr><xfweb:objectAttribute name="pessoa.nomeTipoIdentificacao"/></nobr></td>
      <td width="20%" nowrap><nobr><xfweb:objectAttribute name="pessoa.numeroIdentificacao"/></nobr></td>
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
<script>
	setCookie("ckbacias"," ",1);
</script>
</body>
</HTML>
</xfweb:template>
