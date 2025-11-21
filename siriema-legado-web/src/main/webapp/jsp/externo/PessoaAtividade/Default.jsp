<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
%>

<xfweb:template>
<xfweb:method name="items" method="PessoaAtividade.findAll" pagesize="10">
	<xfweb:filter name="fkPessoa" value="<%=pessoa.getPkPessoa().toString()%>"/>
</xfweb:method>
<HTML>
<head>
	<title> Atividade Florestal</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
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
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnNew"/>
				<xfweb:attribute name="caption" value="Adicionar Atividade"/>
				<xfweb:attribute name="description" value="Adicionar Atividade"/>			
				<xfweb:attribute name="action" value="xFWeb.openWindow(400,400,'New.jsp',null,null,1);"/>			
				<xfweb:attribute name="icon" value="plus.svg"/>
			</xfweb:xfaces>
		</td>
        <td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnDelete"/>
				<xfweb:attribute name="caption" value="Remover Atividade"/>
				<xfweb:attribute name="description" value="Remover Atividade"/>			
				<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp','items')"/>			
				<xfweb:attribute name="icon" value="button_minus.gif"/>						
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
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<td> 
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnFin"/>
				<xfweb:attribute name="caption" value="Finalizar"/> 
				<xfweb:attribute name="description" value="Finalizar Solicitação"/> 
				<xfweb:attribute name="action" value="xFWeb.openWindow(380,150,'../CAF/ConfirmarSolicitacao.jsp')"/>			
				<xfweb:attribute name="icon" value="button_arrowright.gif"/> 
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
	<xfweb:attribute name="title" value="Solicitação do CAF - 1ª Etapa: Atividades Florestais"/>
</xfweb:xfaces>

<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="50%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Nome da Atividade"/>					
		</xfweb:xfaces>
	</td>
	<td width="50%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Imóvel (obrigatoriedade)"/>					
		</xfweb:xfaces>
	</td>
  </tr>

</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items">
    <tr class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkPessoaAtividade"/>">	
		<td width="50%" nowrap><nobr><xfweb:objectAttribute name="atividade.nomeCompleto"/></nobr></td>
		<td width="49%" nowrap><nobr><xfweb:objectAttribute name="atividade.nomeImovel"/></nobr></td>
    </tr>
	<tr>
		<td height="1" colspan=2 width="100%" class="separatorLine"></td>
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
 