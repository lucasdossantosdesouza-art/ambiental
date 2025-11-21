<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: SELECTRECORDS
 # DESCRIPTION: Este componente é composto pelos eventos de paginação das listagens,
				 permite a mudança de registro por pagina, mover para a proxima, anterior,
				 ultima e primeira página dos registros.
 # DATE: 08/07/2003
 # UPDATE: 15/03/2010
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # AUTHOR (ALTERAÇÃO): Daniel Pires Martins
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/grid.pagination">
	<table width="100%" height="1" border="0" cellspacing="0" cellpadding="0" style="border-top:1px gray solid">
	  <tr>
		<td>
		  <table id="toolbar" cellspacing="0" width="100%" border="0">
			<tr>
			  <td align="center">
				<table cellspacing="0" width="100%">
				  <tr>
					<td width="100%">
					  <table width="10%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
						  <td width="14%" nowrap=""><xsl:text disable-output-escaping="yes"><![CDATA[Total&nbsp;de&nbsp;]]></xsl:text></td>
						  <td width="0%" nowrap="" class="textBold"><xsl:value-of select="recordcount"/>
						  <input type="hidden"><xsl:attribute name="value"><xsl:value-of select="recordcount"/></xsl:attribute><xsl:attribute name="name"><xsl:value-of select="concat(search,'_RECORDCOUNT')"/></xsl:attribute><xsl:attribute name="id"><xsl:value-of select="concat(search,'_RECORDCOUNT')"/></xsl:attribute></input></td>
						  <td width="55%" nowrap=""><xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text><xsl:value-of select="concat(' ',caption)"/><xsl:text disable-output-escaping="yes"><![CDATA[.&nbsp;Exibindo&nbsp;p&aacute;gina&nbsp;]]></xsl:text></td>
						  <td width="2%" nowrap="" class="textBold"><xsl:value-of select="page"/>
						  <input type="hidden" ><xsl:attribute name="value"><xsl:value-of select="page"/></xsl:attribute><xsl:attribute name="name"><xsl:value-of select="concat(search,'_PAGE')"/></xsl:attribute><xsl:attribute name="id"><xsl:value-of select="concat(search,'_PAGE')"/></xsl:attribute></input></td>
						  <td width="1%" nowrap=""><xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;de&nbsp;]]></xsl:text></td>
						  <td width="%" nowrap="" class="textBold"><xsl:value-of select="pagecount"/>
						  <input type="hidden"><xsl:attribute name="value"><xsl:value-of select="pagecount"/></xsl:attribute><xsl:attribute name="name"><xsl:value-of select="concat(search,'_PAGECOUNT')"/></xsl:attribute><xsl:attribute name="id"><xsl:value-of select="concat(search,'_PAGECOUNT')"/></xsl:attribute></input></td>
						  <td width="21%" nowrap=""><xsl:text disable-output-escaping="yes"><![CDATA[.]]></xsl:text></td>
						</tr>
					  </table>
					</td>				  
					<td width="76" height="1">
					  <table width="10%" border="0" cellspacing="0" cellpadding="0" height="1">
						<tr>
						  <td width="1%">
						  <xsl:attribute name="id">btnbegin<xsl:value-of select="search"/></xsl:attribute>
						  <img border="0" width="16" height="16">
						  <xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/ico_nav_begin.gif')"/></xsl:attribute>
						  <xsl:attribute name="onclick">javascript:if (xFWebSearch.testFirstPage('<xsl:value-of select="search"/>')) {xFWebSearch.FirstPage('<xsl:value-of select="search"/>')};void(0)</xsl:attribute></img></td>
						  <td width="1%">
						  <xsl:attribute name="id">btnback<xsl:value-of select="search"/></xsl:attribute>
						  <img border="0" width="16" height="16">
						  <xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/ico_nav_back.gif')"/></xsl:attribute>
						  <xsl:attribute name="onclick">javascript:if (xFWebSearch.testPreviousPage('<xsl:value-of select="search"/>')) {xFWebSearch.PreviousPage('<xsl:value-of select="search"/>')};void(0)</xsl:attribute>
						  </img></td>
						  <td width="1%">
						  <select>
						  <xsl:attribute name="id">cmbQuantidadeRegistros<xsl:value-of select="search"/></xsl:attribute>
						  <xsl:attribute name="name">cmbQuantidadeRegistros<xsl:value-of select="search"/></xsl:attribute>
						  <xsl:attribute name="onchange">xFWebSearch.RecordPage('<xsl:value-of select="search"/>',this[this.selectedIndex].value)</xsl:attribute>
							<option value="10" selected="">10</option>
							<option value="20">20</option>
							<option value="30">30</option>
							<option value="50">50</option>
							<option value="100">100</option>
						  </select>
						  <xsl:text disable-output-escaping="yes"><![CDATA[
						  <script language="JavaScript">
							var objCmb = document.getElementById("cmbQuantidadeRegistros]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[");
							valorAtual = request.QueryString("]]></xsl:text><xsl:value-of select="search"/><xsl:text disable-output-escaping="yes"><![CDATA[.page_size");

							for (var i = 0; i < objCmb.length; i++) {
							  if (objCmb[i].value == valorAtual) {
								objCmb[i].selected = true;
								break;
							  }
							}
						  </script>]]></xsl:text>
						  </td>
						  <td width="1%">
						  <xsl:attribute name="id">btnnext<xsl:value-of select="search"/></xsl:attribute>
						  <img border="0" width="16" height="16">
						  <xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/ico_nav_next.gif')"/></xsl:attribute>
						  <xsl:attribute name="onclick">javascript:if (xFWebSearch.testNextPage('<xsl:value-of select="search"/>')) {xFWebSearch.NextPage('<xsl:value-of select="search"/>')};void(0)</xsl:attribute>
						  </img></td>
						  <td width="1%">
						  <xsl:attribute name="id">btnend<xsl:value-of select="search"/></xsl:attribute>
						  <img border="0" width="16" height="16">
						  <xsl:attribute name="src"><xsl:value-of select="concat(contextPath,'/core/theme/Default/Icons/ico_nav_end.gif')"/></xsl:attribute>
						  <xsl:attribute name="onclick">javascript:if (xFWebSearch.testLastPage('<xsl:value-of select="search"/>')) {xFWebSearch.LastPage('<xsl:value-of select="search"/>')};void(0)</xsl:attribute>
						  </img></td>
						</tr>
					  </table>
					</td>
				  </tr>
				</table>
			  </td>
			</tr>
		  </table>
		</td>
	  </tr>
	</table>
	<xsl:text disable-output-escaping="yes"><![CDATA[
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
	</script>]]></xsl:text>
</xsl:template>
</xsl:stylesheet>
