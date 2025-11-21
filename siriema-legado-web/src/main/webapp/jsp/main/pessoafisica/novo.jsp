<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
<xfweb:xfaces name="template.head"/>
<script language="JavaScript" type="text/javascript" src="js/PessoaFisica.js"></script>
<script language="JavaScript" type="text/javascript" src="../pessoa/js/Pais.js"></script>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<HTML>
<HEAD>
<TITLE>Órgão Ambiental</TITLE>
<META http-equiv=Content-Type content="text/html; charset=windows-1252">
<META http-equiv=Expires content=0>
<META http-equiv=Cache-Control content="no-cache, must-revalidate">
<META http-equiv=Pragma content=no-cache>
<META content="MSHTML 6.00.2726.2500" name=GENERATOR>
<style type="text/css">
.menu {
	FONT-SIZE: 11px;
	COLOR: black;
	FONT-FAMILY: MS Sans Serif, arial, tahoma, verdana
}
.menu {
	FONT-SIZE: 10px;
	FONT-FAMILY: Verdana, Helvetica;
	TEXT-DECORATION: none
}
.menu:hover {
	TEXT-DECORATION: underline
}
.menu_bloco {
	FONT-SIZE: 10px;
	FONT-FAMILY: Verdana, Helvetica;
	TEXT-DECORATION: none
}
.menu_bloco:hover {
	TEXT-DECORATION: underline
}
.noticia {
	FONT-SIZE: 8pt;
	COLOR: #000000;
	FONT-FAMILY: Verdana, Helvetica
}
.capa {
	FONT-SIZE: 10px;
	COLOR: #000000;
	FONT-FAMILY: Verdana, Helvetica
}
.artigo {
	COLOR: #000000;
	TEXT-DECORATION: none
}
.artigo:hover {
	COLOR: #000000;
	TEXT-DECORATION: underline
}
.read {
	COLOR: #000000;
	FONT-FAMILY: Verdana, Helvetica
}
.checkbox {
	FONT-SIZE: 9px;
	WIDTH: 12px;
	FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
	HEIGHT: 12px
}
body {
	margin-left: 0px;
	margin-top: 0px;
	margin-right: 0px;
	margin-bottom: 0px;
}
.faleconosco:hover {
	TEXT-DECORATION: underline
}
.faleconosco:link {
	TEXT-DECORATION: none
}
.faleconosco:visited {
	TEXT-DECORATION: none
}
TD {
	FONT-SIZE: 12px;
	COLOR: black;
	FONT-FAMILY: arial, verdana
}
.menu {
	FONT-SIZE: 11px;
	COLOR: black;
	FONT-FAMILY: MS Sans Serif, arial, tahoma, verdana
}
.campo {
	BORDER-TOP-WIDTH: 1px;
	BORDER-LEFT-WIDTH: 1px;
	FONT-SIZE: 12px;
	BORDER-BOTTOM-WIDTH: 1px;
	COLOR: black;
	FONT-FAMILY: arial, verdana;
	BACKGROUND-COLOR: #e5e5e5;
	BORDER-RIGHT-WIDTH: 1px
}
.botao {
	BORDER-TOP-WIDTH: 1px;
	BORDER-LEFT-WIDTH: 1px;
	FONT-SIZE: 12px;
	BORDER-LEFT-COLOR: white;
	BORDER-BOTTOM-WIDTH: 1px;
	BORDER-BOTTOM-COLOR: white;
	COLOR: black;
	BORDER-TOP-COLOR: white;
	FONT-FAMILY: arial, verdana;
	BACKGROUND-COLOR: #e2e2e2;
	BORDER-RIGHT-WIDTH: 1px;
	BORDER-RIGHT-COLOR: white
}
A:link {
	COLOR: black;
	TEXT-DECORATION: none
}
A:visited {
	COLOR: black;
	TEXT-DECORATION: none
}
A:hover {
	TEXT-DECORATION: underline
}
P.pesqDom {
	FONT-SIZE: 11px;
	MARGIN: 0px 0px 0px 4px;
	FONT-FAMILY: tahoma
}
P.avisos {
	MARGIN: 4px 3px
}
.caracteristicas {
	MARGIN: 5px 0px
}
.hideConteudo {
	visibility: hidden;
}
.showConteudo {
	visibility: visible;
}
</STYLE>
<script language="JavaScript" type="text/JavaScript">
<!--
function MM_reloadPage(init) {  //reloads the window if Nav4 resized
	if (init == true) 
		with (navigator) {
			if ((appName=="Netscape") && (parseInt(appVersion) == 4)) {
				document.MM_pgW = innerWidth; 
				document.MM_pgH = innerHeight; 
				onresize = MM_reloadPage; 
			}
	} else if (innerWidth != document.MM_pgW || innerHeight != document.MM_pgH) 
		location.reload();
}

MM_reloadPage(true);

function masktelefone(object) {
	numero = object.value;
	numero = numero.replace(/\D/g,""); 					//Remove tudo o que não é dígito
	numero = numero.replace(/^(\d\d)(\d)/g,"($1) $2");	//Coloca parênteses em volta dos dois primeiros dígitos
	numero = numero.replace(/(\d{4})(\d)/,"$1-$2");		//Coloca hífen entre o quarto e o quinto dígitos
	object.value = numero;
}

function BrowserInfo() {
	this.name = navigator.appName;
	this.codename = navigator.appCodeName;
	this.version = navigator.appVersion.substring(0,4);
	this.platform = navigator.platform;
	this.javaEnabled = navigator.javaEnabled();
	this.screenWidth = screen.width;
	this.screenHeight = screen.height;
}

function checkBrowser() {
	var iBrw = new BrowserInfo();
	var IExp = ((iBrw.name == 'Netscape') ? 0 : 1);
	document.getElementById('tabDadosPessoais').className = (IExp ? 'showConteudo' : 'hideConteudo' );
	document.getElementById('tabDadosPessoais').style.display = (IExp ? 'block' : 'none' );
	document.getElementById('divMensagem').style.display = (IExp ? 'none' : 'block' );
	document.getElementById('divCodigoPenal').className = (IExp ? 'showConteudo' : 'hideConteudo' );
}

function over(src,color) {
	src.bgColor = color;
}

function mOvr(src,clrOver) {
	if (!src.contains(event.fromElement)) {	
		src.style.cursor = 'pointer'; 
		src.bgColor = clrOver; 
	}
}

function mOut(src,clrIn) {
	if (!src.contains(event.toElement)) { 
		src.style.cursor = 'default';	
		src.bgColor = clrIn; 
	}
}
//-->
</script>
  </HEAD>
  <BODY onLoad="checkBrowser()" bottomMargin="0" leftMargin="0" topMargin="0" rightMargin="0" marginheight="0" marginwidth="0">
  <div id="Layer1" style="position:absolute; left:99px; top:27px; width:45px; height:65px; z-index:1"><img src="../global/imgs/bird.gif" width="51" height="62"></div>
  <div align="left">
    <TABLE cellspacing="0" cellpadding="0" width="780" border="0">
      <TBODY>
        <TR bgColor="#333366">
          <TD align="middle" bgColor="#ffffff"><P align="left"> <img src='../global/imgs/fundos/NP01.jpg' width='776' height='66' border='0'></P></TD>
        </TR>
      </TBODY>
    </TABLE>
    <table width="776" border="0" cellpadding="0" cellspacing="0" bgcolor="#EAFFEA">
      <tr>
        <td width="807"><table width="776" height="473" border="0" align="left" cellpadding="0" cellspacing="0" bordercolor="#99CC66" bgcolor="AACE60">
            <tbody>
              <tr valign="top">
                <td width="10" height="473"><br></td>
                <td width=125><table cellspacing="0" cellpadding="0" width="126" border="0">
                    <tr bgcolor="#0b8c4e">
                      <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                    </tr>
                    <tr bgcolor="#0b8c4e">
                      <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                    </tr>
                    <tr bgcolor="#0b8c4e">
                      <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                    </tr>
                    <tr bgcolor="#0b8c4e">
                      <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                    </tr>
                    <tbody>
                      <tr bgcolor="63A938">
                        <td width="126" bgcolor="63A938"><b><font class="menu_bloco" color=#FFFFFF>INSTITUCIONAL</font></b></td>
                      </tr>
                      <tr>
                        <td valign="top"><table cellspacing="0" cellpadding="0" width="100%" bgcolor="#0b8c4e" border="0">
                            <tbody>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/index.php"><b><font color="#ffffff">Principal</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" width="100%" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/SEMA/index.php"><b><font color=#ffffff>SUPEMA</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" width="100%" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/IMAP/index.php"><b><font color=#ffffff>ÓRGÃO AMBIENTAL</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                            </tbody>
                          </table></td>
                      </tr>
                      <tr bgcolor="63A938">
                        <td bgcolor="63A938"><b><font class="menu_bloco" color=#FFFFFF>LEGISLA&Ccedil;&Atilde;O</font></b></td>
                      </tr>
                      <tr>
                        <td valign="top"><table cellspacing="0" cellpadding="0" width="100%" bgcolor="#0b8c4e" border="0">
                            <tbody>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                            </tbody>
                          </table>
                          <table cellspacing="0" cellpadding="0" width="100%" bgcolor="#0b8c4e" border="0">
                            <tbody>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" width="100%" bgcolor="#84c227"><font class="menu"><a href="http://www.imasul.ms.gov.br/LEGISLACAO/ICMS ECOLOGICO/index.php">&nbsp;<b><font color="#ffffff">ICMS Ecol&oacute;gico </font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" width="100%" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/gbio/uc/indice.php"><b><font color=#ffffff>Unidade de &nbsp;&nbsp;Conserva&ccedil;&atilde;o</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/LEGISLACAO/Licenciamento Ambiental/index.php"><b><font color="#ffffff">Legisla&ccedil;&atilde;o Ambiental </font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/LEGISLACAO/Queimadas/index.php"><b><font color="#ffffff">Queimadas</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/LEGISLACAO/Deliberacoes CECA/index.php"><b><font color="#ffffff">CECA</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/LEGISLACAO/Pesca/index.php"><b><font color="#ffffff">Pesca</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu"><a href="http://www.imasul.ms.gov.br/LEGISLACAO/Recursos Florestais/index.php">&nbsp;<b><font color="#ffffff">Recursos Florestais</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/LEGISLACAO/Recursos Hidricos/index.php"><b><font color="#ffffff">Recursos H&iacute;dricos</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/LEGISLACAO/Residuos Solidos/index.php"><b><font color="#ffffff">Res&iacute;duos S&oacute;lidos</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0" /></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" width="100%" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/LEGISLACAO/Outras Normas/index.php"><b><font color="#ffffff">Outras Normas</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                            </tbody>
                          </table></td>
                      </tr>
                      <tr>
                        <td bgcolor="63A938"><b><font class="menu_bloco" color=#FFFFFF>SERVI&Ccedil;OS</font></b></td>
                      </tr>
                      <tr>
                        <td valign="top"><table cellspacing="0" cellpadding="0" width="100%" bgcolor="#0b8c4e" border="0">
                            <tbody>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/publicaoesl.php"><b><font color=#ffffff>Publica&ccedil;&otilde;es</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" width="100%" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/biblioteca.php"><b><font color="#ffffff">Biblioteca</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" width="100%" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/formularios/index.php"><b><font color=#ffffff>Formul&aacute;rios</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu"><a href="http://www.imasul.ms.gov.br/manual/index.php">&nbsp;<b><font color=#ffffff>Licenciamento Ambiental </font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu"><a href="http://www.imasul.ms.gov.br/lic_pesca.php">&nbsp;<b><font color=#ffffff>Licen&ccedil;a de Pesca</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/links.php"><b><font color=#ffffff>Links</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/faleconosco.php"><b><font color=#ffffff>Fale Conosco</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td onMouseOver="over(this, '#63A938');" onMouseOut="over(this, '#84C227');" bgcolor="#84c227"><font class="menu">&nbsp;<a class="menu" href="http://www.imasul.ms.gov.br/intranet.php"><b><font color=#ffffff>Intranet</font></b></a></font></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu2.gif" width="126" border="0"></td>
                              </tr>
                              <tr>
                                <td><img height="1" src="/imagem/fit_menu1.gif" width="126" border="0"></td>
                              </tr>
                            </tbody>
                          </table></td>
                      </tr>
                    </tbody>
                  </table>
                  <br>
                  <br>
                  <br>
				</td>
                <td width="665" height="473"><table width="100%" border="0" cellspacing="0" cellpadding="0">
                    <tr>
                      <td width="1%">&nbsp;</td>
                      <td><div align="right"> <img src='../global/imgs/fundos/NP02.jpg' width='508' height='19'> </div></td>
                    </tr>
                    <tr>
                      <td>&nbsp;</td>
                      <td><div align="center"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Cadastro de Pessoa Física</font></strong></div></td>
                    </tr>
                    <tr>
                      <td>&nbsp;</td>
                      <td rowspan="7"><div align="center">
                          <table width="67%" border="1" align="center" cellspacing="0" bordercolor="#006600" bgcolor="#EAFFEA">
                            <tr>
                              <td valign="middle">
							  <div id="divMensagem" align="center" style="display:none; font-size:14px; color:#F03; padding: 20px 20px;"><br><br>O sistema AMBIENTAL est&aacute; homologado apenas para o navegador <strong>Internet Explorer 6.0</strong> ou superior.</div>
                              <div align="center">
                                  <xfweb:form controller="cPUBLIC" model="Pessoa" facade="FacadeInsertPessoaFisica" destiny="main/pessoafisica/done.jsp"> <br>
                                    <!-- DIV TAB - DADOSPESSOAIS -->
                                    <div id="tabDadosPessoais" style="display:block;" class="hideConteudo">
                                      <p><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><b>Dados Pessoais</b></font></p>
                                      <%@ include file="DadosPessoais.jsp"%>
                                    </div>
                                    <!-- /DIV TAB - DADOSPESSOAIS --> 
                                    
                                    <!-- DIV TAB - CONTATO -->
                                    <div id="tabContato" style="display:none;">
                                      <p><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><b>Contato</b></font></p>
                                      <%@ include file="../pessoa/Contato.jsp"%>
                                    </div>
                                    <!-- /DIV TAB - CONTATO --> 
                                    
                                    <!-- DIV TAB - ENDERECO -->
                                    <div id="tabEndereco" style="display:none;">
                                      <p><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><b>Endereço</b></font></p>
                                      <%@ include file="../pessoa/Endereco.jsp"%>
                                    </div>
                                    <!-- /DIV TAB - ENDERECO --> 
                                    
                                    <!-- DIV TAB - RAMOATIVIDADE-->
                                    <div id="tabRamoAtividade" style="display:none;">
                                      <p><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><b>Ramo de Atividade (baseado no CNAE Fiscal)</b></font></p>
                                      <%@ include file="../pessoa/RamoAtividade.jsp"%>
                                    </div>
                                    <!-- /DIV TAB - RAMOATIVIDADE--> 
                                  </xfweb:form>
                                  <font size="2" face="Verdana, Arial, Helvetica, sans-serif"></font></div></td>
                            </tr>
                          </table>
                          <table>
                            <tr>
                              <td>&nbsp;</td>
                            </tr>
                          </table>
                          <table width="513" align="center">
                            <tr>
                              <td align="center"><div id="divCodigoPenal">CÓDIGO PENAL BRASILEIRO - "Crime de Falsidade Ideológica: Art. 299 - Omitir, em documento público ou particular, declaração que dele devia constar, ou nele inserir ou fazer inserir declaração falsa ou diversa da que devia ser escrita, com o fim de prejudicar direito, criar obrigação ou alterar a verdade sobre fato juridicamente relevante."</div></td>
                            </tr>
                          </table>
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
                  </table></td>
              </tr>
            </tbody>
          </table></td>
      </tr>
    </table>
  </div>
<script>
changeTipoCadastro();
</script>
  </BODY>
  </HTML>
</xfweb:template>
