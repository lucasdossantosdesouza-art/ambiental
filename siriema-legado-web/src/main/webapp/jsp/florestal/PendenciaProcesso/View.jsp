<!-- MENU SUB MÓDULO -->
<script>
function reloadAbaPendencia(numeroAba, activeParecer) {
	var pos = location.href.indexOf('&numeroAba='); 
	if(pos != -1) {
		location.href = location.href.substring(0, pos) + "&numeroAba=" + numeroAba + "&activeParecer=" + activeParecer;
	} else {
		location.href += "&numeroAba=" + numeroAba + "&activeParecer=" + activeParecer;
	}
}

function resolvePendencia() {
    xFWeb.openWindow(850, 650, '${pageContext.request.contextPath}/outside/licenca/resolve_pendencia.xhtml?OId=${processo.pkProcesso}');
}

</script>
<table width="100%" border="0" cellspacing="0" cellpadding="0" id="toolbar">
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
		<xfweb:security type="request" action="INSERT">
        <td>
        <processo:cargaProcesso processo="${processo}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNewPendencia"/>
			<xfweb:attribute name="caption" value="Nova"/>
			<xfweb:attribute name="description" value="Nova Pendência do Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(750,550,'${pageContext.request.contextPath}/jsp/florestal/PendenciaProcesso/New.jsp?ModId=${param.ModId }&pkProcesso=${processo.pkProcesso}');"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
 		</processo:cargaProcesso>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="UPDATE">
        <td>
 		<processo:cargaProcesso processo="${processo}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEditPendencia"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Pendência do Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(750,550,'${pageContext.request.contextPath}/jsp/florestal/PendenciaProcesso/Edit.jsp?ModId=${param.ModId }','pendencias')"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
 		</processo:cargaProcesso>
		</td>
		</xfweb:security>
        <xfweb:security type="request" action="DELETEPENDENCIAPROCESSO">
		<td>
 		<processo:cargaProcesso processo="${processo}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDeletePendencia"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Pendência do Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'${pageContext.request.contextPath}/jsp/florestal/PendenciaProcesso/Delete.jsp?ModId=${param.ModId }','pendencias')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
 		</processo:cargaProcesso>
		</td>
		<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        </xfweb:security>
 		<td>
 		<processo:cargaProcesso processo="${processo}" >
		<xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEnviarEmail"/>
			<xfweb:attribute name="caption" value="Informar Participantes"/>
			<xfweb:attribute name="description" value="Envia email sobre a Pendência aos Participantes do Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(280,100,'${pageContext.request.contextPath}/jsp/florestal/PendenciaProcesso/EnviarEmail.jsp?ModId=${param.ModId }','pendencias')"/>			
			<xfweb:attribute name="icon" value="envio_email.gif"/>						
		  </xfweb:xfaces>
 		</processo:cargaProcesso>
		</td>

		<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnVisualizarPendencia"/>
			<xfweb:attribute name="caption" value="Visualizar"/>
			<xfweb:attribute name="description" value="Visualizar Pendência do Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(750,550,'${pageContext.request.contextPath}/jsp/florestal/PendenciaProcesso/Visualizar.jsp?ModId=${param.ModId }','pendencias')"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
			
			<xfweb:security type="request" action="VIEWRESOLVERPENDENCIA">
			<td>
				<xfweb:xfaces name=	"menu.button">
					<xfweb:attribute name="name" value="btnPendenciaResolvida"/>
					<xfweb:attribute name="caption" value="Resolver Pendência"/>
					<xfweb:attribute name="description" value="Clique aqui somente após resolver todos os itens da sua pendência."/>
					<xfweb:attribute name="action" value= "resolvePendencia()"/>
					<xfweb:attribute name="icon" value="button_yes.gif"/>
				</xfweb:xfaces>
			</td>
			</xfweb:security>
		
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefreshPendencia"/>
            <xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="reload(7)"/>			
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
	<td width="60%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="pendencias"/>				
			<xfweb:attribute name="column" value="titulo"/>
			<xfweb:attribute name="caption" value="Título"/>					
		</xfweb:xfaces>
	</td>
	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="pendencias"/>				
			<xfweb:attribute name="column" value="data"/>
			<xfweb:attribute name="caption" value="Data"/>					
		</xfweb:xfaces>
	</td>
	<td width="12%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="pendencias"/>				
			<xfweb:attribute name="caption" value="Status"/>
		</xfweb:xfaces>
	</td>
	<td width="20%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="pendencias"/>				
			<xfweb:attribute name="column" value="tecnico.nome"/>
			<xfweb:attribute name="caption" value="Responsável"/>
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div>
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="pendencias"> 
    <tr class="line" height="20" onClick="selectLine(this,'pendencias')" id="LNCN-<xfweb:objectAttribute name="pkPendenciaProcesso"/>  "<processo:cargaProcesso processo="${processo}" > 
		ondblclick="xFWeb.openWindow(750,550,'${pageContext.request.contextPath}/jsp/florestal/PendenciaProcesso/Edit.jsp?ModId=${param.ModId }&OId=<xfweb:objectAttribute name="pkPendenciaProcesso"/>');" </processo:cargaProcesso>>
      <td width="60%" nowrap><nobr><xfweb:objectAttribute name="titulo"/></nobr></td>
      <td width="8%" nowrap><nobr><xfweb:objectAttribute name="data" mask="date"/></nobr></td>
      <td width="12%" nowrap><nobr><xfweb:objectAttribute name="nomeStatus"/></nobr></td>
      <td width="20%" nowrap><nobr><xfweb:objectAttribute name="tecnico.nome"/></nobr></td>
    </tr>
	<tr>
		<td height="1" colspan="4" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="pendencias"> 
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
	<xfweb:method-pagination method="pendencias" caption="registro(s)"/>
<!-- / RODAPÉ -->
