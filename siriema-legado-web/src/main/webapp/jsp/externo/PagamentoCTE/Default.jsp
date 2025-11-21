<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="/Florestal.tld" prefix="florestal" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Cte cte = pessoa.getCte();
	String numeroCpfCnpj = pessoa.getNumeroIdentificacao();
	String conectouIbama = "0";
%>
<xfweb:template showError="false">
<xfweb:security type="request" action="VIEWHISTORICOFINANCEIROCTEEXTERNO"  notification="yes">

<xfweb:method name="items" method="PagamentoCTE.findAll" sort="trimestre,ano" pagesize="10">
	<xfweb:filter name="fkCte" value="<%=cte.getPkCte().toString()%>"/>
	<xfweb:filter name="trimestre" value="${param.trimestre}" type="Integer"/>
	<xfweb:filter name="ano" value="${param.ano}" type="Integer"/>
	<xfweb:filter name="status" value="${param.status}" type="Integer"/>
	<xfweb:filter name="dataPagamento" value="${param.dataPagamento}" type="Date"/>
</xfweb:method>
	
<HTML>

<florestal:cteSync numerocpfcnpj="<%=numeroCpfCnpj%>"/>

<head>
	<title> Histórico Financeiro CTE </title>
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript">
	LeftPosition = (screen.width) ? (screen.width-650)/2 : 0;
	TopPosition = (screen.height) ? (screen.height-450)/2 : 0;
</script>

<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<table class="tabbox" width="100%" border="0" cellspacing="2" cellpadding="0">
		  <tr> 
			<td colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="2"></td>
		  </tr>
		  <tr> 
			<td width="10">&nbsp;</td> 
			<td valign="middle"><b>
		<%
			if (request.getSession(true).getAttribute("XFWEB_MESSAGE") != null){
				conectouIbama = "0";
		%>	
				<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" height="12" width="12">&nbsp;&nbsp;N&atilde;o foi poss&iacute;vel se comunicar com o IBAMA para atualiza&ccedil;&atilde;o dos dados.
		<%
			}else{
				conectouIbama = "1";
		%>
				<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/alert_green.gif" height="12" width="12">&nbsp;&nbsp;Os dados abaixo est&atilde;o sincronizados com o Cadastro T&eacute;cnico Federal - IBAMA.
		<%
			}
		%>
			</b></td>
			<td align="right">
							Data da &Uacute;ltima Atualiza&ccedil;&atilde;o:  <b>
		<%
			if (cte.getDataUltimaAtualizacao() != null){
					out.print(cte.getDataUltimaAtualizacao());
				}else{
					out.print("--");
				}
		%>
			&nbsp;</td>
		  </tr>
		  <tr> 
			<td colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
		  </tr>
		</table>
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>

		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDetalhe"/>
            <xfweb:attribute name="caption" value="Detalhes"/>
			<xfweb:attribute name="description" value="Detalhes do Pagamento CTE"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(600,450,'View.jsp','items','0',window,'1')"/>
			<xfweb:attribute name="icon" value="icon_details.svg"/>
		  </xfweb:xfaces>
		</td>

		<xfweb:security type="request" action="IMPRIMIRDAEMSCTE" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnImprimir"/>
            <xfweb:attribute name="caption" value="Imprimir DAEMS"/>
			<xfweb:attribute name="description" value="Imprimir DAEMS"/>			
			<xfweb:attribute name="action" value="<%="xFWeb.openWindowWithRecord(380,150,'ImprimirDAEMS.jsp?ModId='+request.getQueryString('ModId')+'&conectouIbama="+conectouIbama+"','items','1',window,'1')"%>"/>
			<xfweb:attribute name="icon"  value="icon_print.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>

		<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnSearch"/>
				<xfweb:attribute name="caption" value="Localizar"/>
				<xfweb:attribute name="description" value="Pesquisar Pagamento CTE.."/>			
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
	<xfweb:attribute name="title" value="Histórico Financeiro do CTE"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
	<tr> 
		<td width="15%" nowrap>
			<xfweb:xfaces name="grid.header">
				<xfweb:attribute name="search" value="items"/>				
				<xfweb:attribute name="caption" value="Trimestre / Ano"/>					
			</xfweb:xfaces>
		</td>
		<td width="18%" nowrap>
			<xfweb:xfaces name="grid.header">
				<xfweb:attribute name="search" value="items"/>
				<xfweb:attribute name="caption" value="Data de Vencimento"/>					
			</xfweb:xfaces>
		</td>
		<td width="17%" nowrap>
			<xfweb:xfaces name="grid.header">
				<xfweb:attribute name="search" value="items"/>
				<xfweb:attribute name="caption" value="Valor Devido"/>
			</xfweb:xfaces>
		</td>
		<td width="18%" nowrap>
			<xfweb:xfaces name="grid.header">
				<xfweb:attribute name="search" value="items"/>				
				<xfweb:attribute name="caption" value="Data de Pagamento"/>
			</xfweb:xfaces>
		</td>
		<td width="17%" nowrap>
			<xfweb:xfaces name="grid.header">
				<xfweb:attribute name="search" value="items"/>
				<xfweb:attribute name="column" value="valorPago"/>
				<xfweb:attribute name="caption" value="Valor Pago"/>
			</xfweb:xfaces>
		</td>
		<td width="15%" nowrap>
			<xfweb:xfaces name="grid.header">
				<xfweb:attribute name="search" value="items"/>
				<xfweb:attribute name="column" value="status"/>
				<xfweb:attribute name="caption" value="Situa&ccedil;&atilde;o"/>
			</xfweb:xfaces>
		</td>
	</tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div style="OVERFLOW-x:auto;height:270px;">
	<!-- REGISTROS -->	
	<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
		<xfweb:method-result method="items">
			<tr class="line" height="20" onClick="selectLine(this,'items')" ondblclick="xFWeb.openWindow(600,450,'View.jsp?OId=<xfweb:objectAttribute name="pkPagamentoCTE"/>');" id="LN-<xfweb:objectAttribute name="pkPagamentoCTE"/>"> 
				<td width="15%" nowrap>
					<nobr><xfweb:objectAttribute name="nomeTrimestre"/> / <xfweb:objectAttribute name="ano"/></nobr>
				</td>
				<td width="18%" align="center" nowrap>
					<nobr><xfweb:objectAttribute name="dataVencimento"/></nobr>
				</td>
				<td width="17%" align="right" nowrap>
					<nobr>R$ <xfweb:objectAttribute name="valorDevido"/></nobr>
				</td>
				<td width="18%" align="center" nowrap>
					<nobr><xfweb:objectAttribute name="dataPagamento" default="---"/></nobr>
				</td>
				<td width="17%" align="right" nowrap>
					<nobr>R$ <xfweb:objectAttribute name="valorPago" default="---"/></nobr>
				</td>
				<td width="15%" align="center" nowrap>
					<nobr><xfweb:objectAttribute name="nomeStatus"/></nobr>
				</td>
			</tr>
			<tr>
				<td height="1" width="100%" colspan="6" class="separatorLine"></td>
			</tr>
		</xfweb:method-result> 
	</table>  
	<!-- / REGISTROS -->

    <xfweb:method-no-result method="items">
	<!-- SEM REGISTRO -->
	  <TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
		<TR>
			<TD align="center" height="50" width="100%">
				N&atilde;o existem pagamentos.
			</TD>
		</TR>
	  </table>
	<!-- / SEM REGISTRO -->	
    </xfweb:method-no-result>			
		
</div>
<!-- RODAPÉ -->
<xfweb:method-pagination method="items" caption="registro(s)"/>
<!-- / RODAPÉ -->
</body>
</HTML>
</xfweb:security>
</xfweb:template>