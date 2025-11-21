<?xml version="1.0" encoding="iso-8859-1"?> 
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
   <xsl:template match="/template.script">
      <xsl:text disable-output-escaping="yes"><![CDATA[
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/xFWebValidation1.0.js" ></script>
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/xFWebDisableBrowser.js" ></script>
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/MenuBar.js" ></script>
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/ToolBarButton.js" ></script>
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/xFWebInterface1.0.js" ></script>
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/Cookies.js" ></script>
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/Calendar.js" ></script>
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/lang/calendar-pt.js" ></script>
<script language="JavaScript" src="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/js/BitmapButtons.js" ></script>
<link rel="stylesheet" type="text/css" href="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/theme/Default/Css/xIntranetStyle.css" />
<link rel="stylesheet" type="text/css" href="]]></xsl:text><xsl:value-of select="contextPath"/><xsl:text disable-output-escaping="yes"><![CDATA[/core/theme/Default/Css/Calendar.css" />
      ]]></xsl:text>
	</xsl:template>
</xsl:stylesheet>