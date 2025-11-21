<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
<xfweb:method name="itemsEstado" method="Estado.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="pais.pkPais" value="${param.fkPais}" criteria="==" type="Integer" />		
</xfweb:method>

<html>
<head>
<title></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<xfweb:xfaces name="template.head"/>
</head>
<body onload="parent.carregaCombo('divEstado','iframeEstado')">
<div id="divCombo">
  <xfweb:field name="estado.pkEstado" type="select-one">
     <xfweb:attribute name="validationmsg" value="Informe o estado"/>
     <xfweb:attribute name="mask" value="SELECTED"/>
     <xfweb:attribute name="required" value="yes"/>
     <xfweb:attribute name="id" value="estado"/>
	 <xfweb:attribute name="value" value="${param.fkEstado}"/>
	 <xfweb:attribute name="onchange" value="document.getElementById('iframeMunicipio').src='../../florestal/Pais/combo-municipio.jsp?fkEstado=' + this[this.selectedIndex].value + '&fkMunicipio=${param.fkMunicipio}'"/>
  <%if ((request.getParameter("fkPais")!=null) && (!request.getParameter("fkPais").equals(""))){%>
     <xfweb:attribute name="optiontitle" value=""/>
     <xfweb:attributes-method method="itemsEstado" text="nome" value="pkEstado"/>
  <%}else{%>
     <xfweb:attribute name="optiontitle" value="SELECIONE O PAIS ..."/>
  <%}%>
  </xfweb:field>
</div>
</body>
</html>
</xfweb:template>