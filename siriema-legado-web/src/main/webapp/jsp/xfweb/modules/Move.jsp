<%@ page language="java" import="java.text.*,java.util.*,br.com.nexen.xfweb.security.*" %>
<%@ page import="br.com.nexen.xfweb.model.*" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#4" action="MODULEUPDATE" notification="yes">
<%
          Module newFather = (Module) ModelFactory.getModel("Module",new Integer(request.getParameter("ModId")));
%>
<html>
<head>
	<title>Mover Módulo</title>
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
<xfweb:form	model="Module"	facade="ModuleUpdate" destiny="core/CloseWindow.jsp">
<xfweb:field name="fatherModule.pkModule" type="hidden" load="no"> 
	<xfweb:attribute name="value" value="${param.ModId}"/>
</xfweb:field> 
<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
	<tr>
		<td colspan="2" height="1" bgcolor="gray"></td>
	</tr>
	<tr>
		<td colspan="2" height="1" bgcolor="white"></td>
	</tr>
	<tr>
            <td width=100 >
            <div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Question.svg" width='64' height='64'></div>
            </td>
		<td style=" padding-right: 12px;">Deseja mover <b><xfweb:getField name="name"/></b> para <b><%=newFather.getName()%></b>?</td>
	</tr>
	<tr valign="middle">
		<td style="border-top:1px gray solid" colspan="2" height="45" >
			<table border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td>
						<table border="0" cellspacing="0" cellpadding="0" align="left">
							<tr onselectstart="return false" onClick="javascript:xFWeb.formSubmit('ModuleUpdate');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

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
</table>
</xfweb:form>
</body>
</html>
</xfweb:security>
</xfweb:template>