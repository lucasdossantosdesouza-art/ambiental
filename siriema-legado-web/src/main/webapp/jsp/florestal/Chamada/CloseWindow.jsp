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
		  opener.location.replace(opener.location.href+'&titulo=<%=request.getParameter("titulo")%>&texto=<%=request.getParameter("texto")%>&link=<%=request.getParameter("link")%>&publicada=<%=request.getParameter("publicada")%>');

		}
		window.close();
//    window.history.back();
	}
</script>