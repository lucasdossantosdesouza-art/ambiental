<%@ page import="java.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%
  String destiny = request.getParameter("destiny");
  //session.removeAttribute("XFWEB_LOGIN");
  /**
   * Remove todas as variáveis da seção
   */
  Enumeration e = request.getSession(true).getAttributeNames();
  while(e.hasMoreElements()){
	String name = (String)e.nextElement();
	out.println(name+"<BR>");
	request.getSession(true).removeAttribute(name);
  }
  session.invalidate();
  if (destiny!=null){
	response.sendRedirect(destiny);
  }else{
	response.sendRedirect("../../Index.jsp");
  }
%>