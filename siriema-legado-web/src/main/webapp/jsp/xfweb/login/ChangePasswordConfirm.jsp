<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template authentication="false">
<%
	// Tratamento especial para a recuperação da url, pois existem caracteres especiais na url codificada
	String queryString = request.getQueryString(); // Recupera a querystring original
	String urlSession = queryString.substring(11,queryString.length());
	urlSession = java.net.URLDecoder.decode(urlSession);
%>
<head>	
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="User" facade="UserRememberPassword" destiny="xfweb/login/Suporte.jsp" controller="cPUBLIC">
	<xfweb:field name="urlSession" type="hidden">        
       <xfweb:attribute name="value" value="<%=urlSession%>"/>
    </xfweb:field>	
</xfweb:form>
<script language="javascript">
		xFWeb.formSubmit('UserRememberPassword');
</script>	  
</body>
</html>
</xfweb:template>
