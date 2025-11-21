<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	//** RECUPERA CAF E PESSOA
	Caf caf = Caf.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Integer anoReferencia = new Integer(request.getParameter("anoReferencia").toString());
	Pessoa pessoa = caf.getPessoa();
%>	

<xfweb:method name="items" method="DescontoSolicitadoTMF.findDescontosNaoPendentes" sort="tipoDescontoTMF.nome" pagesize="10">
	<xfweb:filter name="fkCaf" value="<%=request.getParameter("OId")%>" type="Integer"/>
	<xfweb:filter name="anoReferencia" value="<%=anoReferencia.toString()%>" type="Integer"/>
</xfweb:method>

<xfweb:template>
<xfweb:security type="request" action="APROVARDESCONTOSOLICITADOTMF" notification="yes">
	<html>
	<head>
    	<title>Aprovar Desconto Solicitado TMF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<script language="JavaScript" type="text/javascript" src="js/DescontoSolicitadoTMF.js"></script>

	<%if(!caf.possuiDescontosSolicitadosPendentes(anoReferencia)){ %>

    <body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="window.resizeTo(380,220);">
		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
			<tr>
				<td colspan="2" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="2" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div></td>
		        <td style=" padding-right: 12px;"><b>Todos os descontos solicitados para o ano refer&ecirc;ncia <%=anoReferencia%> j&aacute; est&atilde;o aprovados.<br></b></td>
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
    <%}else{%>


	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

	<xfweb:form model="DescontoSolicitadoTMF" facade="FacadeAprovarDescontoTMF" destiny="florestal/DescontoSolicitadoTMF/CloseWindow.jsp">

		<xfweb:field name="total" type="hidden"> 
		  <xfweb:attribute name="id" value="total"/>
		  <xfweb:attribute name="value" value=""/>
		</xfweb:field>

		<xfweb:field name="fkPessoa" type="hidden">
		<xfweb:attribute name="id" value="fkPessoa"/>
			<xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/>
		</xfweb:field>

		<!-- MENU -->
		<table id=toolbar cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnAprovar"/>
								<xfweb:attribute name="caption" value="Aprovar Desconto TMF"/>
								<xfweb:attribute name="description" value="Aprovar Desconto TMF"/>	
								<xfweb:attribute name="action" value="salvar()"/>
								<xfweb:attribute name="icon" value="button_yes.gif"/>						
							  </xfweb:xfaces>
							</td>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnCancel"/>
								<xfweb:attribute name="caption" value="Cancelar"/>
								<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
								<xfweb:attribute name="action" value="location.href('../../core/CloseWindow.jsp')"/>			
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
										<td width="16%" nowrap>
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
										<td width="16%" nowrap> <div align="right"><%=pessoa.getNomeTipoIdentificacao()%>:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getNumeroIdentificacao() != null) {
											out.print(pessoa.getNumeroIdentificacao());}%><strong>
						 
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									
									<%	if (pessoa.getTipo().equals(Pessoa.FISICA)){
										PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey(pessoa.getPkPessoa());
										if (pessoaFisica.getRg() != null && !pessoaFisica.getRg().equals(" ")) {%>
											<tr> 
												<td width="16%" nowrap> <div align="right">RG:&nbsp;</div></td>
												<td width="16%">&nbsp;<strong><%out.print(pessoaFisica.getRg());%><strong></td>
												<td width="16%" nowrap><div align="right">&Oacute;rg&atilde;o Emissor:&nbsp;</div></td>
												<td width="10%">&nbsp;<strong>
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
										<td width="16%" nowrap> <div align="right">Cidade:&nbsp;</div></td>
										<td colspan="5" nowrap>&nbsp;<strong> <%if (pessoa.getNomeCidade() != null) {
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
							<td width="2%" colspan="5" >&nbsp;&nbsp;&nbsp;&nbsp;<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_yes.gif" height="24" width="16"></td>
							<td colspan="5" align="left">&nbsp;&nbsp;Marque os descontos que deseja aprovar.</td>
						</tr>
					</table>
		
					<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
						</tr>
					</table>
					
					<!-- CABEÇALHO LISTAGEM -->
					<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
					  <tr>
					  	<td width="5%" nowrap>
							<xfweb:xfaces name="grid.header">
								<xfweb:attribute name="search" value="items"/>
								<xfweb:attribute name="caption" value=""/>
							</xfweb:xfaces>
						</td>
						<td width="50%" nowrap>
							<xfweb:xfaces name="grid.header">
								<xfweb:attribute name="search" value="items"/>
								<xfweb:attribute name="caption" value="Tipo Desconto"/>
							</xfweb:xfaces>
						</td>
						<td width="15%" nowrap>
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
						<td width="10%" nowrap>
							<xfweb:xfaces name="grid.header">
								<xfweb:attribute name="search" value="items"/>
								<xfweb:attribute name="caption" value="Editar"/>
							</xfweb:xfaces>
						</td>
					  </tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM -->

					<table class="List" width="100%" border="0" cellspacing="0" cellpadding="3" align="center">
						<xfweb:method-result method="items">
							<tr class="line" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkDescontoSolicitadoTMF"/>">
								<td align="center" id="check" width="5%">
									<nobr><input mask="" type="checkbox" name="desconto_<xfweb:objectAttribute name="pkDescontoSolicitadoTMF" />_on" id="desconto_<xfweb:objectAttribute name="pkDescontoSolicitadoTMF" />" value="<xfweb:objectAttribute name="pkDescontoSolicitadoTMF"/>" onclick="changeTotal(this);" required=""></nobr>
								</td>
								<td width="50%"><nobr>&nbsp;&nbsp;<xfweb:objectAttribute name="tipoDescontoTMF.nome"/></nobr></td>
								<td width="15%" align="left"><nobr>&nbsp;<xfweb:objectAttribute name="anoReferencia" /></nobr></td>
								<td width="20%" align="left"><nobr>&nbsp;<xfweb:objectAttribute name="nomeStatus" /></nobr></td>
								<td align="center" width="10%"><nobr></nobr><a href="javascript:xFWeb.openWindowWithRecord(400,240,'Edit.jsp','items');void(0)"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_edit.gif" alt="Editar Valor" border="0" align="absmiddle"/></a></td>
							</tr>
							<tr>
								<td height="1" colspan="5" width="100%" class="separatorLine"></td>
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
	
	</xfweb:form>
	</body>
	<!-- SELECIONA O PRIMEIRO TAB -->
	<script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
	</script>
	<!-- / SELECIONA O PRIMEIRO TAB -->
	<%}%>
</html>
</xfweb:security>
</xfweb:template>


<style>
	.bgDesconto{
			border-bottom:#FFFFFF 1pt solid;
	}
</style>
