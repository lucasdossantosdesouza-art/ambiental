<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>

<xfweb:template>
  <html>
  <head>
  <title>Detalhes da TMF</title>
  <style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
  <xfweb:xfaces name="template.head"/>
  </head>
  <body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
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
                <xfweb:attribute name="action" value="window.history.back();" />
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
          <%--<tr>--%>
            <%--<td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
          <%--</tr>--%>
          <tr>
            <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                <tr>
                  <td align="left" nowrap>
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
            <%--<tr>--%>
              <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
            <%--</tr>--%>
          </table>
          <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            <%--<tr>--%>
              <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
            <%--</tr>--%>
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
                                  <td  style="background-color:#f6f6f6;" width="23%"nowrap><div align="right"><strong>N&deg; Nota Fiscal:</strong></div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;${tmf.numeroNotaFiscal}</td>
                                </tr>
                                
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								
								<tr height="15" bgcolor="#E5E5E5">
                                  <td width="23%"  style="padding:5px; background-color:#f6f6f6;" nowrap><div align="right"><strong>Data Nota Fiscal:</strong></div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;"><fmt:formatDate value="${tmf.dataNotaFiscal}" pattern="dd/MM/yyyy"/> </td>
                                </tr>
                                
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								
								<tr height="15" bgcolor="#E5E5E5">
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Destinat&aacute;rio:</strong>&nbsp;</div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">${destinatario }</td>
                                </tr>

								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								
								<tr height="15" bgcolor="#E5E5E5">
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Remetente:</strong>&nbsp;</div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;${remetente}</td>
                                </tr>

								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>

								<tr height="15" bgcolor="#E5E5E5">
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Situação do Pagamento:</strong>&nbsp;</div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;${tmf.statusPagamento }</td>
                                </tr>
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								<c:if test="${tmf.statusPagamento==TMF.StatusPagamento.PAGO}">
								<tr height="15" bgcolor="#E5E5E5">
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Data do Pagamento:</strong>&nbsp;</div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;<fmt:formatDate value="${tmf.dataPagamento}" pattern="dd/MM/yyyy"/> </td>
                                </tr>
								<tr><td height="1" width="100%" colspan="2" class="separatorLine"></td></tr>
								<tr height="15" bgcolor="#E5E5E5">
                                  <td  style="background-color:#f6f6f6;" width="23%" nowrap><div align="right"><strong>Valor Pago:</strong>&nbsp;</div></td>
                                  <td  style="padding:5px; background-color:#f6f6f6;">&nbsp;<fmt:formatNumber value="${tmf.valorPago}" minFractionDigits="2" maxFractionDigits="2"></fmt:formatNumber> </td>
                                </tr>
								</c:if>
								
								<tr><td>&nbsp;</td></tr>
								<tr><td>&nbsp;</td></tr>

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
                                      <c:forEach var="produtoTMF" items="${iProdutos}" >
                                      <tr height="15">
                                        <td width="30%">${produtoTMF.produtoUnidade.produto.nome }</td>
                                        <td width="15%"><fmt:formatNumber value="${produtoTMF.volume}" maxFractionDigits="2" minFractionDigits="2"/></td>
                                        <td align="center" width="40%">&nbsp;${produtoTMF.tipoOrigem.nome}</td>
										<td align="right" width="15%">&nbsp;<fmt:formatNumber value="${produtoTMF.valorTMF}" maxFractionDigits="2" minFractionDigits="2"/></td>
                                      </tr>
                                      <tr>
                                        <td height="1" width="100%" colspan="4" class="separatorLine"></td>
                                      </tr>
                                      </c:forEach>
                                    </table>

                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr style="background-color:#f0f0f0;">
                                        <td width="30%"><strong>Total</strong></td>
                                        <td width="15%">&nbsp;</td>
										<td width="40%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp;<fmt:formatNumber value="${tmf.valorTotalProdutos}" maxFractionDigits="2" minFractionDigits="2"/></td>
                                      </tr>
                                    </table></td>
                                </tr>

								<tr><td>&nbsp;</td></tr>
								<tr><td>&nbsp;</td></tr>
								<c:if test="${tmf.valorTotalDesconto != null && !(tmf.valorTotalDesconto==0.00)}">
								
								<tr>
                                  <td colspan="2" align="center" style="padding:5px; background-color:#f6f6f6;">
                                    <strong>Descontos Concedidos</strong>
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr height="15" bgcolor="#E5E5E5">
                                        <td width="60%"><strong>Nome</strong> </td>
                                        <td align="center" width="25%"><strong>Percentual (%)</strong> </td>
                                        <td width="15%"><strong>Valor (R$)</strong> </td>
                                      </tr>
                                      <c:forEach items="${iDescontos}" var="descontoTMF">
                                      <tr height="15">
                                        <td width="60%">${descontoTMF.descontoSolicitadoTMF.tipoDescontoTMF.nome }</td>
                                        <td align="center" width="25%"><fmt:formatNumber value="${descontoTMF.descontoSolicitadoTMF.tipoDescontoTMF.percentual }" maxFractionDigits="2" minFractionDigits="2"/></td>
                                        <td align="right" width="15%">&nbsp;<fmt:formatNumber value="${descontoTMF.valor}" maxFractionDigits="2" minFractionDigits="2"/></td>
                                      </tr>
                                      <tr>
                                        <td height="1" width="100%" colspan="3" class="separatorLine"></td>
                                      </tr>
                                      </c:forEach>
                                    </table>
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr style="background-color:#f0f0f0;">
                                        <td width="60%"><strong>Total</strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp;<fmt:formatNumber value="${tmf.valorTotalDesconto }" maxFractionDigits="2" minFractionDigits="2"/></td>
                                      </tr>
                                    </table>
									</td>
                                </tr>
								
								
								<tr><td>&nbsp;</td></tr>
								<tr><td>&nbsp;</td></tr>

								</c:if>
								
								<tr>
                                  <td colspan="2" align="center" style="padding:5px; background-color:#f6f6f6;">
                                    <table width="100%" border="0" cellpadding="2" cellspacing="0">
                                      <tr style="background-color:#f0f0f0;">
                                        <td width="60%"><strong>Valor Devido da TMF</strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp;<fmt:formatNumber value="${tmf.valorTotalProdutos }" maxFractionDigits="2" minFractionDigits="2"/></td>
                                      </tr>
									  <tr>
                                        <td height="1" width="100%" colspan="4" class="separatorLine"></td>
                                      </tr>
									  <tr style="background-color:#f0f0f0;">
                                        <td width="60%"><strong>Valor Total Desconto </strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="15%">&nbsp;<fmt:formatNumber value="${tmf.valorTotalDesconto }" maxFractionDigits="2" minFractionDigits="2"/></td>
                                      </tr>
                                      <tr>
                                        <td height="1" width="100%" colspan="3" class="separatorLine"></td>
                                      </tr>
                                      <tr style="background-color:#f0f0f0; color:#009900;">
                                        <td width="50%"><strong>Valor Total a Pagar</strong></td>
                                        <td width="25%">&nbsp;</td>
                                        <td align="right" width="25%">&nbsp;<fmt:formatNumber value="${tmf.valorDevido }" maxFractionDigits="2" minFractionDigits="2"/></td>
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
  <!-- / DIV TAB -->
  <!-- SELECIONA O PRIMEIRO TAB -->
  <script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
	</script>
  <!-- / SELECIONA O PRIMEIRO TAB -->
  </body>
  </html>
</xfweb:template>
