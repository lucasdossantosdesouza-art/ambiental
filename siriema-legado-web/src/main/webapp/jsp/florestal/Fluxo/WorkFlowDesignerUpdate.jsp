<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*" %>
<xfweb:template>

<xfweb:security module="#1077" action="UPDATE" notification="yes">
<head>
	<title>WokFlow</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Fluxo" facade="WorkFlowUpdate" destiny="Sucesso.jsp">

<%XContext.logger.debug("entrou na pagina");
XContext.logger.debug("?ligacoes="+request.getParameter("ligacoes"));
XContext.logger.debug("&posicoes="+request.getParameter("posicoes"));
XContext.logger.debug("&FluxoId="+request.getParameter("FluxoId"));
%>


<xfweb:field name="ligacoes" type="hidden" load="false" active="no">
	<xfweb:attribute name="value" value="REQUEST.ligacoes" />
</xfweb:field>

<xfweb:field name="posicoes" type="hidden" load="false" active="no">
	<xfweb:attribute name="value" value="REQUEST.posicoes" />
</xfweb:field>

<xfweb:field name="FluxoId" type="hidden" load="false" active="no">
	<xfweb:attribute name="value" value="REQUEST.FluxoId" />
</xfweb:field>

<xfweb:field name="OId" type="hidden" load="false" active="no">
	<xfweb:attribute name="value" value="REQUEST.FluxoId" />
</xfweb:field>

</xfweb:form>
<%XContext.logger.debug("FIM");
%>
<script>
	xFWeb.formSubmit('WorkFlowUpdate');
</script>
</body>
</html>
</xfweb:security>
</xfweb:template>



