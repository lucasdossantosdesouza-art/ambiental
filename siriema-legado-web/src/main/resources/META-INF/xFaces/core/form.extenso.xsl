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
	<xsl:template match="/form.extenso">
		<xsl:variable name="namefield">
			<xsl:choose><xsl:when test="active='yes'"><xsl:value-of select="name"/>_on</xsl:when>
			<xsl:otherwise><xsl:value-of select="name"/></xsl:otherwise>
			</xsl:choose>
		</xsl:variable>
				 
		<input type="text">
			<xsl:attribute name="onkeyup">auxExtenso<xsl:value-of select="$namefield"/>(this);<xsl:if test="descriptionText='yes'">document.all['<xsl:value-of select="name"/>_TEXT'].value=this.value;</xsl:if><xsl:value-of select="onkeyup"/></xsl:attribute>
			<xsl:attribute name="name"><xsl:value-of select="$namefield"/></xsl:attribute>
			<xsl:attribute name="onclick"><xsl:value-of select="onclick"/></xsl:attribute>
			<xsl:attribute name="size"><xsl:value-of select="size"/></xsl:attribute>
			<xsl:attribute name="id"><xsl:value-of select="id"/></xsl:attribute>
			<xsl:attribute name="style"><xsl:value-of select="style"/></xsl:attribute>
			<xsl:attribute name="class"><xsl:value-of select="class"/></xsl:attribute>

			<xsl:if test="disabled='yes'">
				<xsl:attribute name="disabled"/>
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
		<xsl:if test="required='yes' and not(displayRequired='no')">
		<!--
		<a  class="helpLink"  href="?">
			<xsl:attribute name="onMouseOver">showHelpTip(event, '&lt;b&gt;Preenchimento Obrigatório&lt;/b&gt;. <xsl:value-of select="validationmsg"/>', true);return false;</xsl:attribute>			
			<xsl:attribute name="onMouseOut">return false;</xsl:attribute>						
			<xsl:attribute name="id">img<xsl:value-of select="$namefield"/></xsl:attribute>			
			-->
			<img src="../../core/theme/Default/Icons/icon_required.gif" width="12" height="12" alt="Preenchimento Obrigatório" border="0" hspace="2" align="absMiddle"/>
			<!--
			</a>
		-->
		</xsl:if>
		<xsl:if test="descriptionText='yes'">
			<input type="hidden" value="">
				<xsl:attribute name="name"><xsl:value-of select="name"/>_TEXT</xsl:attribute>
			</input>
		</xsl:if>		
		<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;<span id="divExtenso]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA["></span>
		
	<script>
		function auxExtenso]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[(obj) {
			var vr = obj.value;
			if (vr!=""){
				document.all['divExtenso]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA['].innerHTML = "<br>"+util.extenso(vr);
			}else{
			document.all['divExtenso]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA['].innerHTML = "";
			}
		}	
		
			]]></xsl:text>
					<xsl:if test="modelvalue!=''">
							<xsl:text disable-output-escaping="yes"><![CDATA[
								document.all['divExtenso]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA['].innerHTML = "<br>"+util.extenso("]]></xsl:text><xsl:value-of select="modelvalue"/><xsl:text disable-output-escaping="yes"><![CDATA[");
							]]></xsl:text>
					</xsl:if>
			<xsl:text disable-output-escaping="yes"><![CDATA[
	</script>
		
		]]></xsl:text>
		<!--
		<xsl:if test="example!=''">
			<img src="../../core/theme/Default/ModIcons/Help.gif" style="cursor:pointer" height="16" width="16">
				<xsl:attribute name="id">helpIMG<xsl:value-of select="$namefield"/></xsl:attribute>
			</img>
			<div class="hideHelp" style="top:0px;left:0px;">
				<xsl:attribute name="id">help<xsl:value-of select="$namefield"/></xsl:attribute>
				<xsl:value-of select="example"/>
				<xsl:attribute name="onmouseover">showHelp<xsl:value-of select="$namefield"/>()</xsl:attribute>
				<xsl:attribute name="onmouseout">hideHelp<xsl:value-of select="$namefield"/>()</xsl:attribute>
			</div>
			<xsl:text disable-output-escaping="yes"><![CDATA[
	
			<SCRIPT LANGUAGE="JavaScript">
			var obj]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[ = document.all["help]]></xsl:text><xsl:value-of 	select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA["];

			var objIMG]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[ = document.all["helpIMG]]></xsl:text><xsl:value-of 	select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA["];

			alert(]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[.y);

			obj]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[.style.left = objIMG]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[.y ; 
			obj]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[.style.top = objIMG]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[.x ; 


			function showHelp]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[() {
				obj]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[.className = "showHelp";
			}
			function hideHelp]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[() {
				obj]]></xsl:text><xsl:value-of select="$namefield"/><xsl:text disable-output-escaping="yes"><![CDATA[.className = "hideHelp";
			}
			
			</SCRIPT >
			]]></xsl:text>
		</xsl:if>
		-->
	</xsl:template>
</xsl:stylesheet>
