<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<%@ page import="br.com.nexen.xfweb.util.*" %>
<xfweb:template>
	<xfweb:xfaces name="template.head"/>

<script language="JavaScript">
	var undefined;

	if(opener==undefined) {
		<%try {
			out.println("top.location.replace(\""+request.getContextPath()+"/"+XContext.getXContext().getEnv("ROOT_PAGE")+"\")");
		}catch(Exception ex){
			ex.printStackTrace();
		}	
		%>
	}else{
		if(opener.location!=undefined){
	//		var destino = opener.location.href.split('&fkImovel');
			opener.location.replace('${destino}');
		}
		window.close();
	}
</script>

</xfweb:template>
