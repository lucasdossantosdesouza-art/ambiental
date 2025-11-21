<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	PagamentoCTE pagamentoCTE = PagamentoCTE.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Cte cte = pagamentoCTE.getCte();
	Pessoa pessoa = cte.getPessoa();
	PessoaFisica pessoaFisica = null;
	PessoaJuridica pessoaJuridica = null;
	String identificacao = "";
	String nome = "";
	String numeroCpfCnpj = "";
	if(pessoa.getTipo().intValue() == Pessoa.FISICA){
		pessoaFisica = PessoaFisica.findByPrimaryKey(pessoa.getPkPessoa());
		numeroCpfCnpj = pessoaFisica.getCpf();
		identificacao = "CPF";
		nome = "Nome";
	}
	if(pessoa.getTipo().intValue() == Pessoa.JURIDICA){
		pessoaJuridica = PessoaJuridica.findByPrimaryKey(pessoa.getPkPessoa());
		numeroCpfCnpj = pessoaJuridica.getCnpj();
		identificacao = "CNPJ";
		nome = "Razão Social";
	}
%>
<xfweb:template>
  <html>
  <head>
  <title>Detalhes do Pagamento CTE</title>
  <style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
  <xfweb:xfaces name="template.head"/>
  </head>
  <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
  <!-- MENU -->
  <table id=toolbar cellspacing="0">
    <tr>
      <td><table cellspacing="0">
          <tr>
            <td><xfweb:xfaces name="menu.button">
                <xfweb:attribute name="name" value="btnCancel"/>
                <xfweb:attribute name="caption" value="Cancelar"/>
                <xfweb:attribute name="description" value="Cancelar e Fechar"/>
                <xfweb:attribute name="icon"  value="icon_close.svg"/>
                <xfweb:attribute name="action" value="window.close();" />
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
      <td width="10">&nbsp;</td>
      <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
          </tr>
          <tr>
            <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
				  <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
				  
					<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
						<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
							<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
							<td width="91%" align="center">Dados da Pessoa</td>
							<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
						</tr>
					</table>
				  </td>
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
					
							  <table width="100%" border="0" cellspacing="0" cellpadding="2" align="left">
								<tr height="15" bgcolor="#E5E5E5">
									<td width="15%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong>NúmerÓRGÃO AMBIENTAL</strong>&nbsp;</div></td>
									<td width="85%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pessoa.getNumeroIMASUL()%></td>
								</tr>
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								<tr height="15" bgcolor="#E5E5E5">
									<td width="15%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong>Nome / Razão Social</strong>&nbsp;</div></td>
									<td width="85%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pessoa.getNomePessoa()%></td>
								</tr>
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								<tr height="15" bgcolor="#E5E5E5">
									<td width="15%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong><%=pessoa.getNomeTipoIdentificacao()%></strong>&nbsp;</div></td>
									<td width="85%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pessoa.getNumeroIdentificacao()%></td>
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
				  </table></td>
				<td width="10">&nbsp;</td>
			  </tr>
			</table></td>
		  </tr>
		</table>
	</div>
	<!-- / DIV TAB -->


	<!-- TAB BOLETO -->
<%
	String valorBase = "";
	String valorMulta = "";
	String valorJuros = "";
	String valorDevido = "";
	if (pagamentoCTE.getStatus().equals(PagamentoCTE.PAGO)){
		valorBase = pagamentoCTE.getDaemsCte().getValorBase();
		valorMulta = pagamentoCTE.getDaemsCte().getValorMulta();
		valorJuros = pagamentoCTE.getDaemsCte().getValorJuros();
		valorDevido = NumberUtil.convertToString(pagamentoCTE.getDaemsCte().getValorCobrado());
	}else{
		valorBase = pagamentoCTE.getValorIMASUL();
		valorMulta = pagamentoCTE.getValorMultaMora(valorBase);
		valorJuros = pagamentoCTE.getValorJuros(valorBase);
		valorDevido = pagamentoCTE.getValorDevido();
	}
%>  
	<table width="595px" border="0" cellspacing="0" cellpadding="0">
    	<tr>
        	<td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
      	</tr>
      	<tr>
        	<td width="10">&nbsp;</td>
        	<td>
            	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            		<tr>
       					<td width="16%" align="left" valign="baseline" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="230" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
									<td width="91%" align="center" >Dados do Boleto</td>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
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
		</tr>
	</table>
	<!-- / TAB BOLETO -->

	<!-- DIV BOLETO -->
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
			<td><table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
				  <td width="10">&nbsp;</td>
				  <td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					  <tr>
						<td>
						
						  <table width="100%" border="0" cellspacing="0" cellpadding="2" align="left">
							
							<tr height="15" bgcolor="#E5E5E5">
							  <td width="30%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong>Trimestre / Ano</strong>&nbsp;</div></td>
							  <td width="70%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pagamentoCTE.getTrimestre()+"º / "+pagamentoCTE.getAno()%></td>
							</tr>
							
							<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
							
							<tr height="15" bgcolor="#E5E5E5">
							  <td width="30%" style="padding:5px; background-color:#f6f6f6;" nowrap><div align="right"><strong>Data de Vencimento</strong>&nbsp;</div></td>
							  <td width="70%" style="padding:5px; background-color:#f6f6f6;" align="left">&nbsp;<%=pagamentoCTE.getDataVencimento()%></td>
							</tr>
							
							<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>

							<tr height="15" bgcolor="#E5E5E5">
							  <td width="30%" style="padding:5px; background-color:#f6f6f6;" nowrap><div align="right"><strong>Situa&ccedil;&atilde;o</strong>&nbsp;</div></td>
							  <td width="70%" style="padding:5px; background-color:#f6f6f6; color:<%=pagamentoCTE.getColorStatus()%>" align="left">&nbsp;<%=pagamentoCTE.getNomeStatus()%></td>
							</tr>
							
							<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>

							<tr height="15" bgcolor="#E5E5E5">
							  <td width="30%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong>Valor Principal</strong>&nbsp;</div></td>
							  <td width="70%" style="padding:5px; background-color:#f6f6f6;" align="left">&nbsp;R$ <%=valorBase%></td>
							</tr>

							<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
						<%
							if (!valorJuros.equals("0,00")){
						%>

							<tr height="15" bgcolor="#E5E5E5">
							  <td width="30%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong>Valor dos Juros de Mora</strong>&nbsp;</div></td>
							  <td width="70%" style="padding:5px; background-color:#f6f6f6;" align="left">&nbsp;R$ <%=valorJuros%></td>
							</tr>

							<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
						<%
							}
						%>

						<%
							if (!valorMulta.equals("0,00")){
						%>
							<tr height="15" bgcolor="#E5E5E5">
							  <td width="30%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong>Valor da Multa de Mora</strong>&nbsp;</div></td>
							  <td width="70%" style="padding:5px; background-color:#f6f6f6;" align="left">&nbsp;R$ <%=valorMulta%></td>
							</tr>

							<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
						<%
							}
						%>

						<%
							if (pagamentoCTE.hasMultaPorCadastramento()){
						%>
							<tr height="15" bgcolor="#E5E5E5">
							  <td width="30%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong>Valor da Multa por não Cadastramento</strong>&nbsp;</div></td>
							  <td width="70%" style="padding:5px; background-color:#f6f6f6;" align="left">&nbsp;R$ <%=pagamentoCTE.getValorMultaNaoCadastramento()%></td>
							</tr>

							<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
						<%
							}
						%>
							<tr height="15" bgcolor="#E5E5E5">
							  <td width="30%" style="background-color:#f6f6f6" nowrap><div align="right"><strong>Valor Total a Pagar</strong>&nbsp;</div></td>
							  <td width="70%" style="padding:5px; background-color:#f6f6f6;" align="left">&nbsp;<b>R$ <%=valorDevido%></b></td>
							</tr>

							<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>

						  </table></td>
					  </tr>
					</table></td>
				</tr>
			  </table>
			  <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
				  <td background="" height="4"></td>
				</tr>
			  </table></td>
			<td width="10">&nbsp;</td>
		  </tr>
		</table></td>
		</tr>
	</table>
	<!-- / DIV BOLETO -->

	<%if (pagamentoCTE.getStatus().equals(PagamentoCTE.PAGO)){%>
	<!-- TAB PAGAMENTO -->
	<table width="595px" border="0" cellspacing="0" cellpadding="0">
    	<tr>
        	<td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
      	</tr>
      	<tr>
        	<td width="10">&nbsp;</td>
        	<td>
            	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            		<tr>
       					<td width="16%" align="left" valign="baseline" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="230" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
									<td width="91%" align="center" >Dados do Pagamento</td>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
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
		</tr>
	</table>
	<!-- / TAB PAGAMENTO -->

	<!-- PAGAMENTO -->
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td>
							<table width="100%" border="0" cellspacing="0" cellpadding="2" align="left">
								<tr height="15" bgcolor="#E5E5E5">
                                  <td width="15%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong>Data de Pagamento</strong>&nbsp;</div></td>
                                  <td width="85%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pagamentoCTE.getDataPagamento()%></td>
                                </tr>
                                
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								
								<tr height="15" bgcolor="#E5E5E5">
                                  <td width="15%" style="padding:5px; background-color:#f6f6f6;" nowrap><div align="right"><strong>Valor Pago</strong>&nbsp;</div></td>
                                  <td width="85%" style="padding:5px; background-color:#f6f6f6;" align="left">&nbsp;R$ <%=pagamentoCTE.getValorPago()%></td>
                                </tr>
                                
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
							</table>
						</td>
					</tr>
				</table>
				<table bgcolor="#EEEEEE"width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>				  
						<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
					</tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<!-- / PAGAMENTO -->
	<%}%>
  <!-- SELECIONA O PRIMEIRO TAB -->
  <script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
	</script>
  <!-- / SELECIONA O PRIMEIRO TAB -->
  </body>
  </html>
</xfweb:template>
