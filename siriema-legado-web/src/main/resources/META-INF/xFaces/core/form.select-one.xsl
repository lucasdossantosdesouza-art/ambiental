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
	<xsl:template match="/form.select-one">
			<xsl:variable name="namefield">
				<xsl:choose><xsl:when test="active='yes'"><xsl:value-of select="name"/>_on</xsl:when>
				<xsl:otherwise><xsl:value-of select="name"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<xsl:variable name="v_id">
				<xsl:choose>
					<xsl:when test="id"><xsl:value-of select="id"/></xsl:when>
					<xsl:otherwise><xsl:value-of select="$namefield"/></xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<xsl:variable name="v_modelvalue">
				<xsl:choose>
					<xsl:when test="modelvalue">
						<xsl:value-of select="modelvalue"/>
					</xsl:when>
					<xsl:otherwise>
						<xsl:value-of select="value"/>
					</xsl:otherwise>
				</xsl:choose>
			</xsl:variable>			
<select>
			<xsl:attribute name="name"><xsl:value-of select="$namefield"/></xsl:attribute>			
			
			<xsl:if test="required='yes'">
				<xsl:attribute name="required"/>
			</xsl:if>
			<xsl:if test="size">
				<xsl:attribute name="style">width:<xsl:value-of select="size*10"/>px</xsl:attribute>
			</xsl:if>
			<xsl:attribute name="id"><xsl:value-of select="$v_id"/></xsl:attribute>
			<xsl:attribute name="onchange">
			<xsl:if test="descriptionText='yes'">document.all['<xsl:value-of select="name"/>_TEXT'].value=this[this.selectedIndex].text;</xsl:if><xsl:value-of select="onchange"/></xsl:attribute>
			<xsl:attribute name="class"><xsl:value-of select="class"/></xsl:attribute>
			<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>
			<xsl:attribute name="validationexpression"><xsl:value-of select="validationexpression"/></xsl:attribute>
			<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:attribute name="title"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:attribute name="style"><xsl:value-of select="style"/><xsl:if test="toUpperCase='yes'">text-transform:uppercase</xsl:if></xsl:attribute>
			<xsl:if test="optiontitle">
				<option value=""><xsl:value-of select="optiontitle"/></option>
			</xsl:if>
			<xsl:for-each select="attributes/attribute">
				<option>
					<xsl:attribute name="value"><xsl:value-of select="value"/></xsl:attribute>
					<xsl:if test="$v_modelvalue=value"><xsl:attribute name="selected"></xsl:attribute></xsl:if>
					<xsl:value-of select="text"/>
				</option>
			</xsl:for-each>
		</select>
		
		<xsl:if test="descriptionText='yes'">
			<input type="hidden" value="">
				<xsl:attribute name="name"><xsl:value-of select="name"/>_TEXT</xsl:attribute>
			</input>
		</xsl:if>


		<xsl:if test="displaySearch='yes'">
							<xsl:variable name="width">
								<xsl:choose>
									<xsl:when test="width and width!=''"></xsl:when>
									<xsl:otherwise>550</xsl:otherwise>
								</xsl:choose>
							</xsl:variable>
							<xsl:variable name="height">
								<xsl:choose>
									<xsl:when test="height and height!=''"></xsl:when>
									<xsl:otherwise>300</xsl:otherwise>
								</xsl:choose>
							</xsl:variable>

			<xsl:text disable-output-escaping="yes"><![CDATA[
              <img src="]]></xsl:text><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/button_popuptree.gif')"/><xsl:text disable-output-escaping="yes"><![CDATA[" align="absmiddle" style="cursor: hand" alt="Abrir janela de manutenção de dados ..." onclick="clickWinDefaultObject]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[()">
			<script language="Javascript">
				function clickWinDefaultObject]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[() {
						xFWeb.openWindow(]]></xsl:text><xsl:value-of select="$width"/><xsl:text disable-output-escaping="yes"><![CDATA[,]]></xsl:text><xsl:value-of select="$height"/><xsl:text disable-output-escaping="yes"><![CDATA[,']]></xsl:text><xsl:value-of select="pageDefault"/><xsl:text disable-output-escaping="yes"><![CDATA[?field=]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[&title=]]></xsl:text><xsl:value-of select="title"/><xsl:text disable-output-escaping="yes"><![CDATA[');
						}
			</script>
			
			]]></xsl:text>
		</xsl:if>
		<xsl:if test="help">
			<xsl:text disable-output-escaping="yes"><![CDATA[
			<script language="Javascript">
				var Text]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[ = new Array();
				
				Text]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[[0]=["]]></xsl:text><xsl:value-of select="helpTitle"/><xsl:text disable-output-escaping="yes"><![CDATA[","]]></xsl:text><xsl:value-of select="help"/><xsl:text disable-output-escaping="yes"><![CDATA["];
			</script>
			]]></xsl:text><img style="cursor:pointer" border="0" hspace="0" align="absMiddle" onmouseout="htm()">
				<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/YellowInformation.gif')"/></xsl:attribute>
				<xsl:attribute name="onMouseOver">stm(Text<xsl:value-of select="$namefield"/>[0],Style[9])</xsl:attribute>
			</img>
		</xsl:if>
		<xsl:if test="required='yes' and not(displayRequired='no')">
				<img width="12" height="12" border="0" hspace="2" align="absMiddle">
					<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/icon_required.gif')"/></xsl:attribute>
					<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>								
		</img></xsl:if>
	</xsl:template>
</xsl:stylesheet>