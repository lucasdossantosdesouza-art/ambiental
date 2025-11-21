<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	DescontoSolicitadoTMF desconto = DescontoSolicitadoTMF.findByPrimaryKey(new Integer(request.getParameter("OId")));
%>	
<c:set var="desconto" value="<%=desconto%>"></c:set>

<xfweb:template>

<head>
	<title> Detalhes Desconto Solicitado TMF</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="DescontoSolicitadoTMF" facade="FacadeUpdate" destiny="core/CloseWindow.jsp">

	<!-- MENU -->
	<table id=toolbar cellspacing="0"> 
		<tr>
			<td>	
				<table cellspacing="0">
					<tr>
						<td>
						  <xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnCancel"/>
							<xfweb:attribute name="caption" value="Cancelar"/>
							<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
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
			<td> 
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr> 
						<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
							<table width="205" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
								<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
									<td width="91%" align="center"> Detalhes Desconto Solicitado TMF</td>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
								</tr>
							</table>

						</td>
					</tr>
				</table>
				<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr> 
						<%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
					</tr>
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr> 
						<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
					</tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<!-- / TABs -->	

	<!-- DIV TAB -->
	<div id="tabDados_1" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td> 
								<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

									<tr> 
										<td width="16%" nowrap> <div align="right">Nome:&nbsp;</div></td>
										<td>&nbsp;<b> <%=desconto.getTipoDescontoTMF().getNome()%></b></td>
									</tr>
									<tr> 
										<td width="16%" nowrap> <div align="right">Ano Refer&ecirc;ncia:&nbsp;</div></td>
										<td>&nbsp;<b> <%=desconto.getAnoReferencia()%></b></td>
									</tr>
									<%if (desconto.getValor() != null){%>
									<tr> 
										<td width="16%" nowrap> <div align="right">Valor:&nbsp;</div></td>
										<td>&nbsp;<b> <fmt:formatNumber value="${desconto.valor}" minFractionDigits="2" maxFractionDigits="2"></fmt:formatNumber>&nbsp;(R$)</b></td>
									</tr>
									<%}%>
									<%if (desconto.getJustificativa() != null){%>
										<tr>
											<td width="16%"> <div align="right">Observa&ccedil;&atilde;o:&nbsp;</div></td>
											<td>&nbsp;<b><%=desconto.getJustificativa()%></b></td>
										</tr>
									<%}%>								</table>
							</td>
						</tr>	
					</table>
					<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
					</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table>
	</div>
	<!-- / DIV TAB -->
	</xfweb:form>
	</body>

</html>
</xfweb:template>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
