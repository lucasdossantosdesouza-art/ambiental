<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>

<%
	//** RECUPERA CTE E PESSOA
	Cte cte = Cte.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Pessoa pessoa = cte.getPessoa();
%>
<%if (cte != null) {%>
<xfweb:method name="items" method="CteAtividadePotencialmentePoluidora.findAll" sort="pkCteAtividadePotencialmentePoluidora" pagesize="10">
	<xfweb:filter name="fkCte" value="<%=cte.getPkCte()%>" type="Integer"/>
	<xfweb:filter name="data" value="<%=new Date()%>" type="Date"/>
</xfweb:method>
<%}%>

<xfweb:template>
	<html>
	<head>
    	<title>Detalhes do CTE</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

		<!-- MENU -->
		<table id="toolbar" cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnCancel"/>
								<xfweb:attribute name="caption" value="Fechar"/>
								<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
								<xfweb:attribute name="action" value="xFWeb.closeWindow()"/>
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
        		<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td height="6" colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
                                        <td align="left" nowrap="nowrap" background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
                                            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                                                <tr onClick="xFWeb.Tab(tabAba,tabDados,1)" id="tabAba">
                                                    <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
                                                    <td width="91%" align="center">Dados Pessoais</td>
                                                    <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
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
      <!-- / DIV TAB -->

	<!-- DADOS PESSOAIS -->
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td> 
								<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
									<tr> 
										<td width="16%" nowrap="nowrap"> <div align="right">Nome:&nbsp;</div></td>
										<td colspan="4">&nbsp;<strong> <%if (cte != null && pessoa.getNomePessoa() != null) {
											out.print(pessoa.getNomePessoa());}%></strong>

										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr> 
										<td width="16%" nowrap="nowrap"> <div align="right"><%=pessoa.getNomeTipoIdentificacao()%>:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (cte != null && pessoa.getNumeroIdentificacao() != null) {
											out.print(pessoa.getNumeroIdentificacao());}%></strong>
						 
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									
									<%	if (pessoa.getTipo().equals(Pessoa.FISICA)){
										PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey(pessoa.getPkPessoa());
										if (pessoaFisica.getRg() != null && !pessoaFisica.getRg().equals(" ")) {%>
											<tr> 
												<td width="16%" nowrap="nowrap"> <div align="right">RG:&nbsp;</div></td>
												<td width="16%">&nbsp;<strong><%out.print(pessoaFisica.getRg());%></strong></td>
												<td width="16%" nowrap="nowrap"><div align="right">&Oacute;rg&atilde;o Emissor:&nbsp;</div></td>
												<td width="10%">&nbsp;<strong>
													<%if (pessoaFisica.getOrgaoEmissor() != null){ 	
															out.print(pessoaFisica.getOrgaoEmissor());
													}else{
															out.print(" -- ");
													}%></strong></td>
												<td width="16%" nowrap="nowrap"><div align="right">Estado Emissor:&nbsp;</div></td>
												
												<td>&nbsp;<strong>
													<%if (pessoaFisica.getEstadoEmissor() != null){ 	
															out.print(pessoaFisica.getEstadoEmissor().getNome());
													}else{
															out.print(" -- ");
													}%></strong></td>
											</tr>
											<tr></tr><tr></tr><tr></tr>
										<%}%>
									<%}%>

									<tr> 
										<td width="16%" nowrap="nowrap"> <div align="right">Cidade:&nbsp;</div></td>
										<td colspan="4">&nbsp;<strong> <%if (cte != null && pessoa.getNomeCidade() != null) {
															out.print(pessoa.getNomeCidade());}%></strong>
														 
										</td>
									</tr>
							  </table>
							</td>
						</tr>	
					</table>
					<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
					</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table> 
	<!-- FIM DADOS PESSOAIS-->

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
		</tr>
		<tr>
			<td width="10">&nbsp;</td>
			<td> 
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td align="left" nowrap="nowrap" background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td>
									<td width="91%" align="center" >Dados do CTE</td>
									<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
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

	<!-- DADOS DO CTE-->
	<div id="tabDados" class="tabDataDiv">
		<%@ include file="CTE.jsp"%>				
	</div>
	<!-- FIM DADOS DO CTE-->

	</body>
</html>
</xfweb:template>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab(tabAba,tabDados,1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
