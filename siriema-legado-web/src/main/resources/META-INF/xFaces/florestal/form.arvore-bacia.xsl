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
	<xsl:template match="/form.arvore-bacia">
			<xsl:variable name="namefield">
				<xsl:choose><xsl:when test="active='yes'"><xsl:value-of select="name"/>_on</xsl:when>
				<xsl:otherwise><xsl:value-of select="name"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<xsl:variable name="namefunction">
				<xsl:choose><xsl:when test="active='yes'"><xsl:value-of select="translate(name,'.','_')"/>_on</xsl:when>
				<xsl:otherwise><xsl:value-of select="translate(name,'.','_')"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			
			<xsl:variable name="width">
				<xsl:choose>
					<xsl:when test="width">
						<xsl:value-of select="width"/>
					</xsl:when>
					<xsl:otherwise>
						<xsl:value-of select="526"/>					
					</xsl:otherwise>
				</xsl:choose>		
			</xsl:variable>		
					
					<xsl:variable name="height">
							<xsl:choose>
								<xsl:when test="height">
									<xsl:value-of select="height"/>
								</xsl:when>
								<xsl:otherwise>
									<xsl:value-of select="448"/>					
								</xsl:otherwise>
							</xsl:choose>		
					</xsl:variable>					
	
		<input type="hidden">
			<xsl:attribute name="name"><xsl:value-of select="$namefield"/></xsl:attribute>
			<xsl:if test="required='yes'">
				<xsl:attribute name="required"/>
			</xsl:if>
			<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>
			<xsl:attribute name="validationexpression"><xsl:value-of select="validationexpression"/></xsl:attribute>
			<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:choose>
				<xsl:when test="modelvalue">
					<xsl:attribute name="value"><xsl:value-of select="modelvalue"/></xsl:attribute>
				</xsl:when>
				<xsl:otherwise>
					<xsl:attribute name="value"><xsl:value-of select="value"/></xsl:attribute>
				</xsl:otherwise>
			</xsl:choose>
		</input>
		<input type="text" class="specialField" style="text-align:left;cursor:pointer" readonly="readonly">
			<xsl:attribute name="name">Tree<xsl:value-of select="name"/></xsl:attribute>
			<xsl:attribute name="value"><xsl:value-of select="text"/></xsl:attribute>
			<xsl:attribute name="id">Tree<xsl:value-of select="name"/></xsl:attribute>
			<xsl:attribute name="size"><xsl:value-of select="size"/></xsl:attribute>
			<xsl:attribute name="title"><xsl:value-of select="validationmsg"/> - Bacia ...</xsl:attribute>
			<xsl:attribute name="onDblClick">click<xsl:value-of select="$namefunction"/>()</xsl:attribute>
		</input>

		
			<xsl:text disable-output-escaping="yes"><![CDATA[
              <img src="]]></xsl:text><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/button_popuptree.gif')"/><xsl:text disable-output-escaping="yes"><![CDATA[" align="absmiddle" style="cursor: hand" alt="Bacias Hidrográficas" onclick="click]]></xsl:text><xsl:value-of select="$namefunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()">
			



			<script language="Javascript">
				function click]]></xsl:text><xsl:value-of select="$namefunction"/><xsl:text disable-output-escaping="yes"><![CDATA[() {
					//window.open( GlobalContext + 'florestal/Bacia/Arvore.jsp?field=]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[&fieldText=Tree]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[');
					xFWeb.openWindow(]]></xsl:text><xsl:value-of select="$width"/><xsl:text disable-output-escaping="yes"><![CDATA[,]]></xsl:text><xsl:value-of select="$height"/><xsl:text disable-output-escaping="yes"><![CDATA[,GlobalContext+'florestal/Bacia/Arvore.jsp?field=]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[&fieldText=]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[','1',window,'1');							
				}
			</script>
			
			]]></xsl:text>
	
		<xsl:if test="required='yes' and not(displayRequired='no')">
			<img width="12" height="12" border="0" hspace="2" align="absMiddle">
				<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/icon_required.gif')"/></xsl:attribute>
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>		
			</img>
		</xsl:if>	
	
	</xsl:template>
</xsl:stylesheet>
