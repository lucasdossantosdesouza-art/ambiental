<?xml version="1.0" encoding="iso-8859-1"?> 
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/template.head">
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<meta http-equiv="Pragma" content="no-cache"/>	
		<meta http-equiv="Cache-Control" content="no-cache, no-store, must-revalidate" />
		<meta http-equiv="Expires" content="0" />		
		<xsl:text disable-output-escaping="yes"><![CDATA[		
<script type="text/javascript" src="https://ajax.googleapis.com/ajax/libs/jquery/1.7.1/jquery.min.js"></script>
<script type="text/javascript">jQuery = $.noConflict();</script>		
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
      ]]>
      
      </xsl:text>
	</xsl:template>
</xsl:stylesheet>
