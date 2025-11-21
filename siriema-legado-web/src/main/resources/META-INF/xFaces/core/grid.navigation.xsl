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
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/grid.navigation">

                  <table width="10%" border="0" cellspacing="0" cellpadding="0" height="1">
                    <tr> 
                      <td width="1%">
                      <xsl:attribute name="id">btnbegin<xsl:value-of select="search"/></xsl:attribute>
					  <xsl:attribute name="onclick">xFWebSearch.FirstPage('<xsl:value-of select="search"/>')</xsl:attribute>
					  <img width="16" height="16">
					  	<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/ico_nav_begin.gif')"/></xsl:attribute>
					  </img></td>
                      <td width="1%">
                      <xsl:attribute name="id">btnback<xsl:value-of select="search"/></xsl:attribute>
					  <xsl:attribute name="onclick">xFWebSearch.PreviousPage('<xsl:value-of select="search"/>')</xsl:attribute>
					  <img width="16" height="16">
					  	<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/ico_nav_back.gif')"/></xsl:attribute>
					  </img>
					  </td>
                      <td width="1%">
                      
		<select class="gridCombo">
		<xsl:attribute name="name">cmbQuantidadeRegistros<xsl:value-of select="search"/></xsl:attribute>
		<xsl:attribute name="id">cmbQuantidadeRegistros<xsl:value-of select="search"/></xsl:attribute>
		<xsl:attribute name="onchange">xFWebSearch.RecordPage('<xsl:value-of select="search"/>',this[this.selectedIndex].value)</xsl:attribute>
                                <option value="10" selected="">10</option>
                                <option value="20">20</option>
                                <option value="30">30</option>
                                <option value="50">50</option>
                                <option value="100">100</option>
                              </select>
             <xsl:text disable-output-escaping="yes">
                      <![CDATA[
		<script language="JavaScript">
			var objCmb = document.getElementById("cmbQuantidadeRegistros]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[");
			valorAtual = request.QueryString("]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[.page_size");
			for (var i = 0; i < objCmb.length; i++) {
				if (objCmb[i].value == valorAtual) {
					objCmb[i].selected = true;
					break;
				}
			}
		</script>
	]]>
                  </xsl:text>
                      
                      </td>
                      <td width="1%">
                      <xsl:attribute name="id">btnnext<xsl:value-of select="search"/></xsl:attribute>
					  <xsl:attribute name="onclick">xFWebSearch.NextPage('<xsl:value-of select="search"/>')</xsl:attribute>
					  <img width="16" height="16">
						<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/ico_nav_next.gif')"/></xsl:attribute>				
					  </img></td>
                      <td width="1%">
                      <xsl:attribute name="id">btnend<xsl:value-of select="search"/></xsl:attribute>
					  <xsl:attribute name="onclick">xFWebSearch.LastPage('<xsl:value-of select="search"/>')</xsl:attribute>
					  <img width="16" height="16">
						<xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/ico_nav_end.gif')"/></xsl:attribute>				
					  </img></td>
                    </tr>
                  </table>
             <xsl:text disable-output-escaping="yes">
                      <![CDATA[
				<script>
					var searchTmp = "]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[";

					var btnBegin = document.getElementById("btnbegin]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[");	
					createButton(btnBegin);	
					if (xFWebSearch.testFirstPage(searchTmp)) {
						btnBegin.setEnabled(true);
					}else{
						btnBegin.setEnabled(false);
					}
		
					var btnNext = document.getElementById("btnnext]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA["); 
					createButton(btnNext); 
					if (xFWebSearch.testNextPage(searchTmp)) {
						btnNext.setEnabled(true);
					}else{
						btnNext.setEnabled(false);
					}

					var btnBack = document.getElementById("btnback]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[");	
					createButton(btnBack);	
					if (xFWebSearch.testPreviousPage(searchTmp)) {
						btnBack.setEnabled(true);
					}else{
						btnBack.setEnabled(false);
					}
		
					var btnEnd = document.getElementById("btnend]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[");	
					createButton(btnEnd);	
					if (xFWebSearch.testLastPage(searchTmp)) {
						btnEnd.setEnabled(true);
					}else{
						btnEnd.setEnabled(false);
					}

				</script>
	]]>
                  </xsl:text>
</xsl:template>
</xsl:stylesheet>
