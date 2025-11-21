<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*" %>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
<xfweb:method name="itemsMunicipio" method="Municipio.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="estado.pkEstado" value="${param.fkEstado}" criteria="==" type="Integer"/>
    <xfweb:filter name="ativo" value="${true}" criteria="==" type="Boolean"/>
</xfweb:method>
<html>
<head>
<title></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<xfweb:xfaces name="template.head"/>
</head>
<body onload="parent.carregaCombo('divMunicipio','iframeMunicipio')">
<div id="divCombo">
  <xfweb:field name="municipio.pkMunicipio" type="select-one">
      <xfweb:attribute name="validationmsg" value="Informe o Município do Endereço."/>
     <xfweb:attribute name="mask" value="SELECTED"/>
     <xfweb:attribute name="required" value="yes"/>
	 <xfweb:attribute name="value" value="${param.fkMunicipio}"/>
     <xfweb:attribute name="id" value="municipio"/>
<%
	if ((request.getParameter("fkEstado")!=null) && (!request.getParameter("fkEstado").equals(""))){
%>
     <xfweb:attribute name="optiontitle" value=""/>
     <xfweb:attributes-method method="itemsMunicipio" text="nome" value="pkMunicipio"/>
<%
	} else { 
%>
     <xfweb:attribute name="optiontitle" value="SELECIONE O ESTADO ..."/>
<%
	}
%>
  </xfweb:field>
</div>
</body>
</html>
</xfweb:template>