<?xml version="1.0" encoding="iso-8859-1"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/menu.submit">
		<table cellspacing="0" cellpadding="0" border="0" style="height:100%">		
			<tr>
	    	    <td height="100%" class="toolBarButton">
					<xsl:attribute name="onclick">fTmpSubmit<xsl:value-of select="name"/>()</xsl:attribute>
	    	    <xsl:attribute name="id"><xsl:value-of select="name"/></xsl:attribute><xsl:attribute name="title"><xsl:value-of select="description"/></xsl:attribute>
			<xsl:choose>
				<xsl:when test="icon!=''"><img align="absMiddle">
					<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/',icon)"/></xsl:attribute></img>			<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
				</xsl:when>
			</xsl:choose>
			<xsl:value-of select="caption"/>
				</td>
			</tr>
		</table>
		<input type="hidden">
		<xsl:attribute name="name">btnTmpSubmit<xsl:value-of select="name"/></xsl:attribute>
		<xsl:attribute name="id">btnTmpSubmit<xsl:value-of select="name"/></xsl:attribute>
		</input>
		<input type="submit" align="left" value="" name="tmpSubmitOculto" style="border:0;background:transparent;width:0px;height:0px;position:absolute;left:-10px;top:-10px;display:none;"></input>
		<xsl:text disable-output-escaping="yes"><![CDATA[		
		<script language="JavaScript">
		var ]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = document.getElementById("]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["); createButton(]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[); ]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[.setEnabled(true);

		var btnTmpSubmitState]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = true;
		function fTmpSubmit]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[(){
			try {
				if (btnTmpSubmitState]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[){
					var frm = document.getElementById('btnTmpSubmit]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[').form;
					if (Validation.isValid(frm)) {
						]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[.setEnabled(false);	
						btnTmpSubmitState]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = false;
						frm.submit();
					}
				}
			}catch(ex){}
		}
		</script>]]>
		</xsl:text>
	</xsl:template>
</xsl:stylesheet>
