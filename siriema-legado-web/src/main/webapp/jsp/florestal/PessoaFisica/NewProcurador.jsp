<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar  " %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#1012" action="INSERTPESSOAFISICA" notification="yes">
<head>
	<title>Nova Pessoa Fisica</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script>
function checaCPF(CPF) 
{	var CPF=null;
	var valido = true;
 	if ((document.getElementById('cpf').value!=null) && (document.getElementById('cpf').value!='')) {
		CPF = document.getElementById('cpf').value;
		CPF = CPF.replace(".", ""); 
		CPF = CPF.replace(".", ""); 
		CPF = CPF.replace("/", ""); 
		CPF = CPF.replace("-", "");
		if (CPF.length != 11 || CPF == "00000000000" || CPF == "11111111111" ||
			CPF == "22222222222" ||	CPF == "33333333333" || CPF == "44444444444" ||
			CPF == "55555555555" || CPF == "66666666666" || CPF == "77777777777" ||
			CPF == "88888888888" || CPF == "99999999999"){
			util.WindowExclamation("CPF Inválido.");
			valido = false;			
		}else{
			soma = 0;
			for (i=0; i < 9; i ++)
				soma += parseInt(CPF.charAt(i)) * (10 - i);
			resto = 11 - (soma % 11);
			if (resto == 10 || resto == 11){
				resto = 0;
			}	
			if (resto != parseInt(CPF.charAt(9))){
				util.WindowExclamation("CPF Inválido.");
				valido = false;
			}else{
				soma = 0;	
				for (i = 0; i < 10; i ++)
					soma += parseInt(CPF.charAt(i)) * (11 - i);
				resto = 11 - (soma % 11);
				if (resto == 10 || resto == 11)
					resto = 0;
				if (resto != parseInt(CPF.charAt(10))){
					util.WindowExclamation("CPF Inválido.");
					valido = false;
				}	
			}
		}
	}
    document.getElementById('pais').active = 'no';
	document.getElementById('estado').active = 'no';

	if (valido!=false){
			xFWeb.formSubmit('FacadeInsertPessoaFisica');
	}
 }
 function changePais(){
	document.getElementById('estado').options.selectedIndex = 0;
	document.getElementById('municipio').options.selectedIndex = 0;
	window.location.href = 'NewProcurador.jsp?aba=2'+getQueryString();
 }
 function changeEstado(){
	 var fkEstado= document.getElementById('estado').options[document.getElementById('estado').options.selectedIndex].value;
	document.getElementById('municipio').options.selectedIndex = 0;
	window.location.href = 'NewProcurador.jsp?aba=2'+getQueryString();
 }

 // CRIA UMA QUERY STRING COM TODO OS INPUTS DO FORM
function getQueryString(){
	var campos = document.getElementsByTagName('input');
	var selects = document.getElementsByTagName('select');
	var queryString = '';
	for(var i=0; i<campos.length; i++){
		if(campos[i].name.toLowerCase().substring(campos[i].name.length-3,campos[i].name.length)=='_on'){
		  queryString = queryString + '&' 
		  + campos[i].name.substring(0,campos[i].name.length-3) 
		  + '=' 
		  + campos[i].value;
		}
	}
	for(var i=0; i<selects.length; i++){
		if(selects[i].name.toLowerCase().substring(selects[i].name.length-3,selects[i].name.length)=='_on'){
			queryString = queryString + '&' + selects[i].name.substring(0,selects[i].name.length-3) + '=' + selects[i].options[selects[i].selectedIndex].value;
		}
	}
//	queryString = queryString + '&SearchObjectProcurador='+document.getElementById('SearchObjectProcurador').value;
	return queryString;
}
</script>

<%
	String aba = "1";
	if (request.getParameter("aba") != null && !request.getParameter("aba").equalsIgnoreCase("")) { 
		aba = request.getParameter("aba");
	}
	if (request.getParameter("fkPais") != null && !request.getParameter("fkPais").equalsIgnoreCase("")) { %>


<xfweb:method name="itemsEstado" method="Estado.findAll" sort="nome" pagesize="20">
	<xfweb:filter name="fkPais" value="REQUEST.fkPais" criteria="=="/>		
</xfweb:method>
  <% if (request.getParameter("fkEstado") != null && !request.getParameter("fkEstado").equalsIgnoreCase("")) { %>
<xfweb:method name="itemsMunicipio" method="Municipio.findAll" sort="nome" pagesize="20">
	<xfweb:filter name="fkEstado" value="REQUEST.fkEstado" criteria="=="/>		
</xfweb:method>
<%}}%>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="PessoaFisica" facade="FacadeInsertPessoaFisica" destiny="florestal/PessoaFisica/SearchObjectList.jsp?title=Localizar Pessoa" >

<xfweb:field name="status" type="hidden">
  <xfweb:attribute name="value" value="1"/> 
</xfweb:field>

<xfweb:field name="tipo" type="hidden">
  <xfweb:attribute name="value" value="0"/> 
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
						<xfweb:attribute name="action" value="checaCPF()"/>	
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
            <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Dados Pessoais </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
			<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center"> Endere&ccedil;o </td> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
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

<!-- DIV TAB -->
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
                      <td width="16%" nowrap> <div align="right">Nome&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="nome" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o nome da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="30"/>
                          <xfweb:attribute name="size" value="30"/>
 						  <xfweb:attribute name="value" value="REQUEST.nome" />
  						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 

					  </td>
                    </tr>


                    <tr> 
                      <td width="16%" nowrap> <div align="right">CPF&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="cpf" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
                          <xfweb:attribute name="mask" value="CPF"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="id" value="cpf"/>
  						  <xfweb:attribute name="value" value="REQUEST.cpf" />
                        </xfweb:field> 

					  </td>
                    </tr>


                    <tr> 
                      <td width="16%" nowrap> <div align="right">RG&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="rg" type="text" > 
                          <xfweb:attribute name="validationmsg" value="Informe o RG da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="size" value="14"/>
  						  <xfweb:attribute name="value" value="REQUEST.rg" />
                        </xfweb:field> 

					  </td>
                    </tr>


                    <tr> 
                      <td width="16%" nowrap> <div align="right">Profiss&atilde;o&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="profissao" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a profissão da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="30"/>
                          <xfweb:attribute name="size" value="30"/>
 						  <xfweb:attribute name="value" value="REQUEST.profissao" />
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 

					  </td>
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">Estado Civil&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="estadoCivil" type="select-one"> 
						  <xfweb:attribute name="optiontitle" value=""/>
                          <xfweb:attribute name="validationmsg" value="Informe o estado civil da pessoa"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attributes-options>	
							<xfweb:option value="0" text="SOLTEIRO"/>
							<xfweb:option value="1" text="CASADO"/>
							<xfweb:option value="2" text="SEPARADO"/>
							<xfweb:option value="3" text="DIVORCIADO"/>
							<xfweb:option value="4" text="VIÚVO"/>
							<xfweb:option value="5" text="UNIÃO ESTÁVEL"/>
						  </xfweb:attributes-options>
						  <xfweb:attribute name="value" value="REQUEST.estadoCivil" />
                        </xfweb:field> 
					  </td>
                    </tr>


                    <tr> 
                      <td width="16%" nowrap> <div align="right">Data Nascimento&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="dataNascimento" type="date"> 
                          <xfweb:attribute name="validationmsg" value="Informe a data de nascimento da pessoa"/>
                          <xfweb:attribute name="mask" value="DATE"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
  						  <xfweb:attribute name="value" value="REQUEST.dataNascimento" />
                        </xfweb:field> 

					  </td>
                    </tr>


                    <tr> 
                      <td width="16%" nowrap> <div align="right">CRC Contador&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="crcContador" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o CRC Contador"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="value" value="REQUEST.srsContador" />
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
                      <td width="16%" nowrap> <div align="right">Telefone&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="telefone" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o telefone da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="value" value="REQUEST.telefone" />
                        </xfweb:field> 

					  </td>
                    </tr>


                    <tr> 
                      <td width="16%" nowrap> <div align="right">Telefone Alternativo&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="telefoneAlternativo1" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o telefone alternativo da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="value" value="REQUEST.telefoneAlternativo1" />
                        </xfweb:field> 

					  </td>
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">Telefone Alternativo 2&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="telefoneAlternativo2" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o telefone alternativo 2 da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="value" value="REQUEST.telefoneAlternativo2" />
                        </xfweb:field> 

					  </td>
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">E-mail&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="email" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o e-mail da pessoa"/>
                          <xfweb:attribute name="mask" value="EMAIL"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="50"/>
                          <xfweb:attribute name="size" value="30"/>
						  <xfweb:attribute name="value" value="REQUEST.email" />
                        </xfweb:field> 

					  </td>
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">E-mail Alternativo&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="emailAlternativo" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o e-mail alternativo da pessoa"/>
                          <xfweb:attribute name="mask" value="EMAIL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="50"/>
                          <xfweb:attribute name="size" value="30"/>
						  <xfweb:attribute name="value" value="REQUEST.emailAlternativo" />
                        </xfweb:field> 

					  </td>
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">Fax&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="fax" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o fax da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="value" value="REQUEST.fax" />
                        </xfweb:field> 

					  </td>
                    </tr>

					<tr> 
                      <td width="16%" nowrap> <div align="right">Fax Alternativo&nbsp;</div></td>
                      <td>&nbsp; 

				  	    <xfweb:field name="faxAlternativo" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o fax alternativo da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="value" value="REQUEST.faxAlternativo" />
                        </xfweb:field> 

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
<!-- / DIV TAB -->

<!-- DIV TAB -->
<div id="tabDados_2" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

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
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">Nome Logradouro&nbsp;</div></td>
                      <td>&nbsp; 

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
                      <td>&nbsp; 

				  	    <xfweb:field name="complemento" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o complemento do endereço"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="30"/>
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
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">País&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="fkPais" type="select-one" active="yes" > 
                          <xfweb:attribute name="optiontitle" value=""/>
                          <xfweb:attribute name="validationmsg" value="Informe o país"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
  						  <xfweb:attribute name="id" value="pais"/>
  						  <xfweb:attribute name="value" value="REQUEST.fkPais" />
						  <xfweb:attribute name="onchange" value="changePais();"/>
                          <xfweb:attributes-model method="Pais.findAll" text="nome" value="pkPais"/>
                        </xfweb:field>
					  </td>
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">Estado&nbsp;</div></td>
                      <td>&nbsp; 

						<% if (request.getParameter("fkPais") != null && !request.getParameter("fkPais").equalsIgnoreCase("")) { %>           						
							<xfweb:field name="fkEstado" type="select-one" active="yes" > 
							  <xfweb:attribute name="optiontitle" value=""/>
							  <xfweb:attribute name="validationmsg" value="Informe o estado"/>
							  <xfweb:attribute name="mask" value="SELECTED"/>
							  <xfweb:attribute name="required" value="yes"/>
							  <xfweb:attribute name="id" value="estado"/>
							  <xfweb:attribute name="value" value="REQUEST.fkEstado" />
							  <xfweb:attribute name="onchange" value="changeEstado();"/>
							  <xfweb:attributes-method method="itemsEstado" text="nome" value="pkEstado"/>
							</xfweb:field>
						<%}else{%>
							<xfweb:field name="fkEstado" type="select-one"> 
							  <xfweb:attribute name="optiontitle" value="Selecione um País ..."/>
							  <xfweb:attribute name="validationmsg" value="Informe o estado"/>
							  <xfweb:attribute name="mask" value="SELECTED"/>
							  <xfweb:attribute name="required" value="yes"/>
							  <xfweb:attribute name="id" value="estado"/>
							</xfweb:field>
						<%}%>             		
				  	    
					  </td>
                    </tr>


					<tr> 
                      <td width="16%" nowrap> <div align="right">Município&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
						<% if (request.getParameter("fkEstado") != null && !request.getParameter("fkEstado").equalsIgnoreCase("")) { %>           						
							<xfweb:field name="fkMunicipio" type="select-one"> 
							  <xfweb:attribute name="optiontitle" value=""/>
							  <xfweb:attribute name="validationmsg" value="Informe o municipio"/>
							  <xfweb:attribute name="mask" value="SELECTED"/>
							  <xfweb:attribute name="required" value="yes"/>
							  <xfweb:attribute name="id" value="municipio"/>
							  <xfweb:attribute name="value" value="REQUEST.fkMunicipio" />
							  <xfweb:attributes-method method="itemsMunicipio" text="nome" value="pkMunicipio"/>
							</xfweb:field>
						<%}else{%>
							<xfweb:field name="fkMunicipio" type="select-one"> 
							  <xfweb:attribute name="optiontitle" value="Selecione um Estado ..."/>
							  <xfweb:attribute name="validationmsg" value="Informe o municipio"/>
							  <xfweb:attribute name="mask" value="SELECTED"/>
							  <xfweb:attribute name="required" value="yes"/>
							  <xfweb:attribute name="id" value="municipio"/>
							</xfweb:field>
						<%}%>    
					  </td>
                    </tr>






					<tr> 
                      <td width="16%" nowrap> <div align="right">CEP&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="cep" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o CEP"/>
                          <xfweb:attribute name="mask" value="CEP"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="9"/>
                          <xfweb:attribute name="size" value="10"/>
						  <xfweb:attribute name="value" value="REQUEST.cep" />
                        </xfweb:field>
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
<!-- / DIV TAB -->

</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',<%=aba%>);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:security>
</xfweb:template>
