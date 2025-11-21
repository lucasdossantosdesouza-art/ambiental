<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template authentication="false">
	<xfweb:xfaces name="template.head"/>
<%
	/*
	 * Recupera o representante da session procurado pela pessoa
	 * request.getParameter("name") é o parametro que diz se é o representante 1 ou 2
	 */
	PessoaFisica representanteLegal = (PessoaFisica) session.getAttribute(request.getParameter("name"));
%>

<html>
<head>
<title></title>
    <style>
BODY { border: 0; margin: 0; cursor: default; }
	</style>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>

function verificaRepresentanteLegal(campo){
	/*
	 * Verifica se o cpf digitado é valido e se o representante legal está cadastrado 
	 */
	if (campo.value.length <= 14){
		if (campo.value == '') {
			<% if (representanteLegal != null) {%>
				mostraNome();
			<%}%>
		} else {
			if (parent.checaCPF(campo)){
				xFWeb.formSubmit('FacadeVerificaRepresentanteLegal')
			}
		}
	}
	<%="document.getElementById('hidden_"+request.getParameter("name")+"').value = document.getElementById('"+request.getParameter("name")+"').value;"%>}

function limpaCampo(){
	/*
	 * Limpa a pessoa buscada
	 */
	 xFWeb.formSubmit('FacadeLimpaRepresentanteLegal');
}

function escondeNome(){
	<%="document.getElementById('"+request.getParameter("name")+"').value = '';"%>
}

function mostraNome(){
	<% 
	/*
	 * Mostra o nome e o cpf do representante legal e seta a fk dele no formulário principal
	 */
	if (representanteLegal != null) {%>
		<%="document.getElementById('"+request.getParameter("name")+"').value = '"+representanteLegal.getCpf() + " - " + representanteLegal.getNome()+"';"%>
		if (request.QueryString("name") == "cpfRepresentante"){
			<%="parent.document.getElementById('fkRepresentanteLegal').value = '"+representanteLegal.getPkPessoa() +"';"%>
		} else {
			<%="parent.document.getElementById('fkRepresentanteLegal2').value = '"+representanteLegal.getPkPessoa() +"';"%>
		}
	<%}%>
}
</script>

</head>

<body>


<xfweb:form controller="cPUBLIC" model="PessoaFisica" facade="FacadeVerificaRepresentanteLegal" destiny="main/pessoajuridica/combo-representante.jsp">

<table width="100%" border="0" align="center" cellspacing="0" bgcolor="#EAFFEA">
	<tr id="trCpf" nowrap>
		<td id="tdCpf">
			<input type="text" name="<%=request.getParameter("name")+"_on"%>" size="35" id="<%=request.getParameter("name")%>" maxlength="14" mask="CPF" onblur="verificaRepresentanteLegal(this)" onfocus="escondeNome()">
			<%if (request.getParameter("name").equals("cpfRepresentante")){%>
				<img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio. Favor informar o Representante Legal">
			<%}else{%>
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<%}%>
			<input type="button" value="Limpar" class="botao" onClick="limpaCampo()"/><br />
		</td>
	</tr>
</table>
</xfweb:form>

<xfweb:form controller="cPUBLIC" model="PessoaFisica" facade="FacadeLimpaRepresentanteLegal" destiny="main/pessoajuridica/combo-representante.jsp">
	<input type="hidden" name="<%="hidden_"+request.getParameter("name")+"_on"%>" id="<%="hidden_"+request.getParameter("name")%>" value="">
</xfweb:form>

</body>
	
	<%	
	/*
	 * Caso o representante legal tenha sido encontrado ou cadastrado, mostra o nome dele;
	 * caso contrario, mostra o campo cpf vazio
	 */
	if (representanteLegal == null){ %>
		<script> escondeNome(); </script>
	<%} else {%>
		<script> mostraNome(); </script>
	<%}%>
</html>

</xfweb:template>
	<script>
		parent.document.getElementById("razaoSocial").focus();
	</script>

	<%
	/*
	 * Caso o representante legal não seja encontrado, deve abrir o popup avisando que ele deve ser cadastrado
	 */
	PessoaFisica representanteLegal = (PessoaFisica) request.getSession(true).getAttribute(request.getParameter("name"));

	 if (request.getParameter("cadastrar") != null && request.getParameter("cadastrar").equals("true")){ %>
			<script>
				escondeNome();
				xFWeb.openWindow(380,150,'cadastraRepresentante.jsp?campo='+request.QueryString("name"));
			</script>
	<%}%>
