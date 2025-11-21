<!--  html-->
<!-- body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" -->
<script language="JavaScript" >
	function changeLoginResponsavel(){
			var tipo = document.getElementById('responsavelEmpreendimento').value;
			if(tipo == '0'){
				
				//MOSTRA
				document.getElementById('trCpfResponsavel').style.display='block';
				document.getElementById('cpfResponsavel').required ='';
			
				//ESCONDE
				document.getElementById('trCnpjResponsavel').style.display='none';
				document.getElementById('cnpjResponsavel').value='';
				document.getElementById('cnpjResponsavel').required =null;
				
			} else if(tipo == '2') {
			
				//ESCONDE
				document.getElementById('trCpfResponsavel').style.display='none';
				document.getElementById('cpfResponsavel').value='';
				document.getElementById('cpfResponsavel').required =null;

				//MOSTRA
				document.getElementById('trCnpjResponsavel').style.display='block';
				document.getElementById('cnpjResponsavel').required ='';
				
			} else if(tipo == ''){
				//ESCONDE
				document.getElementById('trCpfResponsavel').style.display='none';
				document.getElementById('cpfResponsavel').value='';
				document.getElementById('cpfResponsavel').required =null;

				//ESCONDE
				document.getElementById('trCnpjResponsavel').style.display='none';
				document.getElementById('cnpjResponsavel').value='';
				document.getElementById('cnpjResponsavel').required =null;
			}
	}

	function limparFormulario() {
		changeLoginResponsavel();
		document.getElementById("pkPapel").value = "";
		document.getElementById("indicatorResponsavelEmpreendimento").innerHTML = "";
	}

	function preLoading() {
		document.getElementById('loading').style.visibility = 'visible';
	}

	function posLoading() {
		document.getElementById('loading').style.visibility = 'hidden';
		if(!hasError()) {
			document.getElementById("gridResponsavelEmpreendimento").src = "${pageContext.request.contextPath}/jsp/florestal/Empreendimento/ListaResponsavelEmpreendimento.jsp?${random}";
		}
	}

	function hasError() {
		var mensagemErro = document.getElementById("indicatorResponsavelEmpreendimento").innerHTML; 
		if(mensagemErro != "") {
			util.WindowInformation(mensagemErro);
			return true;
		} else {
			limparFormulario();
			return false;
		}
	}

</script>
<span id="indicatorResponsavelEmpreendimento" class="indicatorResponsavelEmpreendimento" style="display: none;"></span>
<!-- MENU -->
 <table id=toolbar cellspacing=0 style="height:20px">
	<tbody>
		<tr>
			<td>

			  <table cellspacing=0 style="height:20px">
			  <tr onselectstart="return false">
					<td>
					<table style="height:100%" border="0" cellpadding="0" cellspacing="0">
					<tr>
						<td class="toolBarButton" height="100%" title="Adicionar Responsável" id="tdNovoResponsavelEmpreendimento" align="left"><img align="absMiddle" src="/jsp/core/theme/Default/Icons/button_newpost.gif" id="btnInsertResonsavelEmpreendimento">&nbsp;Adicionar Responsável</td>
					</tr>
					</table>
					<script language="JavaScript">
						var tdNovoResponsavelEmpreendimento = document.getElementById("tdNovoResponsavelEmpreendimento"); 
						createButton(tdNovoResponsavelEmpreendimento); 
						tdNovoResponsavelEmpreendimento.setEnabled(true);
					</script>
					</td>
			  </tr>
			  </table>
			  
            </td>
            <td width="99%">&nbsp;<span id="loading" style="visibility: hidden;"><img src="${pageContext.request.contextPath}/jsp/core/imgs/loading.gif" width="15" height="15"></span></td>
         </tr>
   </tbody>
</table>
<!-- / MENU -->

<!-- TABs -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

				<xfweb:field name="pessoa.pkPessoaResponsavel" type="hidden" load="no" active="no">
					<xfweb:attribute name="id" value="pessoa.pkPessoaResponsavel"/>
				</xfweb:field>
	            
				<tr id="trTipoResponsavel"> 
	                <td width="16%" nowrap> <div align="right">Identificação Responsável:&nbsp;</div></td>
		            <td>&nbsp;
			            <xfweb:field name="tipoResponsavel" type="select-one" load="no" active="no"> 
				          	<xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
				            <xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="onchange" value="changeLoginResponsavel();"/>
				            <xfweb:attribute name="required" value="no"/>
				            <xfweb:attribute name="maxlength" value="20"/>
							<xfweb:attribute name="id" value="responsavelEmpreendimento"/>
				            <xfweb:attribute name="size" value="20"/>
                    		<xfweb:attribute name="optiontitle" value="Selecione o Tipo de Identificação"/>
 							<xfweb:attributes-options>
								<xfweb:option value="<%=String.valueOf(Pessoa.CPF) %>" text="CPF"/>
								<xfweb:option value="<%=String.valueOf(Pessoa.CNPJ) %>" text="CNPJ"/>
							</xfweb:attributes-options>
							
		                  </xfweb:field> 
					</td>
	            </tr>
                       
	            <tr id="trCpfResponsavel" <c:if test="${empty param.OId}"> style="display: none" </c:if> > 
				    <td width="16%" nowrap> <div align="right">CPF:&nbsp;</div></td>
					<td>&nbsp;
					<xfweb:field name="cpfResponsavel" type="text" load="no" active="no"> 
						<xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
						<xfweb:attribute name="mask" value="CPF_AJAX"/>
						<xfweb:attribute name="maxlength" value="100"/>
						<xfweb:attribute name="required" value="no"/>
						<xfweb:attribute name="size" value="70"/>
						<xfweb:attribute name="id" value="cpfResponsavel"/>
					</xfweb:field> 
	
                    <span id="indicator" class="indicator" style="display: none;"></span>
					<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax"
						source="cpfResponsavel"
						target="pessoa.pkPessoaResponsavel"
						parameters="cpf={cpfResponsavel},tipo={responsavelEmpreendimento}"
						className="autocomplete"
						indicator="indicator"
						minimumCharacters="14" />
					</td>
				</tr>

				<tr id="trCnpjResponsavel" 
					<c:if test="${empty param.OId}"> style="display: none"</c:if> >
	                <td width="16%" nowrap> <div align="right">CNPJ:&nbsp;</div></td>
					<td>&nbsp;
					<xfweb:field name="cnpjResponsavel" type="text" load="no" active="no"> 
						<xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
						<xfweb:attribute name="mask" value="CNPJ_AJAX"/>
						<xfweb:attribute name="maxlength" value="100"/>
						<xfweb:attribute name="required" value="no"/>
						<xfweb:attribute name="size" value="70"/>
						<xfweb:attribute name="id" value="cnpjResponsavel"/>
					</xfweb:field>
                    <span id="indicator" class="indicator" style="display: none;"></span>
					<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax"
						source="cnpjResponsavel"
						target="pessoa.pkPessoaResponsavel"
						parameters="cnpj={cnpjResponsavel},tipo={responsavelEmpreendimento}"
						className="autocomplete"
						indicator="indicator"
						minimumCharacters="17" /> 
 					</td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Papel&nbsp;</div></td>
				  <td>&nbsp; 		
					<xfweb:field name="pkPapel" type="select-one" load="no" active="no"> 
					  <xfweb:attribute name="optiontitle" value=""/>
					  <xfweb:attribute name="validationmsg" value="Informe o papel para o reponsavel."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="pkPapel"/>
					  <xfweb:attributes-model method="Papel.findAll" text="nome" value="pkPapel"/>
					</xfweb:field> 
				  </td>
				</tr>
			</table>
			 </td>
			</tr>
			
			<tr>
    			<td><iframe name="gridResponsavelEmpreendimento" id="gridResponsavelEmpreendimento" src="${pageContext.request.contextPath}/jsp/florestal/Empreendimento/ListaResponsavelEmpreendimento.jsp?${random}" style="width: 100%; height: 300px;" frameborder="0" marginheight="0" marginwidth="0" class="tabbox"></iframe></td>
   			</tr>
   			
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
	
</table>
<ajax:htmlContent baseUrl="${pageContext.request.contextPath}/inserirPessoaEmpreendimentoAjax" preFunction="preLoading" postFunction="posLoading" target="indicatorResponsavelEmpreendimento" parameters="tipo={responsavelEmpreendimento},pessoa.pkPessoaResponsavel={pessoa.pkPessoaResponsavel},pkPapel={pkPapel}" source="tdNovoResponsavelEmpreendimento" />
<!-- / TABs -->					
<script language="JavaScript">
	changeLoginResponsavel();
</script>
<!--  /body-->
<!-- /html-->
