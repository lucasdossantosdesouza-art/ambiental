<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.DateUtil,java.util.*,java.text.SimpleDateFormat,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template>
	<%
		//** RECUPERA cpfCnpj
		Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
		String numeroCpfCnpj = pessoa.getNumeroIdentificacao();
		
		//** RECUPERA PagamentoCTE
		PagamentoCTE pagamentoCTE = PagamentoCTE.findByPrimaryKey(new Integer(request.getParameter("OId")));

		//** RECUPERA conectouIbama
		Boolean conectouIbama = request.getParameter("conectouIbama").equals("1")?true:false;
	%>	
	<html>
	<head>
    	<title>Confirmar Impressão do DAEMS</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
		<script>	
			function salvar(){
				document.getElementById('confirmacao').style.display='none';
				document.getElementById('loading').style.display='';
				xFWeb.formSubmit('FacadeGerarDAEMSCTE');
			}
		</script>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<%if (pagamentoCTE == null || (pagamentoCTE != null && pagamentoCTE.getStatus() != null && pagamentoCTE.getStatus().equals(PagamentoCTE.PAGO))){%>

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
						N&atilde;o existem pend&ecirc;ncias para o pagamento selecionado.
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

	<%} else if (!pagamentoCTE.podeImprimirBoleto(conectouIbama)){%>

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
						Voc&ecirc; n&atilde;o pode imprimir este boleto, pois os dados para gera&ccedil;&atilde;o n&atilde;o est&atilde;o sincronizados com o IBAMA.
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

	<xfweb:form model="PagamentoCTE" facade="FacadeGerarDAEMSCTE" destiny="externo/DAEMSCTE/Info.jsp">
	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

		<xfweb:field name="numeroCpfCnpj" type="hidden" load="no">
			<xfweb:attribute name="id" value="numeroCpfCnpj"/>
			<xfweb:attribute name="value" value="<%=numeroCpfCnpj%>"/>
		</xfweb:field>

		<xfweb:field name="pkPagamentoCTE" type="hidden" load="no">
			<xfweb:attribute name="id" value="pkPagamentoCTE"/>
			<xfweb:attribute name="value" value="<%=pagamentoCTE.getPkPagamentoCTE().toString()%>"/>
		</xfweb:field>

		<div id="confirmacao" style="display:block">
			<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >	
				<tr>
					<td colspan="2" height="1" bgcolor="gray"></td>
				</tr>
				<tr>
					<td colspan="2" height="1" bgcolor="white"></td>
				</tr>
				<tr>
					<td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div></td>
					<td style=" padding-right: 12px;"><b>Deseja imprimir o DAEMS?<br>
					</b></td>
				</tr>
				<tr valign="middle">
					<td style="border-top:1px gray solid" colspan="2" height="45" >
						<table border="0" cellspacing="0" cellpadding="0" align="center">
							<tr>
								<td>
									<table border="0" cellspacing="0" cellpadding="0" align="left">
										<tr onselectstart="return false" onClick="salvar()" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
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
		</div>
		<div id="loading" align="center" style="padding:50px; left:500px; display:none"> 
			<img src="${pageContext.request.contextPath}/jsp/core/imgs/hourglass.gif" width="32" height="32">&nbsp;&nbsp;Carregando, aguarde...
		</div>
	</body>
	</xfweb:form>

	<%}%>

</html>
</xfweb:template>
