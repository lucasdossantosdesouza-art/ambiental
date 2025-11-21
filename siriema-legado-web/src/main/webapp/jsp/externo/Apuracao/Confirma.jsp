<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*, java.text.*"%>
<%
	Apuracao apuracao = (Apuracao) request.getSession(true).getAttribute("apuracao");
	Caf cafDestinatario = apuracao.getCaf();
	List tmfs = (List) request.getSession(true).getAttribute("listatmf");
	Iterator iTMFs = (Iterator) tmfs.iterator();
	String destinatario = "";
	NumberFormat numberFormat = NumberFormat.getInstance(new Locale("PT","br"));
	numberFormat.setMinimumFractionDigits(2);
	numberFormat.setMaximumFractionDigits(2);
	if(cafDestinatario.getPessoa().getTipo() == Pessoa.FISICA){
		PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey(cafDestinatario.getPessoa().getPkPessoa());
		destinatario = "CPF:"+pessoaFisica.getCpf()+" / "+pessoaFisica.getNome();
	}else{
		PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(cafDestinatario.getPessoa().getPkPessoa());
		destinatario = "CNPJ:"+pessoaJuridica.getCnpj()+" / "+pessoaJuridica.getRazaoSocial();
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
  <title>Confirmar Apuração das TMFs</title>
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
  <xfweb:form model="TMF" facade="FacadeConfirmaApuracao" destiny="core/CloseWindow.jsp">
    <!-- MENU -->
    <table width="100%" bgcolor="#CFCFCF">
      <tr>
        <td align="center"><font size="2"><strong>Voc&ecirc; confirma as informa&ccedil;&otilde;es da Apuração?</strong></font> </td>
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
                          <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                          <td width="91%" align="center">Dados da Apuração</td>
                          <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="15"></td>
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
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Emissor:</strong>&nbsp;</div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;<%=destinatario%></td>
                                </tr>

								<tr height="15" bgcolor="#E5E5E5">
                                  <td width="136px"  style="background-color:#f6f6f6;" nowrap><div align="right"><strong>Início da Apuração:</strong></div></td>
                                  <td width="77%"  style="background-color:#f6f6f6;">&nbsp;
                                  <fmt:formatDate pattern="dd/MM/yyyy" value="<%=apuracao.getDataInicio()%>" /></td>
                                </tr>
                                
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								
								<tr height="15" bgcolor="#E5E5E5">
                                  <td width="23%"  style="padding:5px; background-color:#f6f6f6;" nowrap><div align="right"><strong>Final da Apuração:</strong></div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;<fmt:formatDate pattern="dd/MM/yyyy" value="<%=apuracao.getDataFim()%>" /></td>
                                </tr>
                                
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								

								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>

                                	<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>

								<tr><td>&nbsp;</td></tr>
								<tr><td>&nbsp;</td></tr>

								<tr>
                                  <td colspan="2" align="center" style="padding:5px; background-color:#f6f6f6;">
                                    <strong>TMFs</strong>
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr height="15" bgcolor="#E5E5E5">
                                        <td width="30%"><strong>Número da Nota Fiscal</strong> </td>
                                        <td width="30%"><strong>Valor Total de Produtos (R$)</strong> </td>
                                        <td width="30%"><strong>Valor de Desconto (R$)</strong> </td>
                                        <td width="30%"><strong>Valor Devido (R$)</strong> </td>
                                      </tr>
									<% while(iTMFs.hasNext()) {
									   TMF tmf = (TMF)iTMFs.next();
									%>
                                      <tr height="10">
                                        <td width="30%"><%=tmf.getNumeroNotaFiscal()%></td>
                                        <td width="20%"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=tmf.getValorTotalProdutos()%>" /></td>
                                        <td align="center" width="20%"> <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=tmf.getValorTotalDesconto()%>" /></td>
                                        <td align="right" width="30%"> <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=tmf.getValorDevido()%>" /></td>
                                      </tr>
                                      <tr>
                                        <td height="1" width="100%" colspan="4" class="separatorLine"></td>
                                      </tr>
                                      <%}%>
                                    </table></td>
                                </tr>
	
								
								<tr><td>&nbsp;</td></tr>
								<tr><td>&nbsp;</td></tr>

								
								<tr>
                                  <td colspan="2" align="center" style="padding:5px; background-color:#f6f6f6;">
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr style="background-color:#f0f0f0;">
                                        <td width="60%"><strong>Valor Devido</strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=apuracao.getValorTotalProdutos()%>" /> </td>
                                      </tr>
									  <tr>
                                        <td height="1" width="100%" colspan="4" class="separatorLine"></td>
                                      </tr>
									  <tr style="background-color:#f0f0f0;">
                                        <td width="60%"><strong>Valor Total Desconto </strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=apuracao.getValorTotalDesconto()%>" /></td>
                                      </tr>
                                      <tr>
                                        <td height="1" width="100%" colspan="3" class="separatorLine"></td>
                                      </tr>
                                      <tr style="background-color:#f0f0f0; color:#009900;">
                                        <td width="50%"><strong>Valor Total a Pagar</strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="25%">&nbsp; <fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="<%=apuracao.getValorDevido()%>" /></td>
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
