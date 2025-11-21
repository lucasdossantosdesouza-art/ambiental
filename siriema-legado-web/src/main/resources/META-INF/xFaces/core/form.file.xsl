<?xml version="1.0" encoding="iso-8859-1"?>
<!--
**************************************************************************************************************
 # TITLE: TEXT
 # DESCRIPTION: Este componente simula o input texto do formulário html.
 # DATE: 08/07/2003
 # COMPANY: NEXEN Tecnologia LTDA.
 # AUTHOR: Weber Souza
 # VERSION: 1.0
**************************************************************************************************************
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
<xsl:output method="html" encoding="iso-8859-1" omit-xml-declaration="yes"/>
	<xsl:template match="/form.file">
			<xsl:variable name="jspDeleteFile">
				<xsl:choose>
					<xsl:when test="jspdeletefile"><xsl:value-of select="jspdeletefile"/></xsl:when>
					<xsl:otherwise>DeleteImage.jsp</xsl:otherwise>
				</xsl:choose>
			</xsl:variable>
			<xsl:variable name="required">
				<xsl:choose>
					<xsl:when test="required='yes'">
							<xsl:value-of select="'yes'"/>
							<xsl:if test="modelvalue!=''">
									<xsl:value-of select="'no'"/>
							</xsl:if>
					</xsl:when>
				</xsl:choose>
			</xsl:variable>

				<!--
		<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
				-->
			
			<input type="file">
				<xsl:choose>
					<xsl:when test="active='yes'">
						<xsl:attribute name="name"><xsl:value-of select="name"/>_on</xsl:attribute>
					</xsl:when>
					<xsl:otherwise>
						<xsl:attribute name="name"><xsl:value-of select="name"/></xsl:attribute>
					</xsl:otherwise>
				</xsl:choose>
				<xsl:attribute name="size"><xsl:value-of select="size"/></xsl:attribute>
				<xsl:attribute name="id"><xsl:value-of select="id"/></xsl:attribute>
				<xsl:attribute name="class"><xsl:value-of select="class"/></xsl:attribute>
				<xsl:attribute name="maxlength"><xsl:value-of select="maxlength"/></xsl:attribute>
				<xsl:if test="$required='yes'">
					<xsl:attribute name="required"/>
				</xsl:if>
				<xsl:attribute name="mask"><xsl:value-of select="mask"/></xsl:attribute>
				<xsl:attribute name="validationexpression"><xsl:value-of select="validationexpression"/></xsl:attribute>
				<xsl:attribute name="validationmsg"><xsl:value-of select="validationmsg"/></xsl:attribute>
				<xsl:attribute name="title"><xsl:value-of select="validationmsg"/></xsl:attribute>
			</input>	
		<xsl:if test="help">
			<xsl:text disable-output-escaping="yes"><![CDATA[
			<script language="Javascript">
				var Text]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = new Array();
				
				Text]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[[0]=["]]></xsl:text><xsl:value-of select="helpTitle"/><xsl:text disable-output-escaping="yes"><![CDATA[","]]></xsl:text><xsl:value-of select="help"/><xsl:text disable-output-escaping="yes"><![CDATA["];
			</script>
			]]></xsl:text><img style="cursor:pointer" src="../../core/theme/Default/Icons/YellowInformation.gif" border="0" hspace="0" align="absMiddle" onmouseout="htm()">
				<xsl:attribute name="onMouseOver">stm(Text<xsl:value-of select="name"/>[0],Style[9])</xsl:attribute>
			</img>
		</xsl:if> 
			
			<xsl:if test="required='yes'">
				<img src="../../core/theme/Default/Icons/icon_required.gif" width="12" height="12">
				<xsl:attribute name="alt"><xsl:value-of select="concat('Preenchimento Obrigatório. ',validationmsg)"/></xsl:attribute>						
				</img>
		    </xsl:if>			
			
		   <xsl:if test="required!='yes'">

		   </xsl:if>	   
		   
				<xsl:if test="modelvalue!='' and showbuttons!='no'">
					<input type="hidden">
						<xsl:choose>
							<xsl:when test="active='yes'">
								<xsl:attribute name="name"><xsl:value-of select="name"/>_on</xsl:attribute>
							</xsl:when>
							<xsl:otherwise>
								<xsl:attribute name="name"><xsl:value-of select="name"/></xsl:attribute>
							</xsl:otherwise>
						</xsl:choose>
						<xsl:attribute name="value"><xsl:value-of select="modelvalue"/></xsl:attribute>
					</input>
					<table style="height:18;width:35"  cellspacing="0">
						<tr> 
					        <td> 
	             				   <table  id="toolbar" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" border="0" cellpadding="0" cellspacing="0">
							<tr>
								<td class="toolBarButton" height="100%" title="Visualizar">
								<xsl:attribute name="onClick">javascript:xFWeb.openWindow(250,250,'../../xfweb/FileViewer/File.jsp?url=<xsl:call-template name="url-encode"><xsl:with-param name="str" select="modelvalue"/></xsl:call-template>');void(0)</xsl:attribute>
								<xsl:attribute name="id">btnVisualizar<xsl:value-of select="name"/></xsl:attribute>
								<img align="absMiddle" src="../../core/theme/Default/Icons/button_search.gif"/> Visualizar</td>
							</tr>
						   </table>					
						</td>

				<xsl:variable name="modelvalueLower">
						<xsl:call-template name="toLowerCase">
							<xsl:with-param name="input" select="modelvalue"/>
						</xsl:call-template>				
				</xsl:variable>
				
				<xsl:if test="contains($modelvalueLower,'.jpg') or contains($modelvalueLower,'.jpeg') or contains($modelvalueLower,'.gif')  or contains($modelvalueLower,'.bmp')  or contains($modelvalueLower,'.png')">

					        <td> 
        					<xsl:text disable-output-escaping="yes"><![CDATA[
	             				   <table   id="toolbar" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" border="0" cellpadding="0" cellspacing="0">
							<tr>
								<td class="toolBarButton" height="100%" title="Editar Imagem" id="btnEditor]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[" onclick="xFWeb.openWindow(650,550,'../../xcontent/imageEditor/default.jsp?url=]]></xsl:text><xsl:call-template name="url-encode"><xsl:with-param name="str" select="modelvalue"/></xsl:call-template><xsl:text disable-output-escaping="yes"><![CDATA[','1',this,'1')"><img align="absMiddle" src="../../core/theme/Default/Icons/file-editor.gif"/> Editar Imagem</td>
							</tr>
						   </table>					
					]]></xsl:text>
						</td>						

						</xsl:if>

						
					<xsl:if test="required!='yes'">

					        <td> 
        					<xsl:text disable-output-escaping="yes"><![CDATA[
	             				   <table   id="toolbar" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" border="0" cellpadding="0" cellspacing="0">
							<tr>
								<td class="toolBarButton" height="100%" title="Excluir" id="btnExcluir]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[" onclick="xFWeb.openWindow(380,150,']]></xsl:text><xsl:value-of select="$jspDeleteFile"/><xsl:text disable-output-escaping="yes"><![CDATA[?fieldName=]]></xsl:text><xsl:value-of select="name"/>_on<xsl:text disable-output-escaping="yes"><![CDATA[&OId='+request.QueryString('OId')+'&ModId='+request.QueryString('ModId'),'itens')">
								<img align="absMiddle" src="../../core/theme/Default/Icons/button_delete.gif"/> Excluir</td>
							</tr>
						   </table>					
					]]></xsl:text>
						</td>						

						</xsl:if>

						</tr>
					</table><xsl:text disable-output-escaping="yes"><![CDATA[<script language="JavaScript">
						var btnVisualizar]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = document.getElementById("btnVisualizar]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["); createButton(btnVisualizar]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[); btnVisualizar]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[.setEnabled(true);
						var btnExcluir]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[ = document.getElementById("btnExcluir]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA["); createButton(btnExcluir]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[); btnExcluir]]></xsl:text><xsl:value-of select="name"/><xsl:text disable-output-escaping="yes"><![CDATA[.setEnabled(true);
					</script>]]></xsl:text>

</xsl:if>			

		    
	</xsl:template>
  <!-- Characters we'll support.
       We could add control chars 0-31 and 127-159, but we won't. -->
  <xsl:variable name="ascii"> !"#$%&amp;'()*+,-./0123456789:;&lt;=&gt;?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\]^_`abcdefghijklmnopqrstuvwxyz{|}~</xsl:variable>
  <xsl:variable name="latin1">&#160;&#161;&#162;&#163;&#164;&#165;&#166;&#167;&#168;&#169;&#170;&#171;&#172;&#173;&#174;&#175;&#176;&#177;&#178;&#179;&#180;&#181;&#182;&#183;&#184;&#185;&#186;&#187;&#188;&#189;&#190;&#191;&#192;&#193;&#194;&#195;&#196;&#197;&#198;&#199;&#200;&#201;&#202;&#203;&#204;&#205;&#206;&#207;&#208;&#209;&#210;&#211;&#212;&#213;&#214;&#215;&#216;&#217;&#218;&#219;&#220;&#221;&#222;&#223;&#224;&#225;&#226;&#227;&#228;&#229;&#230;&#231;&#232;&#233;&#234;&#235;&#236;&#237;&#238;&#239;&#240;&#241;&#242;&#243;&#244;&#245;&#246;&#247;&#248;&#249;&#250;&#251;&#252;&#253;&#254;&#255;</xsl:variable>

  <!-- Characters that usually don't need to be escaped -->
  <xsl:variable name="safe">!'()*-.0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz~</xsl:variable>

  <xsl:variable name="hex" >0123456789ABCDEF</xsl:variable>	
  <xsl:template name="url-encode">
    <xsl:param name="str"/>   
    <xsl:if test="$str">
      <xsl:variable name="first-char" select="substring($str,1,1)"/>
      <xsl:choose>
        <xsl:when test="contains($safe,$first-char)">
          <xsl:value-of select="$first-char"/>
        </xsl:when>
        <xsl:otherwise>
          <xsl:variable name="codepoint">
            <xsl:choose>
              <xsl:when test="contains($ascii,$first-char)">
                <xsl:value-of select="string-length(substring-before($ascii,$first-char)) + 32"/>
              </xsl:when>
              <xsl:when test="contains($latin1,$first-char)">
                <xsl:value-of select="string-length(substring-before($latin1,$first-char)) + 160"/>
              </xsl:when>
              <xsl:otherwise>
                <xsl:message terminate="no">Warning: string contains a character that is out of range! Substituting "?".</xsl:message>
                <xsl:text>63</xsl:text>
              </xsl:otherwise>
            </xsl:choose>
          </xsl:variable>
        <xsl:variable name="hex-digit1" select="substring($hex,floor($codepoint div 16) + 1,1)"/>
        <xsl:variable name="hex-digit2" select="substring($hex,$codepoint mod 16 + 1,1)"/>
        <xsl:value-of select="concat('%',$hex-digit1,$hex-digit2)"/>
        </xsl:otherwise>
      </xsl:choose>
      <xsl:if test="string-length($str) &gt; 1">
        <xsl:call-template name="url-encode">
          <xsl:with-param name="str" select="substring($str,2)"/>
        </xsl:call-template>
      </xsl:if>
    </xsl:if>
  </xsl:template>	
 	<xsl:template name="toLowerCase">
		<xsl:param name="input"/>
		<xsl:value-of select="translate($input,'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')"/>
	</xsl:template> 
</xsl:stylesheet>
