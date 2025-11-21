<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="java.util.*,br.com.nexen.florestal.util.CalendarioUtil"%>
<%
	Integer anoAtual = null;
	String ano = null;
	String anoRef = null;
	String anoRef1 = null;
	String anoRef2 = null;
	if(request.getParameter("anoReferencia") != null){
		anoAtual = new Integer(request.getParameter("anoReferencia").toString());
		ano = anoAtual.toString();
		anoAtual = CalendarioUtil.getAnoAtual();
		anoRef = anoAtual.toString();
		anoAtual++;
		anoRef1 = anoAtual.toString();
		anoAtual++;
		anoRef2 = anoAtual.toString();
	}else{
		anoAtual = CalendarioUtil.getAnoAtual();
		ano = anoAtual.toString();
		anoRef = anoAtual.toString();
		anoAtual++;
		anoRef1 = anoAtual.toString();
		anoAtual++;
		anoRef2 = anoAtual.toString();
	}
%>
<xfweb:template>
<xfweb:security type="request" action="VIEW" notification="yes">

<xfweb:method name="items" method="DescontoSolicitadoTMF.findAll" pagesize="9999">
	<xfweb:filter name="tipo" value="${param.tipo}"/>
	<xfweb:filter name="nome" value="${param.nome}" criteria="like"/>
	<xfweb:filter name="razaoSocial" value="${param.razaoSocial}" criteria="like"/>
	<xfweb:filter name="cpf" value="${param.cpf}"/>
	<xfweb:filter name="passaporte" value="${param.passaporte}"/>
	<xfweb:filter name="cnpj" value="${param.cnpj}"/>
	<xfweb:filter name="identificacaoEstrangeira" value="${param.identificacaoEstrangeira}"/>
	<xfweb:filter name="numero" value="${param.numero}"/>
    <xfweb:filter name="anoReferencia" value="<%=ano%>" type="Integer"/>
</xfweb:method>

<HTML>
<head>
	<title> Desconto Solicitado TMF </title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
    <script language="JavaScript" type="text/javascript" src="js/DescontoSolicitadoTMF.js"></script>
</head>
<body text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<input type="hidden" name="title" value="<%=request.getParameter("title")%>">
<input type="hidden" name="ModId" value="<%=request.getParameter("ModId")%>">
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0 border="0">
        <tbody> 
        <tr onselectstart="return false"> 
        <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>--%>
       <xfweb:security type="request" action="VIEW" notification="no">
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnView"/>
			<xfweb:attribute name="caption" value="Detalhes"/>
			<xfweb:attribute name="description" value="Detalhes do Desconto TMF"/>
			<xfweb:attribute name="action" value="openDetalhes();"/>
			<xfweb:attribute name="icon" value="icon_details.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
       <xfweb:security type="request" action="APROVARDESCONTOSOLICITADOTMF" notification="no">
		<td>
		<xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnAprovar"/>
			<xfweb:attribute name="caption" value="Aprovar Desconto TMF"/>
			<xfweb:attribute name="description" value="Aprovar Desconto TMF"/>
			<xfweb:attribute name="action" value="openAprovar();"/>		
			<xfweb:attribute name="icon" value="button_yes.gif"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnSearch"/>
			<xfweb:attribute name="caption" value="Localizar"/>
			<xfweb:attribute name="description" value="Localizar"/>
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
			<xfweb:attribute name="action" value="openLocalizar();"/>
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
		<td align="right"><div style="padding-left:110px;"><b>Descontos válidos para o ano refer&ecirc;ncia de:<b>&nbsp;
			<xfweb:field name="anoReferencia" type="select-one">
			  <xfweb:attribute name="validationmsg" value="Informe o ano de referência."/>
			  <xfweb:attribute name="mask" value="SELECTED"/>
			  <xfweb:attribute name="required" value="no"/>
			  <xfweb:attribute name="id" value="anoReferencia"/>
			  <xfweb:attributes-options>
				  <xfweb:option text="<%=anoRef%>" value="<%=anoRef%>"/>          
				  <xfweb:option text="<%=anoRef1%>" value="<%=anoRef1%>"/>               
				  <xfweb:option text="<%=anoRef2%>" value="<%=anoRef2%>"/>
			  </xfweb:attributes-options>
			  <xfweb:attribute name="value" value="<%=ano%>"/>
			  <xfweb:attribute name="onchange" value="reload(this)"/>
			</xfweb:field></div>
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
	<xfweb:attribute name="title" value="REQUEST.title"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr>
	<td width="57%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="caption" value="Nome da Pessoa"/>
		</xfweb:xfaces>
	</td>
	<td width="14%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="caption" value="Tipo Identificação"/>
		</xfweb:xfaces>
	</td>
	<td width="15%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="caption" value="Número Identificação"/>
		</xfweb:xfaces>
	</td>
	<td width="14%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="status"/>
			<xfweb:attribute name="caption" value="Status"/>
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items">
    <tr onDblClick="xFWeb.openWindowWithRecord(650,550,'View.jsp?ModId='+request.QueryString('ModId'),'items');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkCaf"/>">
      <td width="57%" nowrap><nobr><xfweb:objectAttribute name="pessoa.nomePessoa"/></nobr></td>
      <td width="15%" align="center" nowrap><nobr><xfweb:objectAttribute name="pessoa.nomeTipoIdentificacao"/></nobr></td>
      <td width="15%" align="center" nowrap><nobr><xfweb:objectAttribute name="pessoa.numeroIdentificacao"/></nobr></td>
      <td width="14%" align="center" nowrap><nobr><xfweb:objectAttribute name="NomeStatus"/></nobr></td>
    </tr>
	<tr>
		<td height="1" colspan="5" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result>
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
<xfweb:method-no-result method="items">
  <table border=0 cellpadding=0 cellspacing=0 width=100%>
	<TR>
	  <TD align="center" height="50" width="100%"> Não existem registros associados. </TD>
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
