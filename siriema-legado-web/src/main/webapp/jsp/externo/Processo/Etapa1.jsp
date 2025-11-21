<html>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*,br.com.nexen.florestal.util.SessionCollectionUtil" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<xfweb:template>
<xfweb:method name="tiposEmpreendimento" method="TipoEmpreendimento.findAll" pagesize="99999" sort="nome" ></xfweb:method>
<% new SessionCollectionUtil(session).cleanAll(); %>
<head>
	<title>Novo Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }
	 .divTipoEmpreendimento{
		 border-style: groove; 
		 border-width:thin; 
		 width: 100%; 
		 background-color:#E0ECF8; 
		 margin-right:2px;
		 margin-left:5px;
		 margin-top:5px;
		 margin-bottom:5px;  
		 padding-left:5px; 
		 padding-right:5px;
	 }
	 .divWarnning{
			background-color: #D9EDF7;
			border-color: #A8DAF2;
			color: #3A87AD;
			padding: 18px 12px;
			margin: 4px 0;
			font-weight: bold;
			border: 1px solid;
	 }
	</style> 
	<%@ include file="../../core/theme/Default/themeINI.jsp" %>
	<xfweb:xfaces name="template.head"/>
	<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
	<script language="JavaScript" src="${pageContext.request.contextPath}/jsp/externo/Processo/js/Processo.js" ></script>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<script type="text/javascript">
    /*
     * USER DEFINED FUNCTIONS
     */

    window.initProgress = function() {
        Element.show('progressMsg');
    };

    window.resetProgress = function(request) {
        Effect.Fade('progressMsg');
    };

    window.reportError = function() {
        $('errorMsg').innerHTML = "AjaxTag busted!";
        Element.show('errorMsg');
        setTimeout("Effect.DropOut('errorMsg')", 2500);
    };

	function TipoEmpreendimento(){
		var pk;
		var text;
	}
	var tiposEmpreendimento = new Array();
	

	<c:forEach items="${methodResults.tiposEmpreendimento.page.items}" var="tipoEmpreendimento" varStatus="status">
	tiposEmpreendimento[${status.count - 1 }] = new TipoEmpreendimento();
	tiposEmpreendimento[${status.count - 1 }].text = "${tipoEmpreendimento.nome }";
	tiposEmpreendimento[${status.count - 1 }].pk = "${tipoEmpreendimento.pkTipoEmpreendimento }";		
	</c:forEach>

	function changeTipoEmpreendimento(){
		var pk = document.getElementById('tipoEmpreendimento').options[document.getElementById('tipoEmpreendimento').selectedIndex].value;
		for(var i=0; i < tiposEmpreendimento.length ; i++){
			if(tiposEmpreendimento[i].pk == pk){
				document.getElementById('divTipoEmpreendimento').innerHTML=tiposEmpreendimento[i].text;
				break;
			}
		}
	}
</script>
<xfweb:form model="Processo" facade="FacadeProcessoEtapa1" destiny="externo/Processo/Etapa2.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Próximo"/>
						<xfweb:attribute name="description" value="Próxima Etapa"/>			
						<xfweb:attribute name="icon" value="button_forward.gif"/>						
					  </xfweb:xfaces>
		  			</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->
	<table id="panelWarnEmpreendimento" style="width: 100%;">
		<tbody>
			<tr>
				<td style="padding:0;" colspan="2">
					<div class="divWarnning">
						Informe um empreendimento que possua um CAR ou um Imóvel vinculado.
					</div>
				</td>
			</tr>
		</tbody>
	</table>

<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr> 
				<td align="left" nowrap > 
					<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
						<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
							<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"/></td>
							<td width="91%" align="center">1ª Etapa</td>
							<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"/></td>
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
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
							<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
								
								<xfweb:field name="pessoa.pkPessoa" type="hidden">
									<xfweb:attribute name="id" value="pessoa.pkPessoa"/>
								</xfweb:field>
								
								<tr id="trRequerente"> 
	                          		<td width="16%" nowrap> <div align="right">Requerente:&nbsp;</div></td>
		                          	<td>&nbsp;
			                        	<xfweb:field name="tipoRequerente" type="select-one"> 
				                        	<xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
				                            <xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="onchange" value="changeLogin();"/>
				                            <xfweb:attribute name="required" value="yes"/>
				                            <xfweb:attribute name="maxlength" value="20"/>
											<xfweb:attribute name="id" value="requerente"/>
				                            <xfweb:attribute name="size" value="20"/>
                    						<xfweb:attribute name="optiontitle" value="Selecione o Tipo de Identificação"/>
 											<xfweb:attributes-options>
												<xfweb:option value="0" text="CPF"/>
												<xfweb:option value="2" text="CNPJ"/>
											 </xfweb:attributes-options>
		                            	</xfweb:field> 
							  		</td>
	                        	</tr>
                        	
	                        	<tr id="trCpf"> 
		                          	<td width="16%" nowrap> <div align="right">CPF:&nbsp;</div></td>
								  	<td>&nbsp;
									  	<xfweb:field name="cpf" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
										  	<xfweb:attribute name="mask" value="CPF_AJAX"/>
										  	<xfweb:attribute name="maxlength" value="80"/>
										  	<xfweb:attribute name="required" value="no"/>
										  	<xfweb:attribute name="size" value="70"/>
										  	<xfweb:attribute name="id" value="cpf"/>
										</xfweb:field> 
										<span id="indicator" class="indicator" style="display: none;"></span>
									  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax"
										  source="cpf"
										  target="pessoa.pkPessoa"
										  parameters="cpf={cpf},tipo={requerente}"
										  className="autocomplete"
										  indicator="indicator"
										  minimumCharacters="14" />
								  	</td>
								</tr>
							
								<tr id="trPassaporte"> 
		                        	<td width="16%" nowrap> <div align="right">Passaporte:&nbsp;</div></td>
								  	<td>&nbsp;
								  		<xfweb:field name="passaporte" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o número do passaporte da pessoa"/>
										  	<xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
										  	<xfweb:attribute name="maxlength" value="130"/>
										  	<xfweb:attribute name="size" value="70"/>
										  	<xfweb:attribute name="required" value="no"/>
										  	<xfweb:attribute name="id" value="passaporte"/>
										  	<xfweb:attribute name="value" value="REQUEST.passaporte" />
										  	<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
										<span id="indicator" class="indicator" style="display: none;"></span>
						  				<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax"
									  		source="passaporte"
									 		target="pessoa.pkPessoa"
									 		parameters="passaporte={passaporte},tipo={requerente}"
									  		className="autocomplete"
									  		indicator="indicator"
									 		minimumCharacters="6" />
									</td>
								</tr>
								
								<tr id="trCnpj"> 
		                        	<td width="16%" nowrap> <div align="right">CNPJ:&nbsp;</div></td>
								  	<td>&nbsp;
								  		<xfweb:field name="cnpj" type="text"> 
											<xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
											<xfweb:attribute name="mask" value="CNPJ_AJAX"/>
									 		<xfweb:attribute name="maxlength" value="130"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="size" value="70"/>
											<xfweb:attribute name="id" value="cnpj"/>
										</xfweb:field>
										<span id="indicator" class="indicator" style="display: none;"></span>
									  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax"
										  source="cnpj"
										  target="pessoa.pkPessoa"
										  parameters="cnpj={cnpj},tipo={requerente}"
										  className="autocomplete"
										  indicator="indicator"
										  minimumCharacters="17" /> 
								  	</td>
								</tr>
							
								<tr id="trTipoIdentificacaoEstrangeira" style="display:none"> 
	                          		<td width="16%" nowrap> <div align="right">Tipo da Id. Estrangeira:&nbsp; </div></td>
							  		<td>&nbsp;
										<xfweb:field name="tipoIdentificacaoEstrangeira" type="text"> 
								  			<xfweb:attribute name="validationmsg" value="Informe o tipo da identificação estrangeira da empresa associada ao imóvel"/>
								 	 		<xfweb:attribute name="mask" value="TEXT"/>
								  			<xfweb:attribute name="required" value="no"/>
								  			<xfweb:attribute name="maxlength" value="130"/>
								  			<xfweb:attribute name="size" value="70"/>
								  			<xfweb:attribute name="id" value="tipoIdentificacaoEstrangeira"/>
								  			<xfweb:attribute name="value" value="REQUEST.tipoIdentificacaoEstrangeira" />
								  			<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
							  		</td>
								</tr>

		                        <tr id="trIdentificacaoEstrangeira"> 
		                        	<td width="16%" nowrap> <div align="right">Identifica&ccedil;&atilde;o Estrangeira:&nbsp; </div></td>
								  	<td>&nbsp;
										<xfweb:field name="identificacaoEstrangeira" type="text"> 
									  		<xfweb:attribute name="validationmsg" value="Informe a identificação estrangeira da empresa associada ao imóvel"/>
									  		<xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
									  		<xfweb:attribute name="required" value="no"/>
									  		<xfweb:attribute name="maxlength" value="100"/>
									  		<xfweb:attribute name="size" value="70"/>
									  		<xfweb:attribute name="id" value="identificacaoEstrangeira"/>
									  		<xfweb:attribute name="value" value="REQUEST.identificacaoEstrangeira" />
									  		<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
										<span id="indicator" class="indicator" style="display: none;"></span>
									  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax"
										  source="identificacaoEstrangeira"
										  target="pessoa.pkPessoa"
										  parameters="identificacaoEstrangeira={identificacaoEstrangeira},tipoIdentificacaoEstrangeira={tipoIdentificacaoEstrangeira},tipo={requerente}"
										  className="autocomplete"
										  indicator="indicator"
										  minimumCharacters="5" /> 
								  	</td>
								</tr>
								
								<tr> 
									<td width="16%" nowrap> <div align="right">Tipo de Empreendimento:&nbsp;</div></td>
									<td>&nbsp;
										<xfweb:field name="tipoEmpreendimento.pkTipoEmpreendimento" type="select-one"> 
											<xfweb:attribute name="validationmsg" value="Informe o campo [Tipo de empreendimento]."/>
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="id" value="tipoEmpreendimento"/>
											<xfweb:attribute name="size" value="3"/>
											<xfweb:attribute name="style" value="width: 500px; overflow: scroll;"/>
											<xfweb:attributes-model value="pkTipoEmpreendimento" text="nome" method="TipoEmpreendimento.findAllWithBlocoDetalhamento"/>
										</xfweb:field>
									</td>
								</tr>
								<tr>  
									<td width="16%" nowrap>&nbsp;</td>
									<td width="84%" >
									<div class="divTipoEmpreendimento" align="left" id="divTipoEmpreendimento" ></div></td>
								</tr>
								<tr> 
									<td width="16%" nowrap> <div align="right"> Tipo Processo:&nbsp;</div></td>
									<td>&nbsp;
										 <xfweb:field name="tipoProcesso.pkTipoProcesso" type="select-one"> 
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="validationmsg" value="Informe o campo [Tipo Processo]."/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="id" value="tipoProcesso"/>
											<xfweb:attribute name="style" value="width: 500px"/>
											<xfweb:attributes-list value="pkTipoProcesso" text="nome" items="${requestScope.tiposProcesso}"/>
										</xfweb:field>														
										<ajax:select 
										  source="tipoEmpreendimento" 
										  target="tipoProcesso"
										  baseUrl="${pageContext.request.contextPath}/tipoProcessoAjax"
										  parameters="tipoEmpreendimento={tipoEmpreendimento},tipo={requerente}"
										  preFunction="initProgress"
										  postFunction="changeTipoEmpreendimento"
										  errorFunction="reportError"
										  var="ajaxTipoEmpreendimento"
										  />
									</td>
									<td>									
										<span id="progressMsg" style="display:none;">
											<img alt="Indicator" src="${pageContext.request.contextPath}/jsp/commons/ajax/indicator.gif" />
										</span>
	
									</td>
								</tr>
								
								<tr nowrap>
									<td width="16%" nowrap> <div align="right"> Empreendimento:&nbsp;</div></td>
									<td >&nbsp; 	
										<xfweb:field name="empreendimento.pkEmpreendimento" type="select-one"> 
											<xfweb:attribute name="validationmsg" value="Informe o campo [Empreendimento]."/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="id" value="empreendimento"/>
											<xfweb:attribute name="style" value="width: 465px"/>
											<xfweb:attributes-list value="pkEmpreendimento" text="nome" items="${requestScope.empreendimentos}"/>
										</xfweb:field>													
										<ajax:select
										  source="tipoProcesso" 
										  target="empreendimento"
										  baseUrl="${pageContext.request.contextPath}/empreendimentoAjax"
										  parameters="tipoEmpreendimento={tipoEmpreendimento},pessoa.pkPessoa={pessoa.pkPessoa}"
										  preFunction="initProgress"
										  postFunction="postFunction"
										  errorFunction="reportError"
										  var="ajaxTipoProcesso"
										  />
									</td>
									
								</tr>

							</table>
						</td>
					</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
				
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<%@ include file="participantes.jsp"%>
</div>
	<!-- DIV TAB -->
	
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
	inicializaRequerente();
	// mudarRequerenteProcesso(); 
	setCookie("ckparticipantes"," ",1);

</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</xfweb:template>
</html>
