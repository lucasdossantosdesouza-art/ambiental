<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>

<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%
	TMF tmf = (TMF) request.getSession(true).getAttribute("tmf");
	Caf cafDestinatario = Caf.findByPrimaryKey(tmf.getDestinatario().getPkCaf());
	Caf cafRemetente = Caf.findByPrimaryKey(tmf.getRemetente().getPkCaf());
	List<ProdutoTMF> produtos = (List<ProdutoTMF>) request.getSession(true).getAttribute("produtos");
	Iterator<ProdutoTMF> iProdutos = produtos.iterator();
	List<DescontoTMF> descontosTMF = (List<DescontoTMF>) request.getSession(true).getAttribute("descontosTMF");
	Iterator<DescontoTMF> iDescontos = null;
	if(descontosTMF != null && !descontosTMF.isEmpty()){
		iDescontos = descontosTMF.iterator();
	}
	String destinatario = "";
	String remetente = "";
	if(cafDestinatario.getPessoa().getTipo() == Pessoa.FISICA){
		PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey(cafDestinatario.getPessoa().getPkPessoa());
		destinatario = "CPF:"+pessoaFisica.getCpf()+" / "+pessoaFisica.getNome();
	}else{
		PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(cafDestinatario.getPessoa().getPkPessoa());
		destinatario = "CNPJ:"+pessoaJuridica.getCnpj()+" / "+pessoaJuridica.getRazaoSocial();
	}
	if(cafRemetente.getPessoa().getTipo() == Pessoa.FISICA){
		PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey(cafRemetente.getPessoa().getPkPessoa());
		remetente = "CPF:"+pessoaFisica.getCpf()+" / "+pessoaFisica.getNome();
	}else{
		PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(cafRemetente.getPessoa().getPkPessoa());
		remetente = "CNPJ:"+pessoaJuridica.getCnpj()+" / "+pessoaJuridica.getRazaoSocial();
	}
%>
<script language="JavaScript">
	LeftPosition = (screen.width) ? (screen.width-380)/2 : 0;
	TopPosition = (screen.height) ? (screen.height-150)/2 : 0;
	function cancelar(){
		window.close();
	}
</script>
<xfweb:template>
  <html>
  <head>
  <title>Confirmar Gera&ccedil;&atilde;o da TMF</title>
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
  <xfweb:form model="TMF" facade="FacadeConfirmaTMF" destiny="core/CloseWindow.jsp">
    <!-- MENU -->
    <table width="100%" bgcolor="#CFCFCF">
      <tr>
        <td align="center"><font size="2"><strong>Voc&ecirc; confirma as informa&ccedil;&otilde;es da TMF?</strong></font> </td>
      </tr>
    </table>
    <table id=toolbar cellspacing="0">
      <tr>
        <td><table cellspacing="0">
            <tr>
              <td><xfweb:xfaces name="menu.submit">
                  <xfweb:attribute name="name" value="btnConfirma"/>
                  <xfweb:attribute name="caption" value="Confirmar"/>
                  <xfweb:attribute name="description" value="Confirmar e Fechar"/>
                  <xfweb:attribute name="icon"  value="icon_save.svg"/>
                </xfweb:xfaces>
              </td>
              <td><xfweb:xfaces name="menu.button">
                  <xfweb:attribute name="name" value="btnCancel"/>
                  <xfweb:attribute name="caption" value="Cancelar"/>
                  <xfweb:attribute name="description" value="Cancelar e Fechar"/>
                  <xfweb:attribute name="icon"  value="icon_close.svg"/>
                  <xfweb:attribute name="action" value="cancelar();"/>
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
                    <td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
                    <table width="130" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                        <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                          <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                          <td width="91%" align="center">Dados da TMF</td>
                          <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                        </tr>
                      </table></td>
                  </tr>
                </table></td>
            </tr>
          </table>
          <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            <tr>
              <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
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
    
	<!-- DIV TAB -->
    <div id="tabDados_1" class="tabDataDiv">
      <table width="100%" border="0" cellspacing="0" cellpadding="0">
        <tr>
          <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
              <tr>
                <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
                    <tr>
                      <td width="10">&nbsp;</td>
                      <td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
                          <tr>
                            <td><table width="100%" border="0" cellspacing="0" cellpadding="2" align="left">
                                
								<tr height="15" bgcolor="#E5E5E5">
                                  <td style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>N&deg; Nota Fiscal:</strong></div></td>
                                  <td style="padding:5px; background-color:#f6f6f6;">&nbsp;<%=tmf.getNumeroNotaFiscal()%></td>
                                </tr>
                                
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								
								<tr height="15" bgcolor="#E5E5E5">
                                  <td width="23%"  style="padding:5px; background-color:#f6f6f6;" nowrap><div align="right"><strong>Data Nota Fiscal:</strong></div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">
                                  <fmt:formatDate pattern="dd/MM/yyyy" value="<%=tmf.getDataNotaFiscal()%>" /></td>
                                </tr>
                                
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								
								<tr height="15" bgcolor="#E5E5E5">
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Destinat&aacute;rio:</strong></div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;<%=destinatario%></td>
                                </tr>

								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								
								<tr height="15" bgcolor="#E5E5E5">
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Remetente:</strong></div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;<%=remetente%></td>
                                </tr>

                                	<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								<c_rt:if test="<%tmf.getTipoPagamento()!=null%>">
								<tr height="15" bgcolor="#E5E5E5">
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Regime de Pagamento:</strong></div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;<%=(tmf.getTipoTMF().equals(TMF.POS_PAGA))?"Especial":"Normal"%></td>
                                </tr>
								<tr><td>&nbsp;</td></tr>
								<tr><td>&nbsp;</td></tr>
								</c_rt:if>
								<tr>
                                  <td colspan="2" align="center" style="padding:5px; background-color:#f6f6f6;">
                                    <strong>Produtos</strong>
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr height="15" bgcolor="#E5E5E5">
                                        <td width="30%"><strong>Produto</strong> </td>
                                        <td width="15%"><strong>Volume</strong> </td>
										<td align="center" width="40%"><strong>Tipo de Origem</strong> </td>
                                        <td width="15%"><strong>Valor (R$)</strong> </td>
                                      </tr>
									<% while(iProdutos.hasNext()) {
									   ProdutoTMF produtoTMF = (ProdutoTMF)iProdutos.next();
									%>
                                      <tr height="15">
                                        <td width="30%"><%=produtoTMF.getProdutoUnidade().getProduto().getNome()%></td>
                                        <td width="15%"> <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=produtoTMF.getVolume()%>" /></td>
                                        <td align="center" width="40%">&nbsp; <%=produtoTMF.getTipoOrigem().getNome()%></td>
										<td align="right" width="15%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=produtoTMF.getValorTMF()%>" /></td>
                                      </tr>
                                      <tr>
                                        <td height="1" width="100%" colspan="4" class="separatorLine"></td>
                                      </tr>
                                      <%}%>
                                    </table>

                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr style="background-color:#f0f0f0;">
                                        <td width="30%"><strong>Total </strong></td>
                                        <td width="15%">&nbsp;</td>
										<td width="40%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=tmf.getValorTotalProdutos()%>" /></td>
                                      </tr>
                                    </table></td>
                                </tr>

								<tr><td>&nbsp;</td></tr>
								<tr><td>&nbsp;</td></tr>


								<%if (tmf.getValorTotalDesconto() != null && !tmf.getValorTotalDesconto().equals(0.0)){%>
								<tr>
                                  <td colspan="2" align="center" style="padding:5px; background-color:#f6f6f6;">
                                    <strong>Descontos Concedidos</strong>
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr height="15" bgcolor="#E5E5E5">
                                        <td width="60%"><strong>Nome</strong> </td>
                                        <td align="center" width="25%"><strong>Percentual (%)</strong> </td>
                                        <td width="15%"><strong>Valor (R$)</strong> </td>
                                      </tr>
                                      <% if(iDescontos != null) { 
                                      	while(iDescontos.hasNext()){
									        DescontoTMF descontoTMF = (DescontoTMF)iDescontos.next(); 
										%>
                                      <tr height="15">
                                        <td width="60%"><%=descontoTMF.getDescontoSolicitadoTMF().getTipoDescontoTMF().getNome()%> </td>
                                        <td align="center" width="25%"><fmt:formatNumber value="<%=descontoTMF.getDescontoSolicitadoTMF().getTipoDescontoTMF().getPercentual()%>" maxFractionDigits="2" minFractionDigits="2" /></td>
                                        <td align="right" width="15%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=descontoTMF.getValor()%>" /></td>
                                      </tr>
                                      <tr>
                                        <td height="1" width="100%" colspan="3" class="separatorLine"></td>
                                      </tr>
                                      <%}
                                      }%>
                                    </table>
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr style="background-color:#f0f0f0;">
                                        <td width="60%"><strong>Total</strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=tmf.getValorTotalDesconto()%>" /></td>
                                      </tr>
                                    </table>
									</td>
                                </tr>
								
								
								<tr><td>&nbsp;</td></tr>
								<tr><td>&nbsp;</td></tr>

								<%}%>
								
								<tr>
                                  <td colspan="2" align="center" style="padding:5px; background-color:#f6f6f6;">
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr style="background-color:#f0f0f0;">
                                        <td width="60%"><strong>Valor Devido da TMF</strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=tmf.getValorTotalProdutos()%>" /></td>
                                      </tr>
									  <tr>
                                        <td height="1" width="100%" colspan="4" class="separatorLine"></td>
                                      </tr>
									  <tr style="background-color:#f0f0f0;">
                                        <td width="60%"><strong>Valor Total Desconto </strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=tmf.getValorTotalDesconto()%>" /></td>
                                      </tr>
                                      <tr>
                                        <td height="1" width="100%" colspan="3" class="separatorLine"></td>
                                      </tr>
                                      <tr style="background-color:#f0f0f0; color:#009900;">
                                        <td width="50%"><strong>Valor Total a Pagar</strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="25%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=tmf.getValorDevido()%>" /></td>
                                      </tr>
                                    </table></td>
                                </tr>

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
	 </div>
      
  </xfweb:form>
  <!-- SELECIONA O PRIMEIRO TAB -->
  <script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
	</script>
  <!-- / SELECIONA O PRIMEIRO TAB -->
  </body>
  </html>
</xfweb:template>
