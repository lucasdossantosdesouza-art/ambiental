<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
	<xfweb:xfaces name="template.head"/>
<% 
	String fkProduto = request.getParameter("fkProduto");
	String fkUnidade = "";
	XContext.logger.debug("request.getParameter(unidade):"+request.getParameter("unidade"));
	if(request.getParameter("unidade") != null){
		fkUnidade = request.getParameter("unidade");
	}
%>

<xfweb:method name="itemsUnidade" method="ProdutoUnidade.findAll" sort="unidade.nome" pagesize="9999">
	<xfweb:filter name="produto.pkProduto" value="${param.fkProduto}" criteria="==" type="Integer"/>		
</xfweb:method>

<html>
<head>
<title></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>
<body onload="parent.carregaCombo('divUnidade','iframeUnidade')">
<div id="tamanho">
	<xfweb:field name="fkUnidade" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe a Unidade de Medida"/>
		<xfweb:attribute name="mask" value="SELECTED"/>
		<xfweb:attribute name="required" value="yes"/>
		<xfweb:attribute name="id" value="fkUnidade"/>
	<%if ((request.getParameter("fkProduto")!=null) && (!request.getParameter("fkProduto").equals(""))){
	%>
		<xfweb:attribute name="optiontitle" value=""/>
		<xfweb:attributes-method method="itemsUnidade" text="unidade.nome" value="unidade.pkUnidade"/>
		<xfweb:attribute name="onchange" value="parent.carregaOrigem(this.value);"/>
		<xfweb:attribute name="value" value="REQUEST.fkUnidade"/>
	<%}else{%>
		<xfweb:attribute name="optiontitle" value="SELECIONE PRIMEIRO O PRODUTO ..."/>
	<%}%>
  </xfweb:field>
</div>
</body>
</html>
</xfweb:template>


