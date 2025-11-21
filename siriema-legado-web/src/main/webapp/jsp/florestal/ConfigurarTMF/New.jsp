<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.Produto" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template>
<xfweb:security type="REQUEST" action="INSERTCONFIGTMF" notification="yes">
<c_rt:out value="" />
<html>
<head>
	<title>Nova Configura&ccedil;&atilde;o da TMF</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript" type="text/javascript" src="js/ConfigurarTMF.js"></script>
<xfweb:method name="itemsProduto" method="Produto.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="status" value="<%=Produto.Status.Habilitado %>" />
</xfweb:method>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="ConfiguracaoTMF" facade="FacadeInsertConfiguracaoTMF" destiny="core/CloseWindow.jsp">
		<!-- MENU -->
		<table id="toolbar" cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnSave"/>
								<xfweb:attribute name="caption" value="Salvar"/>
								<xfweb:attribute name="description" value="Salvar e Fechar"/>
								<xfweb:attribute name="icon"  value="icon_save.svg"/>
								<xfweb:attribute name="action" value="confirmar()"/>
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
										<td width="91%" align="center"> Nova Configura&ccedil;&atilde;o TMF </td>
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
											<td width="16%" nowrap> <div align="right">Produto&nbsp;</div></td>
											<td>&nbsp; 
												<xfweb:field name="produto.pkProduto" type="select-one"> 
													<xfweb:attribute name="id" value="produto.pkProduto"/>
													<xfweb:attribute name="validationmsg" value="Informe o campo Produto"/>
													<xfweb:attribute name="mask" value="SELECTED"/>
													<xfweb:attribute name="required" value="yes"/>
													<xfweb:attribute name="optiontitle" value=""/>
													<xfweb:attributes-method method="itemsProduto" text="nome" value="pkProduto"/>
													<xfweb:attribute name="onchange" value="changeProduto(this);"/>
													<xfweb:attribute name="value" value="<%=request.getParameter("produto.pkProduto")%>"/>	
												</xfweb:field>  
											</td>
										</tr>
										<tr>
										  <td colspan="2"><iframe src="combo-unidade.jsp" width="500" height="100" id="iframeUnidade" style="display:none"></iframe></td>
										</tr>
										<tr>
											<td width="16%" nowrap ><div align="right">Unidade de Medida&nbsp;</div></td>
											<td>
												<div id="divUnidade" style="padding:2px 5px 1px 6px;"></div>
											</td>
										</tr>

										<tr> 
											<td width="16%" nowrap> <div align="right">Tipo de Origem&nbsp;</div></td>
											<td>&nbsp; 
												<xfweb:field name="tipoOrigem.pkTipoOrigem" type="select-one"> 
													<xfweb:attribute name="id" value="tipoOrigem.pkTipoOrigem"/>
													<xfweb:attribute name="style" value="width:95%"/>
													<xfweb:attribute name="validationmsg" value="Informe o campo Tipo de Origem"/>
													<xfweb:attribute name="mask" value="SELECTED"/>
													<xfweb:attribute name="required" value="yes"/>
													<xfweb:attribute name="optiontitle" value=""/>
													<xfweb:attributes-model method="TipoOrigem.findAll" text="nome" value="pkTipoOrigem"/>
												</xfweb:field> 
											</td>
										</tr>

										<tr> 
											<td width="16%" nowrap> <div align="right">Valor (UFERMS)&nbsp;</div></td>
											<td>&nbsp; 
												<xfweb:field name="valor" type="text"> 
													<xfweb:attribute name="id" value="valor"/>
													<xfweb:attribute name="validationmsg" value="Informe o valor em UFERMS"/>
													<xfweb:attribute name="optiontitle" value=""/>
													<xfweb:attribute name="mask" value="REAL"/>
													<xfweb:attribute name="required" value="yes"/>
													<xfweb:attribute name="size" value="15"/>
												</xfweb:field> 
											</td>
										</tr>

										<tr> 
											<td width="16%" nowrap> <div align="right">Valor Coeficiente Atual&nbsp;</div></td>
											<td>&nbsp; 
												<xfweb:field name="coeficienteTMFAtual" type="text"> 
													<xfweb:attribute name="id" value="coeficienteTMFAtual"/>
													<xfweb:attribute name="validationmsg" value="Informe o valor do coeficiente atual"/>
													<xfweb:attribute name="optiontitle" value=""/>
													<xfweb:attribute name="mask" value="REAL"/>
													<xfweb:attribute name="required" value="yes"/>
													<xfweb:attribute name="size" value="15"/>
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
