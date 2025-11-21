<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: DATE-TIME
 # DESCRIPTION: Este componente simula um campo de entrada de data e hora, formado por combo box.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:date="java.util.Date" xmlns:format="java.text.SimpleDateFormat" exclude-result-prefixes="date format" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/form.year">
			<xsl:variable name="datevalue">
				<xsl:choose>
					<xsl:when test="modelvalue"><xsl:value-of select="modelvalue"/></xsl:when>
					<xsl:otherwise><xsl:value-of select="value"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>

			<xsl:variable name="namefield">
				<xsl:choose><xsl:when test="active='yes'"><xsl:value-of select="name"/>_on</xsl:when>
				<xsl:otherwise><xsl:value-of select="name"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>	

			<xsl:variable name="downyear">
				<xsl:value-of select="downyear"/>
			</xsl:variable>	

						
			<xsl:variable name="upyear">
				<xsl:value-of select="upyear"/>
			</xsl:variable>	
			
			<xsl:variable name="datetime">
				<xsl:choose>
					<xsl:when test="$datevalue=''">
						  <xsl:variable name="pattern">yyyy</xsl:variable>
						  <xsl:variable name="SimpleDateFormat" select="format:new($pattern)" />
						  <xsl:variable name="Date" select="date:new()" />
						  <xsl:value-of select="format:format($SimpleDateFormat, $Date)" />
					</xsl:when>
					<xsl:otherwise>
						<xsl:value-of select="$datevalue"/>
					</xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<xsl:variable name="year" select="$datetime"/>
						
			<select>
					<xsl:attribute name="name"><xsl:value-of select="$namefield"/></xsl:attribute>
				<xsl:if test="required='yes'">
					<xsl:attribute name="required"/>
				</xsl:if>
				<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>				
				<xsl:attribute name="validationexpression"><xsl:value-of disable-output-escaping="yes" select="validationexpression"/></xsl:attribute>
				<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
				<xsl:if test="optiontitle">
					<option value=""><xsl:value-of select="optiontitle"/></option>
				</xsl:if>
				<xsl:call-template name="date.loop">
				<xsl:with-param name="i" select="number($year)-$downyear"/>
				<xsl:with-param name="count" select="number($year)+$upyear"/>
				<xsl:with-param name="selection" select="$year"/>
				</xsl:call-template>
			</select>
			<xsl:if test="required='yes' and not(displayRequired='no')">
				<img src="../../core/theme/Default/Icons/icon_required.gif" width="12" height="12" alt="Preenchimento Obrigatório"/>
		    </xsl:if>

	</xsl:template>
       <!--	************************************************************************************************************	-->
	<!--								       Processa Loop de Datas						-->
	<!--	************************************************************************************************************	-->
	<xsl:template name="date.loop">
	<xsl:param name="i"/>
	<xsl:param name="count"/>
	<xsl:param name="selection"/>
	<xsl:if test="$i &lt;= $count">
				<xsl:text disable-output-escaping="yes"><![CDATA[<option value="]]></xsl:text><xsl:choose><xsl:when test="$i &lt; 10 "><xsl:text disable-output-escaping="yes"><![CDATA[0]]></xsl:text><xsl:value-of select="$i"/></xsl:when><xsl:otherwise><xsl:value-of select="$i"/></xsl:otherwise></xsl:choose><xsl:text disable-output-escaping="yes"><![CDATA[" ]]></xsl:text>
					<xsl:if test="number($i)=number($selection)">
						<xsl:text disable-output-escaping="yes"><![CDATA[ selected ]]></xsl:text>
					</xsl:if>
					<xsl:text disable-output-escaping="yes"><![CDATA[> ]]></xsl:text>
					<xsl:choose>
						<xsl:when test="$i &lt; 10 ">
							<!--format-number-->
							<xsl:text disable-output-escaping="yes"><![CDATA[0]]></xsl:text>
							<xsl:value-of select="$i"/>
						</xsl:when>
						<xsl:otherwise>
							<xsl:value-of select="$i"/>
						</xsl:otherwise>
					</xsl:choose>
				<xsl:text disable-output-escaping="yes"><![CDATA[</option> ]]></xsl:text>
		</xsl:if>
		<xsl:if test="$i &lt;= $count">
			<xsl:call-template name="date.loop">
				<xsl:with-param name="i">
					<!-- Increment index-->
					<xsl:value-of select="$i + 1"/>
				</xsl:with-param>
				<xsl:with-param name="count">
					<xsl:value-of select="$count"/>
				</xsl:with-param>
				<xsl:with-param name="selection">
					<xsl:value-of select="$selection"/>
				</xsl:with-param>
			</xsl:call-template>
		</xsl:if>
	</xsl:template>
       <!--	************************************************************************************************************	-->
	<!--							       Função para replace de string						-->
	<!--	************************************************************************************************************	-->
	 <xsl:template name="replace-string">
	    <xsl:param name="text"/>
	    <xsl:param name="from"/>
	    <xsl:param name="to"/>
	    <xsl:choose>
	      <xsl:when test="contains($text, $from)">
		<xsl:variable name="before" select="substring-before($text, $from)"/>
		<xsl:variable name="after" select="substring-after($text, $from)"/>
		<xsl:variable name="prefix" select="concat($before, $to)"/>
		<xsl:value-of select="$before"/>
		<xsl:value-of select="$to"/>
	        <xsl:call-template name="replace-string">
		  <xsl:with-param name="text" select="$after"/>
		  <xsl:with-param name="from" select="$from"/>
		  <xsl:with-param name="to" select="$to"/>
		</xsl:call-template>
	      </xsl:when>
	      <xsl:otherwise>
	        <xsl:value-of select="$text"/>
	      </xsl:otherwise>
	    </xsl:choose>
	 </xsl:template>
</xsl:stylesheet>
