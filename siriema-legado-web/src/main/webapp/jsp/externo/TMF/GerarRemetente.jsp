<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
            Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
            Caf caf = pessoa.getCaf();
            String fkRemetente = "";
            if (caf != null) {
                fkRemetente = caf.getPkCaf().toString();
            }
            if (session.getAttribute("XFWEB_MESSAGE") == null) {
                session.removeAttribute("produtos");
                request.getSession(true).setAttribute("destinatario", null);
                request.getSession(true).setAttribute("identificacao", null);
                request.getSession(true).setAttribute("tipo", null);
                session.removeAttribute("fkDestinatario");
                session.removeAttribute("fkRemetente");
                session.removeAttribute("descontosTMF");
                session.removeAttribute("tmf");
                session.removeAttribute("pkTMF");

            }

%>

<script language="JavaScript" type="text/javascript" src="js/Tmf.js"></script>
<script language="JavaScript">

    LeftPosition = (screen.width) ? (screen.width-400)/2 : 0;
    TopPosition = (screen.height) ? (screen.height-200)/2 : 0;
	
    function salvar(){
        var valido = false;
        
    	var iframe = document.getElementById('iframeDestinatario');
    	var innerDocument = iframe.contentDocument || iframe.contentWindow.document;
    	
        var valor = innerDocument.getElementById('tipoCadastro').options.selectedIndex;

        if (valor == '0'){

            //tipo CPF
            valido = checaCPF(innerDocument.getElementById('idCpf').value);
            document.getElementById('tipo').value = 'cpf';
            document.getElementById('identificacao').value = innerDocument.getElementById('idCpf').value;

        }else if (valor == '1'){

            //tipo CNPJ
            valido = checaCNPJ(innerDocument.getElementById('idCnpj').value);
            document.getElementById('tipo').value = 'cnpj';
            document.getElementById('identificacao').value = innerDocument.getElementById('idCnpj').value;
        }
		if(innerDocument.getElementById('tipoPagamentoTMF')!=null){
        	document.getElementById('tipoPagamentoTMF').value = innerDocument.getElementById('tipoPagamentoTMF').value;
		}

        if (valido!=false){
            var teste = xFWeb.formSubmit('FacadeGerarTMFRemetente');
            if(teste){
                document.getElementById("btnSave").disabled = true;
            }
        }


    }

</script>

<xfweb:template>
    <xfweb:security type="request" action="GERARTMFREMETENTEEXTERNO"  notification="yes">
        <html>
            <head>
                <title>Gerar TMF</title>
                <style>
                    BODY { border: 0; margin: 0; cursor: default; }
                </style>
                <xfweb:xfaces name="template.head"/>
            </head>
            <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

                <xfweb:form model="TMF" facade="FacadeGerarTMFRemetente" destiny="core/CloseWindow.jsp">

                    <xfweb:field name="fkRemetente" type="hidden">
                        <xfweb:attribute name="value" value="<%=fkRemetente%>"/>
                    </xfweb:field>

                    <xfweb:field name="tipo" type="hidden">
                        <xfweb:attribute name="id" value="tipo"/>
                        <xfweb:attribute name="value" value=""/>
                    </xfweb:field>

                    <xfweb:field name="identificacao" type="hidden">
                        <xfweb:attribute name="id" value="identificacao"/>
                        <xfweb:attribute name="value" value=""/>
                    </xfweb:field>

                     <xfweb:field name="tipoPagamentoTMF" type="hidden">
                        <xfweb:attribute name="id" value="tipoPagamentoTMF"/>
                        <xfweb:attribute name="value" value=""/>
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

                                                                            <tr>
                                                                                <td colspan="2">
                                                                                    <iframe src="destinatario.jsp?validacaoPagina=${param.validacaoPagina}" frameborder="0" width="100%" height="22" id="iframeDestinatario"></iframe>
                                                                                </td>
                                                                            </tr>

                                                                            <tr><td height="2" width="100%" colspan="2"></td></tr>
                                                                            <tr>
                                                                                <td width="16%" nowrap > <div align="right">Remetente&nbsp;</div></td>
                                                                                <td>&nbsp;
                                                                                    <b><%out.print(pessoa.getNumeroIdentificacao() + " - " + pessoa.getNomePessoa());%></b>
                                                                                </td>
                                                                            </tr>
                                                                            <tr><td height="2" width="100%" colspan="2"></td></tr>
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
                                                                                        <xfweb:attribute name="nofocus" value=""/>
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
                                <iframe src="ProdutosTmfRemetente.jsp" width="100%" frameborder="0" scrolling="no" id="ifrProdutos" align="left"></iframe>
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

