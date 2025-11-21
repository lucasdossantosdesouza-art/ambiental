<?xml version="1.0" encoding="ISO-8859-1" ?>
<jsp:root xmlns:jsp="http://java.sun.com/JSP/Page" version="2.0">
<jsp:directive.page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" />
        
<jsp:forward page="/servlet/xcontroller" > 
  <jsp:param name="XFWEB_FACADE"  value="FacadePreListProcesso" />
  <jsp:param name="XFWEB_DESTINY" value="externo/Processo/Default.jsp" /> 
  <jsp:param name="XFWEB_MOD_ID"  value="${param['ModId']}" /> 
</jsp:forward>

</jsp:root>