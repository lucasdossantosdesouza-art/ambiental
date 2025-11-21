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
	<xsl:template match="/submodule.title">

	<xsl:choose>
		<xsl:when test="icon!=''">
			<table height="33" cellpadding="0" cellspacing="0" border="0" width="100%" class="tblHeader">
			<tr>
			<td height="36" valign="middle" width="100%">
			<xsl:attribute name="background"><xsl:value-of select="concat(contextPath,'/core/theme/Default/bg_title_submodule.gif')"/></xsl:attribute>
			<table cellpadding="0" cellspacing="0" border="0" width="100%">
			<tr>
			<td style="border: 0px" width="1%" nowrap="nowrap"></td>
			<td style="border: 0px" width="1%" nowrap="nowrap"><img align="left">
				<xsl:attribute name="src">
					<xsl:value-of select="icon"/>				
				</xsl:attribute>
			</img>
			</td>
			<td style="border: 0px" width="98%" nowrap="nowrap"><span class="titleSubModule"> <xsl:value-of select="title" disable-output-escaping="yes"/></span></td>
			</tr>
			</table>
			</td>
			</tr>
			</table>
		</xsl:when>	
		<xsl:otherwise>
			<table  class="tblHeader" width="100%" border="0" cellspacing="0" cellpadding="0" height="33">
			  <tr> 
					<td width="100%" valign="middle" height="36">
					<xsl:attribute name="background"><xsl:value-of select="concat(contextPath,'/core/theme/Default/bg_title_submodule.gif')"/></xsl:attribute>
					<span class="titleSubModule">
					<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;&nbsp;&nbsp;]]></xsl:text><xsl:value-of select="title" disable-output-escaping="yes"/>
				</span></td>
			  </tr>
			</table>
		</xsl:otherwise>
	</xsl:choose>
	</xsl:template>
</xsl:stylesheet>
