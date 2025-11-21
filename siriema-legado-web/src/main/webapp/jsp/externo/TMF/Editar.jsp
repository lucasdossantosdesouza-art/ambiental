<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();
	String fkRemetente = "";
	if(caf != null){
		fkRemetente = caf.getPkCaf().toString();
	}
	
	TMF tmf = TMF.findByPrimaryKey(new Integer(request.getParameter("OId")));

	if(session.getAttribute("XFWEB_MESSAGE") == null){
		session.removeAttribute("produtos");
		session.removeAttribute("descontosTMF");
		request.getSession(true).setAttribute("destinatario", null);
		request.getSession(true).setAttribute("identificacao", null);
		request.getSession(true).setAttribute("tipo", null);
	}

	List produtos = ProdutoTMF.findProdutosByTMF(tmf.getPkTMF());
	session.setAttribute("produtos",produtos);
%>

<script language="JavaScript" type="text/javascript" src="js/Tmf.js"></script>
<script language="JavaScript">
	
	LeftPosition = (screen.width) ? (screen.width-400)/2 : 0;
	TopPosition = (screen.height) ? (screen.height-200)/2 : 0;
	
	function salvar(){
		var valido = false;
		var valor = document.frames('iframeDestinatario').document.getElementById('tipoCadastro').options.selectedIndex;
		if (valor == '0'){
			//tipo CPF
			valido = checaCPF(document.frames('iframeDestinatario').document.getElementById('idCpf').value);
			document.getElementById('tipo').value = 'cpf';
			document.getElementById('identificacao').value = document.frames('iframeDestinatario').document.getElementById('idCpf').value;
			
		}else if (valor == '1'){
			//tipo CNPJ
			valido = checaCNPJ(document.frames('iframeDestinatario').document.getElementById('idCnpj').value);
			document.getElementById('tipo').value = 'cnpj';
			document.getElementById('identificacao').value = 		document.frames('iframeDestinatario').document.getElementById('idCnpj').value;
		}
		if (valido!=false){
			var teste = xFWeb.formSubmit('FacadeGerarTMFRemetente');
			if(teste){
				document.getElementById("btnSave").disabled = true;
			}
		}
	}

</script>

<xfweb:security type="request" action="GERARTMFREMETENTEEXTERNO"  notification="yes">
<xfweb:template>
	<html> 
	<head>
    	<title>Editar TMF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<%
	String justificativa = "";

	if (tmf.getStatusBloqueio().equals(TMF.StatusBloqueio.Bloqueada)){
		justificativa = "A TMF escolhida não pode ser editada pois está bloqueada.";
	}else if (tmf.getStatusImpressao().equals(TMF.StatusImpressao.CANCELADA)){
		justificativa = "A TMF escolhida não pode ser editada pois está cancelada.";
	}else if (!caf.getPkCaf().equals(tmf.getEmissor().getPkCaf())){
		justificativa = "Apenas o emissor da TMF pode editá-la.";
	}else if (tmf.getStatusImpressao().equals(TMF.StatusImpressao.IMPRESSO_DESTINATARIO) || tmf.getStatusImpressao().equals(TMF.StatusImpressao.IMPRESSO_REMETENTE)){
		justificativa = "A TMF escolhida não pode ser editada pois já foi impressa.";
	}else if (tmf.getTmf() != null && tmf.getTipoTMF().equals(TMF.ORIGINAL)){
		justificativa = "A TMF escolhida não pode ser editada pois foi ajustada. Apenas o ajuste pode ser editado.";
	}
	%>

	<%if (!justificativa.equals("")){%>
	<script>
		window.moveTo(300,300);
		window.resizeTo(380,150);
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
				<td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div></td>
		        <td style=" padding-right: 12px;"><b>
				<%=justificativa%>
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

	<%} else if (tmf.getTmf() != null && tmf.getTipoTMF().equals(TMF.AJUSTADA)){%>

	<script>
		location.href = "EditarAjuste.jsp?ModId="+request.QueryString("ModId")+"&OId="+request.QueryString("OId");
	</script>


	<%} else if (caf.getPkCaf().equals(tmf.getDestinatario().getPkCaf())){%>

	<script>
		location.href = "EditarDestinatario.jsp?ModId="+request.QueryString("ModId")+"&OId="+request.QueryString("OId");
	</script>

	<%} else {%>

	<script>
		location.href = "EditarRemetente.jsp?ModId="+request.QueryString("ModId")+"&OId="+request.QueryString("OId");
	</script>
	
	<%}%>

    </html>

</xfweb:template>
</xfweb:security>

