<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*" %><%
response.setHeader("Cache-Control","no-cache"); //HTTP 1.1
response.setHeader("Pragma","no-cache"); //HTTP 1.0
response.setDateHeader ("Expires", 0); //prevents caching at the proxy server
//Outra Alternativa...
//response.setHeader("Cache-Control","no-store"); //HTTP 1.1
	try {
   Integer OId = (Integer) request.getSession(true).getAttribute("FluxoId");  
   out.print(Fluxo.findByPrimaryKey(OId).getFlashString());
	}catch(Exception ex){
	XContext.logger.error(ex.getMessage(),ex);
	}	%>