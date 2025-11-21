<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: SELECT-ONE
 # DESCRIPTION: Este componente simula o input combo box simples do formulário html.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/form.select-multiple">
		<select multiple="multiple">
			<xsl:choose>
				<xsl:when test="active='yes'">
					<xsl:attribute name="name"><xsl:value-of select="name"/>_on</xsl:attribute>
				</xsl:when>
				<xsl:otherwise>
					<xsl:attribute name="name"><xsl:value-of select="name"/></xsl:attribute>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:variable name="v_id">
				<xsl:choose>
					<xsl:when test="id"><xsl:value-of select="id"/></xsl:when>
					<xsl:otherwise><xsl:value-of select="name"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>

			<xsl:if test="required='yes'">
				<xsl:attribute name="required"/>
			</xsl:if>
			<xsl:if test="selectall='yes'">
				<xsl:attribute name="selectall"/>
			</xsl:if>
			<xsl:if test="style">
				<xsl:attribute name="style"><xsl:value-of select="style"/></xsl:attribute>
			</xsl:if>
			<xsl:attribute name="size"><xsl:value-of select="size"/></xsl:attribute>
			<xsl:attribute name="id"><xsl:value-of select="$v_id"/></xsl:attribute>
			<xsl:attribute name="style"><xsl:value-of select="style"/></xsl:attribute>
			<xsl:attribute name="onchange"><xsl:value-of select="onchange"/></xsl:attribute>
			<xsl:attribute name="class"><xsl:value-of select="class"/></xsl:attribute>
			<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>
			<xsl:attribute name="validationexpression"><xsl:value-of select="validationexpression"/></xsl:attribute>
			<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:attribute name="title"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:if test="optiontitle">
				<option value=""><xsl:value-of select="optiontitle"/></option>
			</xsl:if>
			<xsl:for-each select="attributes/attribute">
				<option>
					<xsl:attribute name="value"><xsl:value-of select="value"/></xsl:attribute>
					
					<xsl:variable name="test">
						<xsl:call-template name="existsKey">
							<xsl:with-param name="key" select="value"/>
						</xsl:call-template>
					</xsl:variable>					
					
					<xsl:if test="$test='true'"><xsl:attribute name="selected"></xsl:attribute></xsl:if>
					<xsl:value-of select="text"/>
				</option>
			</xsl:for-each>
		</select>
		<xsl:if test="required='yes' and not(displayRequired='no')"><img  width="12" height="12" border="0" hspace="2" align="absMiddle">
				<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/icon_required.gif')"/></xsl:attribute>
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>		
		</img></xsl:if>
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
