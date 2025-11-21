<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%
session.removeAttribute("XFWEB_LOGIN");
session.invalidate();
response.sendRedirect("../../Index.jsp");
%>