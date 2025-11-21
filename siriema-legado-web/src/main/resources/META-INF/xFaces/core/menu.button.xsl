<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: TEXT
 # DESCRIPTION: Este componente simula o input texto do formulário html.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
--><xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/menu.button"><table cellspacing="0" cellpadding="0" border="0" style="height:100%">		
<tr>
  <td height="100%" class="toolBarButton"><xsl:attribute name="id"><xsl:value-of select="name"/></xsl:attribute><xsl:attribute name="title"><xsl:value-of select="description"/></xsl:attribute><xsl:attribute name="onClick"><xsl:value-of select="action"/></xsl:attribute><xsl:choose>
<xsl:when test="icon!=''">
	<img align="absMiddle"><xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/',icon)"/></xsl:attribute></img>
</xsl:when>
</xsl:choose>
	<xsl:if test="caption!=''">
		<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text><xsl:value-of select="caption"/>
	</xsl:if>			
  </td>
</tr>
</table>
<xsl:text disable-output-escaping="yes">
<![CDATA[		
<script language="JavaScript">
	var ]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = document.getElementById("]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["); createButton(]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[); ]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[.setEnabled(true);
</script>
]]>
</xsl:text>
	</xsl:template>
</xsl:stylesheet>