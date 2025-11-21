<%@ page import="br.com.nexen.xfweb.util.*"%>
<%@ page import="br.com.nexen.xfweb.model.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
<html>
	<head>
		<title></title>
		<xfweb:xfaces name="template.head"/>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
		</style>
	</head>

<%	br.com.nexen.xfweb.model.Sequence.getSequence("Sequence","numero").getNextValue(); 	%>

<script>
	location.href = '../../servlet/xpublicreportcontroller?ReportId=<%=XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.TCC")%>';
</script>

</html>
</xfweb:template> 
