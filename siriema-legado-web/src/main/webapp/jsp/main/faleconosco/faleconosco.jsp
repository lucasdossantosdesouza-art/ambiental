<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3c.org/TR/1999/REC-html401-19991224/loose.dtd">
<HTML lang=pt_BR xml:lang="pt_BR" xmlns="http://www.w3.org/1999/xhtml">
<HEAD>
<TITLE></TITLE>
<META http-equiv=Content-Type content=text/html;charset=iso-8859-1>
<meta content="text/html; charset=iso-8859-1" http-equiv="Content-Type">
<style type="text/css">
<!--
body{
	background-image:("");
	background-repeat:no-repeat;
	margin:0px;
}
td, div{
	font-family:Tahoma;
	font-size:11px;
}
-->
</style>
</HEAD>
<BODY> 
<div align="center">
<h2>Fale conosco - Sistema Siriema</h2>
</div>
<table width="500"  border="0" cellpadding="5" cellspacing="5" align="center">
  <tr>
    <td colspan="2"><img src="<xfweb:getPropertyMail name="SERVER.HOST"/>${pageContext.request.contextPath}/jsp/florestal/Email/imgs/topo.jpg" alt="SEMA" width="533" height="175" /></td>
  </tr>
  <tr>
    <td width="80" align="right" bgcolor="#F2F2F2"><strong>Nome:</strong></td>
    <td><xfweb:getPropertyMail name="nome"/></td> 
  </tr>
  <tr>
    <td width="80" align="right" bgcolor="#F2F2F2"><strong>E-mail:</strong></td>
    <td><xfweb:getPropertyMail name="fromEmail"/></td> 
  </tr>
 <tr>
    <td width="80" align="right" bgcolor="#F2F2F2"><strong>Telefone:</strong></td>
    <td><xfweb:getPropertyMail name="telefone"/></td> 
  </tr> <tr>
    <td width="80" align="right" bgcolor="#F2F2F2"><strong>Mensagem:</strong></td>
    <td><xfweb:getPropertyMail name="mensagem"/></td> 
  </tr>
  </table> <br /><br />
<table width="500"  border="0" cellpadding="5" cellspacing="0" align="center" bgcolor="#E2E2E2">
	<tr><td align="center">ÓRGÃO AMBIENTAL</td></tr>
</table>
</BODY>
</HTML>
