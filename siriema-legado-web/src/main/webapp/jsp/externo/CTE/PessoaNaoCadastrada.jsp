<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%
	String numeroCpfCnpj = request.getParameter("numeroCpfCnpj");
	String mensagem = "";
	if(numeroCpfCnpj.length() == 14){
		mensagem = "A Pessoa Física com CPF "+numeroCpfCnpj+" não possui cadastro no IBAMA.";
	}else{
		mensagem = "A Pessoa Jurídica com CNPJ "+numeroCpfCnpj+" não possui cadastro no IBAMA.";
	}
%>
<xfweb:template>
  <head>
  <style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
  <xfweb:xfaces name="template.head"/>
  </head>
  <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
  	<div align="center" style="padding:80px; left:350px; font:Verdana, Arial, Helvetica, sans-serif; font-weight:bold; color:#006633">
    	<div align="center"><a href="http://www.ibama.gov.br/cogeq/index.php" target="_blank"><img src="../../core/imgs/logo_ibama.gif" border="0"/></a></div>
    	<p style="font-size:18px;"><%=mensagem%></p>
		<p style="font-size:16px;">Para realizar o seu Cadastro T&eacute;cnico Federal</p> 
        <p style="font-size:16px; width:550px;"><a href="http://www.ibama.gov.br/cogeq/index.php" target="_blank">Clique aqui</a> e acesse o servi&ccedil;o de atendimento do IBAMA atrav&eacute;s do servi&ccedil;o online.</p>
    </div> 
  </body>
  </html>
</xfweb:template>
