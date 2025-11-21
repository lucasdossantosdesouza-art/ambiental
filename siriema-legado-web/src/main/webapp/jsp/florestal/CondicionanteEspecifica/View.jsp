<script language="JavaScript">
function reloadAbaCondicionanteEspecifica(numeroAba) {
	var pos = location.href.indexOf('&numeroAba='); 
	if(pos != -1) {
		location.href = location.href.substring(0, pos) + "&numeroAba=" + numeroAba;
	} else {
		location.href += "&numeroAba=" + numeroAba;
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
		<xfweb:security type="request" action="INSERT">
        <td>
		<processo:cargaProcesso processo="${processoCarga}" >
          <c:if test="${processo.pkProcesso != null}">
			  <xfweb:xfaces name="menu.button">
			  	<xfweb:attribute name="name" value="btnNewCondicionanteEspecifica"/>
				<xfweb:attribute name="caption" value="Nova"/>
				<xfweb:attribute name="description" value="Nova Condicionante Especifica"/>
				<xfweb:attribute name="action" value="xFWeb.openWindow(800,600,'${pageContext.request.contextPath}/jsp/florestal/CondicionanteEspecifica/New.jsp?ModId=${param.ModId }&pkProcesso='+${processo.pkProcesso},'1',window,'1');"/>
				<xfweb:attribute name="icon" value="icon_new.svg"/>
			  </xfweb:xfaces>
		  </c:if>
   		  <c:if test="${processo.pkProcesso == null}">
			  <xfweb:xfaces name="menu.button">
			  	<xfweb:attribute name="name" value="btnNewCondicionanteEspecifica"/>
				<xfweb:attribute name="caption" value="Nova"/>
				<xfweb:attribute name="description" value="Nova Condicionante Especifica"/>
				<xfweb:attribute name="action" value="xFWeb.openWindow(800,600,'${pageContext.request.contextPath}/jsp/florestal/CondicionanteEspecifica/New.jsp?ModId=${param.ModId }&pkLicenca='+${param.OId }+'&pkProcesso='+${param.pkProcesso },'1',window,'1');"/>
				<xfweb:attribute name="icon" value="icon_new.svg"/>
			  </xfweb:xfaces>
		  </c:if>
  	   </processo:cargaProcesso>
		  
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="UPDATE">
        <td>
		<processo:cargaProcesso processo="${processoCarga}" >
          <c:if test="${processo.pkProcesso != null}">
			  <xfweb:xfaces name="menu.button">
			  	<xfweb:attribute name="name" value="btnEditCondicionanteEspecifica"/>
				<xfweb:attribute name="caption" value="Editar"/>
				<xfweb:attribute name="description" value="Editar Condicionante Especifica"/>
				<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(800, 600, '${pageContext.request.contextPath}/jsp/florestal/CondicionanteEspecifica/Edit.jsp?ModId=${param.ModId }&pkProcesso='+${processo.pkProcesso},'condicionantesEspecifica')"/>
				<xfweb:attribute name="icon" value="icon_edit.svg"/>
			  </xfweb:xfaces>
		  </c:if>
          <c:if test="${processo.pkProcesso == null}">
			  <xfweb:xfaces name="menu.button">
			  	<xfweb:attribute name="name" value="btnEditCondicionanteEspecifica"/>
				<xfweb:attribute name="caption" value="Editar"/>
				<xfweb:attribute name="description" value="Editar Condicionante Especifica"/>
				<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(800, 600, '${pageContext.request.contextPath}/jsp/florestal/CondicionanteEspecifica/Edit.jsp?ModId=${param.ModId }','condicionantesEspecifica')"/>
				<xfweb:attribute name="icon" value="icon_edit.svg"/>
			  </xfweb:xfaces>
		  </c:if>
  	   </processo:cargaProcesso>
		</td>
		</xfweb:security>
        <xfweb:security type="request" action="DELETE">
		<td>
		<processo:cargaProcesso processo="${processoCarga}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDeleteCondicionanteEspecifica"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Condicionante Especifica"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'${pageContext.request.contextPath}/jsp/florestal/CondicionanteEspecifica/Delete.jsp?ModId=${param.ModId }','condicionantesEspecifica')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
  	   </processo:cargaProcesso>
		</td>
		<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        </xfweb:security>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefreshCondicionanteEspecifica"/>
            <xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="reloadAbaCondicionanteEspecifica(4)"/>			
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
	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="condicionantesEspecifica"/>				
			<xfweb:attribute name="column" value="numero"/>
			<xfweb:attribute name="caption" value="Número"/>					
		</xfweb:xfaces>
	</td>
	<td width="80%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="condicionantesEspecifica"/>				
			<xfweb:attribute name="column" value="titulo"/>
			<xfweb:attribute name="caption" value="T&iacute;tulo"/>					
		</xfweb:xfaces>
	</td>
	<td width="12%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="column" value="tecnico.nome"/>
			<xfweb:attribute name="caption" value="Autor"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div>
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="condicionantesEspecifica">
    <tr class="line" height="20" onClick="selectLine(this,'condicionantesEspecifica')" id="LNCN-<xfweb:objectAttribute name="pkCondicionanteEspecifica"/>" <processo:cargaProcesso processo="${processoCarga}" > 
        ondblclick="xFWeb.openWindow(800, 600, '${pageContext.request.contextPath}/jsp/florestal/CondicionanteEspecifica/Edit.jsp?ModId=${param.ModId }&OId=<xfweb:objectAttribute name="pkCondicionanteEspecifica"/>');" </processo:cargaProcesso>> 
      <td width="8%" nowrap><nobr><xfweb:objectAttribute name="numero"/></nobr></td>
      <td width="80%" nowrap><nobr><xfweb:objectAttribute name="titulo"/></nobr></td>
      <td width="12%" nowrap><nobr><xfweb:objectAttribute name="tecnico.nome"/></nobr></td>
    </tr>
	<tr>
		<td height="1" colspan="3" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="condicionantesEspecifica"> 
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
	<xfweb:method-pagination method="condicionantesEspecifica" caption="registro(s)"/>
<!-- / RODAPÉ -->
