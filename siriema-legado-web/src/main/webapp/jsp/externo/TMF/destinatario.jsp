<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template>
    <xfweb:xfaces name="template.head"/>

    <%  		Pessoa destinatario = (Pessoa) request.getSession(true).getAttribute("destinatario");
                String tipo = "";
                
                if ( request.getAttribute("validacaoPaginaDestinatario") == null ) {
                	request.setAttribute("validacaoPaginaDestinatario", false);
                }
                	
                if (request.getSession(true).getAttribute("tipo") != null) {
                    tipo = (String) request.getSession(true).getAttribute("tipo");
                }
                String identificacao = "";

                if (request.getSession(true).getAttribute("identificacao") != null) {
                    identificacao = (String) request.getSession(true).getAttribute("identificacao");
                }else{
                	identificacao="";
                }
    			if (destinatario == null) {
					identificacao = "";        			
    			}

    %>


    <html>
        <head>
            <title></title>
            <style>
                BODY { border: 0; margin: 0; cursor: default; }
            </style>
            <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
        </head>


        <script>

            function recuperaDestinatario(campo){
                /*
                 * Recupera o Destinatario através do numero de identificação informado
                 */
                if (campo.value.length <= 14){
		
            if (campo.value != '')         {
                        if (parent.checaCPF(campo.value) && campo.value != '<%=identificacao%>'){
                            parent.document.getElementById('identificacao').value = document.getElementById('idCpf').value;
                            xFWeb.formSubmit('FacadeRecuperaDestinatario');
                        }
                    }
                }else{
            if (campo.value != '')         {
                        if (parent.checaCNPJ(campo.value) && campo.value != '<%=identificacao%>'){
                            parent.document.getElementById('identificacao').value = document.getElementById('idCnpj').value;
                            xFWeb.formSubmit('FacadeRecuperaDestinatario');
                        }
                    }
                }
            }

            function changeTipoCadastro(){
                var valor = document.getElementById('tipoCadastro').options.selectedIndex;

                //tipo CPF
                if (valor == '0'){
                    //ESCONDE CNPJ
                    document.getElementById('idCnpj').style.display='none';
                    document.getElementById('idCnpj').value='';
                    document.getElementById('idCnpj').required =null;
			
                    //MOSTRA CPF
                    document.getElementById('idCpf').style.display='';
                    document.getElementById('idCpf').required = '';
                    //tipo CNPJ
                }else if (valor == '1'){
                    //ESCONDE CPF
                    document.getElementById('idCpf').style.display='none';
                    document.getElementById('idCpf').value='';
                    document.getElementById('idCpf').required =null;
			
                    //MOSTRA CNPJ
                    document.getElementById('idCnpj').style.display='';
                    document.getElementById('idCnpj').required = '';
                }
            }

        </script>

        <body>
            <xfweb:form controller="cPUBLIC" model="Pessoa" facade="FacadeRecuperaDestinatario" destiny="externo/TMF/destinatario.jsp">
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#eeeeee">
                    <tr>
                        <td width="16%" nowrap> <div align="right">Destinat&aacute;rio&nbsp;</div></td>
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
                                <xfweb:attribute name="value" value="<%=tipo%>"/>
                                <xfweb:attribute name="onchange" value="changeTipoCadastro();"/>
                            </xfweb:field>



	
                            <xfweb:field name="cpf" type="text">
                                <xfweb:attribute name="validationmsg" value="Informe o CPF."/>
                                <xfweb:attribute name="mask" value="CPF"/>
                                <xfweb:attribute name="maxlength" value="14"/>
                                <xfweb:attribute name="id" value="idCpf"/>
                                <xfweb:attribute name="size" value="14"/>
                                <xfweb:attribute name="value" value="<%=identificacao%>"/>
                                <xfweb:attribute name="onblur" value="recuperaDestinatario(this)"/>
                            </xfweb:field>
							<% if(destinatario==null && request.getAttribute("validacaoPaginaDestinatario").equals(true)){ %>
								Destinatário inexistente no sistema, ou sem CAF.
							<%}%>	
                            <xfweb:field name="cnpj" type="text">
                                <xfweb:attribute name="validationmsg" value="Informe o CNPJ."/>
                                <xfweb:attribute name="mask" value="CNPJ"/>
                                <xfweb:attribute name="maxlength" value="18"/>
                                <xfweb:attribute name="id" value="idCnpj"/>
                                <xfweb:attribute name="size" value="18"/>
                                <xfweb:attribute name="value" value="<%=identificacao%>"/>
                                <xfweb:attribute name="onblur" value="recuperaDestinatario(this)"/>
                            </xfweb:field>

                            <%if (destinatario != null && destinatario.getStatusRegimeEspecial().equals(Pessoa.RE_APROVADO)) {%>
                            <xfweb:field name="tipoPagamentoTMF" type="select-one">
                                <xfweb:attribute name="id" value="tipoPagamentoTMF"/>
                                <xfweb:attributes-options>
                                    <xfweb:option text="A Vista" value="1"/>
                                    <xfweb:option text="Pos Pago" value="2"/>
                                </xfweb:attributes-options>
                            </xfweb:field>
                            <%}%>
                        </td>
                    </tr>
                </table>
            </xfweb:form>
        </body>

    </html>
</xfweb:template>


<script>
    changeTipoCadastro();
</script>


