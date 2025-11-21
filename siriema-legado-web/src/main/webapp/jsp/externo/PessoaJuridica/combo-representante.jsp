<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template>
	<xfweb:xfaces name="template.head"/>
<%
	
	PessoaFisica representanteLegal = new PessoaFisica();

	if (session.getAttribute(request.getParameter("name")) == null && 
			(request.getParameter("OId") != null 
				&& !request.getParameter("OId").equals("null") 
				&& !request.getParameter("OId").equals("")) 
			&&	request.getParameter("limpar") == null ){

		/*
		 * Caso venha da página de editar
		 */
		representanteLegal = PessoaFisica.findByPrimaryKey(new Integer(request.getParameter("OId")));
	}else{

		/*
		 * Recupera o representante da session procurado pela pessoa
		 * request.getParameter("name") é o parametro que diz se é o representante 1 ou 2
		 */
		representanteLegal = (PessoaFisica) session.getAttribute(request.getParameter("name"));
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
	<%="document.getElementById('hidden_"+request.getParameter("name")+"').value = document.getElementById('"+request.getParameter("name")+"').value;"%>
}

function limpaCampo(){
	/*
	 * Limpa a pessoa buscada
	 */
	 xFWeb.formSubmit('FacadeLimpaRepresentanteLegal')
}

function escondeNome(){
	<%="document.getElementById('"+request.getParameter("name")+"').value = '';"%>
}

function mostraNome(){
	<% 
	/*
	 * Mostra o nome e o cpf do representante legal e seta a fk dele no formulário principal
	 */
	if (representanteLegal != null) {
		out.println("document.getElementById('"+request.getParameter("name")+"').value = '"+representanteLegal.getCpf() + " - " + representanteLegal.getNome()+"';");
		if (request.getParameter("name").equals("cpfRepresentante")){
			out.println("parent.document.getElementById('fkRepresentanteLegal').value = '"+representanteLegal.getPkPessoaFisica() +"';");
		} else {
			out.println("parent.document.getElementById('fkRepresentanteLegal2').value = '"+representanteLegal.getPkPessoaFisica() +"';");
		}
	}
	%>
}
</script>

</head>

<body>


<xfweb:form controller="cPUBLIC" model="PessoaFisica" facade="FacadeVerificaRepresentanteLegal" destiny="externo/PessoaJuridica/combo-representante.jsp">

<table style="background:#eeeeee;" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr id="trCpf" nowrap>
		<td id="tdCpf">
			<xfweb:field name="<%=request.getParameter("name")%>" load="no" type="text"> 
				<xfweb:attribute name="validationmsg" value="Informe o CPF"/>
				<xfweb:attribute name="mask" value="CPF"/>
			<%if (request.getParameter("name").equals("cpfRepresentante")){%>
				<xfweb:attribute name="required" value="yes"/>
			<%}%>
				<xfweb:attribute name="maxlength" value="14"/>
				<xfweb:attribute name="id" value="<%=request.getParameter("name")%>"/>
				<xfweb:attribute name="size" value="35"/>
				<xfweb:attribute name="onblur" value="verificaRepresentanteLegal(this)"/>
				<xfweb:attribute name="onfocus" value="escondeNome()"/>
			</xfweb:field>
			<input type="button" value="Limpar" class="botao" onClick="limpaCampo()"/><br />
		</td>
	</tr>
</table>
</xfweb:form>

<xfweb:form controller="cPUBLIC" model="PessoaFisica" facade="FacadeLimpaRepresentanteLegal" destiny="externo/PessoaJuridica/combo-representante.jsp">
	<xfweb:field name="<%="hidden_"+request.getParameter("name")%>" load="no" type="hidden">
		<xfweb:attribute name="id" value="<%="hidden_"+request.getParameter("name")%>"/>
		<xfweb:attribute name="value" value=""/>
	</xfweb:field>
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
