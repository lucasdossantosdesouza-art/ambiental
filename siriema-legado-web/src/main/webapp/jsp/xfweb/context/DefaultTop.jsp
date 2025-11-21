<SCRIPT language=javascript>
//	function window.onload()
//	{
//		setupdragbar();
//		divLoad.style.visibility="hidden";
//	}
</SCRIPT>
<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onResize="splithandler()" style="OVERFLOW: hidden; CURSOR: default" onLoad="setupdragbar();divLoad.style.visibility='hidden';">

<!-- FRAME MENU -->	
<IFRAME  id="MenuSubModule" style="overflow: auto; BORDER-RIGHT: #a5acb2 1px solid; BORDER-TOP: #a5acb2 0px solid; DISPLAY: block; LEFT: 0px; BORDER-LEFT: #a5acb2 1px solid; WIDTH: 143px; BORDER-BOTTOM: #a5acb2 1px solid; POSITION: absolute; TOP: 104px; HEIGHT: 100%" onfocus="checkMenu()" src="../../xfweb/context/DefaultNavigation.jsp?ModId=<%=request.getParameter("ModId")%>" frameBorder=0></IFRAME>
<!-- / FRAME MENU -->	

<!-- FRAME CONTEÚDO MÓDULO -->	
<IFRAME style="LEFT: 0px; WIDTH: 0px; POSITION: absolute; TOP: 0px; HEIGHT: 0px;overflow: auto;" onfocus="checkMenu()" scrolling="yes" name="ContentSubModule" id="ContentSubModule" src="${pageContext.request.contextPath}/jsp/core/html/blank.html" frameBorder="0"></IFRAME>
<!-- / FRAME CONTEÚDO MÓDULO -->	

<!-- LINHA RESIZE -->	
<IMG onMouseUp="splithandler();btnOpenNavigation.style.visibility='hidden'"; id="Hdragbar" onDblClick="setupdragbar('h')" style="LEFT: -10px; VISIBILITY: visible; CURSOR: move; POSITION: absolute; TOP: 0px" height=8 src="${pageContext.request.contextPath}/jsp/core/theme/Default/dragbarvert.gif" width=5 DragDropEnabled> 
<!-- / LINHA RESIZE -->	

<!-- ICONE ABRIR NAVEGAÇÃO -->	
<img id="btnOpenNavigation" src="${pageContext.request.contextPath}/jsp/core/theme/Default/openNavigation.gif" width="8" height="38" style="LEFT: 4px; VISIBILITY: hidden; CURSOR: pointer; POSITION: absolute; TOP: 103px" onClick="openNavigation()" title="Abrir barra de navegação">
<!-- / ICONE ABRIR NAVEGAÇÃO -->
	
<SCRIPT language=javascript src="${pageContext.request.contextPath}/jsp/core/js/xFWebInterfaceModule1.0.js"></SCRIPT>
<SCRIPT language=VBScript src="${pageContext.request.contextPath}/jsp/core/js/VHDrag.vbs"></SCRIPT>
<!-- EXIBE ENQUANTO CARREGA PÁGINA -->	
<table id="divLoad" width="21%" border="0" cellspacing="0" cellpadding="0" align="center"style="LEFT: 300px; VISIBILITY: visible; CURSOR: move; POSITION: absolute; TOP: 240px">
<tr>
  <td width="23%"><img src="${pageContext.request.contextPath}/jsp/core/imgs/hourglass.gif" width="32" height="32"></td>
  <td width="77%">Carregando, aguarde.... </td>
</tr>
</table>
<script>
if (!IE){
	var w = util.windowWidth();//document.body.clientWidth; 
//	var h = "600";
	var h = util.windowHeight();//document.body.clientWidth; 
//	if (w=="1024"){
//		var h = "768";
//	}
	document.getElementById('divLoad').style.visibility = "hidden";
	document.getElementById('ContentSubModule').style.left = "145";
	document.getElementById('ContentSubModule').style.top = "105";
	document.getElementById('ContentSubModule').style.width = w - 145 + "";
	document.getElementById('ContentSubModule').style.height = h - 105 + "";
	splithandler();
}
</script>
<!-- / EXIBE ENQUANTO CARREGA PÁGINA -->	