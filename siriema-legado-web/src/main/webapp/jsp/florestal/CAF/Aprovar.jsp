<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	//** RECUPERA CAF E PESSOA
	Caf caf = Caf.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Pessoa pessoa = caf.getPessoa();
%>	

<xfweb:template>
<xfweb:security type="request" action="APROVARCAF" notification="yes">
	<html>
	<head>
    	<title>Aprovar CAF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<%if(caf.getStatus().equals(Caf.ATIVO)){ %>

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
		        <td style=" padding-right: 12px;"><b>Cadastro de Atividade Florestal Aprovado.<br></b></td>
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
	<xfweb:form model="Caf" facade="FacadeAprovarCaf" destiny="core/CloseWindow.jsp">

		<xfweb:field name="pkCaf" type="hidden">
			<xfweb:attribute name="value" value="<%=request.getParameter("OId")%>"/>
		</xfweb:field>

		<xfweb:field name="fkPessoa" type="hidden">
			<xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/>
		</xfweb:field>

		<!-- MENU -->
		<table id=toolbar cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.submit">
								<xfweb:attribute name="name" value="btnAprovar"/>
								<xfweb:attribute name="caption" value="Aprovar CAF"/>
								<xfweb:attribute name="description" value="Aprovar CAF"/>	
								<xfweb:attribute name="icon" value="button_yes.gif"/>						
							  </xfweb:xfaces>
							</td>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnCancel"/>
								<xfweb:attribute name="caption" value="Cancelar"/>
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
										<td width="16%" nowrap> <div align="right">Nome:&nbsp;</div></td>
										<td colspan="4">&nbsp;<strong> <%if (caf != null && pessoa.getNomePessoa() != null) {
											out.print(pessoa.getNomePessoa());}%><strong>

										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr> 
										<td width="16%" nowrap> <div align="right"><%=pessoa.getNomeTipoIdentificacao()%>:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (caf != null && pessoa.getNumeroIdentificacao() != null) {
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
										<td>&nbsp;<strong> <%if (caf != null && pessoa.getNomeCidade() != null) {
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
									<td width="91%" align="center" >Dados do CAF</td>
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

	<div id="tabDados_1" class="tabDataDiv">
		<%@ include file="../../externo/CAF/CAF.jsp"%>				
	</div>
	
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


