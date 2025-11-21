<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.Produto" %>
<%@ page import="br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template>
<xfweb:security type="REQUEST" action="INSERTCONFIGTMF" notification="yes">
<c_rt:out value="" />
<html>
<head>
	<title>Variáveis de Configura&ccedil;&atilde;o da TMF</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript" type="text/javascript" src="js/ConfigurarTMF.js"></script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="ModuleConfiguration" facade="FacadeUpdateVariaveisTMF" destiny="core/CloseWindow.jsp">
		<!-- MENU -->
		<table id="toolbar" cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.submit">
								<xfweb:attribute name="name" value="btnSave"/>
								<xfweb:attribute name="caption" value="Salvar"/>
								<xfweb:attribute name="description" value="Salvar e Fechar"/>
								<xfweb:attribute name="icon"  value="icon_save.svg"/>
							  </xfweb:xfaces>
							</td>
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
								<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
									<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
										<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
										<td width="91%" align="center"> Variáveis de Configura&ccedil;&atilde;o TMF </td>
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
											<td width="16%" nowrap> <div align="right">Caminho do arquivo de carvão (PATH.CARVAO): &nbsp;</div></td>
											<td>&nbsp; 
												<xfweb:field name="PATH.CARVAO" type="text" load="no"> 
													<xfweb:attribute name="id" value="PATH.CARVAO"/>
													<xfweb:attribute name="validationmsg" value="Informe o caminho do arquivo de carvão"/>
													<xfweb:attribute name="optiontitle" value=""/>
													<xfweb:attribute name="mask" value="TEXT"/>
													<xfweb:attribute name="required" value="yes"/>
													<xfweb:attribute name="size" value="50"/>
													<xfweb:attribute name="value" value="<%=XContext.VariableModule.getVariableByName("PATH.CARVAO")%>"/>
												</xfweb:field> 
											</td>
										</tr>
										<tr> 
											<td width="16%" nowrap> <div align="right">Código do Produto (CODIGO.PRODUTO.TMF): &nbsp;</div></td>
											<td>&nbsp; 
												<xfweb:field name="CODIGO.PRODUTO.TMF" type="text" load="no"> 
													<xfweb:attribute name="id" value="CODIGO.PRODUTO.TMF"/>
													<xfweb:attribute name="validationmsg" value="Informe o código do Produto"/>
													<xfweb:attribute name="optiontitle" value=""/>
													<xfweb:attribute name="mask" value="TEXT"/>
													<xfweb:attribute name="required" value="yes"/>
													<xfweb:attribute name="size" value="5"/>
													<xfweb:attribute name="value" value="<%=XContext.VariableModule.getVariableByName("CODIGO.PRODUTO.TMF")%>"/>
												</xfweb:field> 
											</td>
										</tr>
										<tr> 
											<td width="16%" nowrap> <div align="right">Código da Unidade (CODIGO.UNIDADE.TMF): &nbsp;</div></td>
											<td>&nbsp; 
												<xfweb:field name="CODIGO.UNIDADE.TMF" type="text" load="no"> 
													<xfweb:attribute name="id" value="CODIGO.UNIDADE.TMF"/>
													<xfweb:attribute name="validationmsg" value="Informe o código da Unidade"/>
													<xfweb:attribute name="optiontitle" value=""/>
													<xfweb:attribute name="mask" value="TEXT"/>
													<xfweb:attribute name="required" value="yes"/>
													<xfweb:attribute name="size" value="5"/>
													<xfweb:attribute name="value" value="<%=XContext.VariableModule.getVariableByName("CODIGO.UNIDADE.TMF")%>"/>
												</xfweb:field>  
											</td>
										</tr>
										<tr> 
											<td width="16%" nowrap> <div align="right">Código da Origem (CODIGO.TIPOORIGEM.TMF): &nbsp;</div></td>
											<td>&nbsp; 
												<xfweb:field name="CODIGO.TIPOORIGEM.TMF" type="text" load="no"> 
													<xfweb:attribute name="id" value="CODIGO.TIPOORIGEM.TMF"/>
													<xfweb:attribute name="validationmsg" value="Informe o código da Origem"/>
													<xfweb:attribute name="optiontitle" value=""/>
													<xfweb:attribute name="mask" value="TEXT"/>
													<xfweb:attribute name="required" value="yes"/>
													<xfweb:attribute name="size" value="5"/>
													<xfweb:attribute name="value" value="<%=XContext.VariableModule.getVariableByName("CODIGO.TIPOORIGEM.TMF")%>"/>
												</xfweb:field> 
											</td>
										</tr>
									</table>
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
	<!-- SELECIONA O PRIMEIRO TAB -->
	<script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
	</script>
	<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:security>
</xfweb:template>
