<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>


<xfweb:template>
<xfweb:method name="items" method="TMF.findAll" sort="dataNotaFiscal desc" pagesize="10">
	<xfweb:filter name="cpfRem" value="${param.cpfRem}"/>
	<xfweb:filter name="passaporteRem" value="${param.passaporteRem}"/>
	<xfweb:filter name="cnpjRem" value="${param.cnpjRem}"/>
	<xfweb:filter name="identificacaoEstrangeiraRem" value="${param.identificacaoEstrangeiraRem}"/>
	<xfweb:filter name="cpfDes" value="${param.cpfDes}"/>
	<xfweb:filter name="passaporteDes" value="${param.passaporteDes}"/>
	<xfweb:filter name="cnpjDes" value="${param.cnpjDes}"/>
	<xfweb:filter name="identificacaoEstrangeiraDes" value="${param.identificacaoEstrangeiraDes}"/>
	<xfweb:filter name="numeroNotaFiscal" value="${param.numeroNotaFiscal}"/>
	<xfweb:filter name="dataNotaFiscal" value="${param.dataNotaFiscal}" type="Date"/>
	<xfweb:filter name="statusImpressao" value="${param.statusImpressao}" type="TMF.StatusImpressao"/>
	<xfweb:filter name="dataImpressao" value="${param.dataImpressao}" type="Date"/>
	<xfweb:filter name="statusPagamento" value="${param.statusPagamento}" type="TMF.StatusPagamento"/>
	<xfweb:filter name="dataPagamento" value="${param.dataPagamento}" type="Date" />
</xfweb:method>
	
<HTML>
<head>
	<title></title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript">
	LeftPosition = (screen.width) ? (screen.width-650)/2 : 0;
	TopPosition = (screen.height) ? (screen.height-450)/2 : 0;
</script>

<body text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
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
								<xfweb:attribute name="description" value="Detalhes da TMF"/>
								<xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(600,450,'FacadePreViewTMF','','items','1','','yes')"/>
								<xfweb:attribute name="icon" value="icon_details.svg"/>
							  </xfweb:xfaces>
							</td>
							<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
							<td>
								<xfweb:security type="request" action="CANCELATMF" notification="no">
								  <xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnCancelar"/>
									<xfweb:attribute name="caption" value="Cancelar TMF"/>
									<xfweb:attribute name="description" value="Cancelamento da TMF"/>			
									<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'CancelarTMF.jsp?ModId='+request.QueryString('ModId'),'items')"/>			
									<xfweb:attribute name="icon" value="icon_disable.svg"/>
								  </xfweb:xfaces>
								</xfweb:security>
							</td>
							<td>
								<xfweb:security type="request" action="BLOQUEARTMF" notification="no">
								  <xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnBloquear"/>
									<xfweb:attribute name="caption" value="Bloquear Impressão TMF"/>
									<xfweb:attribute name="description" value="Bloqueia a Impressão da TMF"/>			
									<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'BloquearTMF.jsp','items')"/>
									<xfweb:attribute name="icon" value="button_security.gif"/>						
								  </xfweb:xfaces>
								</xfweb:security>
							</td>
							<td>
								<xfweb:security type="request" action="DESBLOQUEARTMF" notification="no">
								  <xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnDesbloquear"/>
									<xfweb:attribute name="caption" value="Desbloquear Impressão TMF"/>
									<xfweb:attribute name="description" value="Desbloqueia a impressão da TMF"/>			
									<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'DesbloquearTMF.jsp','items','1',window,'1')"/>			
									<xfweb:attribute name="icon" value="icon_details.svg"/>
								  </xfweb:xfaces>
								</xfweb:security>
							</td>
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
							<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
							<td><xfweb:xfaces name="menu.button">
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
</xfweb:template>
