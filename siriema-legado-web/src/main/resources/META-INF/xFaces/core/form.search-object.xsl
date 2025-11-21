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
	<xsl:template match="/form.search-object">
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
			
			<xsl:variable name="scroll-horizontal">
				<xsl:choose><xsl:when test="scroll-horizontal='yes'">1</xsl:when>
				<xsl:otherwise>0</xsl:otherwise>
				</xsl:choose>
			</xsl:variable>

		<xsl:variable name="page">

				<xsl:choose>
					<xsl:when test="contains(page,'?')">
						<xsl:value-of select="concat(page,'&amp;')"/>
					</xsl:when>
					<xsl:otherwise>
						<xsl:value-of select="concat(page,'?')"/>					
					</xsl:otherwise>
				</xsl:choose>
		
		</xsl:variable>
	

			<xsl:variable name="scroll-vertical">
				<xsl:choose><xsl:when test="scroll-vertical='yes'">1</xsl:when>
				<xsl:otherwise>0</xsl:otherwise>
				</xsl:choose>
			</xsl:variable>


		<input type="hidden">
			<xsl:attribute name="name"><xsl:value-of select="$namefield"/></xsl:attribute>
			<xsl:attribute name="id"><xsl:value-of select="$namefield"/></xsl:attribute>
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
			<xsl:attribute name="name">SearchObject<xsl:value-of select="name"/></xsl:attribute>
			<xsl:if test="modelvalue!='' or value!=''">
				<xsl:attribute name="value"><xsl:value-of select="text"/></xsl:attribute>
			</xsl:if>
			<xsl:attribute name="id">SearchObject<xsl:value-of select="name"/></xsl:attribute>
			<xsl:attribute name="onchange"><xsl:value-of select="onchange"/></xsl:attribute>
			<xsl:attribute name="size"><xsl:value-of select="size"/></xsl:attribute>
			<xsl:attribute name="title"><xsl:value-of select="validationmsg"/> - DUPLO CLIQUE: para abrir a janela de pesquisa ...</xsl:attribute>
			<xsl:attribute name="onDblClick">clickWinSearchObject<xsl:value-of select="$namefunction"/>()</xsl:attribute>
		</input>
			<xsl:text disable-output-escaping="yes"><![CDATA[
              <img src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/theme/Default/Icons/button_popuptree.gif" align="absmiddle" style="cursor: hand" alt="Abrir janela de pesquisa ..." onclick="clickWinSearchObject]]></xsl:text><xsl:value-of select="$namefunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()">
			<script language="Javascript">
				function clickWinSearchObject]]></xsl:text><xsl:value-of select="$namefunction"/><xsl:text disable-output-escaping="yes"><![CDATA[() {
				
				// Validação
				]]></xsl:text>
						<xsl:if test="validationClick">
							<xsl:text disable-output-escaping="yes">
				<![CDATA[
					if (!eval("]]></xsl:text><xsl:value-of select="validationClick" disable-output-escaping="yes"/>
						<xsl:text disable-output-escaping="yes"><![CDATA[")){
						return false;
					}
				
				]]></xsl:text>
						
						</xsl:if>
					<xsl:text disable-output-escaping="yes">
				<![CDATA[
				
				
				
				
						xFWeb.openWindow(]]></xsl:text><xsl:value-of select="width"/><xsl:text disable-output-escaping="yes"><![CDATA[,]]></xsl:text><xsl:value-of select="height"/><xsl:text disable-output-escaping="yes"><![CDATA[,']]></xsl:text><xsl:value-of disable-output-escaping="yes" select="$page"/><xsl:text disable-output-escaping="yes"><![CDATA[field=]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[&fieldText=]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[&title=]]></xsl:text><xsl:value-of select="title"/><xsl:text disable-output-escaping="yes"><![CDATA[',']]></xsl:text><xsl:value-of select="$scroll-horizontal"/><xsl:text disable-output-escaping="yes"><![CDATA[',window,']]></xsl:text><xsl:value-of select="$scroll-vertical"/>	<xsl:text disable-output-escaping="yes"><![CDATA[');						}
						function setTimeout]]></xsl:text><xsl:value-of select="$namefunction"/><xsl:text disable-output-escaping="yes"><![CDATA[(){							
							document.getElementById("]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[_TEXT").value = 
							document.getElementById("SearchObject]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[").value;
							status = document.getElementById("]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[_TEXT").value;
							setTimeout("setTimeout]]></xsl:text><xsl:value-of select="$namefunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()",100) ;
						}
						if (document.getElementById("]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[_TEXT")!=undefined){
							setTimeout("setTimeout]]></xsl:text><xsl:value-of select="$namefunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()",100) ;
						}
			</script>
			
			]]></xsl:text>
			
		<xsl:if test="required='yes' and not(displayRequired='no')">
			<img src="../../core/theme/Default/Icons/icon_required.gif" width="12" height="12">
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>					
			</img>
		</xsl:if>
		<xsl:if test="descriptionText='yes'">
			<input type="hidden" value="">
				<xsl:attribute name="name"><xsl:value-of select="name"/>_TEXT</xsl:attribute>
			</input>
		</xsl:if>				
	</xsl:template>
</xsl:stylesheet>
