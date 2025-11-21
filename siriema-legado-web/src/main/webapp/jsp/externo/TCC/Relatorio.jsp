<%@ page import="br.com.nexen.xfweb.util.*"%>
<%@ page import="br.com.nexen.xfweb.model.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template authentication="false">
<html>
	<head>
		<title></title>
		<xfweb:xfaces name="template.head"/>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
		</style>
	</head>

	<%	TCC tcc = TCC.findByPrimaryKey(new Integer(request.getParameter("OId")));
		if (tcc.getStatus().intValue() == TCC.RECEBIDO){ %>

    <body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="window.resizeTo(380,220);">
		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
			<tr>
				<td colspan="2" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="2" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div></td>
		        <td style=" padding-right: 12px;"><b>
						Este TCC n&atilde;o pode ser impresso, pois ele j&aacute; foi recebido.
				<br></b></td>
			</tr>
			<tr valign="middle">
				<td style="border-top:1px gray solid" colspan="2" height="45" >
					<table border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td>
								<table border="0" cellspacing="0" cellpadding="0" align="left">
									<tr onselectstart="return false" onClick="javascript:window.close();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
										<td width="35" align="center" nowrap  class="cursortext"><span><nobr>Ok</nobr></span></td>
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
    <%}else{%>

	<script>
		window.resizeTo(950,700);
		location.href = '../../servlet/xreportcontroller?ReportId=<%=XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.TCC")%>&pkTCC_on=<%=request.getParameter("OId")%>';
	</script>
    
	<%}%>

</html>
</xfweb:template> 
