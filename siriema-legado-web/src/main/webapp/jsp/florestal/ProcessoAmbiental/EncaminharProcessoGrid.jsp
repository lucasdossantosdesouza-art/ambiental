<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>

<c:set var="random" value="<%=Math.random() %>" />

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
<script>
function showLoading(id, show) {
	document.getElementById(id).style.display = ( show ? "" : "none" );
}

function atualizarConteudoIframe() {
	parent.document.getElementById("gridEncaminharLote").src = "${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/EncaminharProcessoGrid.jsp?${ramdon}";
}

function excluirEncaminhamento( indice ) {
	if(confirm('Deseja realmente excluir este encaminhamento?')) {
		showLoading("indicatorEncaminhamento", true);
		new Ajax.Request("${pageContext.request.contextPath}/excluirCaminhoSessaoAjax?indice=" + indice,
		{
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				showLoading("indicatorEncaminhamento", false);
				atualizarConteudoIframe();
			}
		});
	}
}
</script>	
</head>
<body>
<span id="indicatorEncaminhamento" class="indicatorEncaminhamento" style="display: none;"></span>
<table border="0" width="100%" cellspacing="0" cellpadding="0">
<tr>
	<td>
	<!-- CABEÇALHO LISTAGEM -->
	<table id="ListHeader" border="0" cellspacing="0" cellpadding="0" width="100%">
	<tr>
		<td width="15%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Processo"/></xfweb:xfaces></td>
		<td width="35%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Etapa"/></xfweb:xfaces></td>
		<td width="35%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Centro de Informação"/></xfweb:xfaces></td>
		<td width="10%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Público"/></xfweb:xfaces></td>
		<td width="5%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="  "/></xfweb:xfaces></td>
	</tr>
	</table>
	<!-- / CABEÇALHO LISTAGEM -->
	<div style="height:155px; overflow-x:auto; background:#FFFFFF;"> 
	<c:choose>
		<c:when test="${!empty sessionScope.listCaminho}">
			<div style="height:160px; overflow-y:scroll; background:#FFFFFF;" border="0">
				<table border="0" width="100%" cellspacing="0" cellpadding="0">
				<c:forEach items="${sessionScope.listCaminho}" var="item" varStatus="status">
					<tr
					 height="20"> 
						<td width="16%" nowrap style="padding-left: 4px;">${item.processo.numero}</td>
						<td width="36%" nowrap>${item.etapa.nome}</td>
						<td width="36%" nowrap>${item.centroInformacao.nome}</td>
						<td width="10%" nowrap><c:if test="${item.publico == '1'}">Sim</c:if><c:if test="${item.publico == '0'}">Não</c:if></td>
						<td width="4%" title="Excluir encaminhamento" nowrap><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete.gif" style="cursor: pointer;" onclick="excluirEncaminhamento('${status.index}')"></td>
					</tr>
					<tr>
						<td height="1" width="100%" colspan="4" class="separatorLine"></td>
					</tr>
				</c:forEach>
				</table> 
			</div>
		</c:when>
		<c:otherwise>
			<table border="0" cellpadding=0 cellspacing=0 width=100% valign="middle">
				<tr height="100">
					<td align="center" width="100%"> N&atilde;o existem registros associados. </td>
				</tr>
			</table>
		</c:otherwise>
	</c:choose>
	</div>
	</td>
</tr>
</table>
</body>
</xfweb:template>
