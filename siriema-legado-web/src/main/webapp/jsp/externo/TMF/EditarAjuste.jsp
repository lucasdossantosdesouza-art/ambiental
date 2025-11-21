<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext,br.com.nexen.xfweb.util.*,java.text.NumberFormat,java.text.DecimalFormat,org.apache.commons.lang.StringUtils;"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();
	String fkDestinatario = "";
	if(caf != null){
		fkDestinatario = caf.getPkCaf().toString();
	}

	TMF tmf = TMF.findByPrimaryKey(new Integer(request.getParameter("OId")));
	TMF tmfOriginal = tmf.getTmf();
	Caf destinatario = tmf.getDestinatario();
	Caf remetente = tmf.getRemetente();

	List produtos = ProdutoTMF.findProdutosByTMF(tmfOriginal.getPkTMF());

	NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));
	nf.setMinimumFractionDigits(2);
	nf.setMaximumFractionDigits(2);


%>

<script language="JavaScript" type="text/javascript" src="js/AjusteTmf.js"></script>
<script language="JavaScript" type="text/javascript" src="js/NumberFormat.js"></script>
<script>
	function salvar(){
		var valido = verificaProdutos();
		if (valido){
			var teste = xFWeb.formSubmit('FacadeUpdateAjusteTMF');
			if(teste){
				document.getElementById("btnSave").disabled = true;
			}
		}
	}
	
	function getTotal(){
		var total = getFloatValue("0.0");
		for (i=1;i<=<%=produtos.size()%>;i++){
			var campoValor = "divValorTMF_"+i;
			total = total + getFloatValue(document.getElementById(campoValor).innerHTML);
		}
		return total;
	}

	function verificaProdutos(){
		for (i=1;i<=<%=produtos.size()%>;i++){
			var campoValor = "diferenca_"+i;
			if (document.getElementById(campoValor).value != ''){
				return true;
			}
		}
		util.WindowExclamation("Ajuste pelo menos um produto da TMF.");
		return false;
	}
</script>

<xfweb:template>
<xfweb:security type="request" action="UPDATETMFEXTERNO"  notification="yes">
	<html> 
	<head>
    	<title>Editar TMF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>


	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <xfweb:form model="TMF" facade="FacadeUpdateAjusteTMF" destiny="core/CloseWindow.jsp">
       
	  	<!-- MENU -->
		<table id=toolbar cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnSave"/>
								<xfweb:attribute name="caption" value="Atualizar Ajuste"/>
								<xfweb:attribute name="description" value="Salvar e Fechar"/>
								<xfweb:attribute name="icon"  value="icon_save.svg"/>
								<xfweb:attribute name="action" value="salvar();"/>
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
				<td width="10">&nbsp;</td>
        		<td>
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
							<td>
								<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
									<tr>
										<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
											<table width="130" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
												<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
													<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                                    <td width="91%" align="center">Dados da TMF</td>
                                                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                                </tr>
                                            </table>
										</td>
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
				<td>
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
        				<tr>
            				<td>                
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
									<tr> 
										<td width="10">&nbsp;</td>
										<td>
											<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
												<tr>
													<td> 
														<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
															<tr><td height="4" width="100%" colspan="2"></td></tr>
															<tr> 
																<td width="16%" nowrap > <div align="right">Destinat&aacute;rio&nbsp;</div></td>
																<td>&nbsp; 
																	<b><%out.print(destinatario.getPessoa().getNumeroIdentificacao()+" - "+destinatario.getPessoa().getNomePessoa());%></b>
																</td>
															</tr>
															<tr><td height="4" width="100%" colspan="2"></td></tr>
															<tr> 
																<td width="16%" nowrap> <div align="right">Remetente&nbsp;</div></td>
																<td>&nbsp; 	
																	<b><%out.print(remetente.getPessoa().getNumeroIdentificacao()+" - "+remetente.getPessoa().getNomePessoa());%></b>
																</td>
															</tr>
															<tr><td height="4" width="100%" colspan="2"></td></tr>
															<tr> 
																<td width="16%" nowrap> <div align="right">N&deg da Nota Fiscal Original&nbsp;</div></td>
																<td>&nbsp; 	
																	<b><%out.print(tmfOriginal.getNumeroNotaFiscal());%></b>
																</td>
															</tr>
															<tr>
																<td width="16%" nowrap> <div align="right">N&deg; Nota Fiscal&nbsp;</div></td>
																<td>&nbsp; 	
																	<xfweb:field name="numeroNotaFiscal" type="text"> 
																		<xfweb:attribute name="validationmsg" value="Informe o N° da Nota Fiscal."/>
																		<xfweb:attribute name="mask" value="TEXT"/>
																		<xfweb:attribute name="required" value="yes"/>
																		<xfweb:attribute name="maxlength" value="20"/>
																		<xfweb:attribute name="id" value="nf"/>
																		<xfweb:attribute name="size" value="20"/>
																	</xfweb:field> 
																</td>
															</tr>
															<tr> 
																<td width="16%" nowrap> <div align="right">Data Nota Fiscal&nbsp;</div></td>
																<td>&nbsp; 
																	<xfweb:field name="dataNotaFiscal" type="date"> 
																		<xfweb:attribute name="validationmsg" value="Informe a data de emiss&atilde;o da Nota Fiscal."/>
																		<xfweb:attribute name="mask" value="DATE"/>
																		<xfweb:attribute name="required" value="yes"/>
																		<xfweb:attribute name="id" value="dataNotaFiscal"/>
																		<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
																	</xfweb:field> 
																</td>
															</tr> 
														</table>
													</td>
												</tr>	
											</table>
										</td>
									</tr>	
								</table>
								<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
									<tr>
										<td background="" height="4"></td>
									</tr>
								</table>
							</td>
							<td width="10">&nbsp;</td>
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
	  	<table width="100%" border="0" cellspacing="0" cellpadding="0">
        	<tr>
				<td width="10">&nbsp;</td>
            	<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
										<td width="16%" align="left" valign="baseline" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
											<table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
												<tr>
													<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
													<td width="91%" align="center" >Produtos da Nota Fiscal</td>
													<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
												</tr>
											</table>
										</td>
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
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center"/>
			<input type="hidden" id="idValor" name="valorTotal" value=""/>
			<tr>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="5" align="center">
						<tr>				  
				  			<td><!-- CABEÇALHO LISTAGEM -->
								<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
					  				<tr>
										<td width="65%" nowrap>
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="Produto - Tipo de Origem"/>
											</xfweb:xfaces>
										</td>
										<td width="5%" nowrap>
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="UN"/>
											</xfweb:xfaces>
										</td>
										<td width="15%" nowrap>							
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="Volume Original"/>
											</xfweb:xfaces>
										</td>
										<td width="15%" nowrap>
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="Volume Ajustado"/>
											</xfweb:xfaces>
										</td>
					  				</tr>
								</table>
							<!-- / CABEÇALHO LISTAGEM -->
							<!-- REGISTROS -->
                    			<table id="tab" class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
									
									<% 
										Double valor = 0.0;
										if( produtos != null && !produtos.isEmpty() ){
											for (ListIterator iter = produtos.listIterator(); iter.hasNext();) {
												ProdutoTMF produtoTMF = (ProdutoTMF)iter.next();
												valor += produtoTMF.getValorTMF();
									%>
												<tr class="line" id="LN-<%=iter.nextIndex()%>" height="20">
													<td width="65%" nowrap><%=produtoTMF.getProdutoUnidade().getProduto().getNome()+" - "+produtoTMF.getTipoOrigem().getNome()%>&nbsp;
														<xfweb:field name="<%="coeficienteTMF_"+iter.nextIndex()%>" type="hidden" load="no"> 
															<xfweb:attribute name="id" value="<%="coeficienteTMF_"+iter.nextIndex()%>"/>
															<xfweb:attribute name="value" value="<%=new String(produtoTMF.getCoeficienteTMF()).replace(",", ".")%>"/>
														</xfweb:field>&nbsp;
													</td>
													<td width="5%" nowrap><%=produtoTMF.getProdutoUnidade().getUnidade().getSimbolo()%>&nbsp;
													</td>
													<td align="center" width="15%" nowrap>
														<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=produtoTMF.getVolume()%>"/>
														<xfweb:field name="<%="volumeTMF_"+iter.nextIndex()%>" type="hidden" load="no"> 
															<xfweb:attribute name="id" value="<%="volumeTMF_"+iter.nextIndex()%>"/>
															<xfweb:attribute name="value" value="<%=produtoTMF.getVolume().toString()%>"/>
														</xfweb:field>&nbsp;
													&nbsp;</td>
													<td align="center" width="15%" nowrap>
														<xfweb:field name="<%="diferenca_"+iter.nextIndex()%>" type="text" load="no"> 
															<xfweb:attribute name="validationmsg" value="Informe o campo Diferença"/>
															<xfweb:attribute name="mask" value="REAL"/>
															<xfweb:attribute name="required" value="no"/>
															<xfweb:attribute name="value" value="<%=nf.format(produtoTMF.getProdutoAjustado(tmf.getPkTMF()).getVolume())%>"/>
															<xfweb:attribute name="id" value="<%="diferenca_"+iter.nextIndex()%>"/>
															<xfweb:attribute name="size" value="16"/>
														</xfweb:field>&nbsp;
													</td>
												</tr>
												<tr>
													<td colspan="5" height="1" width="100%" class="separatorLine"></td>
												</tr>
									<%
											}
										}else{
									%>
											<!-- SEM REGISTRO -->
											<tr>
												<td align="center" height="50" width="100%"> N&atilde;o existem registros associados. </td>
											</tr>
											<!-- / SEM REGISTRO -->
									<%
										}
									%>
								</table>
								<!-- / REGISTROS -->
								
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
