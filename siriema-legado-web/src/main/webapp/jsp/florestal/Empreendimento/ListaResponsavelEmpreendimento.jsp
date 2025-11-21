<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<xfweb:template>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<head>
<title></title>
<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
<META HTTP-EQUIV="CACHE-CONTROL" CONTENT="NO-CACHE" />
<META HTTP-EQUIV="CACHE-CONTROL" CONTENT="MUST-REVALIDATE" />
<META HTTP-EQUIV="Expires" CONTENT="-1" />
<META HTTP-EQUIV="CACHE-CONTROL" CONTENT="post-check=0, pre-check=0" />

<xfweb:xfaces name="template.head"/>
<c:set var="random" value="<%=Math.random() %>" />
<script>
function excluirLinhaResponsavel(identificador) {
	document.getElementById("indicePessoaEmpreendimento").value = identificador;
}

function preLoading() {
}	

function posLoading() {
	parent.document.getElementById("gridResponsavelEmpreendimento").src = "${pageContext.request.contextPath}/jsp/florestal/Empreendimento/ListaResponsavelEmpreendimento.jsp?${random}";
}
</script>	
</head>
<body>
<span id="indicatorResponsavelEmpreendimento" class="indicatorResponsavelEmpreendimento" style="display: none;"></span>
<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="1" align="center">
<tr>
	<td>
	  <table cellspacing=0 style="height:20px">
	  <tr onselectstart="return false">
			<td>
			<table style="height:100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<td class="toolBarButton" height="100%" title="Excluir Responsáveis" id="tdExcluirResponsavelEmpreendimento" align="left"><img align="absMiddle" src="/jsp/core/theme/Default/Icons/button_delete.gif" id="btnDeleteResonsavelEmpreendimento">&nbsp;Excluir Responsável</td>
			</tr>
			</table>
			<script language="JavaScript">
				var tdExcluirResponsavelEmpreendimento = document.getElementById("tdExcluirResponsavelEmpreendimento"); createButton(tdExcluirResponsavelEmpreendimento); tdExcluirResponsavelEmpreendimento.setEnabled(true);
			</script>
			</td>
	  </tr>
	  </table>
	</td>
</tr>
<tr>
	<td>
	<!-- CABEÇALHO LISTAGEM -->
	<table id="ListHeader" border="0" cellspacing="0" cellpadding="0" width="100%">
	<tr>
		<td width="36%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Responsável"/></xfweb:xfaces></td>
		<td width="15%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Papel"/></xfweb:xfaces></td>
	</tr>
	</table>
	<!-- / CABEÇALHO LISTAGEM -->
	<div style="height:210px;overflow-x:auto;background:#FFFFFF;"> 
 		<c:if test="${not empty listPessoaEmpreendimento}">
			<div style="height:210px;overflow-y:auto;background:#FFFFFF;" border="0">
				<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
				<c:forEach items="${listPessoaEmpreendimento}" var="item" varStatus="status">
					<tr class="line" height="20" onClick="selectLine(this, '${status.index}'); excluirLinhaResponsavel('${status.index}');" id="LN-${status.index}"> 
						<c:if test="${item.pessoa.tipo == 0}">
							<td width="36%" nowrap> ${item.pessoa.nome} </td>
						</c:if>
						<c:if test="${item.pessoa.tipo == 1}">
							<td width="36%" nowrap> ${item.pessoa.razaoSocial} </td> 
						</c:if>
						<td width="15%" nowrap>${item.papel.nome}</td>
					</tr>
					<tr>
						<td height="1" width="100%" colspan="2" class="separatorLine"></td>
					</tr>
				</c:forEach>
				</table> 
			</div>
		</c:if>
		<c:if test="${empty listPessoaEmpreendimento}">
			<table border="0" cellpadding=0 cellspacing=0 width=100% valign="middle">
				<tr height="201">
					<td align="center" width="100%"> N&atilde;o existem registros associados. </td>
				</tr>
			</table>
		</c:if>
	</div>
	</td>
</tr>
</table>
<input type="hidden" name="indicePessoaEmpreendimento" id="indicePessoaEmpreendimento" value="">
<ajax:htmlContent baseUrl="${pageContext.request.contextPath}/excluirPessoaEmpreendimentoAjax" preFunction="preLoading" postFunction="posLoading" target="indicatorResponsavelEmpreendimento" parameters="indicePessoaEmpreendimento={indicePessoaEmpreendimento}" source="tdExcluirResponsavelEmpreendimento" />			  
</body>
</xfweb:template>