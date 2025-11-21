<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*; " %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template authentication="false">
<xfweb:xfaces name="template.head"/>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<HTML><HEAD>
<TITLE>Sistema Florestal</TITLE>
<META http-equiv=Content-Type content="text/html; charset=windows-1252">
<META http-equiv=Expires content=0>
<META http-equiv=Cache-Control content="no-cache, must-revalidate">
<META http-equiv=Pragma content=no-cache>
<STYLE>TD {
	FONT-SIZE: 12px; COLOR: black; FONT-FAMILY: arial,verdana
}
.menu {
	FONT-SIZE: 11px; COLOR: black; FONT-FAMILY: MS Sans Serif, arial,tahoma,verdana
}
.campo {
	BORDER-TOP-WIDTH: 1px; BORDER-LEFT-WIDTH: 1px; FONT-SIZE: 12px; BORDER-BOTTOM-WIDTH: 1px; COLOR: black; FONT-FAMILY: arial, verdana; BACKGROUND-COLOR: #e5e5e5; BORDER-RIGHT-WIDTH: 1px
}
.botao {
	BORDER-TOP-WIDTH: 1px; BORDER-LEFT-WIDTH: 1px; FONT-SIZE: 12px; BORDER-LEFT-COLOR: white; BORDER-BOTTOM-WIDTH: 1px; BORDER-BOTTOM-COLOR: white; COLOR: black; BORDER-TOP-COLOR: white; FONT-FAMILY: arial,verdana; BACKGROUND-COLOR: #e2e2e2; BORDER-RIGHT-WIDTH: 1px; BORDER-RIGHT-COLOR: white
}
A:link {
	COLOR: black; TEXT-DECORATION: none
}
A:visited {
	COLOR: black; TEXT-DECORATION: none
}
A:hover {
	TEXT-DECORATION: none
}
P.pesqDom {
	FONT-SIZE: 11px; MARGIN: 0px 0px 0px 4px; FONT-FAMILY: tahoma
}
P.avisos {
	MARGIN: 4px 3px
}
.caracteristicas {
	MARGIN: 5px 0px
}
</STYLE>
<META content="MSHTML 6.00.2726.2500" name=GENERATOR>
<script language="JavaScript" type="text/JavaScript">
<!--
function MM_reloadPage(init) {  //reloads the window if Nav4 resized
  if (init==true) with (navigator) {if ((appName=="Netscape")&&(parseInt(appVersion)==4)) {
    document.MM_pgW=innerWidth; document.MM_pgH=innerHeight; onresize=MM_reloadPage; }}
  else if (innerWidth!=document.MM_pgW || innerHeight!=document.MM_pgH) location.reload();
}
MM_reloadPage(true);
//-->
</script>
<script language="JavaScript" >
	function changePergunta(){

			var rsp = document.getElementById('respostaPergunta').value;
			if(rsp == '0'){

				//ESCONDE
				document.getElementById('trEmail').style.display='none';
				document.getElementById('email').value='';
				document.getElementById('email').required =null;

				document.getElementById('trConfirmed').style.display='none';
				document.getElementById('confirmed').value='';
				document.getElementById('confirmed').required =null;
													
				
			} else if(rsp == '1') {

				//MOSTRA
				document.getElementById('trEmail').style.display='block';
				document.getElementById('email').required ='';

				document.getElementById('trConfirmed').style.display='block';
				document.getElementById('confirmed').required ='';
			
			} else if(rsp == '') {

				//ESCONDE
				document.getElementById('trEmail').style.display='none';
				document.getElementById('email').value='';
				document.getElementById('email').required =null;

				document.getElementById('trConfirmed').style.display='none';
				document.getElementById('confirmed').value='';
				document.getElementById('confirmed').required =null;			
			} 
	}

	function changeLogin(){

			var tipo = document.getElementById('tipoIdentificacao').value;
			if(tipo == '0'){
				
				//MOSTRA
				document.getElementById('trCpf').style.display='block';
				document.getElementById('cpf').required ='';
				
				//ESCONDE
				document.getElementById('trPassaporte').style.display='none';
				document.getElementById('passaporte').value='';
				document.getElementById('passaporte').required =null;

				//ESCONDE
				document.getElementById('trCnpj').style.display='none';
				document.getElementById('cnpj').value='';
				document.getElementById('cnpj').required =null;
				
				//ESCONDE
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
				document.getElementById('tipoIdentificacaoEstrangeira').value='';
				document.getElementById('tipoIdentificacaoEstrangeira').required =null;

				document.getElementById('trIdentificacaoEstrangeira').style.display='none';
				document.getElementById('identificacaoEstrangeira').value='';
				document.getElementById('identificacaoEstrangeira').required =null;

			} else if(tipo == '1') {

				//ESCONDE
				document.getElementById('trCpf').style.display='none';
				document.getElementById('cpf').value='';
				document.getElementById('cpf').required =null;

				
				//MOSTRA
				document.getElementById('trPassaporte').style.display='block';
				document.getElementById('passaporte').required ='';

				//ESCONDE
				document.getElementById('trCnpj').style.display='none';
				document.getElementById('cnpj').value='';
				document.getElementById('cnpj').required =null;
				
				//ESCONDE
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
				document.getElementById('tipoIdentificacaoEstrangeira').value='';
				document.getElementById('tipoIdentificacaoEstrangeira').required =null;

				document.getElementById('trIdentificacaoEstrangeira').style.display='none';
				document.getElementById('identificacaoEstrangeira').value='';
				document.getElementById('identificacaoEstrangeira').required =null;
			
			} else if(tipo == '2') {
			
				//ESCONDE
				document.getElementById('trCpf').style.display='none';
				document.getElementById('cpf').value='';
				document.getElementById('cpf').required =null;
				
				//ESCONDE
				document.getElementById('trPassaporte').style.display='none';
				document.getElementById('passaporte').value='';
				document.getElementById('passaporte').required =null;

				//MOSTRA
				document.getElementById('trCnpj').style.display='block';
				document.getElementById('cnpj').required ='';
				
				//ESCONDE
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
				document.getElementById('tipoIdentificacaoEstrangeira').value='';
				document.getElementById('tipoIdentificacaoEstrangeira').required =null;

				document.getElementById('trIdentificacaoEstrangeira').style.display='none';
				document.getElementById('identificacaoEstrangeira').value='';
				document.getElementById('identificacaoEstrangeira').required =null;

			} else if(tipo == '3') {

				//ESCONDE
				document.getElementById('trCpf').style.display='none';
				document.getElementById('cpf').value='';
				document.getElementById('cpf').required =null;
				
				//ESCONDE
				document.getElementById('trPassaporte').style.display='none';
				document.getElementById('passaporte').value='';
				document.getElementById('passaporte').required =null;

				//ESCONDE
				document.getElementById('trCnpj').style.display='none';
				document.getElementById('cnpj').value='';
				document.getElementById('cnpj').required =null;
				
				//MOSTRA
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='block';
				document.getElementById('tipoIdentificacaoEstrangeira').required ='';

				document.getElementById('trIdentificacaoEstrangeira').style.display='block';
				document.getElementById('identificacaoEstrangeira').required ='';
			
			}
		}
 
	</script>
</HEAD>
<BODY bottomMargin=0 leftMargin=0 topMargin=0 rightMargin=0 marginheight="0" 
marginwidth="0">
<div id="Layer1" style="position:absolute; left:99px; top:27px; width:45px; height:65px; z-index:1"><img src="../global/imgs/bird.gif" width="51" height="62"></div>
<div align="left">
  <TABLE cellSpacing=0 cellPadding=0 width=780 border=0>
    <TBODY>
      <TR bgColor=#333366> 
        <TD align=middle bgColor=#ffffff> <P align=left>
          <img src='../global/imgs/fundos/NP01.jpg' width='776' height='66' border='0'></P></TD>
      </TR>
    </TBODY>
  </TABLE>
  <table width="776" border="0" cellpadding="0" cellspacing="0" bgcolor="#EAFFEA">
    <tr> 
      <td width="807"><table width=776 height=473 border=0 align=left cellpadding=0 cellspacing=0 bordercolor="#99CC66" bgcolor="AACE60">
          <tbody>
            <tr valign=top> 
              <td width=10 height=473> <p align=center> 
                <p align=left>&nbsp;</p>
                <br> </td>
              <td width=125> <style type="text/css">
<!--
.menu {	FONT-SIZE: 11px; COLOR: black; FONT-FAMILY: MS Sans Serif, arial,tahoma,verdana
}
-->
</style>
<style type=text/css>
.menu {
	FONT-SIZE: 10px; FONT-FAMILY: Verdana, Helvetica; TEXT-DECORATION: none
}
.menu:hover {
	TEXT-DECORATION: underline
}
.menu_bloco {
	FONT-SIZE: 10px; FONT-FAMILY: Verdana, Helvetica; TEXT-DECORATION: none
}
.menu_bloco:hover {
	TEXT-DECORATION: underline
}
.noticia {
	FONT-SIZE: 8pt; COLOR: #000000; FONT-FAMILY: Verdana, Helvetica
}
.capa {
	FONT-SIZE: 10px; COLOR: #000000; FONT-FAMILY: Verdana, Helvetica
}
.artigo {
	COLOR: #000000; TEXT-DECORATION: none
}
.artigo:hover {
	COLOR: #000000; TEXT-DECORATION: underline
}
.read {
	COLOR: #000000; FONT-FAMILY: Verdana, Helvetica
}
.checkbox {
	FONT-SIZE: 9px; WIDTH: 12px; FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif; HEIGHT: 12px
}
body {
	margin-left: 0px;
	margin-top: 0px;
	margin-right: 0px;
	margin-bottom: 0px;
}
</style>
<script language=JavaScript>
function over(src,color) {
	src.bgColor = color;
}
</script>
<table cellspacing=0 cellpadding=0 width=126 border=0>
  <tr bgcolor="#0b8c4e">
    <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
  </tr>
  <tr bgcolor="#0b8c4e">
    <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
  </tr>
  <tr bgcolor="#0b8c4e">
    <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
  </tr>
  <tr bgcolor="#0b8c4e">
    <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
  </tr>
  <tbody>
    <tr bgcolor="63A938">
      <td width="126" bgcolor="63A938"> <b><font class=menu_bloco 
            color=#FFFFFF>INSTITUCIONAL</font></b></td>
    </tr>
    <tr>
      <td valign=top>
        <table cellspacing=0 cellpadding=0 width="100%" bgcolor=#0b8c4e 
            border=0>
          <tbody>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/index.php"><b><font color="#ffffff">Principal</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" width="100%" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/SEMA/index.php"><b><font 
                  color=#ffffff>SUPEMA</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" width="100%" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/IMAP/index.php"><b><font 
                  color=#ffffff>ÓRGÃO AMBIENTAL</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
          </tbody>
      </table></td>
    </tr>
    <tr bgcolor="63A938">
      <td bgcolor="63A938"> <b><font class=menu_bloco 
            color=#FFFFFF>LEGISLA&Ccedil;&Atilde;O</font></b></td>
    </tr>
    <tr>
      <td valign=top>
        <table cellspacing=0 cellpadding=0 width="100%" bgcolor=#0b8c4e 
            border=0>
          <tbody>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
          </tbody>
        </table>
        <table cellspacing=0 cellpadding=0 width="100%" bgcolor=#0b8c4e 
            border=0>
          <tbody>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" width="100%" 
                  bgcolor=#84c227><font class=menu><a href="http://www.imasul.ms.gov.br/LEGISLACAO/ICMS ECOLOGICO/index.php">&nbsp;<b><font color="#ffffff">ICMS Ecol&oacute;gico </font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" width="100%" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/gbio/uc/indice.php"><b><font 
                  color=#ffffff>Unidade de &nbsp;&nbsp;Conserva&ccedil;&atilde;o</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onmouseout="over(this, '#84C227');" 
                  bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" 
                  href="http://www.imasul.ms.gov.br/LEGISLACAO/Licenciamento Ambiental/index.php"><b><font color="#ffffff">Legisla&ccedil;&atilde;o Ambiental </font></b></a></font></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu2.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu1.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onmouseout="over(this, '#84C227');" 
                  bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" 
                  href="http://www.imasul.ms.gov.br/LEGISLACAO/Queimadas/index.php"><b><font color="#ffffff">Queimadas</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu2.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu1.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onmouseout="over(this, '#84C227');" 
                  bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" 
                  href="http://www.imasul.ms.gov.br/LEGISLACAO/Deliberacoes CECA/index.php"><b><font color="#ffffff">CECA</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu2.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu1.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/LEGISLACAO/Pesca/index.php"><b><font color="#ffffff">Pesca</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" 
                  bgcolor=#84c227><font class=menu><a href="http://www.imasul.ms.gov.br/LEGISLACAO/Recursos Florestais/index.php">&nbsp;<b><font color="#ffffff">Recursos Florestais</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
           
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onmouseout="over(this, '#84C227');" 
                  bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" 
                  href="http://www.imasul.ms.gov.br/LEGISLACAO/Recursos Hidricos/index.php"><b><font color="#ffffff">Recursos H&iacute;dricos</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu2.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu1.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onmouseout="over(this, '#84C227');" 
                  bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" 
                  href="http://www.imasul.ms.gov.br/LEGISLACAO/Residuos Solidos/index.php"><b><font color="#ffffff">Res&iacute;duos S&oacute;lidos</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu2.gif" 
                  width="126" border="0" /></td>
            </tr>
            <tr>
              <td><img height="1" src="/imagem/fit_menu1.gif" 
                  width="126" border="0" /></td>
            </tr>
                                
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" width="100%" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/LEGISLACAO/Outras Normas/index.php"><b><font color="#ffffff">Outras Normas</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
          </tbody>
      </table></td>
    </tr>
    <tr>
      <td bgcolor="63A938"> <b><font class=menu_bloco 
            color=#FFFFFF>SERVI&Ccedil;OS</font></b></td>
    </tr>
    <tr>
      <td valign=top><table cellspacing=0 cellpadding=0 width="100%" bgcolor=#0b8c4e 
            border=0>
          <tbody>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/publicaoesl.php"><b><font 
                  color=#ffffff>Publica&ccedil;&otilde;es</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" width="100%" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/biblioteca.php"><b><font color="#ffffff">Biblioteca</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" width="100%" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/formularios/index.php"><b><font 
                  color=#ffffff>Formul&aacute;rios</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" 
                  bgcolor=#84c227><font class=menu><a href="http://www.imasul.ms.gov.br/manual/index.php">&nbsp;<b><font 
                  color=#ffffff>Licenciamento Ambiental </font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" 
                  bgcolor=#84c227><font class=menu><a href="http://www.imasul.ms.gov.br/lic_pesca.php">&nbsp;<b><font 
                  color=#ffffff>Licen&ccedil;a de Pesca</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/links.php"><b><font 
                  color=#ffffff>Links</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td onMouseOver="over(this, '#63A938');" 
                onMouseOut="over(this, '#84C227');" 
                  bgcolor=#84c227><font class=menu>&nbsp;<a class=menu 
                  href="http://www.imasul.ms.gov.br/intranet.php"><b><font 
                  color=#ffffff>Intranet</font></b></a></font></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu2.gif" 
                  width=126 border=0></td>
            </tr>
            <tr>
              <td><img height=1 src="/imagem/fit_menu1.gif" 
                  width=126 border=0></td>
            </tr>
          </tbody>
      </table></td>
    </tr>
  </tbody>
</table>
<font style="FONT-SIZE: 12px" face="arial, tahoma" 
            color=black><b>
<script>
	function mOvr(src,clrOver) {
		if (!src.contains(event.fromElement)) {	src.style.cursor = 'hand'; src.bgColor = clrOver; }
	}
	
	function mOut(src,clrIn) {
	if (!src.contains(event.toElement)) { src.style.cursor = 'default';	src.bgColor = clrIn; }
	}
	</script>
<br>
<br>
<br>
</b></font></td>
              <td width=665 height=473><table width="100%" border="0" cellspacing="0" cellpadding="0">
                  <tr> 
                    <td width="1%">&nbsp;</td>
                    <td><div align="right">
                      <img src='../global/imgs/fundos/NP02.jpg' width='508' height='19'>                    </div></td>
                  </tr>
                  <tr> 
                    <td>&nbsp;</td>
                    <td><div align="center"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Reenviar Senha de Acesso</font></strong></div></td>
                  </tr>
                  <tr> 
                    <td>&nbsp;</td>
                    <td rowspan="7"> <div align="center"> </div>
                      <div align="right"> </div>
                      <div align="right"></div>
                      <div align="right">
                        <table width="80%" height="150" border="1" align="center" cellspacing="0" bordercolor="#006600" bgcolor="#EAFFEA">
                          <tr> 
                            <td height="100"><div align="center">
								<br>
									<div>												
												<xfweb:form controller="cPUBLIC" model="Pessoa" facade="FacadeReenviarSenha" destiny="main/pessoa/done.jsp">
													<table width="100%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
														<tr colspan=3> 
																<td colspan=2 width="60%" nowrap> <div align="center"> <strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> Voc&ecirc; j&aacute; logou no Siriema alguma vez?</font></strong>&nbsp;</div></td>														
																<td  nowrap> 
																	<xfweb:field name="respostaPergunta" type="select-one"> 
																		<xfweb:attribute name="validationmsg" value="Responda a pergunta."/>
																		<xfweb:attribute name="mask" value="SELECTED"/>
																		<xfweb:attribute name="onchange" value="changePergunta();"/>
																		<xfweb:attribute name="required" value="yes"/>
																		<xfweb:attribute name="maxlength" value="20"/>
																		<xfweb:attribute name="id" value="respostaPergunta"/>
																		<xfweb:attribute name="size" value="20"/>
																		<xfweb:attributes-options>
																			<xfweb:option value="" text=""/>
																			<xfweb:option value="0" text="SIM"/>
																			<xfweb:option value="1" text="NÃO"/>
																		</xfweb:attributes-options>
																	</xfweb:field> 
																</td>
															</tr>
													</table>
													<table width="100%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
														
                                                        <tr colspan=3> 
															<td width="60%" nowrap> <div align="right"> <strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> Tipo de Identificação:</font></strong>&nbsp; </div></td>
															<td colspan="2" nowrap> 
																<xfweb:field name="tipoIdentificacao" type="select-one"> 
																	<xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
																	<xfweb:attribute name="mask" value="SELECTED"/>
																	<xfweb:attribute name="onchange" value="changeLogin();"/>
																	<xfweb:attribute name="required" value="yes"/>
																	<xfweb:attribute name="maxlength" value="20"/>
																	<xfweb:attribute name="id" value="tipoIdentificacao"/>
																	<xfweb:attribute name="size" value="20"/>
																	<xfweb:attributes-options>
																		<xfweb:option value="0" text="CPF"/>
																		<xfweb:option value="1" text="PASSAPORTE"/>
																		<xfweb:option value="2" text="CNPJ"/>
																		<xfweb:option value="3" text="EMPRESA ESTRANGEIRA"/>
																	</xfweb:attributes-options>
																</xfweb:field> 
															</td>
														</tr>
														<tr colspan="3" id="trCpf"> 
															<td width="60%" nowrap> <div align="right"> <font size="2" face="Verdana, Arial, Helvetica, sans-serif"> <strong>CPF :</strong></font>&nbsp; </div></td>
															<td colspan="2" nowrap>
																<xfweb:field name="cpf" type="text"> 
																	<xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
																	<xfweb:attribute name="mask" value="CPF"/>
																	<xfweb:attribute name="maxlength" value="14"/>
																	<xfweb:attribute name="required" value="yes"/>
																	<xfweb:attribute name="size" value="14"/>
																	<xfweb:attribute name="id" value="cpf"/>
																	<xfweb:attribute name="value" value="REQUEST.cpf" />
																</xfweb:field>
															</td>
														</tr>

														<tr colspan="3" id="trPassaporte" style="display:none"> 
															<td width="60%" nowrap> <div align="right"> <font size="2" face="Verdana, Arial, Helvetica, sans-serif"> <strong>Passaporte:</strong></font>&nbsp; </div></td>
															<td colspan="2" nowrap>
																<xfweb:field name="passaporte" type="text"> 
																	<xfweb:attribute name="validationmsg" value="Informe o número do passaporte da pessoa"/>
																	<xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
																	<xfweb:attribute name="maxlength" value="14"/>
																	<xfweb:attribute name="size" value="14"/>
																	<xfweb:attribute name="required" value="no"/>
																	<xfweb:attribute name="id" value="passaporte"/>
																	<xfweb:attribute name="value" value="REQUEST.passaporte" />
																	<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
																</xfweb:field> 
															</td>
														</tr>


														<tr colspan="3" id="trCnpj" style="display:none"> 
															<td width="60%" nowrap> <div align="right"> <font size="2" face="Verdana, Arial, Helvetica, sans-serif"> <strong>CNPJ :</strong></font>&nbsp; </div></td>
															<td colspan="2" nowrap> 
																<xfweb:field name="cnpj" type="text"> 
																	<xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
																	<xfweb:attribute name="mask" value="CNPJ"/>
																	<xfweb:attribute name="required" value="no"/>
																	<xfweb:attribute name="maxlength" value="18"/>
																	<xfweb:attribute name="size" value="18"/>
																	<xfweb:attribute name="id" value="cnpj"/>
																	<xfweb:attribute name="value" value="REQUEST.cnpj"/>
																	<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
																</xfweb:field> 
															</td>
														</tr>

														<tr colspan="3" id="trTipoIdentificacaoEstrangeira" style="display:none"> 
															<td width="60%" nowrap> <div align="right"> <font size="2" face="Verdana, Arial, Helvetica, sans-serif"> <strong>Tipo da Id. Estrangeira:</strong></font>&nbsp; </div></td>
															<td colspan="2" nowrap>
																<xfweb:field name="tipoIdentificacaoEstrangeira" type="text"> 
																	<xfweb:attribute name="validationmsg" value="Informe o tipo da identificação estrangeira da empresa associada ao imóvel"/>
																	<xfweb:attribute name="mask" value="TEXT"/>
																	<xfweb:attribute name="required" value="no"/>
																	<xfweb:attribute name="maxlength" value="30"/>
																	<xfweb:attribute name="size" value="30"/>
																	<xfweb:attribute name="id" value="tipoIdentificacaoEstrangeira"/>
																	<xfweb:attribute name="value" value="REQUEST.tipoIdentificacaoEstrangeira" />
																	<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
																</xfweb:field> 
															</td>
														</tr>

														<tr colspan="3" id="trIdentificacaoEstrangeira" style="display:none"> 
															<td width="60%" nowrap> <div align="right"> <font size="2" face="Verdana, Arial, Helvetica, sans-serif"> <strong>Identifica&ccedil;&atilde;o 
															Estrangeira :</strong></font>&nbsp; </div></td>
															<td colspan="2" nowrap>
															<xfweb:field name="identificacaoEstrangeira" type="text"> 
																<xfweb:attribute name="validationmsg" value="Informe a identificação estrangeira da empresa associada ao imóvel"/>
																<xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
																<xfweb:attribute name="required" value="no"/>
																<xfweb:attribute name="maxlength" value="20"/>
																<xfweb:attribute name="size" value="20"/>
																<xfweb:attribute name="id" value="identificacaoEstrangeira"/>
																<xfweb:attribute name="value" value="REQUEST.identificacaoEstrangeira" />
																<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
															</xfweb:field> 
															</td>
														</tr>

														<tr colspan="3" id="trEmail" style="display:none">  
															<td valign="top"> <div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">E-mail:&nbsp;</font></strong></div></td>
															<td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
																<xfweb:field name="email" type="text"> 
																  <xfweb:attribute name="validationmsg" value="Informe o campo E-mail."/> 
																  <xfweb:attribute name="mask" value="EMAIL"/> 
																  <xfweb:attribute name="required" value="yes"/>
																  <xfweb:attribute name="maxlength" value="80"/> 
																  <xfweb:attribute name="id" value="email"/>
																  <xfweb:attribute name="size" value="40"/>
																  <xfweb:attribute name="class" value="email"/>
																</xfweb:field> 
															</font></td>
														</tr>
														<tr colspan="3" id="trConfirmed" style="display:none"> 
															<td valign="top"> <div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Confirmar E-mail:&nbsp;</font></strong></div></td>
															<td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
																<xfweb:field name="confirmed" type="text"> 
																  <xfweb:attribute name="validationmsg" value="Confirme o e-mail."/> 
																  <xfweb:attribute name="validationexpression" value="(email==confirmed)"/>
																  <xfweb:attribute name="mask" value="EMAIL"/> 
																  <xfweb:attribute name="required" value="yes"/>
																  <xfweb:attribute name="maxlength" value="80"/> 
																  <xfweb:attribute name="id" value="confirmed"/> 
																  <xfweb:attribute name="size" value="40"/>
																  <xfweb:attribute name="class" value="email"/>
																</xfweb:field> 
															</font></td>
														</tr>
														<tr><td colspan="3">&nbsp;</td></tr>
												        <tr>
												         	<td colspan="3"  align="center"><input type="submit" value="Enviar"/></td>
												        </tr>                 	<tr><td colspan="6">&nbsp;</td>
														</tr>
														<tr>
															<td colspan="6">
																<p align="center">
																	<strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Esse sistema é homologado para os navegadores Google Chrome ou Firefox</font></strong><br/>
																</p>
															</td>
														</tr>
														</table>

													</xfweb:form>
												

									</div>
                              <font size="2" face="Verdana, Arial, Helvetica, sans-serif"></font></div></td>
                          </tr>
                        </table>
                        <div align="center"><br>
                          <br>
                        </div>
                      </div></td>
                  </tr>

                  <tr> 
                    <td>&nbsp;&nbsp;</td>
                  </tr>
                  <tr> 
                    <td>&nbsp;</td>
                  </tr>
                  <tr> 
                    <td>&nbsp;</td>
                  </tr>
                  <tr> 
                    <td>&nbsp;</td>
                  </tr>
                  <tr> 
                    <td>&nbsp;</td>
                  </tr>
                  <tr> 
                    <td>&nbsp;</td>
                  </tr>
                </table> </td>
            </tr>
          </tbody>
        </table></td>
    </tr>
  </table>
</div>
<P align=center>&nbsp;</P>
</BODY></HTML>
</xfweb:template>
