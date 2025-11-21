<style>
	.situacao-Rascunho,
	.situacao-Cancelada,
	.situacao-Emitida {
		font-weight:bold;
	}
	.situacao-Rascunho {
		color:#0000A6;
	}
	.situacao-Emitida {
		color:#00A600;
	}
	.situacao-Cancelada {
		color:#A60000;
	}
</style>
<script language="JavaScript">
	function reloadAbaLicenca() {
		var numeroAba = '10';
		var url = location.href
		var pos = url.indexOf('numeroAba');
		
		if(pos != -1) {
			url = url.replace(/(numeroAba=[0-9]+)/,'numeroAba='+numeroAba) 
		} else {
			url = url + "&numeroAba=" + numeroAba;
		}
		
		location.replace(url);
	}
	
	function newLicenca() {
		xFWeb.openWindow(700, 450, '${pageContext.request.contextPath}/gpla/licenca/new.xhtml?processo=${processo.pkProcesso}', '1', window, '0');
	}
	
	function editLicenca() {
		xFWeb.openWindowWithRecord(700, 520,'${pageContext.request.contextPath}/gpla/licenca/edit.xhtml','licencas','1',window,'1')
	}
	
	function viewLicenca() {
		xFWeb.openWindowWithRecord(700, 520,'${pageContext.request.contextPath}/gpla/licenca/detail.xhtml','licencas','1',window,'0')
	}
	
	function emitirLicenca() {
        xFWeb.callFacadeWithRecord(700,450,'FacadeConsultaSinaflor','${pageContext.request.contextPath}/gpla/licenca/emitir.xhtml','licencas','','',0,'${param.ModId}');
	}
	
	function cancelarLicenca() {
		xFWeb.openWindowWithRecord(700, 520,'${pageContext.request.contextPath}/gpla/licenca/cancelar.xhtml','licencas','1',window,'0')
	}
	
	function printLicenca() {
		xFWeb.openWindowWithRecord(700, 455,'${pageContext.request.contextPath}/gpla/licenca/imprimir.xhtml','licencas','1',window,'0')
	}

	function suspenderOrReativarLicenca() {
        xFWeb.openWindowWithRecord(700, 455,'${pageContext.request.contextPath}/gpla/licenca/suspender.xhtml','licencas','1',window,'0')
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
        <processo:cargaProcesso processo="${processo}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNewLicenca"/>
			<xfweb:attribute name="caption" value="Nova"/>
			<xfweb:attribute name="description" value="Nova Licença do Processo"/>			
			<xfweb:attribute name="action" value="newLicenca()"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
        </processo:cargaProcesso>
		</td>
		</xfweb:security>
		
		<xfweb:security type="request" action="UPDATE">
        <td>
        <processo:cargaProcesso processo="${processo}" >
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEditLicenca"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Licença do Processo"/>			
			<xfweb:attribute name="action" value="editLicenca();"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
        </processo:cargaProcesso>
		</td>
		</xfweb:security>
		
        <xfweb:security type="request" action="VIEW">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnViewLicenca"/>
			<xfweb:attribute name="caption" value="Detalhes"/>
			<xfweb:attribute name="description" value="Detalhes da Licença do Processo"/>			
			<xfweb:attribute name="action" value="viewLicenca();"/>			
			<xfweb:attribute name="icon" value="icon_details.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		
        <processo:cargaProcesso processo="${processo}" >
			<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        </processo:cargaProcesso>
        
		<xfweb:security type="request" action="EMITIRLICENCA">
		<processo:cargaProcesso processo="${processo}" >
		<td>
 		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEmitirLicenca"/>
            <xfweb:attribute name="caption" value="Emitir"/>
			<xfweb:attribute name="description" value="Emitir Licença do Processo"/>			
			<xfweb:attribute name="action" value="emitirLicenca()"/>
			<xfweb:attribute name="icon" value="page_white_go.png"/>						
		  </xfweb:xfaces>
 		</td>
		</processo:cargaProcesso>
		</xfweb:security>
		
        <xfweb:security type="request" action="CANCELARLICENCA">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnCancelarLicenca"/>
            <xfweb:attribute name="caption" value="Cancelar"/>
			<xfweb:attribute name="description" value="Cancelar Licença do Processo"/>			
			<xfweb:attribute name="action" value="cancelarLicenca();"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>

		<xfweb:security type="request" action="CANCELARLICENCA">
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnAtivarSuspenderLicenca"/>
					<xfweb:attribute name="caption" value="Suspender/Reativar"/>
					<xfweb:attribute name="description" value="Suspender ou Reativar uma Licença"/>
					<xfweb:attribute name="action" value="suspenderOrReativarLicenca();"/>
					<xfweb:attribute name="icon" value="suspender.gif"/>
				</xfweb:xfaces>
			</td>
		</xfweb:security>

        <processo:cargaProcesso processo="${processo}" >
			<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        </processo:cargaProcesso>
        
        <xfweb:security type="request" action="IMPRIMIRLICENCA">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnImprimirLicenca"/>
            <xfweb:attribute name="caption" value="Imprimir"/>
			<xfweb:attribute name="description" value="Imprimir Licença do Processo"/>			
			<xfweb:attribute name="action" value="printLicenca();"/>			
			<xfweb:attribute name="icon"  value="icon_print.svg"/>
		  </xfweb:xfaces>
		</td>
        </xfweb:security>
        
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefreshLicenca"/>
            <xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="reloadAbaLicenca()"/>			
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
	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="licencas"/>				
			<xfweb:attribute name="column" value="numeracaoAnual"/>
			<xfweb:attribute name="caption" value="Nº Licença"/>					
		</xfweb:xfaces>
	</td>
	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="licencas"/>				
			<xfweb:attribute name="column" value="dataExpedicao"/>
			<xfweb:attribute name="caption" value="Data de Expedição"/>					
		</xfweb:xfaces>
	</td>
	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="licencas"/>				
			<xfweb:attribute name="column" value="dataValidade"/>
			<xfweb:attribute name="caption" value="Data de Validade"/>					
		</xfweb:xfaces>
	</td>
	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="licencas"/>				
			<xfweb:attribute name="column" value="anoValidade"/>
			<xfweb:attribute name="caption" value="Prazo (Anos)"/>
		</xfweb:xfaces>
	</td>
	<td width="25%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="licencas"/>				
			<xfweb:attribute name="caption" value="Situação"/>
		</xfweb:xfaces>
	</td>
	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="licencas"/>				
			<xfweb:attribute name="column" value="dataRegistro"/>
			<xfweb:attribute name="caption" value="Data de Criação"/>
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div>
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="licencas" variableName="licenca">
    <tr class="line" height="20" onClick="selectLine(this,'licencas')" id="LNLC-<xfweb:objectAttribute name="pkLicenca"/>"  <processo:cargaProcesso processo="${processo}" > 
		ondblclick="viewLicenca()" </processo:cargaProcesso>> 
      <td width="15%" align="center" nowrap><nobr>${licenca.situacao == 'Rascunho' ? '---' : licenca.numeracaoAnual}</nobr></td>
      <td width="15%" align="center" nowrap><nobr>${licenca.situacao == 'Rascunho' ? '---' : licenca.dataExpedicaoFormatado}</nobr></td>
      <td width="15%" align="center" nowrap><nobr>${licenca.dataValidade == null ? '---' : licenca.dataValidadeFormatado}</nobr></td>
      <td width="15%" align="center" nowrap><nobr>${licenca.anoValidade > 0 ? licenca.anoValidade : '---'}</nobr></td>
      <td width="25%" align="center" class="situacao-${licenca.situacao}" nowrap><nobr><xfweb:objectAttribute name="Situacao"/></nobr></td>
      <td width="15%" align="center" nowrap><nobr><fmt:formatDate value="${licenca.dataRegistro}" pattern="dd/MM/yyyy"/></nobr></td>
    </tr>
	<tr>
		<td height="1" colspan="6" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="licencas"> 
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
<xfweb:method-pagination method="licencas" caption="registro(s)"/>
<!-- / RODAPÉ -->
