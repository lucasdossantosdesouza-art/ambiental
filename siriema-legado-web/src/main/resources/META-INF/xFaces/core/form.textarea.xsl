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
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/form.textarea">
		<textarea>
			<xsl:choose>
				<xsl:when test="active='yes'">
					<xsl:attribute name="name"><xsl:value-of select="name"/>_on</xsl:attribute>
				</xsl:when>
				<xsl:otherwise>
					<xsl:attribute name="name"><xsl:value-of select="name"/></xsl:attribute>
				</xsl:otherwise>
			</xsl:choose>
			<xsl:attribute name="onkeyup"><xsl:value-of select="onkeyup"/></xsl:attribute>
			<xsl:attribute name="rows"><xsl:value-of select="rows"/></xsl:attribute>
			<xsl:attribute name="cols"><xsl:value-of select="cols"/></xsl:attribute>
			<xsl:attribute name="size"><xsl:value-of select="size"/></xsl:attribute>
			<xsl:attribute name="id"><xsl:value-of select="id"/></xsl:attribute>
			<xsl:attribute name="class"><xsl:value-of select="class"/></xsl:attribute>
			<xsl:attribute name="style"><xsl:value-of select="style"/></xsl:attribute>			
			<xsl:attribute name="maxlength"><xsl:value-of select="maxlength"/></xsl:attribute>
			<xsl:if test="required='yes'">
				<xsl:attribute name="required"/>
			</xsl:if>
			<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>
			<xsl:attribute name="validationexpression"><xsl:value-of select="validationexpression"/></xsl:attribute>
			<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:attribute name="title"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:choose>
				<xsl:when test="modelvalue">
					<xsl:value-of select="modelvalue"/>
				</xsl:when>
				<xsl:otherwise>
					<xsl:value-of select="value"/>
				</xsl:otherwise>
			</xsl:choose>
		</textarea>
		<xsl:if test="help">
			<xsl:text disable-output-escaping="yes"><![CDATA[
			<script language="Javascript">
				var Text]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = new Array();
				
				Text]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[[0]=["]]></xsl:text><xsl:value-of select="helpTitle"/><xsl:text disable-output-escaping="yes"><![CDATA[","]]></xsl:text><xsl:value-of select="help"/><xsl:text disable-output-escaping="yes"><![CDATA["];
			</script>
			]]></xsl:text><img style="cursor:pointer" src="../../core/theme/Default/Icons/YellowInformation.gif" border="0" hspace="0" align="absMiddle" onmouseout="htm()">
				<xsl:attribute name="onMouseOver">stm(Text<xsl:value-of select="name"/>[0],Style[9])</xsl:attribute>
			</img>
		</xsl:if>
		<xsl:if test="required='yes' and not(displayRequired='no')"><img  width="12" height="12" border="0" hspace="2" align="absMiddle">
				<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/icon_required.gif')"/></xsl:attribute>
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>		
		</img></xsl:if>
	</xsl:template>
</xsl:stylesheet>
