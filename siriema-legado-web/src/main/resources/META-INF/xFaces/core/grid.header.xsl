<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: LAYOUT.HEADER
 # DESCRIPTION: Cabeçalho padrão da aplicação.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/grid.header">

		<xsl:variable name="auxName">
		<xsl:value-of select="concat(translate(column,' ,', ''),search)"/>
		</xsl:variable>
	
	
	<table class="tblHeader" cellpadding="0" cellspacing="0" onmouseout="status='';return true">
		<xsl:if test="search!='' and column!=''">
			<xsl:attribute name="onclick">xFWebSearch.SortBy('<xsl:value-of select="search"/>','<xsl:value-of select="column"/>');</xsl:attribute>
			<xsl:attribute name="onmouseover">status='Ordenar por: <xsl:value-of select="caption"/>';return true;</xsl:attribute>
			<xsl:attribute name="style">cursor:pointer</xsl:attribute>
		</xsl:if>
		<tbody>
			<tr>
			<xsl:choose>
				<xsl:when test="icon">
				<td style="padding-left: 0px"  nowrap="nowrap"><img border="0">
							<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/',icon)"/></xsl:attribute>
						</img></td>
				</xsl:when>
				<xsl:otherwise>
					<td nowrap="nowrap">
							<xsl:value-of select="caption" disable-output-escaping="yes"/><xsl:text disable-output-escaping="yes"><![CDATA[ &nbsp;&nbsp;]]></xsl:text>
							<img 	style="visibility: 	hidden;" width="12" height="7" border="0">
								<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/pix.gif')"/></xsl:attribute>
								<xsl:attribute name="id">imgTblHeader<xsl:value-of select="$auxName"/></xsl:attribute>
						</img>
					</td>
				</xsl:otherwise>				
			</xsl:choose>
			</tr>
		</tbody>
	</table>

             <xsl:text disable-output-escaping="yes">
                      <![CDATA[
		<script language="JavaScript">
			var objHeaderTmp = document.getElementById("imgTblHeader]]></xsl:text><xsl:value-of select="$auxName"/><xsl:text disable-output-escaping="yes"><![CDATA["); 
			var sortByTmp  = xFWebSearch.getSortBy(']]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[');

			if (sortByTmp!=null) {

			sortByTmp = util.replace(sortByTmp," asc","");
			sortByTmp = util.replace(sortByTmp," desc","");			

			var sortByTmpColumn  = ']]></xsl:text><xsl:value-of select="column"/><xsl:text disable-output-escaping="yes"><![CDATA[';
			
			sortByTmpColumn = util.replace(sortByTmpColumn," asc","");
			sortByTmpColumn = util.replace(sortByTmpColumn," desc","");			

				if (sortByTmp == sortByTmpColumn) {
				
					if (xFWebSearch.getTypeSort(']]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[') == 'asc') {
						xFWebSearch.activeImgSort(objHeaderTmp,'asc');
					}else{
						xFWebSearch.activeImgSort(objHeaderTmp,'desc');				
					}
				}
			}
		</script>
	]]>
                  </xsl:text>
	</xsl:template>
</xsl:stylesheet>
