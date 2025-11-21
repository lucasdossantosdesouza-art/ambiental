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

		if(opener.opener.location.reload()){
		  opener.window.close();
		}
		window.close();
	}
</script>