<?xml version="1.0" encoding="iso-8859-1"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
	<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/message">
	<xsl:variable name="host" select="SERVER.HOST"/>
<xsl:text disable-output-escaping="yes"><![CDATA[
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
<h2>Fale conosco - Cadastro de Pessoas</h2>
</div>
<table width="500"  border="0" cellpadding="5" cellspacing="5" align="center">
  <tr>
    <td width="80" align="right" bgcolor="#F2F2F2"><strong>Nome:</strong></td>
    <td>]]></xsl:text> <xsl:value-of select="nome"/><xsl:text disable-output-escaping="yes"><![CDATA[</td> 
  </tr>
  <tr>
    <td width="80" align="right" bgcolor="#F2F2F2"><strong>E-mail:</strong></td>
    <td>]]></xsl:text><xsl:value-of select="fromEmail"/><xsl:text disable-output-escaping="yes"><![CDATA[</td> 
  </tr>
 <tr>
    <td width="80" align="right" bgcolor="#F2F2F2"><strong>Telefone:</strong></td>
    <td>]]></xsl:text><xsl:value-of select="telefone"/><xsl:text disable-output-escaping="yes"><![CDATA[</td> 
  </tr> <tr>
    <td width="80" align="right" bgcolor="#F2F2F2"><strong>Mensagem:</strong></td>
    <td>]]></xsl:text><xsl:value-of select="mensagem"/><xsl:text disable-output-escaping="yes"><![CDATA[</td> 
  </tr>
  </table> <br /><br />
<table width="500"  border="0" cellpadding="5" cellspacing="0" align="center" bgcolor="#E2E2E2">
	<tr><td align="center">ÓRGÃO AMBIENTAL</td></tr>
</table>
</BODY>
</HTML>
]]></xsl:text>
</xsl:template>
</xsl:stylesheet>