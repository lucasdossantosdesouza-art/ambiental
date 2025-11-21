<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext,br.com.nexen.xfweb.util.*"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();
	String fkDestinatario = "";
	if(caf != null){
		fkDestinatario = caf.getPkCaf().toString();
	}

	TMF tmf = TMF.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Caf destinatario = tmf.getDestinatario();
	Caf remetente = tmf.getRemetente();

	List produtos = ProdutoTMF.findProdutosByTMF(tmf.getPkTMF());
%>

<script language="JavaScript" type="text/javascript" src="js/AjusteTmf.js"></script>
<script language="JavaScript" type="text/javascript" src="js/NumberFormat.js"></script>
<script>
	function salvar(){
		var valido = verificaProdutos();
		if (valido){
			var teste = xFWeb.formSubmit('FacadeAjustarTMFDestinatario');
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
<xfweb:security type="request" action="AJUSTARTMFDESTINATARIOEXTERNO"  notification="yes">
	<html> 
	<head>
    	<title>Ajustar TMF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<%
		String justificativa = "";
		if (tmf.getTmf() != null){
			justificativa = "A TMF escolhida já foi ajustada ou é um ajuste.";
		} else if (tmf.getStatusImpressao() == TMF.StatusImpressao.CANCELADA){
			justificativa = "A TMF escolhida não pode ser ajustada pois está cancelada.";
		} else if (!caf.getPkCaf().equals(destinatario.getPkCaf())){
			justificativa = "Apenas o destinatário da Nota Fiscal pode ajustar a TMF.";
		}
	%>

	<%if (!justificativa.equals("")) {%>

	<script>
		window.moveTo(300,300);
		window.resizeTo(380,200);
	</script>
    <body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
			<tr>
				<td colspan="2" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="2" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div></td>
		        <td style=" padding-right: 12px;"><b>
					<%=justificativa%>
				<br></b></td>
			</tr>
			<tr valign="middle">
				<td style="border-top:1px gray solid" colspan="2" height="45" >
					<table border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td>
								<table border="0" cellspacing="0" cellpadding="0" align="left">
									<tr onselectstart="return false" onClick="javascript:window.close();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
										<td width="35" align="center" nowrap  class="cursortext"><span><nobr>Ok</nobr></span></td>
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
    </body>

    <%} else {%>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <xfweb:form model="TMF" facade="FacadeAjustarTMFDestinatario" destiny="core/CloseWindow.jsp">
       
	   <xfweb:field name="fkTMF" type="hidden" load="no">
			<xfweb:attribute name="id" value="fkTMF"/>
			<xfweb:attribute name="value" value="<%=tmf.getPkTMF().toString()%>"/> 
	   </xfweb:field>

	  	<!-- MENU -->
		<table id=toolbar cellspacing="0">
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
																	<b><%out.print(pessoa.getNumeroIdentificacao()+" - "+pessoa.getNomePessoa());%></b>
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
																	<b><%out.print(tmf.getNumeroNotaFiscal());%></b>
																</td>
															</tr>
															<tr>
																<td width="16%" nowrap> <div align="right">N&deg; Nota Fiscal&nbsp;</div></td>
																<td>&nbsp; 	
																	<xfweb:field name="numeroNotaFiscal" type="text" load="no"> 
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
				<td width="10"><td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="5" align="center">
						<tr>				  
				  			<td><!-- CABEÇALHO LISTAGEM -->
								<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
					  				<tr>
										<td width="50%" nowrap>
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
										<td width="15%" nowrap>
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="Valor Ajuste (R$)"/>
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
												valor +=produtoTMF.getValorTMF();
									%>
												<tr class="line" id="LN-<%=iter.nextIndex()%>" height="20">
													<td width="50%" nowrap><%=produtoTMF.getProdutoUnidade().getProduto().getNome()+" - "+produtoTMF.getTipoOrigem().getNome()%>&nbsp;
														<xfweb:field name="<%="coeficienteTMF_"+iter.nextIndex()%>" type="hidden" load="no"> 
															<xfweb:attribute name="id" value="<%="coeficienteTMF_"+iter.nextIndex()%>"/>
															<xfweb:attribute name="value" value="<%=produtoTMF.getCoeficienteTMF()%>"/>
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
															<xfweb:attribute name="validationmsg" value="Informe o campo Volume Ajustado"/>
															<xfweb:attribute name="mask" value="REAL"/>
															<xfweb:attribute name="required" value="no"/>
															<xfweb:attribute name="id" value="<%="diferenca_"+iter.nextIndex()%>"/>
															<xfweb:attribute name="size" value="15"/>
														</xfweb:field>&nbsp;
													</td>
											        <xfweb:field name="<%="valorTMF_"+iter.nextIndex()%>" type="hidden" load="no">
														<xfweb:attribute name="id" value="<%="valorTMF_"+iter.nextIndex()%>"/>
														<xfweb:attribute name="value" value="0,00"/> 
													</xfweb:field>
													<td align="center" width="15%" nowrap>
													    <div id="divValorTMF_<%=iter.nextIndex()%>">0,00</div>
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
								<%
									Double valorDescontoTMF = 0d;
									DescontoSolicitadoTMF descontoSolicitadoTMF = new DescontoSolicitadoTMF();
									TipoDescontoTMF tipoDescontoTMF = new TipoDescontoTMF();
									if (destinatario != null){
										descontoSolicitadoTMF = DescontoSolicitadoTMF.findByCaf(destinatario.getPkCaf());
		
										if (descontoSolicitadoTMF != null){
											tipoDescontoTMF = descontoSolicitadoTMF.getTipoDescontoTMF();
											
											/**
											 * Valor do desconto de acordo com o percentual do Tipo de
											 * desconto em questao
											 */
											valorDescontoTMF = Math.rint((valor * (tipoDescontoTMF.getPercentual()) / 100)*100.0)/100.0;
											 

										}
									}
								%>
								
			  				</td>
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
    <%}%>
    </html>
</xfweb:security>
</xfweb:template>
