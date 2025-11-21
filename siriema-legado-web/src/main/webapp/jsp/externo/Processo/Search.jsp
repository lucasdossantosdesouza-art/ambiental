<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="org.apache.commons.lang.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<xfweb:template>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<head>
	<title>  Localizar </title>
	<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="javascript">
	function showHide(tipoIdentificacao){
		var valor = tipoIdentificacao.value;
		if (valor=="cpf"){	
			document.all['displayCpf'].style.display = "block";
			document.all['displayPas'].style.display = "none";
			document.all['displayCnpj'].style.display= "none";
			document.all['displayId'].style.display  = "none";
			document.all['displayRequerente'].style.display = "block";
		}else if (valor=="passaporte"){
			document.all['displayCpf'].style.display = "none";
			document.all['displayPas'].style.display = "block";
			document.all['displayCnpj'].style.display= "none";
			document.all['displayId'].style.display  = "none";
			document.all['displayRequerente'].style.display = "block";
		}else if (valor=="cnpj"){
			document.all['displayCpf'].style.display = "none";
			document.all['displayPas'].style.display = "none";
			document.all['displayCnpj'].style.display= "block";
			document.all['displayId'].style.display  = "none";
			document.all['displayRequerente'].style.display = "block";
		}else if (valor=="identificacaoEstrangeira"){
			document.all['displayCpf'].style.display = "none";
			document.all['displayPas'].style.display = "none";
			document.all['displayCnpj'].style.display= "none";
			document.all['displayId'].style.display  = "block";
			document.all['displayRequerente'].style.display = "block";
		}else{
			document.all['displayCpf'].style.display = "none";
			document.all['displayPas'].style.display = "none";
			document.all['displayCnpj'].style.display= "none";
			document.all['displayId'].style.display  = "none";
			document.all['displayRequerente'].style.display = "none";
		}
	}
</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form facade="FacadePreListProcesso" destiny="externo/Processo/Default.jsp" model="PessoaProcesso" >
<input type="hidden" name="title" value="<%=request.getParameter("title")%>">
<input type="hidden" name="ModId" value="<%=request.getParameter("ModId")%>">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Localizar"/>
						<xfweb:attribute name="description" value="Localizar"/>			
						<xfweb:attribute name="icon"  value="icon_search.svg"/>
					  </xfweb:xfaces>
		  			</td>
		  			<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnCancel"/>
						<xfweb:attribute name="caption" value="Cancelar"/>
						<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
						<xfweb:attribute name="action" value="history.back()"/>			
						<xfweb:attribute name="icon"  value="icon_close.svg"/>
					  </xfweb:xfaces>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->
<!-- TÍTULO SUB MÓDULO -->

<!-- /TÍTULO MÓDULO -->
<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td width="4%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/ModIcons/icon_so_search.svg" width="32" height="32" hspace="5"> </td>
          <td width="96%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span class="titleSubModule">Localizar Processo Ambiental</span><br>
            Informe Um ou Mais Campos para Localizar o Processo Desejado.<br></td>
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
<div id="tabDados"> 
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">		
					<tr id="identificacao" style="display:none"> 
                      <td width="14%" nowrap> <div align="right">Tipo Identificação do Requerente</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="tipoIdentificacao" type="select-one" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Tipo da Identificação."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="onchange" value="showHide(this)"/>
						  <xfweb:attribute name="id" value="tipoIdentificacao"/>
						  <xfweb:attribute name="optiontitle" value="Selecione um tipo..."/>
                          <xfweb:attributes-options>
							  <xfweb:option text="CPF" value="cpf"/>
							  <xfweb:option text="CNPJ" value="cnpj"/>
							  <xfweb:option text="PASSAPORTE" value="passaporte"/>
							  <xfweb:option text="IDENTIFICAÇÃO ESTRANGEIRA" value="identificacaoEstrangeira"/>
                          </xfweb:attributes-options>
                        </xfweb:field> 
					  </td>
                    </tr>
					<tr  id="displayCpf" style="display:none;"> 
							<td width="16%" nowrap><div align="right">CPF</div></td>
							<td>&nbsp;                  		
								<xfweb:field name="cpf" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Favor informar o CPF."/>
									<xfweb:attribute name="mask" value="CPF"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="14"/>
									<xfweb:attribute name="value" value="${param.cpf}"/>
									<xfweb:attribute name="size" value="14"/>
								</xfweb:field> 
							</td>
                    </tr>
					<tr  id="displayPas" style="display:none;"> 
							<td width="16%" nowrap><div align="right">Passaporte</div></td>
							<td>&nbsp;                  		
								<xfweb:field name="passaporte" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Favor informar o Passaporte."/>
									<xfweb:attribute name="mask" value="TEXT"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="14"/>
									<xfweb:attribute name="value" value="${param.passaporte}"/>
									<xfweb:attribute name="size" value="14"/>
								</xfweb:field> 
							</td>
                    </tr>
                    <tr  id="displayCnpj" style="display:none;"> 
							<td width="16%" nowrap><div align="right">CNPJ</div></td>
							<td>&nbsp;                  		
								<xfweb:field name="cnpj" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Favor informar o CNPJ."/>
									<xfweb:attribute name="mask" value="CNPJ"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="18"/>
									<xfweb:attribute name="value" value="${param.cnpj}"/>
									<xfweb:attribute name="size" value="18"/>
								</xfweb:field> 
							</td>
	                    </tr>
						<tr id="displayId" style="display:none;"> 
									<td width="16%" nowrap><div align="right">Identificação Estrangeira</div></td>
									<td>&nbsp;                  		
										<xfweb:field name="identificacaoEstrangeira" type="text" active="no"> 
											<xfweb:attribute name="validationmsg" value="Favor informar a Identificação Estrangeira."/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="maxlength" value="20"/>
											<xfweb:attribute name="value" value="${param.identificacaoEstrangeira}"/>
											<xfweb:attribute name="size" value="20"/>
										</xfweb:field> 
									</td>
		                    </tr>
							<tr  id="displayRequerente" style="display:none;"> 
							  <td width="14%" nowrap> <div align="right">Requerente</div></td>
		                      <td>&nbsp; 
							  	<xfweb:field name="requerente" type="text" active="no"> 
		                          <xfweb:attribute name="validationmsg" value="Informe o nome do Requerente."/>
		                          <xfweb:attribute name="mask" value="TEXT"/>
		                          <xfweb:attribute name="required" value="no"/>
		                          <xfweb:attribute name="maxlength" value="80"/>
		  						  <xfweb:attribute name="value" value="${param.requerente}"/>
		                          <xfweb:attribute name="size" value="40"/>                          
							  	  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
		                        </xfweb:field> 
							  </td>
		                    </tr>

							<tr> 
								<td width="16%" nowrap><div align="right">Papel no Processo</div></td>
								<td>&nbsp;                  		
								  <xfweb:field name="papel" type="select-one" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o campo [Papel]."/>
									<xfweb:attribute name="mask" value="SELECTED"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="style" value="width: 383px"/>
									<xfweb:attribute name="id" value="papel"/>
		  						    <xfweb:attribute name="value" value="${param.papel}"/>
									<xfweb:attribute name="optiontitle" value=""/>
									<xfweb:attributes-model value="pkPapel" text="nome" method="Papel.findAll"/>
								  </xfweb:field>
								</td>
							</tr>

							<tr> 
								<td width="16%" nowrap><div align="right">N&uacute;mero do Processo</div></td>
								<td>&nbsp;                  		
									<xfweb:field name="numero" type="text" active="no"> 
										<xfweb:attribute name="validationmsg" value="Favor informar o Número do Processo."/>
										<xfweb:attribute name="mask" value="TEXT"/>
										<xfweb:attribute name="required" value="no"/>
										<xfweb:attribute name="maxlength" value="20"/>
										<xfweb:attribute name="value" value="${param.numero}"/>
										<xfweb:attribute name="size" value="20"/>
									</xfweb:field> 
									</td>
								</tr>
								<tr> 
									<td width="16%" nowrap> <div align="right">Tipo de Empreendimento&nbsp;</div></td>
									<td>&nbsp;
										<xfweb:field name="tipoEmpreendimento" type="select-one" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe o Tipo de Empreendimento."/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="style" value="width: 625px"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="id" value="tipoEmpreendimento"/>
											<xfweb:attribute name="optiontitle" value="Selecione um tipo de empreendimento"/>
											<xfweb:attributes-model value="pkTipoEmpreendimento" text="nome" method="TipoEmpreendimento.findAll"/>
										</xfweb:field>
									</td>
								</tr>
								<tr> 
									<td width="16%" nowrap> <div align="right"> Tipo Processo:&nbsp;</div></td>
									<td>&nbsp;
										 <xfweb:field name="tipoProcesso" type="select-one" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe o campo [Tipo Processo]."/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="id" value="tipoProcesso"/>
											<xfweb:attribute name="optiontitle" value="Selecione um tipo de empreendimento..."/>
											<xfweb:attributes-list value="pkTipoProcesso" text="nome" items="${requestScope.tiposProcesso}"/>
										</xfweb:field>														
										<span id="progressMsg" style="display:none;">
											<img alt="Indicator" src="${pageContext.request.contextPath}/jsp/commons/ajax/indicator.gif" /> Carregando...
										</span>
										<ajax:select 
										  source="tipoEmpreendimento" 
										  target="tipoProcesso"
										  baseUrl="${pageContext.request.contextPath}/tipoProcessoAjax"
										  parameters="tipoEmpreendimento={tipoEmpreendimento},tipo={requerente}"
										  preFunction="initProgress"
										  postFunction="postFunction"
										  errorFunction="reportError"
										  var="ajaxTipoEmpreendimento"
										  />
									</td>
								</tr>
								<tr> 
				                      <td width="14%" nowrap> <div align="right">Etapa</div></td>
				                      <td>&nbsp; 
								  	    <xfweb:field name="etapa" type="select-one" active="no"> 
				                          <xfweb:attribute name="validationmsg" value="Informe o tipo de processo que deseja buscar."/>
				                          <xfweb:attribute name="mask" value="SELECTED"/>
				                          <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="id" value="etapa"/>
										  <xfweb:attribute name="optiontitle" value="Selecione um tipo de processo..."/>
				                        </xfweb:field> 
										<span id="progressMsg" style="display:none;">
											<img alt="Indicator" src="${pageContext.request.contextPath}/jsp/commons/ajax/indicator.gif" /> Carregando...
										</span>
										<ajax:select
										  source="tipoProcesso" 
										  target="etapa"
										  baseUrl="${pageContext.request.contextPath}/etapaAjax"
										  parameters="tipoEmpreendimento={tipoEmpreendimento},tipoProcesso={tipoProcesso}"
										  preFunction="initProgress"
										  postFunction="postFunction"
										  errorFunction="reportError"
										  var="ajaxEtapa"
										  />
									  </td>
			                    </tr>
								<tr> 
									<td width="16%" nowrap> <div align="right">Centro de Informação&nbsp;</div></td>
									<td>&nbsp;
										<xfweb:field name="centroInformacao" type="select-one" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe o Centro de Informação."/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="id" value="centroInformacao"/>
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attributes-model value="pkCentroInformacao" text="nome" method="CentroInformacao.findAll"/>
										</xfweb:field>
									</td>
								</tr>
								<tr> 
									<td width="16%" nowrap> <div align="right">Responsável Atual&nbsp;</div></td>
									<td>&nbsp;
										<xfweb:field name="tecnico" type="select-one" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe o Técnico Responsável Atual."/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="id" value="tecnico"/>
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attributes-model value="pkPessoa" text="nome" method="PessoaFisica.findAllTecnico"/>
										</xfweb:field>
									</td>
								</tr>
								<tr>
			                      <td width="14%" nowrap><div align="right">N&uacute;mero SPI</div></td>
			                      <td>&nbsp; 
								  	<xfweb:field name="spi" type="text" active="no"> 
			                          <xfweb:attribute name="validationmsg" value="Informe o numero do SPI."/>
			                          <xfweb:attribute name="mask" value="TEXT"/>
			                          <xfweb:attribute name="required" value="no"/>
			                          <xfweb:attribute name="maxlength" value="80"/>
			 						  <xfweb:attribute name="value" value="${param.spi}"/>
			                          <xfweb:attribute name="size" value="40"/>                          
								  	  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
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
<input style="width:0px;height:0px;position:absolute; left:-10px; top:-10px;" name="tmpSubmitOculto" value="" align="left" type="submit">
</xfweb:form>
</body>
</html>

<script>
if (document.getElementById('tipoIdentificacao').options[document.getElementById('tipoIdentificacao').options.selectedIndex]!=0){
	if (document.getElementById('tipoIdentificacao').options[document.getElementById('tipoIdentificacao').options.selectedIndex].value=="cpf"){
		document.all['displayCpf'].style.display = "block";	
		document.all['displayRequerente'].style.display = "block";	
	}else if (document.getElementById('tipoIdentificacao').options[document.getElementById('tipoIdentificacao').options.selectedIndex].value=="passaporte"){
		document.all['displayPas'].style.display = "block";	
		document.all['displayRequerente'].style.display = "block";	
	}else if (document.getElementById('tipoIdentificacao').options[document.getElementById('tipoIdentificacao').options.selectedIndex].value=="cnpj"){
		document.all['displayCnpj'].style.display = "block";	
		document.all['displayRequerente'].style.display = "block";	
	}else if (document.getElementById('tipoIdentificacao').options[document.getElementById('tipoIdentificacao').options.selectedIndex].value=="identificacaoEstrangeira"){
		document.all['displayId'].style.display = "block";	
		document.all['displayRequerente'].style.display = "block";	
	}
}
</script>

</xfweb:template>