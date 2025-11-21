<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template authentication="false">
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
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
    <h1>Senha de Acesso ao Sistema Siriema</h1>
    Caro(a) <strong><xfweb:getPropertyMail name="PESSOA.NAME"/></strong>,<br />
    <br />
    Voc&ecirc; foi cadastrado no nosso sistema e foi gerada uma  senha de  acesso. <br />
Acesse o link abaixo e informe o seu login e a senha: 
    <br /><br />
URL: <a style="color:black" href="<xfweb:getPropertyMail name="SERVER.HOST"/>${pageContext.request.contextPath}"><xfweb:getPropertyMail name="SERVER.HOST"/>${pageContext.request.contextPath}</a> <br>
	Login: <strong><xfweb:getPropertyMail name="USER.NAME"/></strong><br>
	Senha: <strong><xfweb:getPropertyMail name="USER.PASSWORD"/></strong><br><br>    </td>
  </tr>
  <tr>
    <td class="dados"><strong>Aten&ccedil;&atilde;o</strong><br />
      No primeiro acesso ao sistema, voc&ecirc; deve alterar sua senha por motivos de segurança.</td>
  </tr>
  <tr>
    <td> Lembramos ainda que o sistema esta homologado para ser utilizado pelos navegadores Google Chrome ou Firefox.</td>
  </tr>
</table>
</body>
</html>
</xfweb:template>
