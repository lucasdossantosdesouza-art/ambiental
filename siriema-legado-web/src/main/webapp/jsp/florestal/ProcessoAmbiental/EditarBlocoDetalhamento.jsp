<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,br.com.nexen.florestal.model.detalhe.*, java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<xfweb:template>
<html>
<head>
	<title>Editar Detalhes do Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript">
</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Processo" facade="BlocoDetalhamentoUpdate" destiny="core/CloseWindow.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td> 
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnFechar"/>
					  	<xfweb:attribute name="id" value="botaoFechar"/>
					  	<xfweb:attribute name="caption" value="Fechar"/>
						<xfweb:attribute name="description" value="Fechar"/>			
						<xfweb:attribute name="icon"  value="icon_close.svg"/>
						<xfweb:attribute name="action" value="self.close();"/>
					  </xfweb:xfaces>
		  			</td>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
					  	<xfweb:attribute name="id" value="botaoSalvar"/>
						<xfweb:attribute name="caption" value="Salvar"/>
						<xfweb:attribute name="description" value="Salvar Informações"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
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
    <td> 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr> 
				<td align="left" nowrap >
<c:catch var="catchException">
	<c:forEach items="${blocos}" var="item" varStatus="status">
					<table width="1%" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
					<tr onClick="xFWeb.Tab(this, 'tabDados', ${status.count})" id="tabAba_${status.count}"> 
						<td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
						<td width="98%" align="center" nowrap="nowrap" style="padding-left: 3px; padding-right: 3px">${item.nome}</td>
						<td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
					</tr>
					</table>
	</c:forEach>
</c:catch>
<c:if test = "${catchException != null}">
	<strong>Não foi possível carregar o bloco de detalhamento. Contate o administrador</strong>
</c:if>
				</td>
			</tr>
		</table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7"></td>--%>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<c:catch var="catchException">
	<c:forEach items="${blocos}" var="item" varStatus="status">
	<!-- DIV TAB -->
	<div id="tabDados_${status.count}" class="tabDataDiv">
    	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
			<tr>
				<td> 
					<c:import url="${item.url}New.jsp"></c:import>
				</td>
			</tr>
   			</table>
    		</td>
    		<td width="10">&nbsp;</td>
    	</tr>
    	</table>
    </div>
    <!-- DIV TAB -->
	</c:forEach>
</c:catch>
<c:if test = "${catchException != null}">
	<strong>Não foi possível carregar o bloco de detalhamento. Contate o administrador</strong>
</c:if>
	
	
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
