<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:method name="itemsUnidade" method="ProdutoUnidade.findAll" sort="unidade.nome" pagesize="9999">
	<xfweb:filter name="produto.pkProduto" value="${param.fkProduto}" type="Integer"/>		
</xfweb:method>
<html>
<head>
<title></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>
<body onload="parent.carregaCombo('divUnidade','iframeUnidade')">
<div id="divCombo">
	<xfweb:field name="unidade.pkUnidade" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe a Unidade de Medida"/>
		<xfweb:attribute name="mask" value="SELECTED"/>
		<xfweb:attribute name="required" value="yes"/>
		<xfweb:attribute name="id" value="unidade.pkUnidade"/>
	<%if ((request.getParameter("fkProduto")!=null) && (!request.getParameter("fkProduto").equals(""))){%>
		<xfweb:attribute name="optiontitle" value=""/>
		<xfweb:attributes-method method="itemsUnidade" text="unidade.nome" value="unidade.pkUnidade"/>
	<%}else{%>
		<xfweb:attribute name="optiontitle" value="SELECIONE PRIMEIRO O PRODUTO ..."/>
	<%}%>
  </xfweb:field>
</div>
</body>
</html>
</xfweb:template>