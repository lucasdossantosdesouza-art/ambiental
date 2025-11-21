<script language="JavaScript">
	var noCache = Math.random();
	var url = '${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/DefaultBateria.jsp?random='+noCache;
	window.opener.document.getElementById('iframeTipoForno').src=url;
	window.close();
</script>