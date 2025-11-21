<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<xfweb:template>
<xfweb:method name="items" method="Boleto.findAllPlus" pagesize="10" sort="pkBoleto desc" >
	<xfweb:filter name="tipoRequerente" value="${param.tipoRequerente}" />
	<xfweb:filter name="cpf" value="${param.cpf}"/>
	<xfweb:filter name="cnpj" value="${param.cnpj}"/>
	<xfweb:filter name="dtInicio" value="${param.dtInicio}" type="date"/>
	<xfweb:filter name="dtFim" value="${param.dtFim}" type="date"/>
	<xfweb:filter name="dtInicioPagamento" value="${param.dtInicioPagamento}" type="date"/>
	<xfweb:filter name="dtFimPagamento" value="${param.dtFimPagamento}" type="date"/>
	<xfweb:filter name="codigoBoleto" value="${param.codigoBoleto}" type="Integer"/>
</xfweb:method>
<HTML>
<head>
<title> Boleto </title>
<xfweb:xfaces name="template.head"/>
<script>

function editarBoleto() {
	xFWeb.callFacadeWithRecord(1024, 768, 'FacadeBeforeUpdateBoleto', 'florestal/Boleto/Edit.jsp', 'items', '', '', 1, '', '', 'EMITIDO');
}

function cancelarBoleto() {
	xFWeb.callFacadeWithRecord(1024, 768, 'FacadeBeforeDeleteBoleto', 'florestal/Boleto/Delete.jsp', 'items', '', '', 1);
}

function restituirBoleto() {
    xFWeb.callFacadeWithRecord(1024, 768, 'FacadeBeforeRestituirBoleto', 'florestal/Boleto/Restituir.jsp', 'items', '', '', 1, '', '', 'EMITIDO');
}

function imprimirBoleto() {
	xFWeb.callFacadeWithRecord(1024, 768, 'FacadeImprimirBoleto', '', 'items', '', '', 1);
}

function darBaixaBoleto() {
	xFWeb.callFacadeWithRecord(1024, 768, 'FacadeBeforeDarBaixaBoleto', 'florestal/Boleto/DarBaixa.jsp', 'items', '', '', 1);
}

LeftPosition = screen.width ? (screen.width - 650) / 2 : 0;
TopPosition = screen.height ? (screen.height - 450) / 2 : 0;

</script>	
</head>
<body text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id="toolbar" cellspacing="0">
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Novo"/>
			<xfweb:attribute name="description" value="Novo Boleto"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(1024, 768,'New.jsp','','',1);"/>
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEdit"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Boleto"/>			
			<xfweb:attribute name="action" value="editarBoleto();"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnOutrasAcoes"/>
			<xfweb:attribute name="caption" value="Outras Ações"/>
			<xfweb:attribute name="description" value="Outras ações relacionadas ao boleto"/>
			<xfweb:attribute name="action" value="showDiv('divAcoes','70px');hiddenDiv('divRelatorios');"/>					
			<xfweb:attribute name="icon" value="icon_arrow_down.svg"/>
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
		<td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle" alt=""></td>
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnSearchBoleto" />
			<xfweb:attribute name="caption"	value="Pesquisar" />
			<xfweb:attribute name="description"	value="Pesquisar" />
			<xfweb:attribute name="action" value="location.href='SearchBoleto.jsp?ModId=${param.ModId}&title=${param.title}'"/>
			<xfweb:attribute name="icon"  value="icon_search.svg" />
		</xfweb:xfaces>
		</td>
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnImpressaoBoleto" />
			<xfweb:attribute name="caption"	value="Imprimir" />
			<xfweb:attribute name="description"	value="Imprimir" />
			<xfweb:attribute name="action" value="imprimirBoleto();"/>
			<xfweb:attribute name="icon"  value="icon_print.svg" />
		</xfweb:xfaces>
		</td>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRelatorio"/>
			<xfweb:attribute name="caption" value="Relatórios"/>
			<xfweb:attribute name="description" value="Relatórios de Boleto"/>
			<xfweb:attribute name="action" value="showDiv('divRelatorios','410px');;hiddenDiv('divAcoes');"/>					
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
		<xfweb:security action="CONSOLIDACAOBANCARIA" type="request" notification="no">
		<td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle" alt=""></td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnArquivo"/>
			<xfweb:attribute name="caption" value="Arquivo de Retorno"/>
			<xfweb:attribute name="description" value="Arquivo de Retorno Bancário"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(500,150,'RetornoBancario.jsp','','',1);"/>			
			<xfweb:attribute name="icon" value="button_open.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
      </tr>
    </table>
    </td>
  </tr>
  </tbody>
</table>
<!-- / MENU SUB MÓDULO -->
<!-- SUB MENU -->
<div class="tipDiv" id="divRelatorios" onclick="hiddenDiv(this)">
	<table class="toolbar" cellspacing="2"><tr>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnSearch"/>
			<xfweb:attribute name="caption" value="Analítico"/>
			<xfweb:attribute name="description" value="Relatório Analítico Consolidado"/>			
			<xfweb:attribute name="action" value="location.href='ParametrosRelatorio.jsp?ModId=${param.ModId}&title=${param.title}'"/>			
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
		</xfweb:xfaces>
		</td>
    			
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnListaBoleto"/>
			<xfweb:attribute name="caption" value="Sintético"/>
			<xfweb:attribute name="description" value="Relatório Sintético de Boletos"/>			
			<xfweb:attribute name="action" value="location.href='ParametroRelatorioListagemBoleto.jsp?ModId=${param.ModId}&title=${param.title}'"/>			
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
			</xfweb:xfaces>
		</td>

		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRelatorioArrecadacao"/>
			<xfweb:attribute name="caption" value="Boleto Legado"/>
			<xfweb:attribute name="description" value="Relatório Arrecadação Diária"/>			
			<xfweb:attribute name="action" value="location.href='ParametroListagemArrecadacaoDiaria.jsp?ModId=${param.ModId}&title=${param.title}'"/>
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
		</xfweb:xfaces>
		</td>
		
	</tr></table>
</div>
<!-- / SUB MENU -->
<!-- SUB MENU -->
<div class="tipDiv" id="divAcoes" onclick="hiddenDiv(this)">
	<table class="toolbar" cellspacing="2"><tr>

        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnParcelar"/>
			<xfweb:attribute name="caption" value="Parcelar"/>
			<xfweb:attribute name="description" value="Parcelar"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindow(550,380,'NewParcelado.jsp','','',1);"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEditProcesso"/>
			<xfweb:attribute name="caption" value="Editar Processo Vinculado"/>
			<xfweb:attribute name="description" value="Editar Processo Vinculado ao Boleto"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(600,300,'EditProcesso.jsp','items')"/>
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDelete"/>
            <xfweb:attribute name="caption" value="Cancelar"/>
			<xfweb:attribute name="description" value="Cancelar Boleto"/>			
			<xfweb:attribute name="action" value="cancelarBoleto();"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRestituir"/>
			<xfweb:attribute name="caption" value="Restituir"/>
			<xfweb:attribute name="description" value="Restituir Boleto"/>			
			<xfweb:attribute name="action" value="restituirBoleto();"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
		<xfweb:security type="request" action="DARBAIXABOLETO" notification="no">
	        <td>
			  <xfweb:xfaces name="menu.button">
			  	<xfweb:attribute name="name" value="btnDarBaixa"/>
				<xfweb:attribute name="caption" value="Dar Baixa"/>
				<xfweb:attribute name="description" value="Dar Baixa no Pagamento de um Boleto"/>			
				<xfweb:attribute name="action" value="darBaixaBoleto();"/>			
				<xfweb:attribute name="icon" value="icon_edit.svg"/>
			  </xfweb:xfaces>
			</td>
		</xfweb:security>
	
	</tr></table>
</div>	
<!-- / SUB MENU -->
<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="REQUEST.title"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr> 
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="pkBoleto"/>
			<xfweb:attribute name="caption" value="Código"/>					
		</xfweb:xfaces>
	</td>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="situacaoBoleto"/>
			<xfweb:attribute name="caption" value="Situação"/>					
		</xfweb:xfaces>
	</td>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="dataEmissao"/>
			<xfweb:attribute name="caption" value="Emissão"/>					
		</xfweb:xfaces>
	</td>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="dataVencimento"/>
			<xfweb:attribute name="caption" value="Vencimento"/>					
		</xfweb:xfaces>
	</td>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="valorReal"/>
			<xfweb:attribute name="caption" value="Valor Real"/>					
		</xfweb:xfaces>
	</td>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="pessoa.nome"/>
			<xfweb:attribute name="caption" value="Requerente"/>					
		</xfweb:xfaces>
	</td>
	<td nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="tecnico.nome"/>
			<xfweb:attribute name="caption" value="Técnico"/>					
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items" variableName="boleto">
    <tr ondblclick="editarBoleto();" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkBoleto"/>">
      <td align="center"><xfweb:objectAttribute name="pkBoleto"/></td>
      <td nowrap><xfweb:objectAttribute name="situacaoBoleto"/></td>
      <td nowrap><xfweb:objectAttribute name="dataEmissao" mask="DATE" /></td>
      <td nowrap><xfweb:objectAttribute name="dataVencimento" mask="DATE" /></td>
	  <td nowrap><xfweb:objectAttribute name="valorReal" mask="REAL" /></td>
      <td nowrap><xfweb:objectAttribute name="pessoa.nomePessoa"/></td>
      <td nowrap><xfweb:objectAttribute name="tecnico.nome"/></td>
    </tr>
	<tr>
		<td height="1" width="100%" class="separatorLine" colspan="7"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->
<!-- SEM REGISTRO -->
<xfweb:method-no-result method="items">
<TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
<tr>
  <td align="center" height="50" width="100%">Não existem itens cadastrados.</td>
</tr>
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
