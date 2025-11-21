<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template authentication="false">
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1" />
<title>Untitled Document</title>
<style>
body{
	background-color:#FFFFFF;
	color:#000000;
	font-size:12px;
	font-family:Arial, Helvetica, sans-serif;
}
td{
	color:#000000;
	font-family:Arial, Helvetica, sans-serif;
	font-size:12px;
}
.texto{
	padding:20px;
	background-color:#e7e7e7;
}
.dados{
	padding:20px;
	color:#000000;
	background-color:#ffffff;
	color: #FF0000;
	font-size:11px;
	text-align:center;
}
h1{
	font-size:16px;
	color:#15442d
}
</style>
</head>

<body>
<table width="533" border="0" align="center" cellpadding="0" cellspacing="0">
  <tr>
    <td><img src="<xfweb:getPropertyMail name="SERVER.HOST"/>${pageContext.request.contextPath}/jsp/florestal/Email/imgs/topo.jpg" alt="SEMA" width="533" height="175" /></td>
  </tr>
  <tr>
    <td class="texto">
    <h1>Novo Usu&aacute;rio no Sistema</h1><br /><br />
    Um novo usu&aacute;rio se cadastrou no sistema. <br />
	Abaixo seguem seus dados b&aacute;sicos: 
    <br /><br />
	Nome / Razão Social:<strong><xfweb:getPropertyMail name="PESSOA.NAME"/></strong><br>
	CPF / CNPJ: <strong><xfweb:getPropertyMail name="PESSOA.ID"/></strong><br>
   </td>
  </tr>
</table>
</body>
</html>
</xfweb:template>
