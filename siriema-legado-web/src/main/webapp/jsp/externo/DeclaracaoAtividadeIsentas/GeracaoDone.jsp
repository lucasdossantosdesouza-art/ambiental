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

<script>
	window.resizeTo(950,700);
	location.href = '../../servlet/xreportcontroller?ReportId=<%=XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.DECLARACAO_ATIVIDADE_ISENTAS")%>&pkDeclaracaoAtividadeIsentas_on=<%=request.getParameter("OId")%>';
	opener.location.replace(opener.location.href);
</script>


</html>
</xfweb:template> 
