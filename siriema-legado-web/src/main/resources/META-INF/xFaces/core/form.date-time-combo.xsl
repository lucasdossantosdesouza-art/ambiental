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
	<xsl:template match="/form.date-time-combo">
			<xsl:variable name="datevalue">
				<xsl:choose>
					<xsl:when test="modelvalue"><xsl:value-of select="modelvalue"/></xsl:when>
					<xsl:otherwise><xsl:value-of select="value"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<xsl:variable name="datetime">
				<xsl:choose>
					<xsl:when test="$datevalue=''">
						  <xsl:variable name="pattern">dd/MM/yyyy hh:mm</xsl:variable>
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

			<xsl:variable name="tmpNameFunction">
				<xsl:value-of select="translate(name,'.@', '__')"/>
			</xsl:variable>
			<xsl:text disable-output-escaping="yes"><![CDATA[
				<script language="JavaScript">
					function onChange]]></xsl:text><xsl:value-of select="$tmpNameFunction"/><xsl:text disable-output-escaping="yes"><![CDATA[() {
						var hiddenDate = document.all["]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[_on"];
						var Day = document.all["Day.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["];
						var Month = document.all["Month.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["];
						var Year = document.all["Year.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["];
						var Hour = document.all["Hour.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["];
						var Minute = document.all["Minute.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["];
						hiddenDate.value = Day[Day.selectedIndex].value+"/"+Month[Month.selectedIndex].value+"/"+Year[Year.selectedIndex].value+" "+Hour[Hour.selectedIndex].value+":"+Minute[Minute.selectedIndex].value;
					}
				</script>
			]]></xsl:text>

			<xsl:text disable-output-escaping="yes"><![CDATA[<select onchange="onChange]]></xsl:text><xsl:value-of select="$tmpNameFunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()" name="Day.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[">]]></xsl:text>
				<xsl:call-template name="date.loop">
				<xsl:with-param name="i">1</xsl:with-param>
				<xsl:with-param name="count">31</xsl:with-param>
				<xsl:with-param name="selection" select="$day"/>
				</xsl:call-template>
			<xsl:text disable-output-escaping="yes"><![CDATA[</select>]]></xsl:text>

			<xsl:text disable-output-escaping="yes"><![CDATA[<select onchange="onChange]]></xsl:text><xsl:value-of select="$tmpNameFunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()" name="Month.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[">]]></xsl:text>
				<xsl:call-template name="month.loop">
				<xsl:with-param name="i">1</xsl:with-param>
				<xsl:with-param name="count">12</xsl:with-param>
				<xsl:with-param name="selection" select="$month"/>
				</xsl:call-template>
			<xsl:text disable-output-escaping="yes"><![CDATA[</select>]]></xsl:text>
			<xsl:text disable-output-escaping="yes"><![CDATA[<select onchange="onChange]]></xsl:text><xsl:value-of select="$tmpNameFunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()" name="Year.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[">]]></xsl:text>
				<xsl:call-template name="date.loop">
				<xsl:with-param name="i" select="number($year)-100"/>
				<xsl:with-param name="count" select="number($year)+2"/>
				<xsl:with-param name="selection" select="$year"/>
				</xsl:call-template>
			<xsl:text disable-output-escaping="yes"><![CDATA[</select>]]></xsl:text>

	               <xsl:text disable-output-escaping="yes"><![CDATA[às ]]></xsl:text>

			<xsl:text disable-output-escaping="yes"><![CDATA[<select onchange="onChange]]></xsl:text><xsl:value-of select="$tmpNameFunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()" name="Hour.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[">]]></xsl:text>
				<xsl:call-template name="date.loop">
				<xsl:with-param name="i">1</xsl:with-param>
				<xsl:with-param name="count">23</xsl:with-param>
				<xsl:with-param name="selection" select="$hour"/>
				</xsl:call-template>
			<xsl:text disable-output-escaping="yes"><![CDATA[</select>]]></xsl:text>

                                    <xsl:text disable-output-escaping="yes"><![CDATA[:]]></xsl:text>

			<xsl:text disable-output-escaping="yes"><![CDATA[<select onchange="onChange]]></xsl:text><xsl:value-of select="$tmpNameFunction"/><xsl:text disable-output-escaping="yes"><![CDATA[()" name="Minute.]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[">]]></xsl:text>
				<xsl:call-template name="date.loop">
				<xsl:with-param name="i">1</xsl:with-param>
				<xsl:with-param name="count">60</xsl:with-param>
				<xsl:with-param name="selection" select="$minute"/>
				</xsl:call-template>
			<xsl:text disable-output-escaping="yes"><![CDATA[</select>]]></xsl:text>
		  	<xsl:text disable-output-escaping="yes"><![CDATA[horas ]]></xsl:text>

		<input type="hidden">
				<xsl:if test="active='yes'">
					<xsl:attribute name="name"><xsl:value-of select="name"/>_on</xsl:attribute>
				</xsl:if>
				<xsl:if test="active='no'">
					<xsl:attribute name="name"><xsl:value-of select="name"/></xsl:attribute>
				</xsl:if>
				<!--
				<xsl:attribute name="id"><xsl:value-of select="id"/></xsl:attribute>
				-->
				<xsl:if test="required='yes'">
					<xsl:attribute name="required"/>
				</xsl:if>
				<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>
				<xsl:attribute name="validationexpression"><xsl:value-of disable-output-escaping="yes" select="validationexpression"/></xsl:attribute>
				<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
				<xsl:attribute name="value"><xsl:value-of select="$datetime"/></xsl:attribute>
		       </input>
		       <xsl:if test="required='yes'">
				<img src="../../core/theme/Default/Icons/icon_required.gif" width="12" height="12">
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>						
				</img>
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
	<!--							       Processa Loop de Mês da Data						-->
	<!--	************************************************************************************************************	-->
	<xsl:template name="month.loop">
	<xsl:param name="i"/>
	<xsl:param name="count"/>
	<xsl:param name="selection"/>
	<xsl:if test="$i &lt;= $count">
				<xsl:text disable-output-escaping="yes"><![CDATA[<option value="]]></xsl:text><xsl:choose><xsl:when test="$i &lt; 10 "><xsl:text disable-output-escaping="yes"><![CDATA[0]]></xsl:text><xsl:value-of select="$i"/></xsl:when><xsl:otherwise><xsl:value-of select="$i"/></xsl:otherwise></xsl:choose><xsl:text disable-output-escaping="yes"><![CDATA[" ]]></xsl:text>
					<xsl:if test="number($i)=number($selection)">
						<xsl:text disable-output-escaping="yes"><![CDATA[selected ]]></xsl:text>
					</xsl:if>
					<xsl:text disable-output-escaping="yes"><![CDATA[> ]]></xsl:text>
					<xsl:choose>
						<xsl:when test="$i = 1 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Janeiro]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 2 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Fevereiro]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 3 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Março]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 4 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Abril]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 5 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Maio]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 6 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Junho]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 7 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Julho]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 8 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Agosto]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 9 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Setembro]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 10 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Outubro]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 11 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Novembro]]></xsl:text>
						</xsl:when>
						<xsl:when test="$i = 12 ">
							<xsl:text disable-output-escaping="yes"><![CDATA[Dezembro]]></xsl:text>
						</xsl:when>
					</xsl:choose>
				<xsl:text disable-output-escaping="yes"><![CDATA[</option> ]]></xsl:text>
		</xsl:if>
		<xsl:if test="$i &lt;= $count">
			<xsl:call-template name="month.loop">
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
