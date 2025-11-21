<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*,br.com.nexen.xfweb.model.*,br.com.nexen.xfweb.security.*"%>
<xfweb:template>
<xfweb:security type="request" action="VIEW" notification="yes">

<% 	
if(session.getAttribute("imoveis") != null) {
	request.getSession().removeAttribute("imoveis");
}

Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
PessoaFisica tecnico = null;

boolean tecnicoImasul = true;

if(pessoa != null) {
	if(!(pessoa.isTecnico())) {
		tecnicoImasul = false;
	} else {
		tecnico = (PessoaFisica)pessoa;
	}
}
request.setAttribute("pessoa", pessoa);
request.setAttribute("tecnico", tecnico);
request.setAttribute("tecnicoImasul", tecnicoImasul);
%>
<c:if test="${not tecnicoImasul}">
	<xfweb:method name="items" method="Empreendimento.findAll" sort="nome" pagesize="10">
		<xfweb:filter name="id" value="${param.id}" criteria="likeplus" />
		<xfweb:filter name="nome" value="${param.nome}" type="String" criteria="likeplus"/>
		<xfweb:filter name="active" value="1" type="Integer"/>
		<xfweb:filter name="pkTipoEmpreendimento" value="${param.fkTipoEmpreendimento}" type="Integer" />
		<xfweb:filter name="pkSituacaoEmpreendimento" value="${param.fkSituacaoEmpreendimento}" type="Integer" />
		<xfweb:filter name="pkPessoa" value="${pessoa.pkPessoa}" type="Integer" />
		<xfweb:filter name="numeroProcesso" value="${param.numeroProcesso}" type="String" />
	</xfweb:method>
</c:if>
<c:if test="${tecnicoImasul}">
	<xfweb:method name="items" method="Empreendimento.findAll" sort="nome" pagesize="10">
		<xfweb:filter name="id" value="${param.id}" criteria="likeplus" />
		<xfweb:filter name="nome" value="${param.nome}" type="String" criteria="likeplus"/>
		<xfweb:filter name="active" value="1" type="Integer"/>
		<xfweb:filter name="tipoEmpreendimento.pkTipoEmpreendimento" value="${param.fkTipoEmpreendimento}" type="Integer" />
		<xfweb:filter name="situacaoEmpreendimento.pkSituacaoEmpreendimento" value="${param.fkSituacaoEmpreendimento}" type="Integer" />
		<xfweb:filter name="numeroProcesso" value="${param.numeroProcesso}" type="String" />
	</xfweb:method>
</c:if>

<HTML>
<head>
	<title> Empreendimento</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
	<script >
	function edit(){
		xFWeb.callFacadeWithRecord(660,600,'LoadEmpreendimento','${pageContext.request.contextPath}/florestal/Empreendimento/Edit.jsp','items');
	}
	</script>
</head>

<body background="${pageContext.request.contextPath}/jsp/core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
		<xfweb:security type="request" action="INSERTEMPREENDIMENTO" notification="no">
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnNew"/>
					<xfweb:attribute name="caption" value="Novo"/>
					<xfweb:attribute name="description" value="Novo Empreendimento"/>			
					<xfweb:attribute name="action" value="xFWeb.openWindow(660,600,'New.jsp?ModId='+request.getQueryString('ModId'));"/>	
					<xfweb:attribute name="icon" value="icon_new.svg"/>
				</xfweb:xfaces>
			</td>
		</xfweb:security> 
		<xfweb:security type="request" action="UPDATEEMPREENDIMENTO" notification="no">
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnEdit"/>
					<xfweb:attribute name="caption" value="Editar"/>
					<xfweb:attribute name="description" value="Editar Empreendimento"/>			
					<xfweb:attribute name="action" value="edit();"/>
					<xfweb:attribute name="icon" value="icon_edit.svg"/>
				</xfweb:xfaces>
			</td>
		</xfweb:security> 
		<xfweb:security type="request" action="AUTODELETE" notification="no">
			<td>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnDelete"/>
					<xfweb:attribute name="caption" value="Excluir"/>
					<xfweb:attribute name="description" value="Excluir Empreendimento"/>			
					<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp?ModId='+request.getQueryString('ModId'),'items')"/>			
					<xfweb:attribute name="icon" value="icon_disable.svg"/>
				</xfweb:xfaces>
			</td>
		</xfweb:security> 
		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnLocalizar"/>
				<xfweb:attribute name="caption" value="Localizar"/>
				<xfweb:attribute name="description" value="Localizar Empreendimento"/>			
				<xfweb:attribute name="action" value="location.href='Search.jsp?ModId='+request.getQueryString('ModId')+'&title='+request.getQueryString('title')"/>
				<xfweb:attribute name="icon"  value="icon_search.svg"/>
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
	<xfweb:attribute name="title" value="Empreendimentos"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr> 
	<td width="46%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="column" value="nome"/>
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>
	<td width="40%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>	
			<xfweb:attribute name="column" value="tipoEmpreendimento.nome"/>			
			<xfweb:attribute name="caption" value="Tipo"/>					
		</xfweb:xfaces>
	</td>
	<td width="14%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="situacaoEmpreendimento.nome"/>	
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
    <tr ondblclick="xFWeb.callFacade(660,600,'LoadEmpreendimento','Edit.jsp?OId=<xfweb:objectAttribute name="pkEmpreendimento"/>&ModId='+request.getQueryString('ModId'));" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkEmpreendimento"/>"> 
	  <td width="47%" nowrap><nobr><xfweb:objectAttribute name="nome"/></nobr></td>
	  <td width="41%" nowrap><nobr><xfweb:objectAttribute name="tipoEmpreendimento.nome"/></nobr></td>
	  <td width="15%" nowrap><nobr><xfweb:objectAttribute name="situacaoEmpreendimento.nome"/></nobr></td>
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
				Não existem itens cadastrados.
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


<script>
	setCookie("ckbacias"," ",1);
	setCookie("ckmunicipios"," ",1);
</script>

</xfweb:security> 
</xfweb:template>
