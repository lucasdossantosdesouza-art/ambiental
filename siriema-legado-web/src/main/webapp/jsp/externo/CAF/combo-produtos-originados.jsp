<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext,br.com.nexen.xfweb.util.*,java.util.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template>

<% 
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Atividade atividade = null;
	Iterator iProdutos = null;
	if (request.getParameter("fkAtividade") != null){
		atividade = Atividade.findByPrimaryKey(new Integer(request.getParameter("fkAtividade")));
		iProdutos = atividade.getProdutosOriginados();
	}
%>

<html>
	<head>
		<title></title>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<xfweb:xfaces name="template.head"/>
	</head>

	<script language="JavaScript" type="text/javascript" src="js/combo-produto.js"></script>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	
	<div id="tamanho">
			<table style="padding:5px; background-color:#f6f6f6;" width="100%" border="0" cellspacing="0" cellpadding="2" align="center">
				<tr height="15">
					<td width="99%" colspan="7" align="center" ><strong>Produtos Originados</strong> </td>
				</tr>				
				<tr style="color:#0a570a;" height="15" bgcolor="#E5E5E5">
					<td width="1%"><strong></strong> </td>
					<td width="50%"><strong>Nome</strong></td>
					<td width="25%" id="nomePorte" style="display:none"><strong>Porte Anual</strong></td>
					<td width="24%" colspan="4" id="nomeUnidade" style="display:none"><strong>Unidade</strong></td>
				</tr>
			<%if (iProdutos != null) {
					while (iProdutos.hasNext()){ 
						Produto produto = (Produto)iProdutos.next();%>

						<tr>
							<td width="1%" id="check" nowrap><nobr><input validationmsg="Informe os produtos deste imóvel." mask="SELECTED"  required="" type="checkbox" name="produtos_<%=produto.getPkProduto()%>_on" value="<%=produto.getPkProduto()%>" onclick="mostraDetalhesOriginados(this)"></nobr></td>
							
							<%String nomeProduto = "nome_"+produto.getPkProduto().toString();%>
							<xfweb:field name="<%=nomeProduto%>" type="hidden">
								<xfweb:attribute name="value" value="<%=produto.getNome()%>"/> 
							</xfweb:field>
						
							<td id="nomeProduto" width="99%" nowrap><nobr><%=produto.getNome()%></nobr></td>

							<td id="vPorte_<%=produto.getPkProduto()%>" width="20%" style="display:none" nowrap>
							<%String nomePorte = "volumePorte_"+produto.getPkProduto();%>
								<xfweb:field name="<%=nomePorte%>" type="text"> 
									<xfweb:attribute name="validationmsg" value="Informe o porte do Produto escolhido."/>
									<xfweb:attribute name="mask" value="REAL"/>
									<xfweb:attribute name="required" value="yes"/>
									<xfweb:attribute name="maxlength" value="12"/>
									<xfweb:attribute name="value" value=""/>
									<xfweb:attribute name="size" value="12"/>
									<xfweb:attribute name="onkeyup" value="recuperaProduto(this.name)"/>
								</xfweb:field>
							</td>
							
							<xfweb:method name="itensUnidade" method="Produto.getUnidades" sort="nome" pagesize="9999">
								<xfweb:filter name="fkProduto" value="<%=produto.getPkProduto().toString()%>"/>
							</xfweb:method>

							<td id="vUnidade_<%=produto.getPkProduto()%>" width="20%"  style="display:none" nowrap>
							<%String nomeUnidade = "unidade_"+produto.getPkProduto();%>
								<xfweb:field name="<%=nomeUnidade%>" type="select-one">
									<xfweb:attribute name="optiontitle" value=""/>
									<xfweb:attribute name="validationmsg" value="Informe o campo [Unidade]."/>
									<xfweb:attribute name="mask" value="SELECTED"/>
									<xfweb:attribute name="required" value="yes"/>
									<xfweb:attribute name="value" value=""/>
									<xfweb:attribute name="onchange" value="recuperaProduto(this.name)"/>
									<xfweb:attributes-method method="itensUnidade" text="nome" value="pkUnidade"/>
								</xfweb:field>
							</td>
						</tr> 
						<tr>
							<td height="1" width="100%" colspan="4" class="separatorLine"></td>
						</tr>

					<script>
					   categoria = 1;
					   parent.document.all['total_originados_on'].value = '';
					<% if (atividade != null && atividade.getCategoria().getProducao().intValue() == Categoria.SIM) { %>
							parent.document.all['displayComboProdutosOriginados'].style.display = "block";
							parent.document.all['displayInfoProdutos'].style.display = "block";
					<%  }%>
					</script>

			<%}}%>

			</table>
	</div>
	</body>
</html>

</xfweb:template>

<script>
	parent.document.getElementById("iframeProdutosOriginados").height = document.getElementById("tamanho").scrollHeight;
</script>