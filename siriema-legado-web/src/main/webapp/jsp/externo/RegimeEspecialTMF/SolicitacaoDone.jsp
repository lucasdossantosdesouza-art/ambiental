<%@ page import="br.com.nexen.florestal.model.*, br.com.nexen.xfweb.util.XContext" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>

<html>
<head>
	<title> Solicitação de Regime Especial da TMF </title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript">
function setFocus(){
	window.focus();
}
window.onblur = setFocus;

function fechar(){	
	opener.parent.location.replace(opener.parent.location.href);
	window.close();
}
</script>
<body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="window.resizeTo(420,300);">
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
			<td style=" padding-right: 12px;">A solicita&ccedil;&atilde;o do Regime Especial de Pagamento foi conclu&iacute;da com sucesso! <br><br>
			Para que o Regime Especial solicitado entre em vigor, voc&ecirc; deve Protocolar nÓRGÃO AMBIENTAL a documenta&ccedil;&atilde;o solicitada em lei para utiliza&ccedil;&atilde;o do regime especial de pagamento da T.M.F.<br>
			<br>
			<div style="color:#0a570a;"> Endere&ccedil;ÓRGÃO AMBIENTAL: Rua Desembargador Le&atilde;o Neto do Carmo, s/n° - Quadra 03 - Setor 03, Parque dos Poderes - Campo Grande - MS - CEP:79031-902 Fone: 0xx67 - 3318- 5600.</div>
			</td>

	</tr>
	<tr valign="middle">
		<td style="border-top:1px gray solid" colspan="2" height="45" >
			<table border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td>
						<table border="0" cellspacing="0" cellpadding="0" align="left">
							<tr onselectstart="return false" onClick="fechar();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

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
