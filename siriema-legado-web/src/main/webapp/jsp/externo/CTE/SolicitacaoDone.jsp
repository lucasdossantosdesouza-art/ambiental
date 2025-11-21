<%@ page import="br.com.nexen.florestal.model.*, br.com.nexen.xfweb.util.XContext" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>

<%
	//**ATUALIZA A PESSOA DA SESSION
    Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
    Integer pkPessoa = pessoa.getPkPessoa(); 
    request.getSession(true).removeAttribute("FLORESTAL.PESSOA");
    pessoa = Pessoa.findPessoaByPrimaryKey(pkPessoa);
    request.getSession(true).setAttribute("FLORESTAL.PESSOA", pessoa);
	String idRelatorio;
	if (pessoa.getTipo().intValue() == Pessoa.FISICA) {
		idRelatorio = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.SOLICITA_CTE_PFISICA");
	} else {
		idRelatorio = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.SOLICITA_CTE_PJURIDICA");
	}
	Cte cte = pessoa.getCte();
%>
<html>
<head>
	<title> Solicitação do CTE </title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript">
function setFocus(){
	window.focus();
}
window.onblur = setFocus;

function fechar(){
	parent.location.reload();
	window.close();	
	/*opener.parent.location.replace(opener.parent.location.href);
	window.close();*/
}
</script>
<body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<div align="center" style="padding:70px;">
<table class="plainbox" width="75%" border="0" cellspacing="0" cellpadding="0" height="70%" id="tblMain" >
	<tr>
		<td colspan="2" height="1" bgcolor="gray"></td>
	</tr>
	<tr>
		<td colspan="2" height="1" bgcolor="white"></td>
	</tr>
	<tr>
            <td width=100 >
            <div align=center><img src="${pageContext.request.contextPath}/core/theme/Default/sysDialogImages/Information.gif" width='64' height='64'></div>
            </td>
		<td style="padding-right: 12px; font-size:12px;">
			<p style="font-size:14px;"><b>A solicitação do CTE foi concluída com sucesso!</b></p>
			<p>Os dados do seu endereço foram alterados de acordo com o seu cadastro junto ao IBAMA</p>
			<p>Por favor, verifique os dados referentes ao endereço no menu "Dados Pessoais"</p>
			<p>Caso haja alguma inconformidade, favor realizar as devidas alterações.</p>
		</td>
	</tr>
	<tr valign="middle">
		<td style="border-top:1px gray solid" colspan="2" height="45" background="${pageContext.request.contextPath}/core/theme/Default/body_fill.gif">
			<table border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td>
						<table border="0" cellspacing="0" cellpadding="0" align="left">
							<tr onselectstart="return false" onClick="fechar();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

                <td><img src="${pageContext.request.contextPath}/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
								<td class="cursortext" background="${pageContext.request.contextPath}/core/theme/Default/Buttons/button_middle.gif" width="35" align="center"><span><nobr>Ok </nobr></span></td>

                <td><img src="${pageContext.request.contextPath}/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
</div>
</body>
</html>
<script>
//xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId='+<%=idRelatorio%>+'&pkCte_on='+<%=cte.getPkCte()%>);
</script>

</xfweb:template>
