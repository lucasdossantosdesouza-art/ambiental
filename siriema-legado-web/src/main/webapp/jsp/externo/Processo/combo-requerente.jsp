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
	 
	Pessoa pessoa = (Pessoa) session.getAttribute(request.getParameter("name"));
	String nome = ""; 
	if(pessoa instanceof PessoaJuridica){
		PessoaJuridica requerente = (PessoaJuridica)pessoa;
		nome = requerente.getNomeFantasia();
	}else{
		PessoaFisica requerente = (PessoaFisica)pessoa;
		nome = requerente.getNome();
	}
	
	 
%>

<html>
<head>
<title></title>
    <style>
BODY { border: 0; margin: 0; cursor: default; }
	</style>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>

function verificaRequerente(campo){
	/*
	 * Verifica se o cpf digitado é valido e se o representante legal está cadastrado 
	 */
	if (campo.value.length <= 14){
		if (campo.value == '') {
			<% if (pessoa != null) {%>
				mostraNome();
			<%}%>
		} else {
			if (parent.checaCPF(campo)){
				xFWeb.formSubmit('FacadeVerificaRequerente');
			}
		}
	}
	<%="document.getElementById('hidden_"+request.getParameter("name")+"').value = document.getElementById('"+request.getParameter("name")+"').value;"%>}

function limpaCampo(){
	/*
	 * Limpa a pessoa buscada
	 */
	 xFWeb.formSubmit('FacadeLimpaRequerente');
}

function escondeNome(){
	<%="document.getElementById('"+request.getParameter("name")+"').value = '';"%>
}

function mostraNome(){
	<% 
	/*
	 * Mostra o nome do querentente e seta o Id
	 */
	if (pessoa != null) {%>
		<%="document.getElementById('"+request.getParameter("name")+"').value = '"+ nome + "';"%>
		<%="parent.document.getElementById('pessoa.pkPessoa').value = '"+pessoa.getPkPessoa() +"';"%>
	<%}%>
}
</script>

</head>

<body>


<xfweb:form controller="cPUBLIC" model="PessoaFisica" facade="FacadeVerificaRequerente" destiny="externo/Processo/combo-requerente.jsp">

<table width="100%" border="0" align="center" cellspacing="0" bgcolor="#EAFFEA">
	<tr id="trPessoa.nome" nowrap>
		<td id="tdPessoa.nome">
			<input type="text" name="<%=request.getParameter("name")+"_on"%>" size="35" id="<%=request.getParameter("name")%>" maxlength="14" mask="CPF" onblur="verificaRequerente(this)" onfocus="escondeNome()">
			<img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio. Favor informar o Requerente do Processo">
			<input type="button" value="Limpar" class="botao" onClick="limpaCampo()"/><br />
		</td>
	</tr>
</table>
</xfweb:form>

<xfweb:form controller="cPUBLIC" model="PessoaFisica" facade="FacadeLimpaRequerente" destiny="externo/Processo/combo-requerente.jsp">
	<input type="hidden" name="<%="hidden_"+request.getParameter("name")+"_on"%>" id="<%="hidden_"+request.getParameter("name")%>" value="">
</xfweb:form>

</body>
	
	<%	
	/*
	 * Caso o representante legal tenha sido encontrado ou cadastrado, mostra o nome dele;
	 * caso contrario, mostra o campo cpf vazio
	 */
	if (pessoa == null){ %>
		<script> escondeNome(); </script>
	<%} else {%>
		<script> mostraNome(); </script>
	<%}%>
</html>

</xfweb:template>
	<script>
		parent.document.getElementById("tipoRequerente").focus();
	</script>