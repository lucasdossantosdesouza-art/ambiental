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
<script>
function excluirLinha(identificador) {
	document.getElementById("indiceCartorioImovel").value = identificador;
}

function preLoading() {
}	


function posLoading() {
	parent.document.getElementById("gridComarcaImovel").src = "${pageContext.request.contextPath}/jsp/florestal/Imovel/ListaDadosCartoraisGrid.jsp";
}
</script>	
</head>
<body>
<span id="indicatorCartorioImovel" class="indicatorCartorioImovel" style="display: none;"></span>
<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="1" align="center">
<tr>
	<td>
	  <table cellspacing=0 style="height:20px">
	  <tr onselectstart="return false">
			<td>
			<table style="height:100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<td class="toolBarButton" height="100%" title="Excluir dado cartor&aacute;rio" id="tdExcluirCartorio" align="left"><img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete.gif" id="btnDeleteCartorioImovel">&nbsp;Excluir Cart&oacute;rio</td>
			</tr>
			</table>
			<script language="JavaScript">
				var tdExcluirCartorio = document.getElementById("tdExcluirCartorio"); createButton(tdExcluirCartorio); tdExcluirCartorio.setEnabled(true);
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
		<td width="36%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Tipo"/></xfweb:xfaces></td>
		<td width="35%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Cartório"/></xfweb:xfaces></td>
		<td width="15%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Número"/></xfweb:xfaces></td>
		<td width="15%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Área Documentada"/></xfweb:xfaces></td>
	</tr>
	</table>
	<!-- / CABEÇALHO LISTAGEM -->
	<div style="height:210px;overflow-x:auto;background:#FFFFFF;"> 
	<c:choose>
		<c:when test="${!empty sessionScope.listCartorioImovel}">
			<div style="height:235px;overflow-y:scroll;background:#FFFFFF;" border="0">
				<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
				<c:forEach items="${sessionScope.listCartorioImovel}" var="item" varStatus="status">
					<tr class="line" height="20" onClick="selectLine(this, '${status.index}'); excluirLinha('${status.index}');" id="LN-${status.index}"> 
						<td width="37%" nowrap>
						<c:if test="${item.tipoCartorio == 0}">
							CARTÓRIO DE TÍTULOS, NOTAS E DOCUMENTOS
						</c:if>
						<c:if test="${item.tipoCartorio == 1}">
							CARTÓRIO DE REGISTRO DE IMÓVEIS E HIPOTECAS
						</c:if>
						</td>
						<td width="36%" nowrap>${item.cartorio}</td>
						<td width="18%" nowrap>${item.numero}</td>
						<td width="9%" nowrap><fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${item.areaTotalDocumentada}" /></td>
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
				<tr height="201">
					<td align="center" width="100%"> N&atilde;o existem registros associados. </td>
				</tr>
			</table>
		</c:otherwise>
	</c:choose>
	</div>
	</td>
</tr>
</table>
<input type="hidden" name="indiceCartorioImovel" id="indiceCartorioImovel" value="">
<ajax:htmlContent baseUrl="${pageContext.request.contextPath}/ExcluirCartorioImovelAjax" preFunction="preLoading" postFunction="posLoading" target="indicatorCartorioImovel" parameters="indiceCartorioImovel={indiceCartorioImovel}" source="tdExcluirCartorio" />			  
</body>
</xfweb:template>
