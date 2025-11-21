<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*; " %>
<xfweb:template authentication="false">
<xfweb:xfaces name="template.head"/>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<title></title>
<link href="dof.css" rel="stylesheet" type="text/css" />
<style type="text/css">
<!--
body {
	margin-top: 0px;
	background-image: url(http://www.semarh.ba.gov.br/dof/imagens/fundo.gif);
}
.title-div{
	width:auto;padding:5px 20px 5px 20px;background-color:#006699;color:white;font-family:verdana;height:30px
}
.style5 {color: #006699}
-->
</style></head>
<script language="JavaScript" type="text/javascript" src="../../florestal/PessoaJuridica/js/PessoaJuridica.js"></script>
<script language="JavaScript" type="text/javascript" src="../../florestal/Pais/js/Pais.js"></script>
<script language="JavaScript" type="text/JavaScript">
<!--
function MM_reloadPage(init) {  //reloads the window if Nav4 resized
  if (init==true) with (navigator) {if ((appName=="Netscape")&&(parseInt(appVersion)==4)) {
    document.MM_pgW=innerWidth; document.MM_pgH=innerHeight; onresize=MM_reloadPage; }}
  else if (innerWidth!=document.MM_pgW || innerHeight!=document.MM_pgH) location.reload();
}
MM_reloadPage(true);
//-->
	function salvar() {	
		var valido = true;

		valido = checaCNPJ();

		if (valido != false){	
			valido = verificaPais();

			if (valido!=false){
					xFWeb.formSubmit('FacadeInsertPessoaJuridica');
			}
		}
	 }

	 function dadosPessoais(){
		document.getElementById('tabDadosPessoais').style.display = "block";
		document.getElementById('tabContato').style.display = "none";
		document.getElementById('tabEndereco').style.display = "none";
		document.getElementById('tabRamoatividade').style.display = "none";
	 }
	 
	 function contato(){
		document.getElementById('tabDadosPessoais').style.display = "none";
		document.getElementById('tabContato').style.display = "block";
		document.getElementById('tabEndereco').style.display = "none";
		document.getElementById('tabRamoatividade').style.display = "none";
	 }

	 function endereco(){
		document.getElementById('tabDadosPessoais').style.display = "none";
		document.getElementById('tabContato').style.display = "none";
		document.getElementById('tabEndereco').style.display = "block";
		document.getElementById('tabRamoatividade').style.display = "none";
	 }

	 function ramoDeAtividade(){
		document.getElementById('tabDadosPessoais').style.display = "none";
		document.getElementById('tabContato').style.display = "none";
		document.getElementById('tabEndereco').style.display = "none";
		document.getElementById('tabRamoatividade').style.display = "block";
	 }
</script>
<body>
<table width="620" border="0" align="center" cellpadding="0" cellspacing="0">
  <tr>
    <td><table width="600" height="600" border="0" align="center" cellpadding="0" cellspacing="0">
      <tr>

        <td height="110" align="right" valign="middle"><img src="http://www.semarh.ba.gov.br/dof/imagens/marca_semarh.gif" width="279" height="72" /> </td>
      </tr>
      <tr>
        <td align="left" valign="top">
		
		
							    <xfweb:form controller="cPUBLIC" model="Pessoa" facade="FacadeInsertPessoaJuridica" destiny="main/pessoajuridica/doneSemarh.jsp">
								<br>
									<!-- DIV TAB - DADOSPESSOAIS -->
									<div id="tabDadosPessoais" style="display:block;">
										<h4 class="title-div">
										<div style="float:left">Cadastro de Pessoa Jurídica - Dados Pessoais</div><div style="float:right;"><a href="../faleconosco/DefaultSemarh.jsp" style="font-size:12px;color:white">Dúvida?</a></div>
										</h4>
										<%@ include file="DadosPessoaisSemarh.jsp"%>
									</div>
									<!-- /DIV TAB - DADOSPESSOAIS -->

									<!-- DIV TAB - CONTATO -->
									<div id="tabContato" style="display:none;">
										<h4 class="title-div">
										<div style="float:left">Cadastro de Pessoa Jurídica - Contato</div><div style="float:right;"><a href="../faleconosco/DefaultSemarh.jsp" style="font-size:12px;color:white">Dúvida?</a></div>
										</h4>
										<%@ include file="../pessoa/ContatoSemarh.jsp"%>
									</div>
									<!-- /DIV TAB - CONTATO -->

									<!-- DIV TAB - ENDERECO -->
									<div id="tabEndereco" style="display:none;">
										<h4 class="title-div">
										<div style="float:left">Cadastro de Pessoa Jurídica - Endereço</div><div style="float:right;"><a href="../faleconosco/DefaultSemarh.jsp" style="font-size:12px;color:white">Dúvida?</a></div>
										</h4>
										<%@ include file="../pessoa/EnderecoSemarh.jsp"%>
									</div>
									<!-- /DIV TAB - ENDERECO -->


									<!-- DIV TAB - RAMOATIVIDADE-->
									<div id="tabRamoAtividade" style="display:none;">
										<p><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><b>Ramo de Atividade</b></font></p>
										<%@ include file="../pessoa/RamoAtividadeSemarh.jsp"%>
									</div>
									<!-- /DIV TAB - RAMOATIVIDADE-->

							    </xfweb:form>



		
		</td>
      </tr>
    </table></td>

  </tr>
  <tr>
    <td height="80" align="center"><div align="center"><span class="menu_topo style5">Superintend&ecirc;ncia de Biodiversidade, Florestas e Unidades de Conserva&ccedil;&atilde;o - SFC<br />
       Diretoria de &Aacute;reas Florestas - DAF </span></div></td>
  </tr>
</table>
</body>
<script>
changeTipoCadastro();
</script>
</html>
</xfweb:template>
