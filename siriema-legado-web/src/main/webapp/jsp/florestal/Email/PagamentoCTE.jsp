<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template authentication="false">
<%@ taglib uri="/xContent.tld" prefix="xcontent" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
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
    <td><img src="<xcontent:getPropertyMail name="SERVER.HOST"/>/florestal/Email/imgs/topo.jpg" alt="SEMA" width="533" height="175" /></td>
  </tr>
  <tr>
    <td class="texto">
	<h1>Cadastro Técnico Federal - CTE</h1>
	Caro(a) <strong><xcontent:getPropertyMail name="PESSOA.NAME"/></strong>,<br />
	<br />
	Você tem até o dia <strong><xcontent:getPropertyMail name="PAGAMENTO.DATA"/></strong> para efetuar o pagamento do CTE referente ao <strong><xcontent:getPropertyMail name="PAGAMENTO.TRIMESTRE"/>º trimestre de <xcontent:getPropertyMail name="PAGAMENTO.ANO"/></strong> sem juros e multa. 
	<br><br><br>

	Acesse o sistema para emitir o boleto de pagamento.<br> 
	URL: <strong><a style="color:black" href="<xcontent:getPropertyMail name="SERVER.HOST"/>"><xcontent:getPropertyMail name="SERVER.HOST"/></a></strong> <br>
	</td>
  </tr>
  <tr>
    <td class="texto">
</td>
  </tr>
  <tr></tr>
  <tr>
    <td class="dados">


  </tr>
</table>
</body>
</html>
</xfweb:template>