<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template>


<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	String fkDestinatario = "";
	String idRelatorio =  XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.TCC");
	String url = "";
	if (pessoa != null){
		if (pessoa.getTipo().equals(Pessoa.FISICA)){
			url = "PessoaFisica.jsp";
		}else if (pessoa.getTipo().equals(Pessoa.JURIDICA)){
			url = "PessoaJuridica.jsp";
		}
	}
%>

<xfweb:method name="items" method="TCC.findAll" sort="numero desc" pagesize="10">
	<xfweb:filter name="pessoa.pkPessoa" value="<%=pessoa.getPkPessoa().toString()%>" type="Integer"/>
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

function gerarTCC() {
	window.open('<%=url%>?ModId=<%=request.getParameter("ModId")%>&OId=<%=pessoa.getPkPessoa()%>', '' ,'scrollbars=yes, width=800, height=500, top=' + TopPosition + ', left=' + LeftPosition + ', center=0');	
}
</script>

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
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnGerarTCC"/>
					<xfweb:attribute name="caption" value="Gerar TCC"/>
					<xfweb:attribute name="description" value="Gerar TCC"/>			
					<xfweb:attribute name="action" value="gerarTCC()"/>
					<xfweb:attribute name="icon" value="icon_new.svg"/>
				</xfweb:xfaces>
			</td>
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnRelatorio"/>
					<xfweb:attribute name="caption" value="Imprimir TCC"/>
					<xfweb:attribute name="description" value="Imprimir TCC"/>
					<xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(800,600,'FacadeImprimeTCC','','items')"/>
					<xfweb:attribute name="icon"  value="icon_print.svg"/>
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
	<xfweb:attribute name="title" value="Termo de Compromisso para Comprova&ccedil;&atilde;o ou Constitui&ccedil;&atilde;o da Reserva Legal"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="20%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="numero"/>
			<xfweb:attribute name="caption" value="Número"/>					
		</xfweb:xfaces>
	</td>

	<td width="30%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="caption" value="Requerente"/>
		</xfweb:xfaces>
	</td>
	<td width="30%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="caption" value="Imovel"/>
		</xfweb:xfaces>
	</td>
	<td width="20%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="caption" value="Situação"/>
		</xfweb:xfaces>
	</td>
  </tr>

</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items">
    <tr class="line" height="20" onDblClick="xFWeb.callFacadeWithRecord(800,600,'FacadeImprimeTCC','','items')" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkTCC"/>"> 
      <td width="20%" nowrap><nobr><xfweb:objectAttribute name="numero"/></nobr></td>
      <td width="31%" nowrap><nobr><xfweb:objectAttribute name="pessoa.user.name"/></nobr></td>
      <td width="31%" nowrap><nobr><xfweb:objectAttribute name="imovel.nome"/></nobr></td>
	  <td width="18%" nowrap><nobr><xfweb:objectAttribute name="nomeStatus"/></nobr></td>
    </tr>
	<tr>
		<td height="1" width="100%" colspan="4" class="separatorLine"></td>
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
