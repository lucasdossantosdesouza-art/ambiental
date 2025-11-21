<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
<xfweb:method name="itemsEtapa" method="Etapa.findProximaEtapaByProcesso" sort="nome" pagesize="9999">
	<xfweb:filter name="processo.pkProcesso" value="${param.pkProcesso}" criteria="==" type="Integer"/>		
</xfweb:method>

<html>
<head>
<title></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>
<body>
<div id="divCombo">
  <xfweb:field name="etapa.pkEtapa" type="select-one">
     <xfweb:attribute name="validationmsg" value="Informe a Etapa"/>
     <xfweb:attribute name="mask" value="SELECTED"/>
     <xfweb:attribute name="required" value="yes"/>
     <xfweb:attribute name="id" value="etapa"/>
	 <xfweb:attribute name="value" value="${param.pkProcesso}"/>
	 <xfweb:attribute name="onchange" value="document.all['iframeParametro'].src='../../florestal/ProcessoAmbiental/combo-etapa.jsp?pkEtapa='+this[this.selectedIndex].value;"/>
  <%if ((request.getParameter("pkEtapa")!=null) && (!request.getParameter("pkEtapa").equals(""))){%>
     <xfweb:attribute name="optiontitle" value=""/>
     <xfweb:attributes-method method="itemsEtapa" text="nome" value="pkEtapa"/>
  <%}else{%>
     <xfweb:attribute name="optiontitle" value="SELECIONE A ETAPA ..."/>
  <%}%>
  </xfweb:field>
</div>
</body>
</html>
</xfweb:template>