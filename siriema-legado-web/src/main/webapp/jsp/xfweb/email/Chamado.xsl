<?xml version="1.0" encoding="iso-8859-1"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
	<xsl:include href="util.xsl"/>
	<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/message">
	<xsl:variable name="host" select="SERVER.HOST"/>
<xsl:text disable-output-escaping="yes"><![CDATA[<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3c.org/TR/1999/REC-html401-19991224/loose.dtd">
<HTML lang=pt_BR xml:lang="pt_BR" xmlns="http://www.w3.org/1999/xhtml">
<HEAD>
<TITLE>SEMARH - FLORESTAL.</TITLE>
<META http-equiv=Content-Type content=text/html; charset=iso-8859-1>
<LINK href="]]></xsl:text><xsl:value-of select="$host"/><xsl:text disable-output-escaping="yes"><![CDATA[theme/css/Global-IE.css" type="text/css" rel="stylesheet">
<meta content="text/html; charset=iso-8859-1" http-equiv="Content-Type">
<style type="text/css">
<!--
body {
	margin-left: 0px;
	margin-top: 0px;
	margin-right: 0px;
	margin-bottom: 0px;
}
-->
</style></HEAD>
<BODY bgcolor="#FFFFFF" style="background-color:#FFFFFF "> 
 <table width="100%"  border="0" align="right" cellpadding="0" cellspacing="1"> 
                        <tr align="center"> 
                          <td width="100%" class="borderGray"><font size="3"><a href="]]></xsl:text><xsl:value-of select="urlView"/><xsl:text disable-output-escaping="yes"><![CDATA[" class="link2" target="_blank">]]></xsl:text><xsl:value-of select="urlView"/><xsl:text disable-output-escaping="yes"><![CDATA[</a></font></td> 
                        </tr> 
</table>

</BODY>
</HTML>
]]></xsl:text>
</xsl:template>
</xsl:stylesheet>