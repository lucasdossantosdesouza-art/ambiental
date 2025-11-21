<!-- MENU SUB MÓDULO -->
<table width="100%" border="0" cellspacing="0" cellpadding="0" id="toolbar">
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefreshTipoProcessoCondicionanteGeral"/>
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
<!-- CABEÇALHO LISTAGEM -->
<table id="ListHeader" border="0" cellspacing="0" cellpadding="0" width="100%">
  <tr> 
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="tipoProcessoTipoEmpreendimentoCondicionantesGerais"/>				
			<xfweb:attribute name="column" value="condicionanteGeral.numero"/>
			<xfweb:attribute name="caption" value="Número"/>					
		</xfweb:xfaces>
	</td>
	<td width="80%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="tipoProcessoTipoEmpreendimentoCondicionantesGerais"/>				
			<xfweb:attribute name="column" value="condicionanteGeral.titulo"/>
			<xfweb:attribute name="caption" value="T&iacute;tulo"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div>
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="tipoProcessoTipoEmpreendimentoCondicionantesGerais">
    <tr class="line" height="20" id="LN-<xfweb:objectAttribute name="pkTipoProcessoTipoEmpreendimentoCondicionanteGeral"/>"> 
      <td width="10%" nowrap><nobr><xfweb:objectAttribute name="condicionanteGeral.numero"/></nobr></td>
      <td width="80%" nowrap><nobr><xfweb:objectAttribute name="condicionanteGeral.titulo"/></nobr></td>
    </tr>
	<tr>
		<td height="1" colspan="2" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="tipoProcessoTipoEmpreendimentoCondicionantesGerais"> 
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
	<xfweb:method-pagination method="tipoProcessoTipoEmpreendimentoCondicionantesGerais" caption="registro(s)"/>
<!-- / RODAPÉ -->
