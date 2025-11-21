<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
	<xfweb:xfaces name="template.head"/>
<% 
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Atividade atividade = null;
	if (request.getParameter("fkAtividade") != null && !"".equals(request.getParameter("fkAtividade"))){
		atividade = Atividade.findByPrimaryKey(new Integer(request.getParameter("fkAtividade")));
	}
%>

<xfweb:method name="itensImovel" method="Imovel.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="active" value="1" criteria="=="/>
	<xfweb:filter name="fkPessoa" value="<%=pessoa.getPkPessoa().toString()%>"/>
</xfweb:method>

<html>
<head>
<title></title>
    <style>
BODY { border: 0; margin: 0; cursor: default; }
	</style>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

</head>

<body>
	<div id="tamanho">
		<table style="background:#eeeeee;border-left:0pt gray solid;border-right:0pt gray solid;border-bottom:0pt gray solid;" width="100%" border="0" cellspacing="0" cellpadding="2" align="center">

		<tr nowrap>
		
			<td width="16%" nowrap>
				<xfweb:field name="fkImovel" type="select-one"> 
					<xfweb:attribute name="optiontitle" value=""/>
					<xfweb:attribute name="validationmsg" value="Informe o campo [Imóvel]."/>
					<xfweb:attribute name="mask" value="SELECTED"/>
					<xfweb:attribute name="required" value="yes"/>
					<xfweb:attribute name="onchange" value="parent.changeImovel(this.value)"/>
					<xfweb:attributes-method method="itensImovel" text="nome" value="pkImovel"/>
				</xfweb:field>
			</td>

			<td width="16%" nowrap>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnNew"/>
					<xfweb:attribute name="caption" value="Novo Imóvel"/>
					<xfweb:attribute name="description" value="Novo Imovel"/>			
					<xfweb:attribute name="action" value="xFWeb.openWindow(585,300,'../Imovel/New.jsp');"/>			
					<xfweb:attribute name="icon" value="icon_new.svg"/>
				</xfweb:xfaces>
			</td>
		</tr>
		</table>
		
		<script>
		<%if (atividade != null && atividade.getCategoria().getImovel() != null && atividade.getCategoria().getImovel().intValue() == Categoria.SIM) { %>
				parent.document.all['displayComboImovel'].style.display = "block"; 
				parent.document.all['displayComboProdutosOriginados'].style.display = "none";
				parent.document.all['displayComboProdutosConsumidos'].style.display = "none";
		<%}else{ %>
				parent.document.all['displayComboImovel'].style.display = "none";
				parent.document.all['displayComboProdutosOriginados'].style.display = "none";
				parent.document.all['displayComboProdutosConsumidos'].style.display = "none";
		<%}%>
		</script>

	</div>

	<script language="JavaScript" type="text/javascript">
		parent.document.getElementById("iframeImovel").height = document.getElementById("tamanho").scrollHeight;
	</script>

</body>
</html>
</xfweb:template>
