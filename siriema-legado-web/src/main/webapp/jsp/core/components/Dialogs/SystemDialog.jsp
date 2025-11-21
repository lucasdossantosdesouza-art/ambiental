<%@ page import="java.util.*"  %>
<%
	String icon = request.getParameter("icon");
	String Msg = request.getParameter("msg");
	String buttons=request.getParameter("btns");
	String pagetitle = "";
	String sound = "";
	String title=request.getParameter("title");
	if (Msg==null) {Msg = "";}
	if (buttons==null) {buttons = "";}
	if (icon==null) {icon = "";}
	if ((title==null) || (title.equalsIgnoreCase(""))) {
            title = "Sistema";
	}

	List btnArray = new ArrayList(3);
	List ReturnValue = new ArrayList(3);
	if (buttons.equalsIgnoreCase("dvuOKOnly")) {
            btnArray.add(0,"Ok");
            ReturnValue.add(0,"Ok");
	}else if(buttons.equalsIgnoreCase("dvuOKCancel")) {
            btnArray.add(0,"Ok");
            btnArray.add(1,"Cancelar");
            ReturnValue.add(0,"Ok");
            ReturnValue.add(1,"Cancelar");
	}else if(buttons.equalsIgnoreCase("dvuAbortRetryIgnore")) {
            btnArray.add(0,"Abortar");
            btnArray.add(1,"Repetir");
            btnArray.add(2,"Ignorar");
            ReturnValue.add(0,"Abortar");
            ReturnValue.add(1,"Repetir");
            ReturnValue.add(2,"Ignorar");
	}else if(buttons.equalsIgnoreCase("dvuYesNoCancel")) {
            btnArray.add(0,"Sim");
            btnArray.add(1,"N&atilde;o");
            btnArray.add(2,"Cancelar");
            ReturnValue.add(0,"Sim");
            ReturnValue.add(1,"N&atilde;o");
            ReturnValue.add(2,"Cancelar");
	}else if(buttons.equalsIgnoreCase("dvuYesNo")) {
            btnArray.add(0,"Sim");
            btnArray.add(1,"N&atilde;o");
            ReturnValue.add(0,"Sim");
            ReturnValue.add(1,"N&atilde;o");
	}else if(buttons.equalsIgnoreCase("dvuRetryCancel")) {
            btnArray.add(0,"Repetir");
            btnArray.add(1,"Cancelar");
            ReturnValue.add(0,"Repetir");
            ReturnValue.add(1,"Cancelar");
	}else{
            btnArray.add(0,"Ok");
            ReturnValue.add(0,"Ok");
	}

	if (icon.equalsIgnoreCase("dvuCritical")) {
            pagetitle=title + " - Erro";
            icon="Error.gif";
	    sound = "error.wav";
	}else if(icon.equalsIgnoreCase("dvuQuestion")) {
            pagetitle=title;
            icon="Question.svg";
	    sound = "";
	}else if(icon.equalsIgnoreCase("dvuExclamation")) {
            pagetitle=title + " - Aten&ccedil;&atilde;o";
            icon="Exclamation.svg";
	    sound = "error.wav";
	}else if(icon.equalsIgnoreCase("dvuInformation")) {
            pagetitle=title + " - Informa&ccedil;&atilde;o";
            icon="Information.gif";
	    sound = "";
	}else{
            pagetitle=title;
            icon="Error.gif";
	}
%>
<head>
	<title>
	<%
		out.println(pagetitle);
		for (int x=1;x<200;x++) {
			out.println("&nbsp;");
		}
	%>
	</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link rel=stylesheet href="../../theme/Default/Css/xIntranetStyle.css" type="text/css">
	<script language="javascript">tp="../../theme/Default/";</script>
	<script language="javascript" src="../../js/BitmapButtons.js"></script>
	<script language="javascript">

		var hndOpener=window.dialogArguments
		function btnClick(val)
		{
			if (document.all) {
                          if (val) returnVal=val.toLowerCase();
                          else returnVal="";

                          hndOpener.sDialogReturn=returnVal;
			}
			window.close();

		}
	</script>
</head>
<body bgsound="sounds/<%=sound%>" bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<SCRIPT LANGUAGE="JavaScript1.2">
<!--

IE4 = (document.all);
NS4 = (document.layers);

if (NS4) document.captureEvents(Event.KEYPRESS);
document.onkeypress = doKey;
function doKey(e) {
  whichASC = (NS4) ? e.which : event.keyCode;
  whichKey = String.fromCharCode(whichASC).toLowerCase();
	if ((whichASC==13) || (whichASC==32)) {
		btnClick('Ok');
	}
}
//-->
</SCRIPT>
<script language="JavaScript">
function setFocus(){
	window.focus();
}
if (!IE4) {
window.onblur = setFocus;
}
</script>

<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
	<tr>
		<td colspan="2" height="1" bgcolor="gray"></td>
	</tr>
	<tr>
		<td colspan="2" height="1" bgcolor="white"></td>
	</tr>
	<tr>
            <td width="100" height="100%" >
            <div align=center><img src="../../theme/Default/sysDialogImages/<%=icon%>" width='64' height='64'></div>
            </td>
		<td style=" padding-right: 12px;" height="100%"  ><%=Msg%></td>
	</tr>
	<tr valign="middle" >
		<td style="border-top:1px gray solid" colspan="2" height="45">
			<table border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td>
						<%
							for( int x=0;x<btnArray.size();x++) {
						%>
						<table border="0" cellspacing="0" cellpadding="0" align="left">
							<tr onselectstart="return false" onClick="javascript:btnClick('<%=ReturnValue.get(x)%>');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

                <%--<td><img src="../../theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
								<td class="cursortext"  width="35" align="center"><span><nobr><%=btnArray.get(x)%> </nobr></span></td>

                <%--<td><img src="../../theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
							</tr>
						</table>
						<%
							}
						%>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
</body>
</html>
