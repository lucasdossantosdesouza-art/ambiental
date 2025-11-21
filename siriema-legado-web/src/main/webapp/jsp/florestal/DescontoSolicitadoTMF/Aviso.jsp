<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<html>
<head>
	<title>Aprova&ccedil;&atilde;o Desconto Solicitado</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="window.resizeTo(380,200);">
	<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
	<tr>
		<td colspan="2" height="1" bgcolor="gray"></td>
	</tr>
	<tr>
		<td colspan="2" height="1" bgcolor="white"></td>
	</tr>
	<tr>
            <td width=100 >
            <div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div>
            </td>
	  <td style=" padding-right: 12px;">A pr&eacute;-aprova&ccedil;&atilde;o foi realizada, por&eacute;m, o(s) desconto(s) precisa(m) ser <b>APROVADO(s) por uma outra pessoa </b>para que a aprova&ccedil;&atilde;o seja conclu&iacute;da.<BR>
	  
      </td>
	</tr>
	<tr valign="middle">
		<td style="border-top:1px gray solid" colspan="2" height="45" >
			<table border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td>
						<table border="0" cellspacing="0" cellpadding="0" align="left">
							<tr onselectstart="return false" onClick="javascript:location.href='CloseWindow.jsp'" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
								<td width="35" align="center" nowrap  class="cursortext"><span><nobr>Ok</nobr></span></td>

                                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
							</tr>
						</table>				  </td>
				</tr>
			</table>
		</td>
	</tr>
</table>
</body>
</html>
</xfweb:template>
