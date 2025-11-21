<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
	<xfweb:xfaces name="template.head"/>
<% 
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Integer pkPais = Pais.findByName("BRASIL").getPkPais();
%>

<xfweb:method name="itensImovel" method="Imovel.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="fkPais" value="<%=pkPais %>" type="Integer" />
	<xfweb:filter name="tipo" value="<%=Imovel.RURAL %>"/>
	<xfweb:filter name="fkPessoa" value="<%=pessoa.getPkPessoa() %>" type="Integer"/>
</xfweb:method>

<html>
<head>
<title></title>
    <style>
BODY { border: 0; margin: 0; cursor: default; }
	</style>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
	function changeImovel(imovel){
		if (imovel != ""){
			parent.document.all['fkImovel_on'].value = imovel;
			parent.document.all['iframeFormImovel'].src='form-imovel.jsp?OId='+imovel;
			parent.document.all['displayDadosImovel'].style.display='block';
		}else{
			parent.document.all['fkImovel_on'].value = '';
			parent.document.all['iframeFormImovel'].src='form-imovel.jsp';
			parent.document.all['displayDadosImovel'].style.display='none';
		}
	}
</script>
</head>

<body>
	<table style="background:#eeeeee;border-left:0pt gray solid;border-right:0pt gray solid;border-bottom:0pt gray solid;" width="100%" border="0" cellspacing="0" cellpadding="2" align="center">
		<tr nowrap>
			<td width="16%" nowrap>
				<xfweb:field name="fkImovel" type="select-one"> 
					<xfweb:attribute name="optiontitle" value=""/>
					<xfweb:attribute name="validationmsg" value="Informe o campo [Imóvel]."/>
					<xfweb:attribute name="mask" value="SELECTED"/>
					<xfweb:attribute name="required" value="yes"/>
					<xfweb:attribute name="onchange" value="changeImovel(this.value)"/>
					<xfweb:attributes-method method="itensImovel" text="nome" value="pkImovel"/>
				</xfweb:field>
			</td>
			<td width="16%" nowrap>
				<xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnNew"/>
					<xfweb:attribute name="caption" value="Novo Imóvel"/>
					<xfweb:attribute name="description" value="Novo Imovel"/>			
					<xfweb:attribute name="action" value="xFWeb.openWindow(800,500,'${pageContext.request.contextPath}/jsp/externo/Imovel/New.jsp?ModId=${param.ModId }');"/>
					<xfweb:attribute name="icon" value="icon_new.svg"/>
				</xfweb:xfaces>
			</td>
		</tr>
	</table>
</body>
</html>
<%
	if (request.getParameter("fkImovel") != null){
		out.println("<script>");
		out.println("document.all['fkImovel_on'].value='"+request.getParameter("fkImovel")+"';");
		out.println("changeImovel("+request.getParameter("fkImovel")+");");
		out.println("</script>");
	}
%>
</xfweb:template>
