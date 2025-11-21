<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();
	
	Integer fkPessoa = null;
	if (caf != null){
		fkPessoa = caf.getPkCaf();
	}

	String idRelatorio =  XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.APURACAO");
%>
<xfweb:template>
<xfweb:security type="request" action="VIEWTMF"  notification="yes">

<xfweb:method name="items" method="Apuracao.findAll" sort="dataInicio desc" pagesize="10">
	<xfweb:filter name="fkCaf" value="<%=fkPessoa%>" type="Integer"/>
	<xfweb:filter name="dataInicio" value="${param.dataInicio}" criteria=">=" type="Date"/>
	<xfweb:filter name="dataFim" value="${param.dataFim}" criteria="<=" type="Date"/>
	<xfweb:filter name="dataImpressao" value="${param.dataImpressao}" type="Date"/>
	<xfweb:filter name="statusImpressao" value="${param.statusImpressao}" type="Integer"/>
	<xfweb:filter name="statusPagamento" value="${param.statusPagamento}" type="Apuracao.StatusPagamento"/>
	<xfweb:filter name="dataPagamento" value="${param.dataPagamento}" type="Date"/>
</xfweb:method>
	
<HTML>
<head>
	<title> Apuração de TMF </title>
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
        <tr> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
		<xfweb:security type="request" action="INSERTAPURACAO" operator="or" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnApurar"/>
			<xfweb:attribute name="caption" value="Apurar TMFs"/>
			<xfweb:attribute name="description" value="Apurar TMFs no período"/>
			<xfweb:attribute name="action" value="xFWeb.openWindow(650,450,'New.jsp?ModId='+request.getQueryString('ModId'),0,0,1);"/>					
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>

		<xfweb:security type="request" action="UPDATEAPURACAO" operator="or" notification="no">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnReapurarTMF"/>
			<xfweb:attribute name="caption" value="Re-apurar TMFs"/>
			<xfweb:attribute name="description" value="Re-apurar TMFs"/>
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(650,450,'Reapurar.jsp?ModId='+request.getQueryString('ModId'), 'items' , '0',window,'1')"/>					
			<xfweb:attribute name="icon" value="button_rename.gif"/>						
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="CANCELARAPURACAO"  notification="no">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnCancelar"/>
            <xfweb:attribute name="caption" value="Cancelar"/>
			<xfweb:attribute name="description" value="Cancelamento da Apuração"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Cancelar.jsp?ModId='+request.getQueryString('ModId'),'items')"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDetalhe"/>
            <xfweb:attribute name="caption" value="Detalhes"/>
			<xfweb:attribute name="description" value="Detalhes da TMF"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(600,450,'Detalhe.jsp','items','0',window,'1')"/>
			<xfweb:attribute name="icon" value="icon_details.svg"/>
		  </xfweb:xfaces>
		</td>
		<xfweb:security type="request" action="IMPRIMIRAPURACAO"  notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnImprimir"/>
            <xfweb:attribute name="caption" value="Imprimir DAEMS"/>
			<xfweb:attribute name="description" value="Imprimir DAEMS"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'../DAEMSApuracao/ConfirmarImpressao.jsp?ModId='+request.getQueryString('ModId'),'items','1',window,'1')"/>			
			<xfweb:attribute name="icon"  value="icon_print.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<xfweb:security type="request" action="GERARRELATORIOAPURACAO"  notification="no">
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
				<xfweb:attribute name="icon" value="icon_search.svg"/>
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
	<xfweb:attribute name="title" value="Apuração de TMFs Emitidas sob regime especial pós-pago."/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="6%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="valorDevido"/>
			<xfweb:attribute name="caption" value="Valor (R$)"/>					
		</xfweb:xfaces>
	</td>
	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="dataEmissao"/>
			<xfweb:attribute name="caption" value="Data de Emissão"/>					
		</xfweb:xfaces>
	</td>

	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="dataInicio"/>
			<xfweb:attribute name="caption" value="Inicio do Período"/>					
		</xfweb:xfaces>
	</td>
	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="dataFim"/>
			<xfweb:attribute name="caption" value="Final do Período"/>
		</xfweb:xfaces>
	</td>
	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="dataImpressao"/>
			<xfweb:attribute name="caption" value="Data da Impress&atilde;o"/>					
		</xfweb:xfaces>
	</td>
	<td width="10%" nowrap>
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
  <xfweb:method-result method="items">
    <tr class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkApuracao"/>"> 
      <td width="10%" align="center" nowrap><nobr><xfweb:objectAttribute name="valorDevido" mask="REAL"/></nobr></td>
      <td width="12%" nowrap title="<xfweb:objectAttribute name="dataEmissao" mask="Date"/>"><nobr><xfweb:objectAttribute name="dataEmissao" mask="Date"/></nobr></td>
      <td width="12%" nowrap title="<xfweb:objectAttribute name="dataInicio" mask="Date" />"><nobr><xfweb:objectAttribute name="dataInicio" mask="Date"/></nobr></td>
      <td width="12%" nowrap title="<xfweb:objectAttribute name="dataFim" mask="Date" />"><nobr><xfweb:objectAttribute name="dataFim" mask="Date"/></nobr></td>
	  <td width="10%" nowrap><nobr><xfweb:objectAttribute name="dataImpressao" mask="Date"  default="----------" /></nobr></td>
	  <td width="18%" align="center" nowrap title="<xfweb:objectAttribute name="valorStatusImpressao"/>"><nobr><xfweb:objectAttribute name="valorStatusImpressao"/></nobr></td>
	  <td width="12%" nowrap title="<xfweb:objectAttribute name="StatusPagamento.nome" />"><nobr><xfweb:objectAttribute name="StatusPagamento.nome" /></nobr></td>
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