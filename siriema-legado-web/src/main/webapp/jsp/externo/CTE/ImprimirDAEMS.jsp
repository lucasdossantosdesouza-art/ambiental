<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.florestal.util.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template>
	<xfweb:security type="request" action="VIEWSITUACAOIMASUL" notification="yes">


<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	String numeroCpfCnpj = pessoa.getNumeroIdentificacao();
%>
		<script type="text/javascript" src="../../core/js/xFWebInterface1.0.js"></script>
		<head>
			<title>TFAE</title>
			<style>
				BODY {
					border: 0;
					margin: 0;
					cursor: default;
				}
			</style>
			<script>
				function getTrimestre(){
					for (var i=0; i < document.all["trimestre"].length; i++){
						if (document.all["trimestre"][i].checked){
							return document.all["trimestre"][i].value;
						}
					}
				}
				
				function validaTrimestre(){
					for (var i=0; i < document.all["trimestre"].length; i++){
						if (document.all["trimestre"][i].checked){
							return true;
						}
					}
					return false;
				}

				function salvar(){
					if (validaTrimestre()){
						var parametros = '?ano='+document.getElementById("ano").value+'&trimestre='+getTrimestre()+'&numeroCpfCnpj='+document.getElementById("numeroCpfCnpj").value;
						location.href('../DAEMSCTE/ConfirmarImpressao.jsp'+parametros);
					}else{
						util.WindowExclamation("Informe o campo [Trimestre].");
					}
				}
			</script>
			<xfweb:xfaces name="template.head"/>
		</head>
		<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
		<xfweb:form model="PagamentoCTE" facade="FacadeGerarDAEMSCTE" destiny="exerno/DAEMSCTE/ConfirmarImpressao.jsp">

		    <xfweb:field name="numeroCpfCnpj" type="hidden" load="no">
				<xfweb:attribute name="id" value="numeroCpfCnpj"/>
				<xfweb:attribute name="value" value="<%=numeroCpfCnpj%>"/>
			</xfweb:field>

			<!-- MENU -->
			<table id=toolbar cellspacing="0">
				<tr>
					<td><table cellspacing="0">
							<tr>
								<td><xfweb:xfaces name="menu.button">
										<xfweb:attribute name="name" value="btnImprimir"/>
										<xfweb:attribute name="caption" value="Imprimir"/>
										<xfweb:attribute name="description" value="Gerar Boleto e Imprimir"/>
										<xfweb:attribute name="icon"  value="icon_print.svg"/>
										<xfweb:attribute name="action" value="salvar()"/>
									</xfweb:xfaces>
								</td>
								<td><xfweb:xfaces name="menu.button">
										<xfweb:attribute name="name" value="btnCancel"/>
										<xfweb:attribute name="caption" value="Cancelar"/>
										<xfweb:attribute name="description" value="Cancelar e Fechar"/>
										<xfweb:attribute name="action" value="window.close()"/>
										<xfweb:attribute name="icon"  value="icon_close.svg"/>
									</xfweb:xfaces>
								</td>
							</tr>
						</table></td>
				</tr>
			</table>
			<!-- / MENU -->
			<!-- TABs -->
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
				</tr>
				<tr>
					<td width="10">&nbsp;</td>
					<td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
							<tr>
								<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
										<tr onClick="xFWeb.Tab(tabAba,tabDados,1)" id="tabAba">
											<td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
											<td width="91%" align="center"> TFAE </td>
											<td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
										</tr>
									</table></td>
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
						</table></td>
					<td width="10">&nbsp;</td>
				</tr>
			</table>
			<!-- / TABs -->
			
			<!-- DIV TAB -->
			<div id="tabDados" class="tabDataDiv">
				<table width="98%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td width="10">&nbsp;</td>
						<td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
								<tr>
									<td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
											<tr>
												<td width="16%" nowrap><div align="right">Ano&nbsp;</div></td>
												<td>&nbsp;
													<xfweb:field name="ano" type="select-one" active="no" load="no">
														<xfweb:attribute name="id" value="ano"/>
														<xfweb:attribute name="validationmsg" value="Informe o ano de referencia"/>
														<%
															Iterator anos = CalendarioUtil.getAnosPossiveisCTE();
														%>
														<xfweb:attributes-options>
															<% 
																while(anos.hasNext()){
																	Integer anoAtual = (Integer) anos.next();
															%>
															<xfweb:option text="<%=anoAtual.toString()%>" value="<%=anoAtual.toString()%>"/>
															<%
																}
															%>
														</xfweb:attributes-options>
														<xfweb:attribute name="mask" value="SELECTED"/>
													</xfweb:field>
												</td>
											</tr>
											<tr>
												<td width="16%" nowrap><div align="right">Trimestre&nbsp;</div></td>
												<td>&nbsp;
													<xfweb:field name="trimestre" type="radio" active="no" load="no">
														<xfweb:attribute name="id" value="trimestre"/>
														<xfweb:attribute name="validationmsg" value="Informe o trimestre"/>
														<xfweb:attribute name="required" value="yes"/>
														<xfweb:attribute name="mask" value="SELECTED"/>
														<xfweb:attribute name="value" value="1"/>
													</xfweb:field>
													&nbsp;1º&nbsp;
													<xfweb:field name="trimestre" type="radio" active="no" load="no">
														<xfweb:attribute name="id" value="trimestre"/>
														<xfweb:attribute name="validationmsg" value="Informe o trimestre"/>
														<xfweb:attribute name="required" value="yes"/>
														<xfweb:attribute name="mask" value="SELECTED"/>
														<xfweb:attribute name="value" value="2"/>
													</xfweb:field>
													&nbsp;2º&nbsp;
													<xfweb:field name="trimestre" type="radio" active="no" load="no">
														<xfweb:attribute name="id" value="trimestre"/>
														<xfweb:attribute name="validationmsg" value="Informe o trimestre"/>
														<xfweb:attribute name="required" value="yes"/>
														<xfweb:attribute name="mask" value="SELECTED"/>
														<xfweb:attribute name="value" value="3"/>
													</xfweb:field>
													&nbsp;3º&nbsp;
													<xfweb:field name="trimestre" type="radio" active="no" load="no">
														<xfweb:attribute name="id" value="trimestre"/>
														<xfweb:attribute name="validationmsg" value="Informe o trimestre"/>
														<xfweb:attribute name="required" value="yes"/>
														<xfweb:attribute name="mask" value="SELECTED"/>
														<xfweb:attribute name="value" value="4"/>
													</xfweb:field>
													&nbsp;4º&nbsp; <img alt="Preenchimento Obrigat&oacute;rio" height="12" width="12" src="../../core/theme/Default/Icons/icon_required.gif"></td>
											</tr>
										</table></td>
								</tr>
							</table></td>
					</tr>
				</table>
			</div>
			<!-- / DIV TAB -->
		</xfweb:form>

		<!-- SELECIONA O PRIMEIRO TAB -->
		<script language="JavaScript">
			xFWeb.Tab(tabAba,tabDados,1);
		</script>
		<!-- / SELECIONA O PRIMEIRO TAB -->

		</body>

	</xfweb:security>
</xfweb:template>
