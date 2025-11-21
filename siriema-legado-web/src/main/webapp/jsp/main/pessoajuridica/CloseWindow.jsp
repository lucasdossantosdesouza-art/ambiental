<%@ page import="br.com.nexen.xfweb.util.*" %>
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
			antigaUrl = opener.location.href;
			parametro = antigaUrl.split("true");
			novaUrl= parametro[0] + "false";
		    opener.location.href(novaUrl);
		}
		window.close();
	}
</script>