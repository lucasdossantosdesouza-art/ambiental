<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext,br.com.nexen.florestal.util.*"%>
<%@ page import="java.text.SimpleDateFormat, java.net.URLEncoder"%>

<%
            Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
            Caf caf = pessoa.getCaf();
            String fkDestinatario = "";
            if (caf != null) {
                fkDestinatario = caf.getPkCaf().toString();
            }
            if (session.getAttribute("XFWEB_MESSAGE") == null) {
                session.removeAttribute("produtos");
                session.removeAttribute("fkDestinatario");
                session.removeAttribute("fkRemetente");
                session.removeAttribute("descontosTMF");
            }
            
            Date inicioApuracao = RegimeEspecialUtil.getDataInicialApuracao(pessoa);
            Date finalApuracao = RegimeEspecialUtil.getDataFinalApuracao(pessoa);
			Date finalPagamento = RegimeEspecialUtil.getDataFinalPagamento(pessoa);
            
            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
            String dataInicioApuracao = format.format(inicioApuracao);
            String dataFinalApuracao  = format.format(finalApuracao);
            String dataFinalPagamento  = format.format(finalPagamento);
           
            Apuracao apuracao = Apuracao.findByPeriodo(inicioApuracao,finalApuracao);
             
%>
<script language="JavaScript">

	
    function salvar(){
        var teste = xFWeb.formSubmit('FacadeApurarTMF');
        if(teste){
            document.getElementById("btnSave").disabled = true;
        }
        
    }

</script>
<xfweb:template>
    <xfweb:security type="request" action="INSERTAPURACAO"  notification="yes">
        <html>
            <head>
                <title>Gerar TMF</title>
                <style>
                    BODY { border: 0; margin: 0; cursor: default; }
                </style>
                <xfweb:xfaces name="template.head"/>
            </head>
            
            
  <% if(apuracao == null) { %>           
            
            <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
                <xfweb:form model="Apuracao" facade="FacadeApurarTMF" destiny="core/CloseWindow.jsp">

                    <xfweb:field name="fkCaf" type="hidden">
                        <xfweb:attribute name="value" value="<%=fkDestinatario%>"/>
                    </xfweb:field>
                    <xfweb:field name="dataInicio" type="hidden">
                        <xfweb:attribute name="value" value="<%=dataInicioApuracao%>"/>
                    </xfweb:field>
                    <xfweb:field name="dataFim" type="hidden">
                        <xfweb:attribute name="value" value="<%=dataFinalApuracao%>"/>
                    </xfweb:field>
                    <xfweb:field name="dataVencimento" type="hidden">
                        <xfweb:attribute name="value" value="<%=dataFinalPagamento%>"/>
                    </xfweb:field>
                    <xfweb:field name="valorTotalProdutos" type="hidden">
                        <xfweb:attribute name="id" value="valorTotalProdutos"/>
                    </xfweb:field>
                    <xfweb:field name="valorTotalDesconto" type="hidden">
                        <xfweb:attribute name="id" value="valorTotalDesconto"/>
                    </xfweb:field>
                    <xfweb:field name="valorDevido" type="hidden">
                        <xfweb:attribute name="id" value="valorDevido"/>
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
                                                                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                                                                <td width="91%" align="center">Dados da TMF</td>
                                                                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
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
                                                                                <td width="16%" nowrap > <div align="right">Destinat&aacute;rio:&nbsp;</div></td>
                                                                                <td>&nbsp;
                                                                                    <strong><%out.print(pessoa.getNumeroIdentificacao() + " - " + pessoa.getNomePessoa());%>&nbsp;
                                                                                    </strong>
                                                                                </td>
                                                                            </tr>
                                                                            <tr>
                                                                                <td width="16%" nowrap> <div align="right">Per&iacute;odo de Apura&ccedil;&atilde;o:&nbsp;</div></td>
                                                                                <td>&nbsp;<strong>
                                                                                    <%=dataInicioApuracao%>&nbsp;a&nbsp;<%=dataFinalApuracao%>
                                                                                    </strong>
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
                                                                    <td width="91%" align="center" >Notas Fiscais no Período</td>
                                                                    <%--<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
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
                                <iframe src="NotasFiscaisPeriodo.jsp?dataInicial=<%=URLEncoder.encode(dataInicioApuracao,"ISO-8859-1") %>&dataFinal=<%=URLEncoder.encode(dataFinalApuracao,"ISO-8859-1") %>" width="100%" frameborder="0" scrolling="yes" id="ifrProdutos" align="left"></iframe>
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
  	<% } else { %>
  	
  	<script language="javascript">
  		window.resizeTo(300, 200);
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
		        <td style=" padding-right: 12px;"><b>O período atual já foi apurado. Solicite uma re-apuração para atualizar qualquer nota não incluída anteriormente.<br></b></td>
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
  	
  	
  	<% } %>
  
    </html>
</xfweb:security>
</xfweb:template>
