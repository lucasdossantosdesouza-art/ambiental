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
	<h1>Cadastro Técnico Estadual - CTE</h1>
	Caro(a) <strong><xcontent:getPropertyMail name="PESSOA.NAME"/></strong>,<br />
	<br />
	Seu número de CTE foi gerado com sucesso. <br />
Seguem os dados do registro:
	<br /><br />
Número do ÓRGÃO AMBIENTAL: <strong><xcontent:getPropertyMail name="CTE.NUMERO"/></strong> <br>
	<!-- Valor do CAF: <br> -->
	Data de Registro: <xcontent:getPropertyMail name="CTE.DATAREGISTRO"/><br>
	Data de Validade: <xcontent:getPropertyMail name="CTE.DATAVALIDADE"/> <br>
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