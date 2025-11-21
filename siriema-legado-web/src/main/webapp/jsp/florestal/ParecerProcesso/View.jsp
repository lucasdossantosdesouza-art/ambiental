<script>
function reloadAbaParecer(numeroAba, activeParecer) {
	var pos = location.href.indexOf('&numeroAba='); 
	if(pos != -1) {
		location.href = location.href.substring(0, pos) + "&numeroAba=" + numeroAba + "&activeParecer=" + activeParecer;
	} else {
		location.href += "&numeroAba=" + numeroAba + "&activeParecer=" + activeParecer;
	}
}
</script>
<!-- MENU SUB MÓDULO -->
<table width="100%" border="0" cellspacing="0" cellpadding="0" id="toolbar">
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
		<xfweb:security type="request" action="INSERTPARECER" notification="no">
        <td>
 		<processo:cargaProcesso processo="${processo}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNewParecer"/>
			<xfweb:attribute name="caption" value="Novo"/>
			<xfweb:attribute name="description" value="Novo Parecer do Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(500,322,'${pageContext.request.contextPath}/jsp/florestal/ParecerProcesso/New.jsp?pkProcesso=${processo.pkProcesso}&ModId=${param.ModId }');"/>
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
 		</processo:cargaProcesso>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="UPDATEPARECER">
		<td>
 		<processo:cargaProcesso processo="${processo}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEditParecer"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Parecer do Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(500,305,'${pageContext.request.contextPath}/jsp/florestal/ParecerProcesso/Edit.jsp?ModId=${param.ModId }','pareceres')"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
 		</processo:cargaProcesso>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="DELETEPARECER">
        <td>
		<processo:cargaProcesso processo="${processo}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDeleteParecer"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Parecer do Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'${pageContext.request.contextPath}/jsp/florestal/ParecerProcesso/Delete.jsp?ModId=${param.ModId }','pareceres')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
 		</processo:cargaProcesso>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        </xfweb:security>
        <td>
			<c_rt:if test="${activeParecer == 1}">
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnExibirParecerExcluido"/>
						<xfweb:attribute name="caption" value="Exibir Excluídos"/>
						<xfweb:attribute name="description" value="Exibir pareceres excluídos"/>
						<xfweb:attribute name="action" value="reloadAbaParecer(8, 0)"/>
						<xfweb:attribute name="icon"  value="icon_update.svg"/>
					  </xfweb:xfaces>
			</c_rt:if>
			<c_rt:if test="${activeParecer == 0}">
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnExibirParecerExcluido"/>
						<xfweb:attribute name="caption" value="Exibir Ativos"/>
						<xfweb:attribute name="description" value="Exibir pareceres ativos"/>
						<xfweb:attribute name="action" value="reloadAbaParecer(8, 1)"/>
						<xfweb:attribute name="icon"  value="icon_update.svg"/>
					  </xfweb:xfaces>
			</c_rt:if>
		</td>
		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnLaudo"/>
				<xfweb:attribute name="caption" value="Laudo Técnico"/>
				<xfweb:attribute name="description" value="Carregar tela de Laudos"/>
				<xfweb:attribute name="action" value="xFWeb.openWindow(800, 600, '${pageContext.request.contextPath}/gpla/laudotecnico/default.xhtml?processo=${processo.pkProcesso}&concluir=0&OId=${param.OId}','1', window, '0');"/>
				<xfweb:attribute name="icon" value="button_rename.gif"/>
			</xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefreshParecer"/>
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
	<td width="61%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="column" value="pessoa.nome"/>			
			<xfweb:attribute name="caption" value="Autor"/>					
		</xfweb:xfaces>		
	</td>
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="pareceres"/>
			<xfweb:attribute name="column" value="tipo"/>	
			<xfweb:attribute name="caption" value="Tipo"/>					
		</xfweb:xfaces>
	</td>
	<td width="9%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="pareceres"/>
			<xfweb:attribute name="column" value="data"/>
			<xfweb:attribute name="caption" value="Data"/>					
		</xfweb:xfaces>
	</td>
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="pareceres"/>			
			<xfweb:attribute name="caption" value="Visualizar"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div >
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="pareceres" variableName="parecer"> 
    <tr class="line" height="20" onClick="selectLine(this,'pareceres')" id="LNCNX-<xfweb:objectAttribute name="pkParecerProcesso"/>"  
<processo:cargaProcesso processo="${processo}" >
        onDblClick="xFWeb.openWindowWithRecord(500,305,'${pageContext.request.contextPath}/jsp/florestal/ParecerProcesso/Edit.jsp?ModId=${param.ModId }','pareceres');"  
</processo:cargaProcesso>>
      <td width="60%" align="left" nowrap><nobr><xfweb:objectAttribute name="pessoa.nome"/></nobr></td>
      <td width="10%" align="left" nowrap><nobr><xfweb:objectAttribute name="nomeTipo"/></nobr></td>
      <td width="10%" align="center" nowrap><nobr><xfweb:objectAttribute name="data" mask="date"/></nobr></td>
	      <c_rt:choose>
				<c_rt:when test="${parecer.arquivo == null}">
					<td width="10%" align="center" nowrap><nobr>-</nobr></td>
				</c_rt:when>
				<c_rt:otherwise>
					<td width="10%" align="center" onclick="javascript:xFWeb.openWindow(250,250,'${pageContext.request.contextPath}/jsp/xfweb/FileViewer/File.jsp?url=<xfweb:objectAttribute name="arquivo"/>');void(0)" id="btnVisualizarImagem" nowrap>
						<nobr><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_search.gif" align="middle"></nobr>
					</td>
				</c_rt:otherwise>
		</c_rt:choose>	
    </tr>
	<tr>
		<td colspan="4" height="1" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
	<xfweb:method-no-result method="pareceres"> 
	  <table border=0 cellpadding=0 cellspacing=0 width="100%">
		<TR>
			<TD align="center" height="50" width="100%">
				N&atilde;o existem itens cadastrados.
			</TD>
		</TR>
	  </table>
  </xfweb:method-no-result> 
</div>
<!-- / SEM REGISTRO -->	
		
<!-- RODAPÉ -->
	<xfweb:method-pagination method="pareceres" caption="registro(s)"/>
<!-- / RODAPÉ -->	
