<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<xfweb:template>
<xfweb:security type="REQUEST" action="DELETE" notification="yes">
<html>
<head>
	<title>Excluir Parecer Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript">
function setFocus(){
	window.focus();
}
window.onblur = setFocus;
</script>
<body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form	model="ParecerProcesso" facade="FacadeDeleteParecerProcesso" destiny="core/CloseWindow.jsp">
<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
	<tr>
		<td colspan="2" height="1" bgcolor="gray"></td>
	</tr>
	<tr>
		<td colspan="2" height="1" bgcolor="white"></td>
	</tr>
<c:if test="${modelForm.statusParecer == 1 || modelForm.statusParecer == 2}">
	<tr>
        <td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Question.svg" width='64' height='64'></div></td>
		<td style="padding-right: 12px;">Deseja excluir o Parecer Processo: <b><xfweb:getField name="texto"/></b>?</td>
	</tr>
	<tr valign="middle">
		<td style="border-top:1px gray solid" colspan="2" height="45" >
		<table border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td>
				<table border="0" cellspacing="0" cellpadding="0" align="left">
				<tr onselectstart="return false" onClick="javascript:xFWeb.formSubmit('FacadeDeleteParecerProcesso');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
	                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
					<td class="cursortext"  width="35" align="center"><span><nobr>Sim </nobr></span></td>
	                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
				</tr>
				</table>
				<table border="0" cellspacing="0" cellpadding="0" align="left">
				<tr onselectstart="return false" onClick="javascript:window.close();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
	                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
					<td class="cursortext"  width="35" align="center"><span><nobr>Não </nobr></span></td>
        	        <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
				</tr>
				</table>
			</td>
		</tr>
		</table>
		</td>
	</tr>
</c:if>	
<c:if test="${modelForm.statusParecer == 0}">
	<tr>
        <td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Question.svg" width='64' height='64'></div></td>
		<td style="padding-right: 12px;">Este parecer já foi excluído.</td>
	</tr>
	<tr valign="middle">
		<td style="border-top:1px gray solid" colspan="2" height="45" >
		<table border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td>
				<table border="0" cellspacing="0" cellpadding="0" align="left">
				<tr onselectstart="return false" onClick="javascript:window.close();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
	                <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
					<td class="cursortext"  width="35" align="center"><span><nobr>Fechar </nobr></span></td>
        	        <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
				</tr>
				</table>
			</td>
		</tr>
		</table>
		</td>
	</tr>
</c:if>	
</table>
</xfweb:form>
</body>
</html>
</xfweb:security>
</xfweb:template>