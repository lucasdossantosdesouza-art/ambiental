<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	//** RECUPERA CAF E PESSOA
	Caf caf = Caf.findByPrimaryKey(new Integer(request.getParameter("OId")));
	String anoReferencia = request.getParameter("anoReferencia");
	Pessoa pessoa = caf.getPessoa();
%>	

<xfweb:method name="items" method="DescontoSolicitadoTMF.findAllDescontos" sort="tipoDescontoTMF.nome" pagesize="10">
	<xfweb:filter name="fkCaf" value="<%=request.getParameter("OId")%>" type="Integer"/>
	<xfweb:filter name="anoReferencia" value="<%=anoReferencia%>" type="Integer"/>
</xfweb:method>

<xfweb:template>
	<html>
	<head>
    	<title>Detalhes dos Descontos Solicitados TMF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

		<!-- MENU -->
		<table id=toolbar cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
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
                                        <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
                                            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                                                <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                                                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                                    <td width="91%" align="center">Dados Pessoais</td>
                                                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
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
										<td width="6%" nowrap>
											<%if(pessoa.getTipoIdentificacao().intValue() == Pessoa.FISICA){%>
												<div align="right">Nome:&nbsp;</div>
											<%}else{%>
												<div align="right">Raz&atilde;o Social:&nbsp;</div>
											<%}%>
										</td>
										<td colspan="4">&nbsp;<strong> <%if (pessoa.getNomePessoa() != null) {
											out.print(pessoa.getNomePessoa());}%><strong>

										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr> 
										<td width="6%" nowrap> <div align="right"><%=pessoa.getNomeTipoIdentificacao()%>:&nbsp;</div></td>
										<td width="20%">&nbsp;<strong> <%if (pessoa.getNumeroIdentificacao() != null) {
											out.print(pessoa.getNumeroIdentificacao());}%><strong>
						 
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									
									<%	if (pessoa.getTipo().equals(Pessoa.FISICA)){
										PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey(pessoa.getPkPessoa());
										if (pessoaFisica.getRg() != null && !pessoaFisica.getRg().equals(" ")) {%>
											<tr> 
												<td width="6%" nowrap> <div align="right">RG:&nbsp;</div></td>
												<td width="16%">&nbsp;<strong><%out.print(pessoaFisica.getRg());%><strong></td>
												<td width="16%" nowrap><div align="right">&Oacute;rg&atilde;o Emissor:&nbsp;</div></td>
												<td width="16%">&nbsp;<strong>
													<%if (pessoaFisica.getOrgaoEmissor() != null){ 	
															out.print(pessoaFisica.getOrgaoEmissor());
													}else{
															out.print(" -- ");
													}%><strong></td>
												<td width="16%" nowrap><div align="right">Estado Emissor:&nbsp;</div></td>
												
												<td>&nbsp;<strong>
													<%if (pessoaFisica.getEstadoEmissor() != null){ 	
															out.print(pessoaFisica.getEstadoEmissor().getNome());
													}else{
															out.print(" -- ");
													}%><strong></td>
											</tr>
											<tr></tr><tr></tr><tr></tr>
										<%}%>
									<%}%>

									<tr> 
										<td width="6%" nowrap> <div align="right">Cidade:&nbsp;</div></td>
										<td width="20%">&nbsp;<strong> <%if (pessoa.getNomeCidade() != null) {
															out.print(pessoa.getNomeCidade());}%><strong>
														 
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
			<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
		</tr>
		<tr>
			<td width="10">&nbsp;</td>
			<td> 
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
									<td width="91%" align="center" >Descontos Solicitados</td>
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

		<!-- MENU -->
	<table id=toolbar cellspacing="0">
		<tr>
			<td>
				<table cellspacing="0">
					<tr>
						<td>
						  <xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnDetalhes"/>
							<xfweb:attribute name="caption" value="Detalhes"/>
							<xfweb:attribute name="description" value="Detalhes do Desconto Solicitado"/>			
							<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(400,200,'ViewDesconto.jsp','items');"/>			
							<xfweb:attribute name="icon" value="icon_details.svg"/>
						  </xfweb:xfaces>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<!-- / MENU -->
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>



	<!-- DESCONTOS SOLICITADOS -->
	<div id="tabDados_1" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td width="10">&nbsp;</td>
				<td>
					
					<table style="background:#eeeeee;" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td width="10">&nbsp;</td>
						</tr>
					</table>
					
					<!-- CABEÇALHO LISTAGEM -->
					<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
					  <tr>
						<td width="60%" nowrap>
							<xfweb:xfaces name="grid.header">
								<xfweb:attribute name="search" value="items"/>
								<xfweb:attribute name="caption" value="Tipo Desconto"/>
							</xfweb:xfaces>
						</td>
						<td width="20%" nowrap>
							<xfweb:xfaces name="grid.header">
								<xfweb:attribute name="search" value="items"/>
								<xfweb:attribute name="caption" value="Ano Referência"/>
							</xfweb:xfaces>
						</td>
						<td width="20%" nowrap>
							<xfweb:xfaces name="grid.header">
								<xfweb:attribute name="search" value="items"/>
								<xfweb:attribute name="caption" value="Status"/>
							</xfweb:xfaces>
						</td>
					  </tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM -->

					<table class="List" width="100%" border="0" cellspacing="0" cellpadding="4" align="center">
						<xfweb:method-result method="items">
							<tr class="line" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkDescontoSolicitadoTMF"/>">
								<td width="60%"><nobr>&nbsp;&nbsp;<xfweb:objectAttribute name="tipoDescontoTMF.nome"/></nobr></td>
								<td width="20%"><nobr>&nbsp;<xfweb:objectAttribute name="anoReferencia" /></nobr></td>
								<td width="20%"><nobr>&nbsp;<xfweb:objectAttribute name="nomeStatus" /></nobr></td>
							</tr>
							<tr>
								<td height="1" colspan="3" width="100%" class="separatorLine"></td>
							</tr>
						</xfweb:method-result> 
					</table>

					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td width="10">&nbsp;</td>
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
	</div>
	<!-- FIM DESCONTOS SOLICITADOS -->

	</body>
</html>
</xfweb:template>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->


<style>
	.bgDesconto{
			border-bottom:#FFFFFF 1pt solid;
	}
</style>
