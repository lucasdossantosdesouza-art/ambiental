<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template>
<xfweb:security type="request" action="VIEWTMF"  notification="yes">
<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Integer fkPessoa = null;
	Caf caf = pessoa.getCaf();
	
	if (caf != null){
		fkPessoa = caf.getPkCaf();
	}
	String idRelatorio =  XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.TMF");
%>

<xfweb:method name="items" method="TMF.findAllPlus" sort="dataNotaFiscal desc" pagesize="10">
	<xfweb:filter name="fkPessoa" value="<%=fkPessoa%>" type="Integer"/>
	<xfweb:filter name="cpfRem" value="${param.cpfRem}"/>
	<xfweb:filter name="cnpjRem" value="${param.cnpjRem}"/>
	<xfweb:filter name="cpfDes" value="${param.cpfDes}"/>
	<xfweb:filter name="cnpjDes" value="${param.cnpjDes}"/>
	<xfweb:filter name="numeroNotaFiscal" value="${param.numeroNotaFiscal}"/>
	<xfweb:filter name="dataNotaFiscal" value="${param.dataNotaFiscal}" type="Date"/>
	<xfweb:filter name="dataImpressao" value="${param.dataImpressao}" type="Date"/>
	<xfweb:filter name="statusImpressao" value="${param.statusImpressao}" type="TMF.StatusImpressao"/>
	<xfweb:filter name="statusPagamento" value="${param.statusPagamento}" type="TMF.StatusPagamento"/>
	<xfweb:filter name="dataPagamento" value="${param.dataPagamento}" type="Date"/>
</xfweb:method>
	
<HTML>
<head>
	<title> TMF </title>
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript">
	LeftPosition = (screen.width) ? (screen.width-650)/2 : 0;
	TopPosition = (screen.height) ? (screen.height-450)/2 : 0;
</script>

<body background="${pageContext.request.contextPath}/jsp/core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
		<xfweb:security type="request" action="GERARTMFDESTINATARIOEXTERNO,GERARTMFREMETENTEEXTERNO" operator="or" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnGerarTMF"/>
			<xfweb:attribute name="caption" value="Gerar"/>
			<xfweb:attribute name="description" value="Gerar TMF"/>
			<xfweb:attribute name="action" value="showDiv('divGrupo','10px');hiddenDiv('divAlterar');hiddenDiv('divVisualizar');"/>					
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="UPDATETMFEXTERNO,AJUSTARTMFDESTINATARIOEXTERNO" operator="or" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnAlterarTMF"/>
			<xfweb:attribute name="caption" value="Alterar"/>
			<xfweb:attribute name="description" value="Alterar a TMF"/>
			<xfweb:attribute name="action" value="showDiv('divAlterar','10px');hiddenDiv('divGrupo');hiddenDiv('divVisualizar');"/>					
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnVisualizarTMF"/>
			<xfweb:attribute name="caption" value="Visualizar"/>
			<xfweb:attribute name="description" value="Visualizar a TMF"/>
			<xfweb:attribute name="action" value="showDiv('divVisualizar','10px');hiddenDiv('divGrupo');hiddenDiv('divAlterar');"/>					
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
		<xfweb:security type="request" action="AUTORIZARREMETENTE"  notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnAutorizar"/>
            <xfweb:attribute name="caption" value="Autorizar Remetente a Imprimir DAEMS"/>
			<xfweb:attribute name="description" value="Autorizar Remetente a Imprimir DAEMS"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'AutorizarRemetente.jsp?ModId='+request.getQueryString('ModId'),'items')"/>			
			<xfweb:attribute name="icon"  value="icon_print.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="GERARRELATORIOTMF"  notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRelatorio"/>
            <xfweb:attribute name="caption" value="Relatório"/>
			<xfweb:attribute name="description" value="Gerar Relatório de TMF"/>			
			<xfweb:attribute name="action" value="<%="xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId="+idRelatorio+"&pkPessoa_on="+pessoa.getPkPessoa()+"');"%>" />			
			<xfweb:attribute name="icon" value="icon_details.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnSearch"/>
				<xfweb:attribute name="caption" value="Localizar"/>
				<xfweb:attribute name="description" value="Pesquisar TMF.."/>			
				<xfweb:attribute name="action" value="location.href='Search.jsp?ModId='+request.getQueryString('ModId')+'&title='+request.getQueryString('title')"/>	
				<xfweb:attribute name="icon"  value="icon_search.svg"/>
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

<!-- MENU SUB MÓDULO -->
<div class="tipDiv" id="divGrupo" onclick="hiddenDiv(this)">
<table class="toolbar" cellspacing="2" >
  <tbody> 
  <tr> 
 	
	<xfweb:security type="request" action="GERARTMFDESTINATARIOEXTERNO"  notification="no">
	<td>
	  <xfweb:xfaces name="menu.button">
		<xfweb:attribute name="name" value="btnGerarTMFDestinatario"/>
		<xfweb:attribute name="caption" value="Sou Destinatário da Nota"/>
		<xfweb:attribute name="description" value="Gerar TMF Destinatário"/>	
		<xfweb:attribute name="action" value="window.open('GerarDestinatario.jsp?ModId='+request.getQueryString('ModId'), '' ,'scrollbars=yes ,width=650, height=450 top='+TopPosition+' left='+LeftPosition+', center=0');"/>			
		<xfweb:attribute name="icon" value="context_persmanager.gif"/>						
	  </xfweb:xfaces>
	</td>
	</xfweb:security>
	<xfweb:security type="request" action="GERARTMFREMETENTEEXTERNO"  notification="no">
	<td>
	  <xfweb:xfaces name="menu.button">
		<xfweb:attribute name="name" value="btnGerarTMFRemetente"/>
		<xfweb:attribute name="caption" value="Sou Remetente da Nota"/>
		<xfweb:attribute name="description" value="Gerar TMF Remetente"/>		
		<xfweb:attribute name="action" value="window.open('GerarRemetente.jsp?ModId='+request.getQueryString('ModId')+'&validacaoPagina=false', '' ,'scrollbars=yes ,width=650, height=450 top='+TopPosition+' left='+LeftPosition+', center=0');"/>			
		<xfweb:attribute name="icon" value="context_persmanager.gif"/>						
	  </xfweb:xfaces>
	</td>
	</xfweb:security>

  	</tr>
  </tbody>
</table>
</div>

<div class="tipDiv" id="divAlterar" onclick="hiddenDiv(this)">
<table class="toolbar" cellspacing="2" >
  <tbody> 
  <tr> 
 	
	<xfweb:security type="request" action="UPDATETMFEXTERNO" operator="or" notification="no">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEditarTMF"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar TMF"/>
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(650,450,'Editar.jsp?ModId='+request.getQueryString('ModId'), 'items' , '0',window,'1')"/>					
			<xfweb:attribute name="icon" value="button_rename.gif"/>						
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="AJUSTARTMFDESTINATARIOEXTERNO"  notification="no">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnAjustarTMF"/>
			<xfweb:attribute name="caption" value="Ajustar"/>
			<xfweb:attribute name="description" value="Ajustar TMF"/>
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(650,450,'AjustarDestinatario.jsp?ModId='+request.getQueryString('ModId'), 'items' , '0',window,'1')"/>					
			<xfweb:attribute name="icon" value="button_rename.gif"/>						
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="CANCELARTMFEXTERNO"  notification="no">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnCancelar"/>
            <xfweb:attribute name="caption" value="Cancelar"/>
			<xfweb:attribute name="description" value="Cancelamento da TMF"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'CancelarTMF.jsp?ModId='+request.getQueryString('ModId'),'items')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>

  	</tr>
  </tbody>
</table>
</div>

<div class="tipDiv" id="divVisualizar" onclick="hiddenDiv(this)">
<table class="toolbar" cellspacing="2" >
  <tbody> 
  <tr> 
 	
	<td>
	  <xfweb:xfaces name="menu.button">
	  	<xfweb:attribute name="name" value="btnDetalhe"/>
           <xfweb:attribute name="caption" value="Detalhes"/>
		<xfweb:attribute name="description" value="Detalhes da TMF"/>			
		<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(600,450,'Detalhe.jsp','items','0',window,'1')"/>
		<xfweb:attribute name="icon" value="icon_details.svg"/>
	  </xfweb:xfaces>
	</td>
	<xfweb:security type="request" action="IMPRIMIRTMF"  notification="no">
    <td>
	  <xfweb:xfaces name="menu.button">
	  	<xfweb:attribute name="name" value="btnImprimir"/>
           <xfweb:attribute name="caption" value="Imprimir DAEMS"/>
		<xfweb:attribute name="description" value="Imprimir DAEMS"/>			
		<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'../DAEMS/ConfirmarImpressao.jsp?ModId='+request.getQueryString('ModId'),'items','1',window,'1')"/>			
		<xfweb:attribute name="icon"  value="icon_print.svg"/>
	  </xfweb:xfaces>
	</td>
	</xfweb:security>

  	</tr>
  </tbody>
</table>
</div>
<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="Taxa de Transporte e Movimenta&ccedil;&atilde;o de Produtos e Subprodutos Florestais"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="numeroNotaFiscal"/>
			<xfweb:attribute name="caption" value="N&deg; Nota Fiscal"/>					
		</xfweb:xfaces>
	</td>

	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="dataNotaFiscal"/>
			<xfweb:attribute name="caption" value="Data"/>					
		</xfweb:xfaces>
	</td>
	<td width="24%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="remetente"/>
			<xfweb:attribute name="caption" value="Remetente"/>
		</xfweb:xfaces>
	</td>
	<td width="23%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="destinatario"/>
			<xfweb:attribute name="caption" value="Destinat&aacute;rio"/>					
		</xfweb:xfaces>
	</td>
	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="dataImpressao"/>
			<xfweb:attribute name="caption" value="Impress&atilde;o"/>					
		</xfweb:xfaces>
	</td>
	<td width="17%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="statusImpressao"/>
			<xfweb:attribute name="caption" value="Situa&ccedil;&atilde;o"/>					
		</xfweb:xfaces>
	</td>
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="statusPagamento"/>
			<xfweb:attribute name="caption" value="Pagamento"/>					
		</xfweb:xfaces>
	</td>
  </tr>

</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items" variableName="tmf">
    <tr class="line" height="20" onDblClick="xFWeb.callFacadeWithRecord(600,450,'FacadePreViewTMF','','items','1')" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkTMF"/>"> 
      <td width="10%" nowrap title="${tmf.numeroNotaFiscal}"><nobr>${tmf.numeroNotaFiscalSimplificado}</nobr></td>
      <td width="8%" align="center" nowrap><nobr><fmt:formatDate value="${tmf.dataNotaFiscal}" pattern="dd/MM/yyyy"/></nobr></td>
      <td width="24%" nowrap title="${tmf.remetente.pessoa.user.name}"><nobr>${tmf.remetente.pessoa.user.name}</nobr></td>
      <td width="24%" nowrap title="${tmf.destinatario.pessoa.user.name}"><nobr>${tmf.destinatario.pessoa.user.name}</nobr></td>
	  <td width="8%" nowrap><nobr><fmt:formatDate value="${tmf.dataImpressao}" pattern="dd/MM/yyyy"/></nobr></td>
	  <td width="17%" align="center" nowrap title="${tmf.statusImpressao.nome}"><nobr>${tmf.statusImpressao.nome}</nobr></td>
	  <td width="8%" nowrap title="${tmf.statusPagamento.nome}"><nobr>${tmf.statusPagamento.nome}</nobr></td>
    </tr>
	<tr>
		<td height="1" width="100%" colspan="7" class="separatorLine"></td>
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