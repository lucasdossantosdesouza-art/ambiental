<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="/Florestal.tld" prefix="florestal" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.util.ValidaCpfCnpjUtil,br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.DateUtil,java.util.*,java.text.SimpleDateFormat,br.com.nexen.xfweb.util.XContext,br.com.nexen.xfweb.util.xMessage"%>
<xfweb:template authentication="false" showError="false">
<%
	String erro = "";
	String numeroCpfCnpj = "12345678000195";
	if (request.getParameter("cpfCnpj")!=null && !request.getParameter("cpfCnpj").equals("")){
		numeroCpfCnpj = request.getParameter("cpfCnpj");
	}
	numeroCpfCnpj = ValidaCpfCnpjUtil.adicionaMascaraCpfCnpj(numeroCpfCnpj);
	Pessoa pessoa = Pessoa.getPessoaByIdentificacao(numeroCpfCnpj);
	PagamentoCTE pagamentoCTE = null;
	String pkPagamentoCTE = "";
	if (pessoa != null){
		Cte cte = pessoa.getCte();
		if (cte != null){
			Integer ano = 2008;
			Integer trimestre = 4;
			if (request.getParameter("ano")!=null && !request.getParameter("ano").equals("")){
				ano = new Integer(request.getParameter("ano"));
			}
			
			if (request.getParameter("trimestre")!=null && !request.getParameter("trimestre").equals("")){
				trimestre = new Integer(request.getParameter("trimestre"));
			}
			pagamentoCTE = PagamentoCTE.findByCTEAnoTrimestre(cte.getPkCte(), ano, trimestre);
			if (pagamentoCTE != null){
				pkPagamentoCTE = pagamentoCTE.getPkPagamentoCTE().toString();
			}else{
				erro = "Não existe boleto para o ano/trimestre informado.";
			}
		}else{
			erro = "A pessoa não possui um CTE.";
		}
	}else{
		erro = "A pessoa não está cadastrada no sistema.";
	}
%>

<florestal:cteSync numerocpfcnpj="<%=numeroCpfCnpj%>"/>

	<html>
	<head>
    	<title>Carregando DAEMS</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

<%
	if (!erro.equals("")){
%>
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
						<%=erro%>
				<br></b></td>
			</tr>
		</table>
    </body>
<%
	} else if (request.getSession(true).getAttribute("XFWEB_MESSAGE") != null){
		xMessage e = (xMessage) request.getSession(true).getAttribute("XFWEB_MESSAGE");
		if (!e.getContent().contains("; nested exception is")){
%>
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
						<%=e.getContent()%>
				<br></b></td>
			</tr>
		</table>
    </body>


<%
		}else{
%>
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
		</table>
    </body>
<%
		}
	}else{
%>
	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="PagamentoCTE" controller="cPUBLIC" facade="FacadeGerarDAEMSCTE" destiny="externo/DAEMSCTE/Info.jsp">

		<xfweb:field name="pkPagamentoCTE" type="hidden">
			<xfweb:attribute name="value" value="<%=pkPagamentoCTE%>"/>
		</xfweb:field>
		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >	
			<tr>
				<td colspan="3" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="3" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td>&nbsp;</td>
		        <td width="80%" style=" padding-rigth: 12px;"><b>Carregando ...<br></b></td>
				<td>&nbsp;</td>
			</tr>
		</table>
	</body>
	</xfweb:form>
	<script>
		xFWeb.formSubmit('FacadeGerarDAEMSCTE');
	</script>
<%
	}
%>
</html>
</xfweb:template>
