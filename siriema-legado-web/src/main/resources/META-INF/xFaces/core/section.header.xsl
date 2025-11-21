<?xml version="1.0" encoding="iso-8859-1"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/section.header">

		<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td>
					<table class="tabDataActive" align="left" border="0" cellpadding="0" cellspacing="0">
						<tr>
							<td width="16"><img><xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Tabs/tab_on_left.gif')"/></xsl:attribute></img></td>
							<td align="center"><xsl:attribute name="background"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Tabs/tab_on_middle.gif')"/></xsl:attribute><xsl:value-of select="title"/></td>
							<td width="16"><img><xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Tabs/tab_on_right.gif')"/></xsl:attribute></img></td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<table width="100%" class="tabrunner" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td height="4"><xsl:attribute name="background"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Tabs/tabrunner.gif')"/></xsl:attribute></td>
			</tr>
		</table>
		<table width="100%" class="tabshadow" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td height="4"><xsl:attribute name="background"><xsl:value-of select="concat(contextPath,'/core/theme/Default/dg_bottom_shadow.gif')"/></xsl:attribute></td>
			</tr>
		</table>

	</xsl:template>
</xsl:stylesheet>
