<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@page import="br.com.nexen.xfweb.util.*"%>
<xfweb:template>
<xfweb:security module="#9" action="XCONTEXTRECARREGAR">
<%
 try  {
 XContext.reinitialize(this.getServletContext());
	response.sendRedirect("Default.jsp?type=0&msg=O xContext foi atualizado com sucesso!!!.");
}catch(Exception ex){
	response.sendRedirect("Default.jsp?type=1&msg="+ex.getMessage());
}
%>
</xfweb:security>
</xfweb:template>