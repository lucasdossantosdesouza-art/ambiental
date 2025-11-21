<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
<xfweb:method name="itemsMunicipio" method="Municipio.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="estado.pkEstado" value="${param.fkEstadoComarca}" criteria="==" type="Integer"/>
</xfweb:method>
<html>
<head>
<title></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>
<body onload="parent.carregaCombo('divComarca','iframeComarca')">
<div id="divCombo">
	<xfweb:field name="comarca.pkMunicipio" type="select-one">
		<xfweb:attribute name="validationmsg" value="Informe a comarca do imóvel"/>
		<xfweb:attribute name="mask" value="SELECTED"/>
		<xfweb:attribute name="required" value="yes"/>
		<xfweb:attribute name="value" value="REQUEST.fkComarca"/>
		<xfweb:attribute name="id" value="fkComarca"/>
	<%if ((request.getParameter("fkEstadoComarca")!=null) && (!request.getParameter("fkEstadoComarca").equals(""))){%>
		<xfweb:attribute name="optiontitle" value=""/>
		<xfweb:attributes-method method="itemsMunicipio" text="nome" value="pkMunicipio"/>
	<%}else{%>
		<xfweb:attribute name="optiontitle" value="SELECIONE O ESTADO ..."/>
	<%}%>
  </xfweb:field>
</div>
</body>
</html>
</xfweb:template>