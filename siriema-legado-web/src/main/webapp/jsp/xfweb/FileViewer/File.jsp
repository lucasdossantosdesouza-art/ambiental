<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template>
<%
  String file = request.getParameter("url");
  String fileType = "";
  if (file!=null && !file.equalsIgnoreCase("")) {
    fileType = file.substring(file.length()-3,file.length());
  }
%>
<HTML>
<head>
	<title>Visualização de Arquivo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="javascript">
var zoomfactor=0.1; //Enter factor (0.05=5%)
function ZoonIn(){
	img = document.getElementById("Image");
	img.width = parseFloat(img.width)+(parseFloat(img.width)*zoomfactor);
	img.height = parseFloat(img.height)+(parseFloat(img.height)*zoomfactor);	
	resize();
}
function ZoonOut(){
	img = document.getElementById("Image");
	img.width = parseFloat(img.width)-(parseFloat(img.width)*zoomfactor);
	img.height = parseFloat(img.height)-(parseFloat(img.height)*zoomfactor);	
	resize();
}
function resize(){
	img = document.getElementById("Image");
	var x = parseFloat(img.width);
	var y = parseFloat(img.height) + 110;
	if (x<250){
		x=250;
	}
	window.resizeTo(x,y);
}
function setFocus(){
	window.focus();
}
window.onblur = setFocus;
</script>
<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="resize()">
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
       <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnZoonIn"/>
			<xfweb:attribute name="description" value="Mais Zoon"/>			
			<xfweb:attribute name="action" value="ZoonIn()"/>			
			<xfweb:attribute name="icon" value="button_zoomin.gif"/>						
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnZoonOut"/>
			<xfweb:attribute name="description" value="Menos Zoon"/>			
			<xfweb:attribute name="action" value="ZoonOut()"/>			
			<xfweb:attribute name="icon" value="button_zoomout.gif"/>						
		  </xfweb:xfaces>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>		
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
			<xfweb:attribute name="icon"  value="icon_update.svg"/>
		  </xfweb:xfaces>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnClose"/>
			<xfweb:attribute name="caption" value="Fechar"/>
			<xfweb:attribute name="description" value="Fechar"/>			
			<xfweb:attribute name="action" value="window.close()"/>			
			<xfweb:attribute name="icon"  value="icon_close.svg"/>
		  </xfweb:xfaces>
		</td>				
        </tr>
        </tbody>
      </table>
    </td>
  </tr>
  </tbody>
</table>
<!-- / MENU SUB MÓDULO -->
<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="Visualização de Arquivo"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
  <table border="0" width="100%" cellspacing="0" cellpadding="0">
	<tr>
		<td height="100%" width="100%" align="center" valign="middle">
		<%if (fileType.equalsIgnoreCase("swf")) {%>
			<OBJECT name="Image" classid="clsid:D27CDB6E-AE6D-11cf-96B8-444553540000" 
				codebase="http://download.macromedia.com/pub/shockwave/cabs/flash/swflash.cab#version=6,0,29,0"
				height="300" 
				width="300">
				<PARAM NAME="movie" VALUE="<%=file%>">
				<PARAM NAME="quality" VALUE="high">
				<embed src="<%=file%>" 
					quality=high 
					pluginspage="http://www.macromedia.com/shockwave/download/index.cgi?P1_Prod_Version=ShockwaveFlash" 
					type="application/x-shockwave-flash" height="300" width="300">
				</embed>
			</OBJECT>
		<%}else if (fileType.equalsIgnoreCase("pdf") || fileType.equalsIgnoreCase("doc") || fileType.equalsIgnoreCase("txt") || fileType.equalsIgnoreCase("rtf") || fileType.equalsIgnoreCase("xsl")){%>
		<iframe src="<%=file%>" height="600" width="750" frameborder="0" marginheight="0" marginwidth="0" name="Image" id="Image">
		</iframe>
		<%}else{%><img name="Image" src="<%=file%>" border="0"><%}%>
		</td>
	</tr>
  </table>  
<!-- RODAPÉ -->
<table width="100%" height="1" border="0" cellspacing="0" cellpadding="0" style="border-top:1px gray solid">
    <tr> 
      <td> 
      <table id=toolbar cellspacing="0" width="100%" border="0">
        <tr> 
            <td align="center"> 
            <table cellspacing="0" width="100%">
              <tr> 
                <td width="100%"> 
                  <div align="center"><%=file%></div>
                </td>
              </tr>
            </table>
            </td>
          </tr>
        </table>
	</td>
</tr>
</table>
<!-- / RODAPÉ -->	
</body>
</HTML>
</xfweb:template>