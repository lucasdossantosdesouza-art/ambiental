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
	<xsl:template match="/form.time">
			<xsl:variable name="datevalue">
				<xsl:choose>
					<xsl:when test="modelvalue"><xsl:value-of select="modelvalue"/></xsl:when>
					<xsl:otherwise><xsl:value-of select="value"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<xsl:variable name="name">
				<xsl:choose><xsl:when test="active='yes'"><xsl:value-of select="name"/>_on</xsl:when>
				<xsl:otherwise><xsl:value-of select="name"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>			
			<xsl:variable name="datetime">
				<xsl:choose>
					<xsl:when test="$datevalue='now'">
						  <xsl:variable name="pattern">dd/MM/yyyy HH:mm</xsl:variable>
						  <xsl:variable name="SimpleDateFormat" select="format:new($pattern)" />
						  <xsl:variable name="Date" select="date:new()" />
						  <xsl:value-of select="format:format($SimpleDateFormat, $Date)" />
					</xsl:when>
					<xsl:otherwise>
						<xsl:value-of select="$datevalue"/>
					</xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<!--
			<xsl:value-of select="$datevalue"></xsl:value-of>
			-->
			<xsl:variable name="day" select="substring($datetime,1,2)"/>
			<xsl:variable name="month" select="substring($datetime,4,2)"/>
			<xsl:variable name="year" select="substring($datetime,7,4)"/>
			<xsl:variable name="hour" select="substring($datetime,12,2)"/>
			<xsl:variable name="minute" select="substring($datetime,15,2)"/>



			<xsl:text disable-output-escaping="yes"><![CDATA[
				<script language="JavaScript">
					function onChange]]></xsl:text><xsl:value-of select="$name"/><xsl:text disable-output-escaping="yes"><![CDATA[() {
						var hiddenDate = document.all["]]></xsl:text><xsl:value-of select="$name"/><xsl:text disable-output-escaping="yes"><![CDATA["];
						var Hour = document.all["Hour.]]></xsl:text><xsl:value-of select="$name"/><xsl:text disable-output-escaping="yes"><![CDATA[_tmp"];
						var Minute = document.all["Minute.]]></xsl:text><xsl:value-of select="$name"/><xsl:text disable-output-escaping="yes"><![CDATA[_tmp"];
						if( (Hour[Hour.selectedIndex].value== "") && (Minute[Minute.selectedIndex].value == "")){
          						hiddenDate.value =   "";
          				}else{
          						 hiddenDate.value =   Hour[Hour.selectedIndex].value+":"+Minute[Minute.selectedIndex].value;
          					}
					}
				</script>
			]]></xsl:text>
			
		
			<xsl:text disable-output-escaping="yes"><![CDATA[<select class="]]></xsl:text><xsl:value-of select="class"/><xsl:text disable-output-escaping="yes"><![CDATA[" onchange="onChange]]></xsl:text><xsl:value-of select="$name"/><xsl:text disable-output-escaping="yes"><![CDATA[()" name="Hour.]]></xsl:text><xsl:value-of select="$name"/><xsl:text disable-output-escaping="yes"><![CDATA[_tmp">]]></xsl:text>
				<xsl:text disable-output-escaping="yes"><![CDATA[<option value=""></option> ]]></xsl:text>
				<xsl:call-template name="date.loop">
				<xsl:with-param name="i">0</xsl:with-param>
				<xsl:with-param name="count">23</xsl:with-param>
				<xsl:with-param name="selection" select="$hour"/>
				</xsl:call-template>
			<xsl:text disable-output-escaping="yes"><![CDATA[</select>]]></xsl:text>

                                    <xsl:text disable-output-escaping="yes"><![CDATA[:]]></xsl:text>

			<xsl:text disable-output-escaping="yes"><![CDATA[<select class="]]></xsl:text><xsl:value-of select="class"/><xsl:text disable-output-escaping="yes"><![CDATA[" onchange="onChange]]></xsl:text><xsl:value-of select="$name"/><xsl:text disable-output-escaping="yes"><![CDATA[()" name="Minute.]]></xsl:text><xsl:value-of select="$name"/><xsl:text disable-output-escaping="yes"><![CDATA[_tmp">]]></xsl:text>
				<xsl:text disable-output-escaping="yes"><![CDATA[<option value=""></option> ]]></xsl:text>
				<xsl:call-template name="date.loop">
				<xsl:with-param name="i">0</xsl:with-param>
				<xsl:with-param name="count">59</xsl:with-param>
				<xsl:with-param name="selection" select="$minute"/>
				</xsl:call-template>
			<xsl:text disable-output-escaping="yes"><![CDATA[</select>]]></xsl:text>
		  	<xsl:text disable-output-escaping="yes"><![CDATA[horas ]]></xsl:text>		  			  	
             
            <xsl:if test="required='yes'">
				<img src="../../core/theme/Default/Icons/icon_required.gif" width="12" height="12">
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>						
				</img>
		    </xsl:if>
              

		<input type="hidden" mask="TIME">
				<xsl:attribute name="name"><xsl:value-of select="$name"/></xsl:attribute>
				<xsl:if test="required='yes'">
					<xsl:attribute name="required"/>
				</xsl:if>
				<xsl:attribute name="validationexpression"><xsl:value-of disable-output-escaping="yes" select="validationexpression"/></xsl:attribute>
				<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
				<xsl:attribute name="value"><xsl:value-of select="$datetime"/></xsl:attribute>
		       </input>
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
</xsl:stylesheet>
