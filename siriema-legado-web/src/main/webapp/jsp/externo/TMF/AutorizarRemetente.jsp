<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template>
<xfweb:security type="request" action="AUTORIZARREMETENTE"  notification="yes">
<%
	//** RECUPERA PESSOA
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();

	//** RECUPERA TMF
	TMF tmf = TMF.findByPrimaryKey(new Integer(request.getParameter("OId")));
	XContext.logger.debug("Bloquada ="+(tmf.getStatusBloqueio() == TMF.StatusBloqueio.Bloqueada));
	Caf remetente = tmf.getRemetente();
	Caf destinatario = tmf.getDestinatario();
%>	
	<html>
	<head>
    	<title>Autorizar Remetente a Imprimir DAEMS</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<%if (tmf.getStatusImpressao() != TMF.StatusImpressao.PENDENTE || !caf.getPkCaf().equals(destinatario.getPkCaf())){ %>

    <body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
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
					<%if (!caf.getPkCaf().equals(destinatario.getPkCaf())){ %>
						Apenas o Destinatário da TMF pode autorizar a impressão do DAEMS pelo Remetente.
					<%}else if (tmf.getStatusImpressao() == TMF.StatusImpressao.AUTORIZADO_REMETENTE){%>
						A TMF escolhida já foi autorizada para ser impressa pelo remetente.
					<%}else if (tmf.getStatusImpressao() == TMF.StatusImpressao.CANCELADA){%>
						Esta opera&ccedil;&atilde;o n&atilde;o &eacute; permitida, pois a TMF est&aacute; cancelada.
					<%}else if (tmf.getStatusImpressao() == TMF.StatusImpressao.IMPRESSO_DESTINATARIO || tmf.getStatusImpressao() == TMF.StatusImpressao.IMPRESSO_REMETENTE){%>
						Esta opera&ccedil;&atilde;o n&atilde;o &eacute; permitida, pois j&aacute; foi impressa.
					<%}%>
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
    <%} else if(tmf.getStatusBloqueio() == TMF.StatusBloqueio.Bloqueada){%>
		<body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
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
						Esta opera&ccedil;&atilde;o n&atilde;o &eacute; permitida, pois a TMF est&aacute; bloqueada.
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
	<%} else {%>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="TMF" facade="FacadeUpdate" destiny="core/CloseWindow.jsp">

		<xfweb:field name="statusImpressao" type="hidden" load="no">
			<xfweb:attribute name="id" value="statusImpressao"/>
			<xfweb:attribute name="value" value="<%=new Integer(TMF.StatusImpressao.AUTORIZADO_REMETENTE.ordinal()).toString()%>"/>
		</xfweb:field>

		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
			
			<tr>
				<td colspan="2" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="2" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div></td>
		        <td style=" padding-right: 12px;"><b>Deseja autorizar a impressão do DAEMS pelo Remetente?<br></b></td>
			</tr>
			<tr valign="middle">
				<td style="border-top:1px gray solid" colspan="2" height="45" >
					<table border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td>
								<table border="0" cellspacing="0" cellpadding="0" align="left">
									<tr onselectstart="return false" onClick="javascript:xFWeb.formSubmit('FacadeUpdate');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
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

	<%}%>
</html>
</xfweb:security>
</xfweb:template>
