<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: CHECKBOX
 # DESCRIPTION: Este componente simula o input checkbox do formulário html.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/grid.checkbox">
		<input type="checkbox">
			<xsl:attribute name="name">CHK-LN-<xsl:value-of select="value"/></xsl:attribute>
			<xsl:attribute name="id">CHK-LN-<xsl:value-of select="value"/></xsl:attribute>
			<xsl:attribute name="value"><xsl:value-of select="value"/></xsl:attribute>
		</input>
	</xsl:template>
</xsl:stylesheet>
