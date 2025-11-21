<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>

<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<%@ include file="${pageContext.request.contextPath}/jsp/core/theme/Default/themeINI.jsp" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*, br.com.nexen.florestal.util.*, br.com.nexen.xfweb.util.*, br.com.nexen.florestal.webservice.*"%>
<xfweb:template showError="false">
<html>
  <head>
  <style>
	BODY {
		border: 0;
		margin: 0;
		cursor: default;
	}
  </style>
  <xfweb:xfaces name="template.head"/>
 <jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
  <script type="text/javascript">
	function adiciona(){
		var xmlResponse = null;
		var fkAtividade = document.getElementById('fkAtividade').value;
		var datainicio = document.getElementById('dataInicioAtividadeDeclaradaIBAMA_on').value;
		//Valida a ativade		
		if(fkAtividade == null || fkAtividade == ''){
			util.WindowExclamation('Favor selecionar uma atividade');
			return false;
		}
		//Valida a data de inicio
		if(datainicio == null || datainicio == ''){
			util.WindowExclamation('Favor selecionar a data de inicio da atividade');
			return false;
		}


		var facadeURL = xFWeb.getFacadeURL('FacadeAdicionaAtividadePotencialmentePoluidora','','','${param.ModId}','pkAtividadePotencialmentePoluidora_on='+fkAtividade+'&datainicio_on='+datainicio);
	
		
		new Ajax.Request(facadeURL, {
		 method: 'get',
		 asynchronous: true,
		 force: true,
		 onSuccess: function(transport) {
			if(transport.responseJSON!=null){
			  util.WindowExclamation(transport.responseJSON.content);
			} else {
			  xFWeb.refreshPage();
			}
		 }
		});
	}

	function remove(fkAtividade){
  		var facadeURL = xFWeb.getFacadeURL('FacadeRemoveAtividadePotencialmentePoluidora','','','${param.ModId}','pkAtividadePotencialmentePoluidora_on='+fkAtividade);
	
		new Ajax.Request(facadeURL, {
		 method: 'get',
		 onSuccess: function(transport) {
			xFWeb.refreshPage();
		 }
		});
	}

	function adicionaPorte(){
		var xmlResponse = null;
		var fkPorteEmpresarial = document.getElementById('fkPorteEmpresarial').value;
		var anoFinanceiro = document.getElementById('anoFinanceiro').value;
		//Valida a ativade		
		if(fkPorteEmpresarial == null || fkPorteEmpresarial == ''){
			util.WindowExclamation('Favor selecionar um porte');
			return false;
		}
		//Valida a data de inicio
		if(anoFinanceiro == null || anoFinanceiro == ''){
			util.WindowExclamation('Favor selecionar o ano financeiro no qual sua empresa correspondeu ao porte selecionado.');
			return false;
		}


		var facadeURL = xFWeb.getFacadeURL('FacadeAdicionaCtePorteEmpresarial','','','${param.ModId}','pkPorteEmpresarial_on='+fkPorteEmpresarial+'&anoFinanceiro_on='+anoFinanceiro);
	
		
		new Ajax.Request(facadeURL, {
		 method: 'get',
		 asynchronous: true,
		 force: true,
		 onSuccess: function(transport) {
			if(transport.responseJSON!=null){
			  util.WindowExclamation(transport.responseJSON.content);
			} else {
			  xFWeb.refreshPage();
			}
		 }
		});
	}
	
	function removePorte(fkPorteEmpresarial){
  		var facadeURL = xFWeb.getFacadeURL('RemoveCtePorteEmpresarial','','','${param.ModId}','pkPorteEmpresarial_on='+fkPorteEmpresarial);
	
		new Ajax.Request(facadeURL, {
		 method: 'get',
		 onSuccess: function(transport) {
			xFWeb.refreshPage();
		 }
		});
	}
	
	
	
  </script>
  </head>

  <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

  <xfweb:form model="CteAtividadePotencialmentePoluidora" facade="FacadeSolicitaCTE" destiny="externo/CTE/SolicitacaoDone.jsp">
    <xfweb:field name="numeroCpfCnpj" type="hidden">
      <xfweb:attribute name="value" value="${pessoa.numeroIdentificacao}"/>
    </xfweb:field>
    <xfweb:field name="pessoa.pkPessoa" type="hidden">
      <xfweb:attribute name="value" value="${pessoa.pkPessoa}"/>
    </xfweb:field>
    <!-- TÍTULO SUB MÓDULO -->
		<xfweb:xfaces name="submodule.title">
			<xfweb:attribute name="title" value="Solicita&ccedil;&atilde;o do CTE"/>
		</xfweb:xfaces>
	<!-- /TÍTULO MÓDULO -->
    <!-- INFORMATIVO -->
    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr><td>&nbsp;</td></tr>
    </table>
    
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
    	<tr>
        	<td width="10px"></td>
            <td>
            	<table width="100%" border="0" cellspacing="0" cellpadding="0" bgcolor="#EEEEEE" style="color:#026e02">
                	<tr height="20px">
                        <td style="font-size:12px; font-weight:bold;" align="justify">
                        <img src="${pageContext.request.contextPath}/jsp/core/imgs/logo_ibama.gif" border="0" width="50px" height="50px" align="left" style="margin-right:10px;"/>
                            As informa&ccedil;&otilde;es desta p&aacute;gina foram obtidas a partir do Cadastro Técnico Federal - CTF (IBAMA).<br/>
                            Confira as informa&ccedil;&otilde;es abaixo antes de confirmar a solicita&ccedil;&atilde;o do CTE.<br/>
                            Caso alguma das informa&ccedil;&otilde;es esteja errada, <a href="http://www.ibama.gov.br/cogeq/index.php" target="_blank">clique aqui</a>  e acesse o servi&ccedil;o online do IBAMA para atualizá-las.<br/>
                        </td>
                    </tr>
                </table>
                <table width="100%" border="0" cellspacing="0" cellpadding="0">
                	<tr>
        				<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
        			</tr>
                </table>
            </td>
            <td width="10px"></td>
        </tr>
    </table>
    
    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr><td>&nbsp;</td></tr>
    </table>
    <!-- /INFORMATIVO -->
   
	<!-- TABs -->	
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
	  <tr> 
	    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
	  </tr>
	  <tr> 
	    <td width="10">&nbsp;</td> 
	    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	        <tr> 
	          <td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
	            <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
	              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
	                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
	                    <td width="91%" align="center"> Dados do Solicitante </td>
	                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
	              </tr>
	            </table>
	          </td>
	        </tr>
	      </table>
	      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	        <tr> 
	          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
	        </tr>
	      </table>
	      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	        <tr> 
	          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
	        </tr>
	      </table></td>
	    <td width="10">&nbsp;</td>
	  </tr>
	</table>
	<!-- / TABs -->

    <!-- DIV TAB -->
    <div id="tabDados_1" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="8" align="center">
						<tr>
							<td>
								<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
									<tr>
										<td width="40%">
											<table id="ListHeader" border="0" cellspacing="0" cellpadding="0">
												<tr>
													<td width="10%" align="right">Nome/Razão Social:&nbsp;</td>
													<td>&nbsp;${pessoa.nomePessoa}</td>
												</tr>
												<tr>
													<td align="right">${pessoa.nomeTipoIdentificacao }:&nbsp;</td>
													<td>&nbsp;${pessoa.numeroIdentificacao }</td>
												</tr>
												<c:if test="${pessoa.tipo == tipoJuridica}">
												<tr>
													<td width="16%" nowrap> <div align="right">A empresa é optante do Simples Nacional?&nbsp;</div></td>
													<td>&nbsp; 
														<xfweb:field name="simplesNacional" type="select-one"> 
														  <xfweb:attribute name="validationmsg" value="Informe o campo [Simples Nacional?]."/>
														  <xfweb:attribute name="mask" value="SELECTED"/>
														  <xfweb:attribute name="required" value="yes"/>
														  <xfweb:attributes-options>	
															<xfweb:option value="0" text="NÃO"/>
															<xfweb:option value="1" text="SIM"/>
														  </xfweb:attributes-options>
														</xfweb:field>
													</td>
												</tr>
												</c:if>
											</table>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
						</tr>
					</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table>
		</div>
    <!-- / DIV TAB -->

	<!-- TAB ATIVIDADES -->
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
    	<tr>
        	<td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
      	</tr>
      	<tr>
        	<td width="10">&nbsp;</td>
        	<td>
            	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            		<tr>
       					<td width="16%" align="left" valign="baseline" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="230" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
									<td width="91%" align="center" >Atividade(s) Potencialmente Poluidora(s)</td>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
								</tr>
							</table>
						</td>
					</tr>
				</table>
   				<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
      				<tr>
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
					</tr>
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
					</tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<!-- / TAB ATIVIDADES -->

	<!-- ATIVIDADES -->
	 <table width="100%" border="0" cellspacing="0" cellpadding="0" >
        	<tr>
            	<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table bgcolor="#eeeeee" width="100%" border="0" cellspacing="0" cellpadding="12" align="center" >
                                  <tr>
                                    <td>
                                     <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
									  <tr>
										<td colspan="2">&nbsp;Selecione as atividades potencialmente poluidoras que voc&ecirc; pratica.</td>
									  </tr>	
									  <tr><td colspan="2">&nbsp;</td></tr>
									  <tr>
										<td colspan="2" background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"  height="4"></td>
									  </tr>
									  <tr><td colspan="2">&nbsp;</td></tr>
									  <tr>
                                        <td width="10%" nowrap><div align="right">Atividade&nbsp;</div></td>
                                        <td>&nbsp; 
                                            <xfweb:field name="atividade.pkAtividade" type="arvore-atividadepotencialmentepoluidora"> 
                                              <xfweb:attribute name="validationmsg" value="Informe o campo [Atividade]."/>
                                              <xfweb:attribute name="mask" value="TEXT"/>
                                              <xfweb:attribute name="required" value="no"/>
                                              <xfweb:attribute name="size" value="100"/>
                                              <xfweb:attribute name="id" value="fkAtividade"/>
                                            </xfweb:field>
                                            
                                        </td>
                                      </tr>	
									  <tr>

                                        <td width="10%" nowrap><div align="right">Data de Inicio&nbsp;</div></td>
                                        <td>&nbsp; 
                                            <xfweb:field name="dataInicioAtividadeDeclaradaIBAMA" type="date"> 
                                              <xfweb:attribute name="validationmsg" value="Informe o campo [Data de Inicio]."/>
                                              <xfweb:attribute name="mask" value="DATE"/>
                                              <xfweb:attribute name="required" value="no"/>
                                              <xfweb:attribute name="id" value="dataInicioAtividadeDeclaradaIBAMA"/>
                                            </xfweb:field>
                                        </td>

                                      </tr>	

									  <tr>
                                        <td width="10%" nowrap> <div align="right">&nbsp;</div></td>
                                        <td>&nbsp;
                                          <table width="100%" border="0">
                                        	<tr>
                                        	 <td width="20%"> 
											   <xfweb:xfaces name="menu.button">
											  	<xfweb:attribute name="name" value="btnSave"/>
												<xfweb:attribute name="caption" value="Adicionar Atividade"/>
												<xfweb:attribute name="description" value="Salvar e Fechar"/>			
												<xfweb:attribute name="icon"  value="icon_save.svg"/>
												<xfweb:attribute name="action" value="adiciona()"/>	
											   </xfweb:xfaces>       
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
	
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td>
							<!-- CABEÇALHO LISTAGEM -->
							<table id=ListHeader border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td width="5%" nowrap>
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="C&oacute;digo"/>
										</xfweb:xfaces>
									</td>
									<td width="35%" nowrap>
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="Categoria"/>
										</xfweb:xfaces>
									</td>
									<td width="50%" nowrap>
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="Descri&ccedil;&atilde;o"/>
										</xfweb:xfaces>
									</td>
									<td width="10%" nowrap>
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="Remover"/>
										</xfweb:xfaces>
									</td>
								</tr>
							</table>
							<!-- / CABEÇALHO LISTAGEM -->
							<c:if test="${atividades!=null and not empty atividades}">
							<!-- REGISTROS -->
							<table class="List" width="100%" border="0" cellspacing="0" cellpadding="0">
							<c:forEach items="${atividades}" var="atividade">			
								<tr class="line" height="20">
									<td width="5%" >${atividade.atividadePotencialmentePoluidora.codigo }</td>
									<td width="35%" nowrap>&nbsp;${atividade.atividadePotencialmentePoluidora.nome }</td>
									<td width="50%" nowrap>&nbsp;${atividade.atividadePotencialmentePoluidora.descricao }</td>
									<td width="10%" nowrap onclick="remove(${atividade.atividadePotencialmentePoluidora.pkAtividadePotencialmentePoluidora});">&nbsp;<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif"/></td>
								</tr>
								<tr>
									<td height="1" colspan="4" width="100%" class="separatorLine"></td>
								</tr>
							</c:forEach>
							</table>
							<!-- / REGISTROS -->
							</c:if>
							<c:if test="${empty atividades}">
							<!-- SEM REGISTRO -->
							<table border=0 cellpadding=0 cellspacing=0 width=100%>
								<tr>
									<td align="center" height="50" width="100%"> N&atilde;o existem atividades associadas. </td>
								</tr>
							</table>
							<!-- / SEM REGISTRO -->
							</c:if>
						</td>
					</tr>
				</table>
				<table bgcolor="#EEEEEE" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>				  
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
					</tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<!-- / ATIVIDADES -->
	<c:if test="${pessoa.tipo == tipoJuridica}">
	<!-- TAB PORTES -->
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
    	<tr>
        	<td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
      	</tr>
      	<tr>
        	<td width="10">&nbsp;</td>
        	<td>
            	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            		<tr>
       					<td width="16%" align="left" valign="baseline" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="230" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
									<td width="91%" align="center" >Porte(s)</td>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
								</tr>
							</table>
						</td>
					</tr>
				</table>
   				<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
      				<tr>
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
					</tr>
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<!-- / TAB PORTES -->

	<!-- PORTES -->
	 <table width="100%" border="0" cellspacing="0" cellpadding="0" >
        	<tr>
            	<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table bgcolor="#eeeeee" width="100%" border="0" cellspacing="0" cellpadding="12" align="center" >
                                  <tr>
                                    <td>
                                     <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
									  <tr>
										<td colspan="2">&nbsp;Adicione o porte de sua empresa.</td>
									  </tr>	
									  <tr><td colspan="2">&nbsp;</td></tr>
									  <tr>
										<td colspan="2" background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"  height="4"></td>
									  </tr>
									  <tr><td colspan="2">&nbsp;</td></tr>
									  <tr>
                                        <td width="10%" nowrap><div align="right">Porte&nbsp;</div></td>
                                        <td>&nbsp; 
                                            <xfweb:field name="porteEmpresaria.pkPorteEmpresarial" type="select-one"> 
                                              <xfweb:attribute name="validationmsg" value="Informe o campo [Porte]."/>
                                              <xfweb:attribute name="mask" value="SELECTED"/>
                                              <xfweb:attribute name="required" value="no"/>
                                              <xfweb:attribute name="size" value="100"/>
                                              <xfweb:attribute name="id" value="fkPorteEmpresarial"/>
                                              <xfweb:attributes-model value="pkPorteEmpresarial" text="descricao" method="PorteEmpresarial.findAll"/>
                                            </xfweb:field>
                                            
                                        </td>
                                      </tr>	
									  <tr>

                                        <td width="10%" nowrap><div align="right">Ano de Fiscal&nbsp;</div></td>
                                        <td>&nbsp; 
                                            <xfweb:field name="anoFinanceiro" type="text"> 
                                              <xfweb:attribute name="validationmsg" value="Informe o campo [Ano Fiscal]."/>
                                              <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                                              <xfweb:attribute name="required" value="no"/>
                                              <xfweb:attribute name="id" value="anoFinanceiro"/>
                                              <xfweb:attribute name="size" value="4"/>
                                              <xfweb:attribute name="maxlength" value="4"/>
                                            </xfweb:field>
                                        </td>

                                      </tr>	

									  <tr>
                                        <td width="10%" nowrap> <div align="right">&nbsp;</div></td>
                                        <td>&nbsp;
                                          <table width="100%" border="0">
                                        	<tr>
                                        	 <td width="20%"> 
											   <xfweb:xfaces name="menu.button">
											  	<xfweb:attribute name="name" value="btnSavePorte"/>
												<xfweb:attribute name="caption" value="Adicionar Porte"/>
												<xfweb:attribute name="description" value="Salvar e Fechar"/>			
												<xfweb:attribute name="icon"  value="icon_save.svg"/>
												<xfweb:attribute name="action" value="adicionaPorte()"/>	
											   </xfweb:xfaces>       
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


	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td>
							<table id="ListHeader" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td width="20%" nowrap>
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="Ano"/>
										</xfweb:xfaces>
									</td>
									<td width="70%" nowrap>
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="Descri&ccedil;&atilde;o"/>
										</xfweb:xfaces>
									</td>
									<td width="70%" nowrap>
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="Remover"/>
										</xfweb:xfaces>
									</td>
								</tr>
							</table>
	         			
	         			<c:if test="${not empty sessionScope.portes }">
							<!-- REGISTROS -->
							<table class="List" border="0" cellspacing="0" cellpadding="0">
							<c:forEach items="${sessionScope.portes }" var="porte">
								<tr class="line" height="20">
									<td width="20%" nowrap>${porte.anoFinanceiro }</td>
									<td width="70%" nowrap>${porte.porteEmpresarial.descricao }</td>
									<td width="10%" nowrap onclick="removePorte(${porte.porteEmpresarial.pkPorteEmpresarial});">&nbsp;<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete_.gif"/></td>
								</tr>
								<tr>
									<td height="1" colspan="3" width="100%" class="separatorLine"></td>
								</tr>
							</c:forEach>
							</table>
							<!-- / REGISTROS -->
						</c:if>
						<c:if test="${empty sessionScope.portes }">
							<!-- SEM REGISTRO -->
							<table border=0 cellpadding=0 cellspacing=0 width=100%>
								<tr>
									<td align="center" height="50" width="100%"> N&atilde;o existem portes associados. </td>
								</tr>
							</table>
						</c:if>
							<!-- / SEM REGISTRO -->
						</td>
					</tr>
				</table>
				<table bgcolor="#EEEEEE"width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>				  
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
					</tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<!-- / PORTES -->
	</c:if>
	
	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td bgcolor="#EEEEEE" style="border" align="center">
							<table border="0" cellspacing="0" cellpadding="0" align="center">
								<tr>
									<td width="10">&nbsp;</td>
								</tr>
								<tr onselectstart="return false" onClick="javascript:xFWeb.formSubmit('FacadeSolicitaCTE');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
									<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
									<td class="cursortext"  width="35" align="center"><span><nobr><b>Confirmar CTE</b></nobr></span></td>
									<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
								</tr>
							</table>	
						</td>
					</tr>
					<tr><td bgcolor="#EEEEEE">&nbsp;</td></tr>
					<tr>
						<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
					</tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table></td></tr></table>
  </xfweb:form>

  <!-- SELECIONA O PRIMEIRO TAB -->
  <script language="JavaScript">
  	xFWeb.Tab('tabAba','tabDados',1);
  </script>
  <!-- / SELECIONA O PRIMEIRO TAB -->
  </body>
 
  </html></xfweb:template>
