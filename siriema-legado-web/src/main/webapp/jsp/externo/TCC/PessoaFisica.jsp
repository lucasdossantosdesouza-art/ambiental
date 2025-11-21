<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*, br.com.nexen.xfweb.util.XContext; " %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template>

<%

	//**RECUPERA PESSOA
	PessoaFisica pessoa = PessoaFisica.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Integer tipoIdentificacao = pessoa.getTipoIdentificacao();
	String pkPais = (pessoa.getPais().getPkPais() != null?pessoa.getPais().getPkPais().toString():"");
	String estado = (pessoa.getEstado() != null?pessoa.getEstado().getPkEstado().toString():pessoa.getProvincia());
	String municipio = (pessoa.getMunicipio() != null?pessoa.getMunicipio().getPkMunicipio().toString():pessoa.getCidade());

	//** ATUALIZA A ABA ULTILIZADA
	String aba = "1";
	if (request.getParameter("aba") != null && !request.getParameter("aba").equalsIgnoreCase("")) { 
		aba = request.getParameter("aba");
	}
%>	

<xfweb:method name="itemsEstado" method="Estado.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="pais.pkPais" value="<%=pkPais%>" criteria="==" type="Integer"/>		
</xfweb:method>
<html>
<head>
	<title>Gerar TCC</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
<script language="JavaScript" type="text/javascript" src="../Pais/js/Pais.js"></script>
<script language="JavaScript" type="text/javascript" src="../PessoaFisica/js/PessoaFisica.js"></script>
<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/externo/TCC/js/TCC.js"></script>
<script>

		function verificaEndereco(){
		if (document.getElementById('estado').options.selectedIndex == 0){
			util.WindowExclamation("Informe o Estado.");	
			return false;
		}
		if (document.getElementById('municipio').options.selectedIndex == 0){
			util.WindowExclamation("Informe o Município.");	
			return false;
		}	
	}

	function salvar(){
		document.getElementById('cpf').disabled=false;
		valido = verificaEndereco();
		if (valido != false){
			var valido = validaCamposImovel();
			if (valido!=false){
				carregaCamposImovel();
				xFWeb.formSubmit('FacadeGerarTCC');
			}
		}
	 }
</script>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

	<script>
		//** CARREGA OS COMBOS DE ESTADO E MUNICIPIO
		function carregaCombo(divName,frameName){
			document.getElementById(divName).innerHTML = document.getElementById(frameName).contentWindow.document.getElementById('divCombo').innerHTML;
		}
	</script>

<xfweb:form model="PessoaFisica" facade="FacadeGerarTCC" destiny="core/CloseWindow.jsp">


<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Gerar TCC"/>
						<xfweb:attribute name="description" value="Gerar TCC"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
						<xfweb:attribute name="action" value="salvar()"/>	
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
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td> 
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Identificação do Proprietário </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Identificação do Imóvel </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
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
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB - IDENTIFICACAO DO PROPRIETARIO-->
<div id="tabDados_1" class="tabDataDiv">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
							<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
								<tr> 
									<td width="16%" nowrap colspan="6" style="padding:6px 6px 6px 6px;"> <div align="center"><b>Atualize seus dados</b></div></td>
								</tr> 
								<tr> 
									<td width="16%" nowrap> <div align="right">Origem deste TCC&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="fkOrigemTCC" type="select-one" load="no"> 
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="validationmsg" value="Informe a origem deste TCC"/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="id" value="fkOrigemTCC"/>
											<xfweb:attribute name="size" value="10"/>
											<xfweb:attributes-model method="OrigemTCC.findAll" text="nome" value="pkOrigemTCC"/>
										</xfweb:field> 
									</td>
								</tr>
								<tr> 
									<td width="16%" nowrap> <div align="right">Nome&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="nome" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o nome da pessoa"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="50"/>
											<xfweb:attribute name="size" value="30"/>
											<xfweb:attribute name="value" value="REQUEST.nome" />
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									</td>
								</tr>

								<tr id="trCPF">
									<td width="16%" nowrap> <div align="right">CPF&nbsp;</div></td>
									<td>&nbsp;              		

										<input type="text" name="cpf_on" size="14" id="cpf" maxlength="14" required="yes" mask="CPF"  validationmsg="Informe o CPF da pessoa" title="Informe o CPF da pessoa" 
										<%if (!StringUtils.isEmpty(request.getParameter("OId"))){%>
										DISABLED value="<xfweb:getField name="cpf"/>"
										<%}%>
										>
										<img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio. Informe o CPF da pessoa">

									</td>
								</tr>

								<tr id="trRG"> 
									<td width="16%" nowrap> <div align="right">RG&nbsp;</div></td>
									<td>&nbsp;	
										<xfweb:field name="rg" type="text" > 
											<xfweb:attribute name="validationmsg" value="Informe o RG da pessoa"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="14"/>
											<xfweb:attribute name="id" value="rg"/>
											<xfweb:attribute name="size" value="14"/>
											<xfweb:attribute name="value" value="REQUEST.rg" />
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									</td>
									<td nowrap ><div align="right">&Oacute;rg&atilde;o Emissor&nbsp;</div></td>
									<td>&nbsp;
										<xfweb:field name="orgaoEmissor" type="text" > 
											<xfweb:attribute name="validationmsg" value="Informe o órgão emissor do RG"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="50"/>
											<xfweb:attribute name="id" value="orgEmi"/>
											<xfweb:attribute name="size" value="10"/>
											<xfweb:attribute name="value" value="REQUEST.orgaoEmissor" />
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									</td>
									<td nowrap><div align="right">Estado Emissor&nbsp;</div></td>
									<td>&nbsp;			  	                 		
										<xfweb:field name="fkEstadoEmissor" type="select-one" load="no" > 
											<xfweb:attribute name="validationmsg" value="Informe o estado emissor do RG"/>
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="id" value="estEmi"/>
											<xfweb:attributes-model method="Estado.findAll" text="uf" value="pkEstado"/>
											<xfweb:attribute name="value" value="${modelForm.estadoEmissor.pkEstado}" />
										</xfweb:field> 
									</td>
								</tr>

								<tr> 
									<td width="16%" nowrap> <div align="right">Profiss&atilde;o&nbsp;</div></td>
									<td colspan="5">&nbsp; 
										<xfweb:field name="fkProfissao" type="select-one" load="no" > 
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="validationmsg" value="Informe o campo Profissão."/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attributes-model method="Profissao.findAll" text="nome" value="pkProfissao"/>
											<xfweb:attribute name="value" value="${modelForm.profissao.pkProfissao}" />	
										</xfweb:field> 
									</td>
								</tr>

								<tr> 
									<td width="16%" nowrap> <div align="right">Naturalidade&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="naturalidade" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe a naturalidade da pessoa"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="30"/>
											<xfweb:attribute name="size" value="20"/>
											<xfweb:attribute name="value" value="REQUEST.naturalidade" />
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									</td> 
								</tr>

								<tr> 
									<td width="16%" nowrap> <div align="right">Nacionalidade&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="nacionalidade" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe a nacionalidade da pessoa"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="30"/>
											<xfweb:attribute name="size" value="20"/>
											<xfweb:attribute name="value" value="REQUEST.nacionalidade" />
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									</td> 
								</tr>
								<tr> 
									<td width="16%" nowrap> <div align="right">Telefone Residencial&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="telefone" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o telefone residencial"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="20"/>
											<xfweb:attribute name="size" value="14"/>
											<xfweb:attribute name="value" value="REQUEST.telefone" />
										</xfweb:field> 
									</td>
									<td width="16%" nowrap> <div align="right">Telefone Comercial&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="telefoneAlternativo1" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o telefone comercial"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="20"/>
											<xfweb:attribute name="size" value="14"/>
											<xfweb:attribute name="value" value="REQUEST.telefoneAlternativo1" />
										</xfweb:field> 
									</td>
									<td width="16%" nowrap> <div align="right">Telefone Celular&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="telefoneAlternativo2" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o telefone celular"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="maxlength" value="20"/>
											<xfweb:attribute name="size" value="14"/>
											<xfweb:attribute name="value" value="REQUEST.telefoneAlternativo2" />
										</xfweb:field> 
									</td>
								</tr>

								<tr> 
									<td width="16%" nowrap> <div align="right">Tipo Logradouro&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="tipoLogradouro" type="select-one"> 
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="validationmsg" value="Informe o tipo do logradouro"/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="size" value="10"/>
											<xfweb:attribute name="value" value="REQUEST.tipoLogradouro" />
											<xfweb:attributes-options>
												<xfweb:option text="ACESSO"	value="ACESSO" />
												<xfweb:option text="AEROPORTO" value="AEROPORTO" />
												<xfweb:option text="ALAMEDA" value="ALAMEDA" />            
												<xfweb:option text="ASSENTAMENTO" value="ASSENTAMENTO" />       
												<xfweb:option text="AVENIDA" value="AVENIDA" />            
												<xfweb:option text="BALNEARIO" value="BALNEARIO" />          
												<xfweb:option text="BECO" value="BECO" />               
												<xfweb:option text="CAIS" value="CAIS" />               
												<xfweb:option text="CAMINHO" value="CAMINHO" />            
												<xfweb:option text="COLONIA" value="COLONIA" />            
												<xfweb:option text="COMUNIDADE" value="COMUNIDADE" />         
												<xfweb:option text="CORREDOR" value="CORREDOR" />           
												<xfweb:option text="DESVIO" value="DESVIO" />             
												<xfweb:option text="ESCADA" value="ESCADA" />             
												<xfweb:option text="ESQUINA" value="ESQUINA" />            
												<xfweb:option text="ESTRADA" value="ESTRADA" />            
												<xfweb:option text="ESTACAO" value="ESTACAO" />            
												<xfweb:option text="ESTANCIA" value="ESTANCIA" />           
												<xfweb:option text="FAZENDA" value="FAZENDA" />            
												<xfweb:option text="GALERIA" value="GALERIA" />            
												<xfweb:option text="GRANJA" value="GRANJA" />             
												<xfweb:option text="HIPODROMO" value="HIPODROMO" />          
												<xfweb:option text="ILHA" value="ILHA" />               
												<xfweb:option text="JARDIM" value="JARDIM" />             
												<xfweb:option text="LARGO" value="LARGO" />              
												<xfweb:option text="LAGOA" value="LAGOA" />              
												<xfweb:option text="LINHA" value="LINHA" />              
												<xfweb:option text="LOTEAMENTO"	value="LOTEAMENTO" />
												<xfweb:option text="MERCADO"  value="MERCADO" />
												<xfweb:option text="PASSEIO" value="PASSEIO" />
												<xfweb:option text="PRACA" value="PRACA" />
												<xfweb:option text="PICADA" value="PICADA" />             
												<xfweb:option text="PORTO" value="PORTO" />              
												<xfweb:option text="PRAIA" value="PRAIA" />              
												<xfweb:option text="PARQUE" value="PARQUE" />             
												<xfweb:option text="QUADRA" value="QUADRA" />             
												<xfweb:option text="QUARTEL" value="QUARTEL" />            
												<xfweb:option text="RODOVIARIA"	value="RODOVIARIA" />
												<xfweb:option text="RODOVIA" value="RODOVIA" />            
												<xfweb:option text="RUA" value="RUA" />                
												<xfweb:option text="SUPER QUADRA" value="SUPER QUADRA" />
												<xfweb:option text="TRAVESSÃO" value="TRAVESSÃO" />          
												<xfweb:option text="TRAVESSA" value="TRAVESSA" />           
												<xfweb:option text="VIADUTO" value="VIADUTO" />            
												<xfweb:option text="VIA" value="VIA" />                
												<xfweb:option text="VILA" value="VILA" />               
											</xfweb:attributes-options>
										</xfweb:field> 
									</td>
									<td width="16%" nowrap> <div align="right">Nome Logradouro&nbsp;</div></td>
									<td colspan="2">&nbsp; 
										<xfweb:field name="nomeLogradouro" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o nome do logradouro"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="50"/>
											<xfweb:attribute name="size" value="30"/>
											<xfweb:attribute name="value" value="REQUEST.nomeLogradouro" />
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									</td>
								</tr>

								<tr> 
									<td width="16%" nowrap> <div align="right">Número&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="numero" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o número do endereço"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="7"/>
											<xfweb:attribute name="size" value="5"/>
											<xfweb:attribute name="value" value="REQUEST.numero" />
										</xfweb:field> 
									</td>
								</tr>
								<tr> 
									<td width="16%" nowrap> <div align="right">Complemento&nbsp;</div></td>
									<td colspan="5" >&nbsp; 
										<xfweb:field name="complemento" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o complemento do endereço"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="maxlength" value="80"/>
											<xfweb:attribute name="size" value="80"/>
											<xfweb:attribute name="value" value="REQUEST.complemento" />
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									</td>
								</tr>
								<tr> 
									<td width="16%" nowrap> <div align="right">Bairro&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="bairro" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o bairro"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="30"/>
											<xfweb:attribute name="size" value="20"/>
											<xfweb:attribute name="value" value="REQUEST.bairro" />
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									</td>

									<td width="16%" nowrap> <div align="right">CEP&nbsp;</div></td>
									<td>&nbsp; 									
										<xfweb:field name="cep" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o CEP"/>
											<xfweb:attribute name="mask" value="CEP"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="9"/>
											<xfweb:attribute name="id" value="cep"/>
											<xfweb:attribute name="size" value="10"/>
											<xfweb:attribute name="value" value="REQUEST.cep" />
										</xfweb:field>
									</td>

								</tr>


								<tr> 
									<td width="16%" nowrap> <div align="right">País&nbsp;</div></td>

									<td style="padding: 3px 1px 1px 3px">
										<xfweb:field name="fkPais" type="hidden" load ="no" > 
											<xfweb:attribute name="value" value="<%=pkPais.toString()%>"/>
											<xfweb:attribute name="id" value="${modelForm.pais.pkPais}"/>
										</xfweb:field>
										<b>&nbsp;BRASIL</b>
									</td>
								</tr>

								<tr>
									<td colspan="2" height="1">
										<iframe src="../../florestal/Pais/combo-estado.jsp?fkPais=<%=pkPais.toString()%>" frameborder="0" width="500" height="100" id="iframeEstado" style="display:none"></iframe>
										<iframe src="../../florestal/Pais/combo-municipio.jsp" frameborder="0" width="500" height="100" id="iframeMunicipio" style="display:none"></iframe>
									</td>
								</tr>

								<tr id="displayComboEstado" style="display:block;">
									<td width="16%" nowrap ><div align="right">Estado&nbsp;</div></td>
									<td>
										<div id="divEstado" style="padding:2px 5px 1px 6px;"></div>						
									</td>
								</tr>
								
								<tr id="displayComboMun" style="display:block;"> 
									<td width="16%" nowrap> <div align="right">Município&nbsp;</div></td>
									<td>
										<div id="divMunicipio" style="padding:1px 5px 1px 6px;"></div>				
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
</div>
<!-- / DIV TAB - IDENTIFICACAO DO PROPRIETARIO-->

<!-- DIV TAB - IDENTIFICACAO DO IMOVEL -->
<div id="tabDados_2" class="tabDataDiv">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<xfweb:field name="fkImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="fkImovel"/> 
					</xfweb:field>		
					<xfweb:field name="nomeImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="nomeImovel"/> 
					</xfweb:field>		
					<xfweb:field name="areaTotalImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="areaTotalImovel"/> 
					</xfweb:field>		
					<xfweb:field name="fkPaisImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="fkPaisImovel"/> 
					</xfweb:field>		
					<xfweb:field name="fkEstadoImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="fkEstadoImovel"/> 
					</xfweb:field>		
					<xfweb:field name="fkMunicipioImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="fkMunicipioImovel"/> 
					</xfweb:field>	
					<xfweb:field name="ccirIncraImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="ccirIncraImovel"/> 
					</xfweb:field>	
					<xfweb:field name="cartorioImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="cartorioImovel"/> 
					</xfweb:field>	
					<xfweb:field name="numeroImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="numeroImovel"/> 
					</xfweb:field>
					<xfweb:field name="livroImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="livroImovel"/> 
					</xfweb:field>
					<xfweb:field name="folhaImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="folhaImovel"/> 
					</xfweb:field>
					<xfweb:field name="areaTotalDocumentadaImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="areaTotalDocumentadaImovel"/> 
					</xfweb:field>
					<xfweb:field name="fkRamoAtividadeImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="fkRamoAtividadeImovel"/> 
					</xfweb:field>
					<xfweb:field name="fkComarcaImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="fkComarcaImovel"/> 
					</xfweb:field>
					<xfweb:field name="fkRelacaoPosseImovel" type="hidden" load="no">
						<xfweb:attribute name="value" value=""/> 
						<xfweb:attribute name="id" value="fkRelacaoPosseImovel"/> 
					</xfweb:field>
					<tr> 
						<td width="15%" nowrap> <div align="right">Im&oacute;vel&nbsp;</div></td>
						<td>&nbsp; 
							<iframe src="combo-imovel.jsp?ModId=<%=request.getParameter("ModId")%>" frameborder="0" width="100%" height="28" id="iframeImovel"></iframe>
						</td>
					</tr>
					<tr id="displayDadosImovel" style="display:none"> 
						<td colspan="2">
							<iframe src="form-imovel.jsp" frameborder="0" width="100%" height="352" id="iframeFormImovel" ></iframe>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
</div>
<!-- / DIV TAB - IDENTIFICACAO DO IMOVEL -->

</xfweb:form>

<script type="text/javascript" language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',<%=aba%>);
</script>
<script>
	<%="document.getElementById('iframeEstado').src='../Pais/combo-estado.jsp?fkPais="+pkPais+"&fkEstado="+estado+"';"%>
	<%="document.getElementById('iframeMunicipio').src='../Pais/combo-municipio.jsp?fkEstado="+estado+"&fkMunicipio="+municipio+"';"%>
</script>

</body>
</html>
</xfweb:template>
