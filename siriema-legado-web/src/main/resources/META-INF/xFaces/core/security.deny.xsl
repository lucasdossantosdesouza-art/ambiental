<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: LAYOUT.HEADER
 # DESCRIPTION: Cabeçalho padrão da aplicação.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/security.deny">
<xsl:text disable-output-escaping="yes"><![CDATA[
<STYLE TYPE="text/css">
/*
**	THEME SETTINGS ARE AS FOLLOWS:
**
**	highlight: 		#A9D2E1 (pastel blue)
**	highlightborder:	#222284 (dark blue)
**	
**	menubar:		#F7F7F7 (off-white)
**	toolbar: 		#E1F0F5 (cream)
**	
*/
/**************************************************************/
/*                                                            */
/*  STANDARD Convea PAGE STYLES                             */
/*                                                            */		
/**************************************************************/
    
    HTML
	{
		font-size: 8pt;
		font-family: Arial;
		overflow: auto;
	}
/*background-color: #E1F0F5*/
    BODY
	{
	font-size: 8pt;
	font-family: Arial;
	scrollbar-face-color: #CFCFCF;
	scrollbar-shadow-color: #CCCCCC;
	scrollbar-highlight-color: gray;
	scrollbar-3dlight-color: #FFFFFF;
	scrollbar-darkshadow-color: #DDDDDD;
	scrollbar-track-color: #DFDFDF;
	scrollbar-arrow-color: #000000;
	overflow: auto;
	background-color: #F7F7F7;
	border: 0; margin: 0; cursor: default; 
}

.titleModule {
	font-size: 12pt;
	font-family: Arial;
	font-weight : bolder;

}

.titleSubModule {
	font-size: 11pt;
	font-family: verdana;
	font-weight : bold;
	color : black;
}
</STYLE>
]]></xsl:text>	
<title><xsl:text disable-output-escaping="yes"><![CDATA[ ATENÇÃO: Notificação de Segurança do Sistema]]></xsl:text></title>
<table height="33" cellpadding="0" cellspacing="0" border="0" width="100%" class="tblHeader">
<tr>
<td height="36" background="../../core/theme/Default/bg_title_submodule.gif" valign="middle" width="100%">
<table cellpadding="0" cellspacing="0" border="0" width="100%">
<tr>
<td style="border: 0px" width="1%" nowrap="nowrap"></td>
<td style="border: 0px" width="1%" nowrap="nowrap"><img src="../../core/theme/Default/Icons/alert_big.gif" align="left"/></td>
<td style="border: 0px" width="98%" nowrap="nowrap"><span class="titleSubModule"><xsl:text disable-output-escaping="yes"><![CDATA[ ATENÇÃO: Notificação de Segurança do Sistema]]></xsl:text>
</span></td>
</tr>
</table>
</td>
</tr>
</table>
<br></br>
	<table width="100%" border="0" cellpadding="2" cellspacing="2" bgcolor="#FFFFEC" align="center" style="border: 1px solid gray">  
                  <tr> 
                    <td width="1%"><xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text></td> 
                    <td width="94%" align="center"> <font color="red"> 
                    <xsl:text disable-output-escaping="yes"><![CDATA[ <b>]]></xsl:text><xsl:value-of  select="action"/><xsl:text disable-output-escaping="yes"><![CDATA[</b> negado para ]]></xsl:text><xsl:value-of  select="user"/><xsl:text disable-output-escaping="yes"><![CDATA[ no módulo []]></xsl:text><b><xsl:value-of  select="module"/></b><xsl:text disable-output-escaping="yes"><![CDATA[]]]></xsl:text>
					</font> </td> 
                  </tr> 
                </table>
	</xsl:template>
</xsl:stylesheet>
