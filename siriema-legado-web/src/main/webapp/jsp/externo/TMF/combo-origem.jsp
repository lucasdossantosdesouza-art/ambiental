<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
	<xfweb:xfaces name="template.head"/>

<xfweb:method name="itemsOrigem" method="TipoOrigem.findAllPlus" sort="nome" pagesize="9999">
	<xfweb:filter name="fkProduto" value="${param.fkProduto}" type="Integer"/>
	<xfweb:filter name="fkUnidade" value="${param.fkUnidade}" type="Integer"/>
</xfweb:method>



<html>
<head>
<title></title>
    <style>
BODY { border: 0; margin: 0; cursor: default; }
	</style>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

</head>

<body onLoad="parent.carregaCombo('divOrigem','iframeOrigem')">
	<div id="tamanho">
		<xfweb:field name="fkTipoOrigem" type="select-one"> 
		  <xfweb:attribute name="validationmsg" value="Informe o campo Origem"/>
		  <xfweb:attribute name="mask" value="SELECTED"/>
		  <xfweb:attribute name="required" value="yes"/>
		  <xfweb:attribute name="id" value="fkTipoOrigem"/>
		  <%if ((request.getParameter("fkUnidade")!=null) && (!request.getParameter("fkUnidade").equals(""))){%>
		  <xfweb:attribute name="optiontitle" value=""/>
		  <xfweb:attributes-method method="itemsOrigem" text="nome" value="pkTipoOrigem"/>
		  <xfweb:attribute name="onchange" value="parent.recuperaOrigem(this.value);"/>
		  <xfweb:attribute name="value" value="REQUEST.fkTipoOrigem"/>
		  <%}else{%>
		  <xfweb:attribute name="optiontitle" value="SELECIONE PRIMEIRO A UNIDADE ..."/>
		  <%}%>
		</xfweb:field> 
	</div>
</body>
</html>
</xfweb:template>
