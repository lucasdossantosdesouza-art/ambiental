<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<xfweb:template>
<head>
<title></title>
<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
<xfweb:xfaces name="template.head"/>
<script>
function voltar() {
	location.href = "${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/EncaminharProcessoLote.jsp";
}
</script>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU -->
<table id="toolbar" cellspacing="0">
<tr>
	<td>
	<table cellspacing="0">
	<tr>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnVoltar"/>
			<xfweb:attribute name="caption" value="Voltar"/>
			<xfweb:attribute name="description" value="Voltar"/>
			<xfweb:attribute name="action" value="voltar()"/>			
			<xfweb:attribute name="icon" value="button_yes.gif"/>						
		  </xfweb:xfaces>
		</td>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnCancel"/>
			<xfweb:attribute name="caption" value="Fechar"/>
			<xfweb:attribute name="description" value="Fechar"/>
			<xfweb:attribute name="action" value="window.close()"/>			
			<xfweb:attribute name="icon"  value="icon_close.svg"/>
		  </xfweb:xfaces>
		</td>
	</tr>
	</table>
	</td>
</tr>
</table>
<!-- / MENU -->

<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="1%" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="98%" align="center" style="padding-left: 3px; padding-right: 3px;" nowrap="nowrap"> Relatório de encaminhamentos </td>
                    <td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
          </td>
        </tr>
      </table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td background=".${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB -->
<div id="tabDados_1" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
			<tr>
				<td><!-- CABEÇALHO LISTAGEM -->
	<table id="ListHeader" border="0" cellspacing="0" cellpadding="0" width="100%">
	<tr>
		<td colspan="4" height="20" style="padding-left: 3px;">Total de processo(s): <strong>${fn:length(listCaminhoRequest)}</strong></td>
	</tr>
	<tr>
		<td width="15%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Processo"/></xfweb:xfaces></td>
		<td width="35%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Etapa"/></xfweb:xfaces></td>
		<td width="35%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Centro de Informação"/></xfweb:xfaces></td>
		<td width="10%" nowrap><xfweb:xfaces name="grid.header"><xfweb:attribute name="caption" value="Público"/></xfweb:xfaces></td>
	</tr>
	</table>
	<!-- / CABEÇALHO LISTAGEM -->
	<c:choose>
		<c:when test="${!empty listCaminhoRequest}">
				<table border="0" width="100%" cellspacing="0" cellpadding="0">
				<c:forEach items="${listCaminhoRequest}" var="item" varStatus="status">
					<tr
					 height="20"> 
						<td width="16%" nowrap style="padding-left: 4px;">${item.processo.numero}</td>
						<td width="36%" nowrap>${item.etapa.nome}</td>
						<td width="36%" nowrap>${item.centroInformacao.nome}</td>
						<td width="10%" nowrap><c:if test="${item.publico == '1'}">Sim</c:if><c:if test="${item.publico == '0'}">Não</c:if></td>
					</tr>
					<tr>
						<td height="1" width="100%" colspan="4" class="separatorLine"></td>
					</tr>
				</c:forEach>
				</table> 
		</c:when>
		<c:otherwise>
			<table border="0" cellpadding=0 cellspacing=0 width=100% valign="middle">
				<tr height="100">
					<td align="center" width="100%"> N&atilde;o existem registros associados. </td>
				</tr>
			</table>
		</c:otherwise>
	</c:choose>
				</td>
				</tr>	
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
	</table>
	</div>
<!-- / DIV TAB -->
<script type="text/javascript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
</body>
</xfweb:template>
