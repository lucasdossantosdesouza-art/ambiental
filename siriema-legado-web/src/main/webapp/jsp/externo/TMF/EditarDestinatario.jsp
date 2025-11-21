<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();
	String fkDestinatario = "";
	if(caf != null){
		fkDestinatario = caf.getPkCaf().toString();
	}

	TMF tmf = TMF.findByPrimaryKey(new Integer(request.getParameter("OId")));
	session.setAttribute("pkTMF",tmf.getPkTMF());
	
	if(session.getAttribute("XFWEB_MESSAGE") == null){
		session.removeAttribute("produtos");
		session.removeAttribute("descontosTMF");
	}

	List produtos = ProdutoTMF.findProdutosByTMF(tmf.getPkTMF());
	session.setAttribute("produtos",produtos);

	List descontosTMF = DescontoTMF.findDescontosTMFByTMF(tmf.getPkTMF());
	session.setAttribute("descontosTMF",descontosTMF);

	Caf destinatario = tmf.getDestinatario();
	Caf remetente = tmf.getRemetente();
%>
<script language="JavaScript" type="text/javascript" src="js/Tmf.js"></script>
<script language="JavaScript">

	
	function salvar(){
		var valido = false;
		var valor = document.getElementById('tipoCadastro').options.selectedIndex;
		//tipo CPF
		if (valor == '0'){
			valido = checaCPF(document.getElementById('idCpf').value);
		//tipo CNPJ
		}else if (valor == '1'){
			valido = checaCNPJ(document.getElementById('idCnpj').value);
		}
		if (valido!=false){
			var teste = xFWeb.formSubmit('FacadeUpdateTMFDestinatario');
			if(teste){
				document.getElementById("btnSave").disabled = true;
			}
		}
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
    <xfweb:form model="TMF" facade="FacadeUpdateTMFDestinatario" destiny="core/CloseWindow.jsp">
       
	   <xfweb:field name="fkDestinatario" type="hidden" load="no">
			<xfweb:attribute name="value" value="<%=fkDestinatario%>"/> 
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
																	<b><%out.print(destinatario.getPessoa().getNumeroIdentificacao()+" - "+destinatario.getPessoa().getNomePessoa());%></b>
																</td>
															</tr>
															<tr><td height="4" width="100%" colspan="2"></td></tr>
															<tr> 
																<td width="16%" nowrap> <div align="right">Remetente&nbsp;</div></td>
																<td>&nbsp; 	
																	<xfweb:field name="tipoCadastro" type="select-one" active="no" load="no"> 
																		<xfweb:attribute name="validationmsg" value="Informe o tipo Remetente"/>
																		<xfweb:attribute name="mask" value="SELECTED"/>
																		<xfweb:attribute name="required" value="yes"/>
																		
																		<xfweb:attribute name="id" value="tipoCadastro"/>
																		<xfweb:attributes-options>	
																			<xfweb:option value="0" text="CPF"/>
																			<xfweb:option value="1" text="CNPJ"/>
																		</xfweb:attributes-options>
																		<xfweb:attribute name="value" value="<%=remetente.getPessoa().getTipo().toString()%>"/>
																		<xfweb:attribute name="onchange" value="changeTipoCadastro();"/>
																	</xfweb:field>  
																	
																	<xfweb:field name="cpf" type="text" load="no"> 
																		<xfweb:attribute name="validationmsg" value="Informe o CPF."/>
																		<xfweb:attribute name="mask" value="CPF"/>
																		<xfweb:attribute name="required" value="no"/>
																		<xfweb:attribute name="maxlength" value="14"/>
																		<xfweb:attribute name="size" value="14"/>
																		<xfweb:attribute name="id" value="idCpf"/>
																		<xfweb:attribute name="style" value="display:;"/>
																		<xfweb:attribute name="value" value="<%=remetente.getPessoa().getNumeroIdentificacao()%>"/>
																		<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
																	</xfweb:field>
																	
																	<xfweb:field name="cnpj" type="text" load="no"> 
																		<xfweb:attribute name="validationmsg" value="Informe o CNPJ."/>
																		<xfweb:attribute name="mask" value="CNPJ"/>
																		<xfweb:attribute name="required" value="no"/>
																		<xfweb:attribute name="maxlength" value="18"/>
																		<xfweb:attribute name="size" value="18"/>
																		<xfweb:attribute name="id" value="idCnpj"/>
																		<xfweb:attribute name="value" value="<%=remetente.getPessoa().getNumeroIdentificacao()%>"/>
																		<xfweb:attribute name="style" value="display:none;"/>
																		<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
																	</xfweb:field> 
 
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
					<iframe src="ProdutosTmfDestinatario.jsp" width="100%" frameborder="0" scrolling="no" id="ifrProdutos" align="left"></iframe>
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
<script>
	changeTipoCadastro();
</script>
