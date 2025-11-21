<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ page import="java.util.*"  %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>

<head>
	<title>
	${sessionScope['XFWEB_MESSAGE'].title }	
	</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link rel=stylesheet href="${pageContext.request.contextPath}/jsp/core/theme/Default/Css/xIntranetStyle.css" type="text/css">
	<script language="javascript" src="${pageContext.request.contextPath}/jsp/core/js/BitmapButtons.js"></script>
	<script language="javascript">
		var hndOpener=window.dialogArguments;
		function btnClick()
		{
			try{
			if(!opener.closed && dopener.location!=undefined){
				  opener.location.replace(opener.location.href);
			}
			window.close();
			//necessario por conta do access denied caso seja um erro ao abrir a mensagem e ficamos sem referencia ao opener
			} catch (error) {
				window.close();
			}
		}
	</script>
</head>
<body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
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

window.onunload = refreshParent;
function refreshParent() {
    window.opener.location.reload();
}

</script>
<c:if test="${sessionScope['XFWEB_MESSAGE'].height!=0 && sessionScope['XFWEB_MESSAGE'].width!=0}" >
<script language="javascript">
	window.resizeTo(${sessionScope['XFWEB_MESSAGE'].width},${sessionScope['XFWEB_MESSAGE'].height});
</script>
</c:if>
<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
	<tr>
		<td colspan="2" height="1" bgcolor="gray"></td>
	</tr>
	<tr>
		<td colspan="2" height="1" bgcolor="white"></td>
	</tr>
	<tr>
            <td width="100" height="100%" >
            <div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Information.gif" width='64' height='64'></div>
            </td>
		<td style=" padding-right: 12px;" height="100%"  >${sessionScope['XFWEB_MESSAGE'].content }</td>
	</tr>
	<tr valign="middle" >
		<td style="border-top:1px gray solid" colspan="2" height="45" >
			<table border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td>

						<table border="0" cellspacing="0" cellpadding="0" align="left">
							<tr onselectstart="return false" onClick="javascript:window.close();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
								<td class="cursortext"  width="35" align="center"><span><nobr>OK</nobr></span></td>

                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
							</tr>
						</table>

					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
</body>
<c:set var="XFWEB_MESSAGE" scope="session" value="<%=null %>"></c:set>
</html>
