<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*;" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<xfweb:template>
<%
	ConfiguracaoTMF configuracaoTMF = ConfiguracaoTMF.findByPrimaryKey(new Integer(request.getParameter("OId")));
%>
<c:set var="configuracaoTMF" value="<%=configuracaoTMF %>"></c:set>
<xfweb:security type="REQUEST" action="UPDATE" notification="yes">
	<html>
		<head>
			<title>Editar Configura&ccedil;&atilde;o TMF</title>
			<style>BODY { border: 0;  margin: 0; cursor: default; }</style> 
			<xfweb:xfaces name="template.head"/>
		</head>

		<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
			<xfweb:form model="ConfiguracaoTMF" facade="FacadeUpdateConfiguracaoTMF" destiny="core/CloseWindow.jsp">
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
												<td width="91%" align="center"> Editar  Configura&ccedil;&atilde;o TMF </td>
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
											<table width="100%" border="0" cellspacing="0" cellpadding="1" align="left">
												
												<xfweb:field name="produtoUnidade.pkProdutoUnidade" type="hidden" load="no">
													<xfweb:attribute name="value" value="${configuracaoTMF.produtoUnidade.pkProdutoUnidade}"/> 
												</xfweb:field>
												<xfweb:field name="produto.pkProduto" type="hidden" load="no">
													<xfweb:attribute name="value" value="${configuracaoTMF.produtoUnidade.produto.pkProduto}"/> 
												</xfweb:field>
												<tr> 
													<td width="16%" nowrap> <div align="right">Produto&nbsp;</div></td>
													<td>&nbsp; 
														<b><xfweb:getField name="produtoUnidade.produto.nome"/></b>
													</td>
												</tr>

												<xfweb:field name="unidade.pkUnidade" type="hidden" load="no">
													<xfweb:attribute name="value" value="${configuracaoTMF.produtoUnidade.unidade.pkUnidade}"/> 
												</xfweb:field>
												<tr> 
													<td width="16%" nowrap> <div align="right">Unidade de Medida&nbsp;</div></td>
													<td>&nbsp; 
														<b><xfweb:getField name="produtoUnidade.unidade.nome"/></b>
													</td>
												</tr>

												<xfweb:field name="tipoOrigem.pkTipoOrigem" type="hidden">
													<xfweb:attribute name="value" value="${configuracaoTMF.tipoOrigem.pkTipoOrigem}"/> 
												</xfweb:field>
												<tr> 
													<td width="16%" nowrap> <div align="right">Tipo de Origem&nbsp;</div></td>
													<td>&nbsp; 
														<b><xfweb:getField name="tipoOrigem.nome"/></b>
													</td>
												</tr>

												<tr> 
													<td width="16%" nowrap> <div align="right">Valor (UFERMS)&nbsp;</div></td>
													<td>&nbsp; 
														<xfweb:field name="valor" type="text"> 
															<xfweb:attribute name="validationmsg" value="Informe o valor em UFERMS"/>
															<xfweb:attribute name="optiontitle" value=""/>
															<xfweb:attribute name="mask" value="REAL"/>
															<xfweb:attribute name="required" value="yes"/>
                      									    <xfweb:attribute name="maxlength" value="10"/>
															<xfweb:attribute name="size" value="15"/>
														</xfweb:field> 
													</td>
												</tr>

												<tr> 
													<td width="16%" nowrap> <div align="right">Coeficiente Atual&nbsp;</div></td>
													<td>&nbsp; 
														<xfweb:field name="coeficienteTMFAtual" type="text"> 
															<xfweb:attribute name="validationmsg" value="Informe o coeficiente atual"/>
															<xfweb:attribute name="optiontitle" value=""/>
															<xfweb:attribute name="mask" value="REAL"/>
															<xfweb:attribute name="required" value="yes"/>
                      									    <xfweb:attribute name="maxlength" value="10"/>
															<xfweb:attribute name="size" value="15"/>
														</xfweb:field> 
													</td>
												</tr>
											</table>
										</td>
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
