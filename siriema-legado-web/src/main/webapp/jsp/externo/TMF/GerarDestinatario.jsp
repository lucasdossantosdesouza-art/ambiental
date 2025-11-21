<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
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
	    session.removeAttribute("tmf");
	    session.removeAttribute("pkTMF");
	}
%>
<xfweb:template>
<xfweb:security type="request" action="GERARTMFDESTINATARIOEXTERNO"  notification="yes">
        <html>
            <head>
                <title>Gerar TMF</title>
                <style>
                    BODY { border: 0; margin: 0; cursor: default; }
                </style>
                <xfweb:xfaces name="template.head"/>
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
					        var teste = xFWeb.formSubmit('FacadeGerarTMFDestinatario');
					        if(teste){
					            document.getElementById("btnSave").disabled = true;
					        }
					    }
					}
				</script>
            </head>
            <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
                <xfweb:form model="TMF" facade="FacadeGerarTMFDestinatario" destiny="core/CloseWindow.jsp">

                    <xfweb:field name="fkDestinatario" type="hidden">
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
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
						</tr>
						<tr>
                            <td width="10">&nbsp;</td>
                            <td>
								<xfweb:xfaces name="section.header">
									<xfweb:attribute name="title" value="Dados da TMF" />
								</xfweb:xfaces>
                            </td>
                            <td width="10">&nbsp;</td>
                        </tr>
                    </table>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0">
                                    <tr>
                                        <td width="10">&nbsp;</td>
                                        <td>
                                            <table width="100%" border="0" cellspacing="0" cellpadding="0">
                                                <tr>
                                                    <td>
                                                        <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
                                                            <tr>
                                                                <td>
                                                                    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                                                                        <tr><td height="4" width="100%" colspan="2"></td></tr>
                                                                        <tr>
                                                                            <td width="16%" nowrap > <div align="right">Destinat&aacute;rio:&nbsp;</div></td>
                                                                            <td>&nbsp;
                                                                                <b><%out.print(pessoa.getNumeroIdentificacao() + " - " + pessoa.getNomePessoa());%>&nbsp;
                                                                                    <%if (pessoa.getStatusRegimeEspecial().equals(Pessoa.RE_APROVADO)) {%>
                                                                                    <xfweb:field name="tipoPagamentoTMF" type="select-one">
                                                                                        <xfweb:attribute name="id" value="tipoPagamentoTMF"/>
                                                                                        <xfweb:attributes-options>
                                                                                            <xfweb:option text="A Vista" value="1"/>
                                                                                            <xfweb:option text="Pos Pago" value="2"/>
                                                                                        </xfweb:attributes-options>
                                                                                    </xfweb:field>
                                                                                    <%}%>

                                                                                </b>
                                                                            </td>
                                                                        </tr>
                                                                        <tr><td height="4" width="100%" colspan="2"></td></tr>
                                                                        <tr>
                                                                            <td width="16%" nowrap> <div align="right">Remetente:&nbsp;</div></td>
                                                                            <td>&nbsp;
                                                                                <xfweb:field name="tipoCadastro" type="select-one" active="no" load="no">
                                                                                    <xfweb:attribute name="validationmsg" value="Informe o tipo Remetente"/>
                                                                                    <xfweb:attribute name="mask" value="SELECTED"/>
                                                                                    <xfweb:attribute name="required" value="no"/>
                                                                                    <xfweb:attribute name="id" value="tipoCadastro"/>
                                                                                    <xfweb:attributes-options>
                                                                                        <xfweb:option value="0" text="CPF"/>
                                                                                        <xfweb:option value="1" text="CNPJ"/>
                                                                                    </xfweb:attributes-options>
                                                                                    <xfweb:attribute name="onchange" value="changeTipoCadastro();"/>
                                                                                </xfweb:field>

                                                                                <xfweb:field name="cpf" type="text">
                                                                                    <xfweb:attribute name="validationmsg" value="Informe o CPF."/>
                                                                                    <xfweb:attribute name="mask" value="CPF"/>
                                                                                    <xfweb:attribute name="required" value="no"/>
                                                                                    <xfweb:attribute name="maxlength" value="14"/>
                                                                                    <xfweb:attribute name="size" value="14"/>
                                                                                    <xfweb:attribute name="id" value="idCpf"/>
                                                                                    <xfweb:attribute name="style" value="display:;"/>
                                                                                    <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                                                                                </xfweb:field>

                                                                                <xfweb:field name="cnpj" type="text">
                                                                                    <xfweb:attribute name="validationmsg" value="Informe o CNPJ."/>
                                                                                    <xfweb:attribute name="mask" value="CNPJ"/>
                                                                                    <xfweb:attribute name="required" value="no"/>
                                                                                    <xfweb:attribute name="maxlength" value="18"/>
                                                                                    <xfweb:attribute name="size" value="18"/>
                                                                                    <xfweb:attribute name="id" value="idCnpj"/>
                                                                                    <xfweb:attribute name="style" value="display:none;"/>
                                                                                    <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                                                                                </xfweb:field>
																				<img width="12" hspace="2" height="12" border="0" align="absMiddle" alt="Preenchimento Obrigatório. Informe o tipo Remetente" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
                                                                            </td>
                                                                        </tr>
                                                                        <tr><td height="4" width="100%" colspan="2"></td></tr>
                                                                        <tr>
                                                                            <td width="16%" nowrap> <div align="right">N&deg; Nota Fiscal:&nbsp;</div></td>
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
                                                                        <tr><td height="4" width="100%" colspan="2"></td></tr>
                                                                        <tr>
                                                                            <td width="16%" nowrap> <div align="right">Data Nota Fiscal:&nbsp;</div></td>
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
                                        </td>
                                        <td width="10">&nbsp;</td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                    </table>
					<input type="hidden" id="idValor" name="valorTotal" value="" />
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
						</tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
								<xfweb:xfaces name="section.header">
									<xfweb:attribute name="title" value="Produtos da Nota Fiscal" />
								</xfweb:xfaces>
                            </td>
                            <td width="10">&nbsp;</td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
							<td><iframe src="ProdutosTmfDestinatario.jsp" width="100%" frameborder="0" scrolling="no" id="ifrProdutos" align="left"></iframe></td>
                            <td width="10">&nbsp;</td>
                        </tr>
                    </table>
                </xfweb:form>
            	<script language="JavaScript">
					changeTipoCadastro();
				</script>
        	</body>
        </html>
</xfweb:security>
</xfweb:template>
