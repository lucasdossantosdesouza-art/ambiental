<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: EDITOR-HTML
 # DESCRIPTION: Este componente simula um editor html.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/form.editor-html-1.0">		
		<xsl:variable name="tmpNameEditor">
		     <xsl:call-template name="replace-string">
		        <xsl:with-param name="text" select="name"/>
		        <xsl:with-param name="from" select="'.'"/>
		        <xsl:with-param name="to" select="''"/>
		    </xsl:call-template>
		</xsl:variable>
			<xsl:text disable-output-escaping="yes"><![CDATA[
                          <div id="divCorpoEditor]]></xsl:text><xsl:value-of select="$tmpNameEditor"/><xsl:text disable-output-escaping="yes"><![CDATA[" style='position:relative; left:0px; top:0px; height:350; width:100%;border:solid 1px #9C9C9C;'>
                          <iframe src='../../core/components/HTMLEditor1.0/CorpoEditor.htm' id='corpoEditor]]></xsl:text><xsl:value-of select="$tmpNameEditor"/><xsl:text disable-output-escaping="yes"><![CDATA[' style='left: 0px; top: 0px; height=100%; width=100%' 	name="iframeEditor]]></xsl:text><xsl:value-of select="$tmpNameEditor"/><xsl:text disable-output-escaping="yes"><![CDATA["></iframe>
                        </div>
			  <xsl:if test="required='yes' and not(displayRequired='no')">
			      <center><img src="../../core/theme/Default/Icons/icon_required.gif" width="12" height="12" alt="Preenchimento Obrigatório"/></center>
    		          </xsl:if>
			]]></xsl:text>

		<xsl:text disable-output-escaping="yes"><![CDATA[
			<script language="JavaScript">
				var loaded = false;
				function setValue]]></xsl:text><xsl:value-of select="$tmpNameEditor"/><xsl:text disable-output-escaping="yes"><![CDATA[() {
					var undefined;
					try {
						var refEditor = document.corpoEditor]]></xsl:text><xsl:value-of select="$tmpNameEditor"/><xsl:text disable-output-escaping="yes"><![CDATA[;
						// set hidden from editor
						if ((refEditor.getHTML!=undefined) && (loaded)) {
							document.all["]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[_on"].value = refEditor.getHTML();
						}else{
							// load editor from hidden
							if (refEditor.setHTML!=undefined){
								refEditor.setHTML(document.all["]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[_on"].value);
								loaded = true;
							}
						}
					}catch(e){
					}
					setTimeout("setValue]]></xsl:text><xsl:value-of select="$tmpNameEditor"/><xsl:text disable-output-escaping="yes"><![CDATA[()",100) ;
				}
				setTimeout("setValue]]></xsl:text><xsl:value-of select="$tmpNameEditor"/><xsl:text disable-output-escaping="yes"><![CDATA[()",100) ;
			</script>
		]]></xsl:text>

		<input type="hidden">
			<xsl:if test="active='yes'">
				<xsl:attribute name="name"><xsl:value-of select="name"/>_on</xsl:attribute>
			</xsl:if>
			<xsl:if test="active='no'">
				<xsl:attribute name="name"><xsl:value-of select="name"/></xsl:attribute>
			</xsl:if>
			<xsl:if test="required='yes'">
				<xsl:attribute name="required"/>
			</xsl:if>
			<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>
			<xsl:attribute name="validationexpression"><xsl:value-of select="validationexpression"/></xsl:attribute>
			<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
			<xsl:choose>
				<xsl:when test="modelvalue">
					<xsl:attribute name="value"><xsl:value-of select="modelvalue"/></xsl:attribute>
				</xsl:when>
				<xsl:otherwise>
					<xsl:attribute name="value"><xsl:value-of select="value"/></xsl:attribute>
				</xsl:otherwise>
			</xsl:choose>
	       </input>
</xsl:template>
       <!--	************************************************************************************************************	-->
	<!--							       Função para replace de string						-->
	<!--	************************************************************************************************************	-->
	 <xsl:template name="replace-string">
	    <xsl:param name="text"/>
	    <xsl:param name="from"/>
	    <xsl:param name="to"/>
	    <xsl:choose>
	      <xsl:when test="contains($text, $from)">
		<xsl:variable name="before" select="substring-before($text, $from)"/>
		<xsl:variable name="after" select="substring-after($text, $from)"/>
		<xsl:variable name="prefix" select="concat($before, $to)"/>
		<xsl:value-of select="$before"/>
		<xsl:value-of select="$to"/>
	        <xsl:call-template name="replace-string">
		  <xsl:with-param name="text" select="$after"/>
		  <xsl:with-param name="from" select="$from"/>
		  <xsl:with-param name="to" select="$to"/>
		</xsl:call-template>
	      </xsl:when>
	      <xsl:otherwise>
	        <xsl:value-of select="$text"/>
	      </xsl:otherwise>
	    </xsl:choose>
	 </xsl:template>
</xsl:stylesheet>
