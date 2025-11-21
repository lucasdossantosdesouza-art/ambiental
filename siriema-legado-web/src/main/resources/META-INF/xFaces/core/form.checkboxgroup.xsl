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
	<xsl:template match="/form.checkboxgroup">
		<input type="hidden" value="">
			<xsl:if test="active='yes'">
				<xsl:attribute name="name"><xsl:value-of select="//name"/>_on</xsl:attribute>
			</xsl:if>
			<xsl:if test="active='no'">
				<xsl:attribute name="name"><xsl:value-of select="//name"/></xsl:attribute>
			</xsl:if>
		</input>
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
			<xsl:for-each select="attributes/attribute">

                    <tr> 
                      <td width="6%" align="center">
				<input type="checkbox">
					<xsl:if test="//active='yes'">
						<xsl:attribute name="name"><xsl:value-of select="//name"/>_on</xsl:attribute>
					</xsl:if>
					<xsl:if test="//active='no'">
						<xsl:attribute name="name"><xsl:value-of select="//name"/></xsl:attribute>
					</xsl:if>
					<xsl:if test="//required='yes'">
						<xsl:attribute name="required"/>
					</xsl:if>
					<xsl:attribute name="id"><xsl:value-of select="//id"/></xsl:attribute>
					<xsl:attribute name="class"><xsl:value-of select="//class"/></xsl:attribute>
					<xsl:attribute name="mask"><xsl:value-of select="//mask"/></xsl:attribute>
					<xsl:attribute name="title"><xsl:value-of select="//validationmsg"/></xsl:attribute>
					<xsl:attribute name="validationexpression"><xsl:value-of select="//validationexpression"/></xsl:attribute>
					<xsl:attribute name="validationmsg"><xsl:value-of select="//validationmsg"/></xsl:attribute>
					<xsl:choose>
						<xsl:when test="//modelvalue">
						<!-- tratamento de multiplos valores -->
						<xsl:if test="contains(concat(',',//modelvalue,','),concat(',',value,','))">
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
                      </td>
                      <td width="94%"><xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
					<xsl:value-of select="text"/>
			  </td>
                    </tr>
			</xsl:for-each>
                  </table>
	</xsl:template>
</xsl:stylesheet>
