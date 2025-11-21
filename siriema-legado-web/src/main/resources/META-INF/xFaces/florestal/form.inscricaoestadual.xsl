<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: TEXT
 # DESCRIPTION: Este componente simula o input texto do formulário html.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
 ############################### ATRIBUTOS ###############################
 # displayRequired(yes/no): define se vai ser exibido o icone de obrigatoriedade.
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/form.inscricaoestadual">
		<xsl:variable name="namefield">
			<xsl:choose><xsl:when test="active='yes'"><xsl:value-of select="name"/>_on</xsl:when>
			<xsl:otherwise><xsl:value-of select="name"/></xsl:otherwise>
			</xsl:choose>
		</xsl:variable><input type="text">
			<xsl:attribute name="onkeyup"><xsl:if test="descriptionText='yes'">document.all['<xsl:value-of select="name"/>_TEXT'].value=this.value;</xsl:if>
			<xsl:value-of select="onkeyup"/></xsl:attribute>
			<xsl:attribute name="onkeypress"><xsl:value-of select="onkeypress"/></xsl:attribute>
			<xsl:attribute name="name"><xsl:value-of select="$namefield"/></xsl:attribute>
			<xsl:attribute name="onclick"><xsl:value-of select="onclick"/></xsl:attribute>
			<xsl:attribute name="onblur"><xsl:value-of select="onblur"/></xsl:attribute>
			<xsl:attribute name="nofocus"><xsl:value-of select="nofocus"/></xsl:attribute>
			<xsl:attribute name="size"><xsl:value-of select="size"/></xsl:attribute>
			<xsl:attribute name="id"><xsl:value-of select="id"/></xsl:attribute>
			<xsl:attribute name="style"><xsl:value-of select="style"/><xsl:if test="toUpperCase='yes'">text-transform:uppercase</xsl:if></xsl:attribute>
			<xsl:attribute name="class"><xsl:value-of select="class"/></xsl:attribute>
			<xsl:if test="disabled='yes'">
				<xsl:attribute name="disabled"/>
			</xsl:if>
			<xsl:if test="readonly='yes'">
				<xsl:attribute name="readonly"/>
			</xsl:if>
			<xsl:if test="toUpperCase='yes'">
				<xsl:attribute name="toUpperCase"/>
			</xsl:if>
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
					<xsl:attribute name="value"><xsl:value-of select="modelvalue"/></xsl:attribute>
				</xsl:when>
				<xsl:otherwise>
					<xsl:attribute name="value"><xsl:value-of select="value"/></xsl:attribute>
				</xsl:otherwise>
			</xsl:choose>
		</input>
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
		<xsl:if test="required='yes' and not(displayRequired='no')"><img  width="12" height="12" border="0" hspace="2" align="absMiddle">
				<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/icon_required.gif')"/></xsl:attribute>
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>		
		</img></xsl:if>
		<xsl:if test="descriptionText='yes'">
			<input type="hidden" value="">
				<xsl:attribute name="name"><xsl:value-of select="name"/>_TEXT</xsl:attribute>
			</input>
		</xsl:if>		
		<xsl:text disable-output-escaping="yes"><![CDATA[
		<script language="Javascript">
			document.getElementById(']]></xsl:text><xsl:value-of select="id_uf"/><xsl:text disable-output-escaping="yes"><![CDATA[').onchange= function(){
				formataIE(']]></xsl:text><xsl:value-of select="id"/><xsl:text disable-output-escaping="yes"><![CDATA[',']]></xsl:text><xsl:value-of select="id_uf"/><xsl:text disable-output-escaping="yes"><![CDATA[');		
			}
		</script>
		]]></xsl:text>
	</xsl:template>
</xsl:stylesheet>
