<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: SELECTRECORDS
 # DESCRIPTION: Este componente é composto pelos eventos de paginação das listagens,
				 permite a mudança de registro por pagina, mover para a proxima, anterior,
				 ultima e primeira página dos registros.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="xml" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/layout.selectrecords">
		<select id="cmbQuantidadeRegistros" class="box1">
		<xsl:attribute name="id">cmbQuantidadeRegistros<xsl:value-of select="search"/></xsl:attribute>
		<xsl:attribute name="onchange">JSGCSearch.RecordPage('<xsl:value-of select="search"/>',this[this.selectedIndex].value)</xsl:attribute>
                                <option value="10"  selected="">10</option>
                                <option value="20">20</option>
                                <option value="30">30</option>
                                <option value="50">50</option>
                                <option value="100">100</option>
                                <option value="250">200</option>
                              </select>
             <xsl:text disable-output-escaping="yes">
                      <![CDATA[
		<script language="JavaScript">
			var objCmb = document.all["cmbQuantidadeRegistros]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA["];
			valorAtual = request.QueryString("]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[.in_qtd_registros");
			for (var i=0;i<objCmb.length;i++) {
				if (objCmb[i].value == valorAtual) {
					objCmb[i].selected = true;
					break;
				}
			}
		</script>
	]]>
                  </xsl:text>
</xsl:template>
</xsl:stylesheet>
