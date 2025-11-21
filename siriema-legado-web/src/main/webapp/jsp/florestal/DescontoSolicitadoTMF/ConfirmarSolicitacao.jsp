<%@ page import="br.com.nexen.florestal.model.*" %>
<%@ page language="java" import="java.text.*,java.util.*,br.com.nexen.xfweb.model.*,br.com.nexen.xfweb.security.*,br.com.nexen.xfweb.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>

<%
	Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(new Integer(request.getParameter("fkPessoa").toString()));
	Caf caf = pessoa.getCaf();
	Login login = (Login)session.getAttribute("XFWEB_LOGIN");
	Integer pkUser = login.getUser().getPkUser();

%>
<html>
<head>
	<title> Solicitação do Desconto TMF </title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript">
function setFocus(){
	window.focus();
}
window.onblur = setFocus;
</script>
<body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" >
	<xfweb:form	model="DescontoSolicitadoTMF" facade="FacadeAprovarDescontoTMF" destiny="florestal/DescontoSolicitadoTMF/CloseWindow.jsp">
	
		<xfweb:field name="fkCaf" type="hidden">
			<xfweb:attribute name="value" value="<%=caf.getPkCaf().toString()%>"/>
		</xfweb:field>
		
		<xfweb:field name="total" type="hidden">
			<xfweb:attribute name="value" value="<%=request.getParameter("total").toString()%>"/>
		</xfweb:field>

		<xfweb:field name="pkUser" type="hidden">
			<xfweb:attribute name="value" value="<%=pkUser.toString()%>"/>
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
				<td style=" padding-right: 12px;">Voc&ecirc; confirma a aprova&ccedil;&atilde;o do(s) Desconto(s) selecionado(s)? </td>
			</tr>
			<tr valign="middle">
				<td style="border-top:1px gray solid" colspan="2" height="45" >
					<table border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td>
								<table border="0" cellspacing="0" cellpadding="0" align="left">
									<tr onselectstart="return false" onClick="javascript:xFWeb.formSubmit('FacadeAprovarDescontoTMF');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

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
</xfweb:template>
