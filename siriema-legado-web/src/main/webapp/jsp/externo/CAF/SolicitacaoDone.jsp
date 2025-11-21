<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	//** RECUPERA PESSOA
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();
	String idRelatorioSolicitacao;
	String idRelatorioCertificado;
	if (pessoa.getTipo().intValue() == Pessoa.FISICA) {
		idRelatorioSolicitacao = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.SOLICITA_CAF_PFISICA");
		idRelatorioCertificado = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.CERTIFICADO_CAF_PFISICA");
	} else {
		idRelatorioSolicitacao = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.SOLICITA_CAF_PJURIDICA");
		idRelatorioCertificado = XContext.VariableModule.getVariableByName("FLORESTAL.RELATORIO.CERTIFICADO_CAF_PJURIDICA");		
	}
%>	

<xfweb:template>
	<html>
	<head>
    	<title>Solicita&ccedil;&atilde;o do CAF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<body bgcolor="#FFFFFF" text="#000000" background="" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
		<xfweb:form model="Pessoa" facade="FacadeSolicitaCAF" destiny="SolicitacaoDone.jsp">

		<xfweb:field name="fkPessoa" type="hidden">
			<xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/>
		</xfweb:field>

		<xfweb:field name="url" type="hidden">
			<xfweb:attribute name="value" value="<%=XContext.VariableModule.getVariableByName("SERVER.HOST")%>"/>
		</xfweb:field>
		
		<!-- MENU -->
	 	<table id=toolbar cellspacing="0">
        	<tr>
          		<td>
                	<table cellspacing="0">
              			<tr>
							<% if (pessoa.getCaf().getStatus().equals(new Integer(Caf.ATIVO))){%>
                			<td>				
								<xfweb:xfaces name="menu.button">
                                    <xfweb:attribute name="name" value="btnGerar"/>
                                    <xfweb:attribute name="caption" value="Gerar Certificado"/>
                                    <xfweb:attribute name="description" value="Gerar Certificado"/>
	                                <xfweb:attribute name="action" value="<%="xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId="+idRelatorioCertificado+"&pkPessoa_on="+pessoa.getPkPessoa()+"');"%>" />
                                    <xfweb:attribute name="icon" value="icon_details.svg"/>
                                </xfweb:xfaces>
                			</td>
							<%}else{%>
                			<td>				
								<xfweb:xfaces name="menu.button">
                                    <xfweb:attribute name="name" value="btnImprimir"/>
                                    <xfweb:attribute name="caption" value="Imprimir Documento de Solicitação do CAF"/>
                                    <xfweb:attribute name="description" value="Imprimir Documento de Solicitação do CAF"/>
	                                    <xfweb:attribute name="action" value="<%="xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId="+idRelatorioSolicitacao+"&pkPessoa_on="+pessoa.getPkPessoa()+"');"%>" />					
                                    <xfweb:attribute name="icon" value="icon_details.svg"/>
                                </xfweb:xfaces>
                			</td>
							<%}%>
              			</tr>
            		</table>
				</td>
        	</tr>
      	</table>
      	<!-- / MENU -->
	  	
		<!-- TÍTULO SUB MÓDULO -->
		<xfweb:xfaces name="submodule.title">
			<xfweb:attribute name="title" value="Solicita&ccedil;&atilde;o do CAF"/>
		</xfweb:xfaces>
		<!-- /TÍTULO MÓDULO -->
      	
		<!-- CONFIRMACAO CADASTRO -->
      	<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0">
        	<tr>
        		<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
                                        <td align="center"><b>Seu cadastro foi realizado com sucesso!</b><br> <br></td>
                                    </tr>
									<tr>
										<td>
											<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
												<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
											</table>
										</td>
									</tr>
                                    <tr>
                                        <td align="center"><br><br>Imprima o Documento de Solicita&ccedil;&atilde;o do CAF e encaminhe juntamente com a documenta&ccedil;&atilde;o indicada at&eacute; um representante da <b>ÓRGÃO AMBIENTAL </b>, para a ativa&ccedil;&atilde;o do seu cadastro.</td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td height="10" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>                        
                    </table>
     			</td>
          		<td width="10">&nbsp;</td>
        	</tr>
      	</table>
      <!-- /CONFIRMACAO CADASTRO -->

	</xfweb:form>
	</body>
</html>
</xfweb:template>

