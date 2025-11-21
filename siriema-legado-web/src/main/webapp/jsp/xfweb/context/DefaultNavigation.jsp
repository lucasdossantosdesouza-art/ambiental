<%@page import="java.util.*"%>
<%@ page import="br.com.nexen.xfweb.model.*" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<HTML><HEAD><TITLE>Navegação</TITLE>
<META http-equiv=Content-Type content="text/html; charset=iso-8859-1">
<script>
var IEAux = (navigator.appName!="Netscape");
if (IEAux){
	document.write('<link rel="stylesheet" type="text/css" href="../../core/theme/Default/Css/xIntranetStyle.css">');
}else{
	document.write('<link rel="stylesheet" type="text/css" href="../../core/theme/Default/Css/xIntranetStyleNS.css">');
}
</script>

<SCRIPT language=javascript>tp='../../core/theme/Default/';highlight='#90EE90';</SCRIPT>

<STYLE>.Convea-tree-container {
	PADDING-RIGHT: 0px; PADDING-LEFT: 0px; PADDING-BOTTOM: 0px; MARGIN: 0px; PADDING-TOP: 0px
}
.Convea-tree-item {
	PADDING-RIGHT: 0px; PADDING-LEFT: 0px; PADDING-BOTTOM: 0px; MARGIN: 0px; COLOR: black; PADDING-TOP: 0px
}
.Convea-tree-item-on {
    BACKGROUND: #90EE90; MARGIN-LEFT: 5px; COLOR: black;
}
.Convea-tree-item A {
	MARGIN-LEFT: 5px; TEXT-DECORATION: none
}
.Convea-tree-item A:hover {
	MARGIN-LEFT: 5px; TEXT-DECORATION: underline
}
.Convea-tree-item A:active {
	BACKGROUND: #90EE90; MARGIN-LEFT: 5px; COLOR: white; TEXT-DECORATION: none
}
.Convea-tree-item IMG {
	VERTICAL-ALIGN: middle
}
</STYLE>

<SCRIPT src="${pageContext.request.contextPath}/jsp/core/js/ModuleTree.js"></SCRIPT>
<SCRIPT src="${pageContext.request.contextPath}/jsp/core/js/xIntranetModuleTreeCommon.js"></SCRIPT>
<script language="javascript" src="${pageContext.request.contextPath}/jsp/core/js/ToolBarButton.js"></script>
<SCRIPT language=javascript>
	var lastelement=null;

	function closeit(){
			var vleft = 1;
			var w = parent.document.body.clientWidth;
			var MenuSubModule=parent.document.getElementById("MenuSubModule");
				MenuSubModule.style.width = vleft;
			var Hdragbar=parent.document.getElementById("Hdragbar");
				Hdragbar.style.left = vleft;
			var frame1=parent.document.getElementById("ContentSubModule");
				frame1.style.left= vleft+5;
				frame1.style.width = Math.max(w-vleft,0);
			var divOpenNavigation=parent.document.getElementById("btnOpenNavigation");
			divOpenNavigation.style.visibility="visible";
	}

	function resize() {
		document.getElementById("BodySubModules").style.width=document.body.clientWidth;
	}
</SCRIPT>
</HEAD>
<BODY onresize=javascript:resize(); text=#000000 leftMargin=0
background=../../core/theme/Default/body_white.gif topMargin=0 scroll=no
onload="javascript:resize();" marginheight="0" marginwidth="0">
<TABLE height="100%" cellSpacing=0 cellPadding=0 width="100%" border=0>
  <TBODY>
  <TR>
    <TD height=1>
      <TABLE id=toolbar cellSpacing=0>
        <TBODY>
        <TR>
          <TD>
            <TABLE cellSpacing=0>
              <TBODY>
              <TR onselectstart="return false">
                <TD style="CURSOR: default"
width="100%">&nbsp;&nbsp;Sub Módulos</TD>

                <TD class=toolBarButton id=btn_close title="Fechar barra de navegação"
                onaction="javascript:closeit();"><IMG height=16
                  src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_close.gif" width=16
                align=absMiddle></TD>

              </TR></TBODY></TABLE></TD></TR></TBODY></TABLE></TD></TR>
  <TR>
    <TD vAlign=top>
      <DIV id=BodySubModules style="OVERFLOW-X: auto; OVERFLOW-Y: auto; WIDTH: 0px; HEIGHT: 100%">
        <TABLE height=1 cellSpacing=0 cellPadding=0 width="100%" border=0>
          <TBODY>
          <TR id=1 fname="Inbox">
            <TD
          style="PADDING-RIGHT: 1px; PADDING-LEFT: 4px; PADDING-BOTTOM: 1px; WIDTH: 20px; PADDING-TOP: 2px"
          height=18>

			<DIV style="LEFT: 1px; WIDTH: 90%; POSITION: absolute; TOP: 1px">
			<script>
				if (!IE){
					document.write("<br><br>");
				}
			</script>

				<xfweb:treeModule root="REQUEST.ModId"/>
			</DIV>
			<script>
				if (!IE){
document.write("<br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br>");

				}
			</script>
		  </TD>
          </TBODY>
        </TABLE>
      </DIV></TD></TR></TBODY></TABLE>
<SCRIPT language="JavaScript">var btn = document.getElementById("btn_close"); createButton(btn); btn.setEnabled(true);</SCRIPT>
</BODY></HTML>
</xfweb:template>