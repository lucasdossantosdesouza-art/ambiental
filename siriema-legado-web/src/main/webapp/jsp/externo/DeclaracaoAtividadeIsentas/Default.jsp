<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template>


<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	String idRelatorio =  XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.DECLARACAO_ATIVIDADE_ISENTAS");
	String url = "New.jsp";
%>

<xfweb:method name="items" method="DeclaracaoAtividadeIsentas.findAll" sort="numero desc" pagesize="15">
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

function gerarDeclaracao() {
	window.open('<%=url%>?ModId=<%=request.getParameter("ModId")%>&OId=<%=pessoa.getPkPessoa()%>', '' ,'scrollbars=yes, width=800, height=220, top=' + TopPosition + ', left=' + LeftPosition + ', center=0');	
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
					<xfweb:attribute name="name" value="btnGerarDeclaracao"/>
					<xfweb:attribute name="caption" value="Gerar Declaração"/>
					<xfweb:attribute name="description" value="Gerar Declaração Ambiental de Atividade Isenta de Licenciamento Ambiental"/>			
					<xfweb:attribute name="action" value="gerarDeclaracao()"/>
					<xfweb:attribute name="icon" value="icon_new.svg"/>
				</xfweb:xfaces>
			</td>
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnRelatorio"/>
					<xfweb:attribute name="caption" value="Imprimir Declaração"/>
					<xfweb:attribute name="description" value="Imprimir Declaração Ambiental de Atividade Isenta de Licenciamento Ambiental"/>
					<xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(800,600,'FacadeImprimeDeclaracaoAtividadeIsentas','','items')"/>
					<xfweb:attribute name="icon"  value="icon_print.svg"/>
				</xfweb:xfaces>
			</td>
			 <td>
			  <xfweb:xfaces name="menu.button">
			  	<xfweb:attribute name="name" value="btnExcluir"/>
	            <xfweb:attribute name="caption" value="Cancelar Declaração"/>
				<xfweb:attribute name="description" value="Cancelar Declaração Ambiental de Atividade Isenta de Licenciamento Ambiental"/>			
				<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'${pageContext.request.contextPath}/jsp/externo/DeclaracaoAtividadeIsentas/Delete.jsp','items')"/>						
				<xfweb:attribute name="icon" value="icon_disable.svg"/>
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
	<xfweb:attribute name="title" value="Declaração Ambiental de Atividade Isenta de Licenciamento Ambiental"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="7%" nowrap>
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
	<td width="45%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="atividadeIsentas.pkAtividadeIsentas"/>
			<xfweb:attribute name="caption" value="Atividade Isenta de Licenciamento Ambiental"/>
		</xfweb:xfaces>
	</td>
	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="status"/>
			<xfweb:attribute name="caption" value="Situação"/>
		</xfweb:xfaces>
	</td>
	<td width="10%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="dataDeclaracao"/>
			<xfweb:attribute name="caption" value="Data Emissão"/>
		</xfweb:xfaces>
	</td>
  </tr>

</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items">
    <tr class="line" height="20" onDblClick="xFWeb.callFacadeWithRecord(800,600,'FacadeImprimeDeclaracaoAtividadeIsentas','','items')" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkDeclaracaoAtividadeIsentas"/>"> 
      <td width="7%" nowrap><nobr><xfweb:objectAttribute name="numero"/></nobr></td>
      <td width="31%" nowrap><nobr><xfweb:objectAttribute name="pessoa.user.name"/></nobr></td>
      <td width="46%" nowrap><nobr><xfweb:objectAttribute name="atividadeIsentas.nome"/></nobr></td>
	  <td width="8%" nowrap><nobr><xfweb:objectAttribute name="nomeStatus"/></nobr></td>
	  <td width="10%" nowrap><nobr><xfweb:objectAttribute name="dataDeclaracao" mask="Date"/></nobr></td>
    </tr>
	<tr>
		<td height="1" width="100%" colspan="5" class="separatorLine"></td>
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
