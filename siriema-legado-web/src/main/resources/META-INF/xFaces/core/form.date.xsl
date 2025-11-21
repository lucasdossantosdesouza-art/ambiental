<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: DATE-TIME
 # DESCRIPTION: Este componente simula um campo de entrada de data, usando calendário DHTML.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
 # PARAMETERS:
	value: caso o valor igual a "now", o campo possui valor inicial igual a data do dia.
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:date="java.util.Date" xmlns:format="java.text.SimpleDateFormat" exclude-result-prefixes="date format" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/form.date">
			<xsl:variable name="namefield">
				<xsl:choose><xsl:when test="active='yes'"><xsl:value-of select="name"/>_on</xsl:when>
				<xsl:otherwise><xsl:value-of select="name"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>	
	
			<xsl:variable name="datevalue">
				<xsl:choose>
					<xsl:when test="modelvalue"><xsl:value-of select="modelvalue"/></xsl:when>
					<xsl:otherwise><xsl:value-of select="value"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<xsl:variable name="datetime">
				<xsl:choose>
					<xsl:when test="$datevalue='now'">
						  <xsl:variable name="pattern">dd/MM/yyyy</xsl:variable>
						  <xsl:variable name="SimpleDateFormat" select="format:new($pattern)" />
						  <xsl:variable name="Date" select="date:new()" />
						  <xsl:value-of select="format:format($SimpleDateFormat, $Date)" />
					</xsl:when>
					<xsl:otherwise>
						<xsl:value-of select="$datevalue"/>
					</xsl:otherwise>
				</xsl:choose>
			</xsl:variable>

			<xsl:variable name="day" select="substring($datetime,1,2)"/>
			<xsl:variable name="month" select="substring($datetime,4,2)"/>
			<xsl:variable name="year" select="substring($datetime,7,4)"/>
			<xsl:variable name="hour" select="substring($datetime,12,2)"/>
			<xsl:variable name="minute" select="substring($datetime,15,2)"/>
		<input type="text" class="specialField" size="12" mask="DATE" maxlength="10" style="cursor:hand"  onkeydown="xFWeb.onKeyDownSubmit(this)"> 
				<xsl:attribute name="name"><xsl:value-of select="$namefield"/></xsl:attribute>
				<xsl:attribute name="id"><xsl:value-of select="$namefield"/></xsl:attribute>
				<xsl:attribute name="class"><xsl:value-of select="class"/></xsl:attribute>
				<xsl:if test="required='yes'">
					<xsl:attribute name="required"/>
				</xsl:if>
				<xsl:attribute name="validationexpression"><xsl:value-of disable-output-escaping="yes" select="validationexpression"/></xsl:attribute>
				<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
				<xsl:attribute name="nofocus"><xsl:value-of select="nofocus"/></xsl:attribute>
			<xsl:attribute name="title"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:choose>
				<xsl:when test="$day!=''">
					<xsl:attribute name="value"><xsl:value-of select="$day"/>/<xsl:value-of select="$month"/>/<xsl:value-of select="$year"/></xsl:attribute>
				</xsl:when>
				<xsl:otherwise>
					<xsl:attribute name="value"/>
				</xsl:otherwise>
			</xsl:choose>
	              <xsl:attribute name="onDblClick">return showCalendar('<xsl:value-of select="$namefield"/>', 'dd/mm/y');</xsl:attribute>
		</input>
              <img align="absmiddle" style="cursor: hand">
	              <xsl:attribute name="onclick">return showCalendar('<xsl:value-of select="$namefield"/>', 'dd/mm/y');</xsl:attribute>
				   <xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/button_calendarpop.gif')"/>		</xsl:attribute>
              </img>
		<xsl:if test="help">
			<xsl:text disable-output-escaping="yes"><![CDATA[
			<script language="Javascript">
				var Text]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = new Array();
				
				Text]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[[0]=["]]></xsl:text><xsl:value-of select="helpTitle"/><xsl:text disable-output-escaping="yes"><![CDATA[","]]></xsl:text><xsl:value-of select="help"/><xsl:text disable-output-escaping="yes"><![CDATA["];
			</script>
			]]></xsl:text><img style="cursor:hand" border="0" hspace="0" align="absMiddle" onmouseout="htm()">
				<xsl:attribute name="onMouseOver">stm(Text<xsl:value-of select="name"/>[0],Style[9])</xsl:attribute>
				<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/YellowInformation.gif')"/>		</xsl:attribute>
			</img>
		</xsl:if>
              
		<xsl:if test="required='yes' and not(displayRequired='no')">
			<img width="12" height="12">
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/> 		 </xsl:attribute>             <xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/icon_required.gif')"/>		</xsl:attribute>
				</img>
		</xsl:if>
              
	 </xsl:template>
</xsl:stylesheet>
