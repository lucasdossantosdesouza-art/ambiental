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
	<xsl:template match="/form.checkbox">
		<input type="checkbox">
			<xsl:if test="active='yes'">
				<xsl:attribute name="name"><xsl:value-of select="name"/>_on</xsl:attribute>
			</xsl:if>
			<xsl:if test="active='no'">
				<xsl:attribute name="name"><xsl:value-of select="name"/></xsl:attribute>
			</xsl:if>
			<xsl:attribute name="maxlength"><xsl:value-of select="maxlength"/></xsl:attribute>
			<xsl:if test="required='yes'">
				<xsl:attribute name="required"/>
			</xsl:if>
			<xsl:attribute name="id"><xsl:value-of select="id"/></xsl:attribute>
			<xsl:attribute name="class"><xsl:value-of select="class"/></xsl:attribute>
			<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>
			<xsl:attribute name="title"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:attribute name="validationexpression"><xsl:value-of select="validationexpression"/></xsl:attribute>
			<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:attribute name="onclick"><xsl:value-of select="onclick"/></xsl:attribute>
			<xsl:if test="./checked!=''"><xsl:attribute name="checked"><xsl:value-of select="checked"/></xsl:attribute></xsl:if>
			<xsl:choose>
				<xsl:when test="modelvalue">
					<xsl:variable name="test">
						<xsl:call-template name="existsKey">
							<xsl:with-param name="key" select="value"/>
						</xsl:call-template>
					</xsl:variable>					
					<xsl:if test="$test='true'">
						<xsl:attribute name="checked">true</xsl:attribute>
					</xsl:if>
				</xsl:when>
				<xsl:otherwise>
					<xsl:if test="checked='yes'">
						<xsl:attribute name="checked">true</xsl:attribute>
					</xsl:if>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:attribute name="value"><xsl:value-of select="value"/></xsl:attribute>
		</input>
	</xsl:template>
	
	
		<xsl:template name="existsKey">
			<xsl:param name="key"/>
				<xsl:for-each select="//modelvalue">
						<xsl:if test=".=$key">
							<xsl:value-of select="'true'"/>
						</xsl:if>
				</xsl:for-each>
		</xsl:template>	
	
</xsl:stylesheet>
