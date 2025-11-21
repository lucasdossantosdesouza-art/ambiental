<%@ page import="br.com.nexen.florestal.model.*, br.com.nexen.xfweb.util.XContext" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
<%
	String urlIBAMA = null;
	urlIBAMA = (String)session.getAttribute("urlIBAMA");
%>

<html>
<head>
	<title> Impressão DAEMS </title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript">
var url = "<%=urlIBAMA%>";
function setFocus(){
	window.focus();
}
window.onblur = setFocus;
function exibeBoletos(){
	if(url != 'null' && url != ""){
		window.open(url,"","resizable = 0,height = 600, width = 800");
	}
	location.href='DAEMS.jsp';
}
function resize(){
	window.resizeTo(600,250);
}
</script>
<body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
	<tr>
		<td colspan="2" height="1" bgcolor="gray"></td>
	</tr>
	<tr>
		<td colspan="2" height="1" bgcolor="white"></td>
	</tr>
	<tr>
            <td width=100 >
				<div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Information.gif" width='64' height='64'></div>
            </td>
			<td style=" padding-right: 12px;">O zero mais a esquerda do n&uacute;mero do C.N.P.J. n&atilde;o ser&aacute; levado em considera&ccedil;&atilde;o na impress&atilde;o do D.A.E.M.S..<br><br>
			<%if(urlIBAMA != null){%>
			Sr(a) usuário(a), o registro no CTE depende do registro concomitante no CTF (IBAMA), portanto, também será emitido o boleto do CTF no qual você tem direito a descontar 60% do seu valor. Esclarecemos que o não pagamento do boleto do CTF inviabiliza o registro no CTE.<br><%}%>
			</td>

	</tr>
	<tr>
	</tr>
	<tr valign="middle">
		<td style="border-top:1px gray solid" colspan="2" height="45" >
			<table border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td>
						<table border="0" cellspacing="0" cellpadding="0" align="left">
							<tr onselectstart="return false" onClick="exibeBoletos();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
								<td class="cursortext"  width="35" align="center"><span><nobr>Ok </nobr></span></td>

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
</html>
</xfweb:template>
<script>
	if(url != 'null' && url != ""){
		resize();	
	}
</script>
