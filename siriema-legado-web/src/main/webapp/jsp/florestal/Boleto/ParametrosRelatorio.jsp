<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags"	prefix="ajax"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>


<xfweb:template>
	<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<head>
	<title>  Localizar </title>
	<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<% 
	String idRelatorio;

	idRelatorio = XContext.VariableModule.getVariableByName("BOLETO.RELATORIO.ARRECADACAO_CONSOLIDADO");
	
	String idRelatorioNaturezaJuridica;
	
	idRelatorioNaturezaJuridica = XContext.VariableModule.getVariableByName("BOLETO.RELATORIO.ARRECADACAO_CONSOLIDADO_NATUREZA_JURIDICA");
%>

<script>
	function validaData(){
		var dataIni = document.getElementById("dtInicio").value;
		var dataFim = document.getElementById("dtFim").value;
		if (dataIni != "" && dataFim != "") {
			var dtIni = new Date();
			dtIni.setDate(parseInt(dataIni.substring(0,2))-1);
			dtIni.setMonth(parseInt(dataIni.substring(3,5))-1);
			dtIni.setFullYear(parseInt(dataIni.substring(6,10)));
			var dtFim = new Date();
			dtFim.setDate(parseInt(dataFim.substring(0,2))-1);
			dtFim.setMonth(parseInt(dataFim.substring(3,5))-1);
			dtFim.setFullYear(parseInt(dataFim.substring(6,10)));
			if (dtIni > dtFim){
				util.WindowExclamation("A data final deve ser maior ou igual a data de início para período de emissão.");
				return false;
			}
		}
		return true;
	}

	function gerarRelatorio(){	
		var datainicio = document.getElementById("dtInicio").value;
		var datafim = document.getElementById("dtFim").value;
		var naturezaJuridica = document.getElementById("naturezaJuridica");
		naturezaJuridica = naturezaJuridica.options[naturezaJuridica.selectedIndex].value;

        var cpf_cnpj = "";

        var tipo = document.getElementById('requerente').value;
        if (tipo == '0') { // CPF
            cpf_cnpj = document.getElementById("cpf").value;
            cpf_cnpj = cpf_cnpj.substring(0,14);
        } else { // CNPJ
            cpf_cnpj = document.getElementById("cnpj").value;
            cpf_cnpj = cpf_cnpj.substring(0,18);
        }

        if(cpf_cnpj != ''){
            cpf_cnpj = " AND (dbo.f_pessoa.numeroIdentificacao = '"+ cpf_cnpj +"')";
        }

        if(naturezaJuridica != ''){
			naturezaJuridica = " AND (dbo.f_pessoa.fknaturezajuridica = "+ naturezaJuridica +")";
		}
		
		if (validaData()){
			if(datainicio != '' && datafim != ''){
				
				var isRelatorioGeral = document.getElementById("relatorioAnaliticoGeral").checked;
				
				if(isRelatorioGeral){
					xFWeb.openWindow(950,700,'${pageContext.request.contextPath}/servlet/xreportcontroller?ReportId=<%=idRelatorio %>&dtInicio_on='+datainicio+'&dtFim_on='+datafim);
				}
				else{
					xFWeb.openWindow(950,700,'${pageContext.request.contextPath}/servlet/xreportcontroller?ReportId=<%=idRelatorioNaturezaJuridica %>&dtInicio_on='+datainicio+'&dtFim_on='+datafim+'&naturezaJuridica_on='+naturezaJuridica+'&cpf_cnpj_on='+cpf_cnpj);
				}			
			}
		}
	}

    function changeRequerente() {
        var tipo = document.getElementById('requerente').value;
        if (tipo == '0') { // CPF
            document.getElementById('trCpf').hidden = false;
            document.getElementById('trCnpj').hidden = true;
            //document.getElementById('cnpj').value = '';
        } else if (tipo == '2') { // CNPJ
            document.getElementById('trCpf').hidden = true;
            document.getElementById('trCnpj').hidden = false;
            //document.getElementById('cpf').value = '';
        } else {
            document.getElementById('trCpf').hidden = true;
            document.getElementById('trCnpj').hidden = true;
            //document.getElementById('cpf').value = '';
            //document.getElementById('cnpj').value = '';
        }
    }

    function showNaturezaJuridica(){
        document.getElementById("trNaturezaJuridica").style.visibility = "visible";
        document.getElementById("naturezaJuridica").style.visibility = "visible";
        document.getElementById("trRequerente").hidden = false;

    }

	function hideNaturezaJuridica(){
		document.getElementById("trNaturezaJuridica").style.visibility = "hidden";
		document.getElementById("naturezaJuridica").style.visibility = "hidden";
        document.getElementById("trRequerente").hidden = true;
        document.getElementById("trCpf").hidden = true;
        document.getElementById("trCnpj").hidden = true;
	}

	jQuery(function() {
		jQuery("form input").keypress(function (e) {
	        if ((e.which && e.which == 13) || (e.keyCode && e.keyCode == 13)) {
	            return false;
	        } else {
	            return true;
	        }
	    });
	});
 </script>

<body onload="hideNaturezaJuridica();" bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

 <xfweb:form model="Report" facade="facadeInsert" controller="xreportcontroller" destiny="core/CloseWindow.jsp">


<form action="Default.jsp" method="get">
<input type="hidden" name="title" value="<%=request.getParameter("title")%>">
<input type="hidden" name="ModId" value="<%=request.getParameter("ModId")%>">

<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
		<table cellspacing="0">
			<tr>
				<td><xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnImprimir" />
					<xfweb:attribute name="caption" value="Imprimir" />
					<xfweb:attribute name="description"	value="Imprimir Relatório de Arrecadação" />
					<xfweb:attribute name="action" value="gerarRelatorio()" />
					<xfweb:attribute name="icon"  value="icon_print.svg" />
				</xfweb:xfaces></td>
				<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
				<td><xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnRefresh" />
					<xfweb:attribute name="caption" value="Atualizar" />
					<xfweb:attribute name="description" value="Atualizar Página" />
					<xfweb:attribute name="action" value="xFWeb.refreshPage()" />
					<xfweb:attribute name="icon"  value="icon_update.svg" />
				</xfweb:xfaces></td>
				<td><xfweb:xfaces name="menu.button">
					<xfweb:attribute name="name" value="btnVoltar" />
					<xfweb:attribute name="caption" value="Voltar" />
					<xfweb:attribute name="description" value="Voltar" />
					<xfweb:attribute name="action" value="location.href='Default.jsp?ModId=${param.ModId}&title=${param.title}'" />
					<xfweb:attribute name="icon" value="icon_circle_triangle_left.svg" />
				</xfweb:xfaces></td>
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
          <td width="96%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span class="titleSubModule">Arrecadação</span><br>
            Informe o Período Inicial e Final para Imprimir o Relatório de Arrecadação.<br></td>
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

					<tr> 
                      <td width="16%" nowrap> <div align="right">Relat&oacute;rio Anal&iacute;tico</div></td>
                      <td>&nbsp;
				  	                 		
				  	    <xfweb:field name="relatorioAnalitico" type="radio"> 
					      <xfweb:attribute name="value" value="1"/>
						  <xfweb:attribute name="checked" value="yes"/>
						  <xfweb:attribute name="id" value="relatorioAnaliticoGeral"/>
						  <xfweb:attribute name="onclick" value="hideNaturezaJuridica();"/>
					    </xfweb:field>
						<label>Geral</label>
					    <xfweb:field name="relatorioAnalitico" type="radio"> 
					      <xfweb:attribute name="value" value="0"/>
					      <xfweb:attribute name="id" value="relatorioAnaliticoNaturezaJuridica"/>
					      <xfweb:attribute name="onclick" value="showNaturezaJuridica();"/>
					    </xfweb:field>
						<label>	Por Natureza Jur&iacute;dica</label>	

					  </td>
                    </tr>
					<tr> 
                      <td width="14%" nowrap> <div align="right">Período Inicial</div></td>
                      <td>&nbsp; 
						<xfweb:field name="dtInicio" type="date" active="no" load="no"> 
						  <xfweb:attribute name="validationmsg" value="Informe a data de cadastro inicial"/>
  						  <xfweb:attribute name="id" value="dtInicio"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="mask" value="DATE"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> &nbsp; a &nbsp; 
						<xfweb:field name="dtFim" type="date" active="no" load="no"> 
 						  <xfweb:attribute name="id" value="dtFim"/>
						  <xfweb:attribute name="validationmsg" value="Informe a data de cadastro final"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="mask" value="DATE"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
 						</td>
					</tr>
					
					<tr id="trNaturezaJuridica" style="visibility: hidden">
                      <td align="right" class="spc5" height="25"> <div align="right">Natureza Jur&iacute;dica:</td>
                      <td >&nbsp; 
                       	<xfweb:field name="naturezaJuridica" type="select-one"> 
                        	<xfweb:attribute name="validationmsg" value="Informe o tipo de natureza juridíca."/>
                            <xfweb:attribute name="mask" value="SELECTED"/>
                            <xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="id" value="naturezaJuridica"/>
							<xfweb:attribute name="optiontitle" value="Selecione a Natureza Jurídica"/>
                			<xfweb:attributes-model method="PessoaJuridica.naturezaJuridica" text="nome" value="pkNaturezaJuridica"/>
						</xfweb:field> 
					  </td>
                    </tr>

					<xfweb:field name="requerente.pkPessoa" type="hidden">
						<xfweb:attribute name="id" value="requerente.pkPessoa"/>
					</xfweb:field>
					<tr id="trRequerente">
						<td align="right" class="spc5" height="25">Tipo Documento:</td>
						<td>&nbsp;
							<xfweb:field name="tipoRequerente" type="select-one" active="no">
								<xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
								<xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="onchange" value="changeRequerente();"/>
								<xfweb:attribute name="required" value="no"/>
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
					<tr id="trCpf" >
						<td align="right" class="spc5" height="25">CPF:</td>
						<td>&nbsp;
							<xfweb:field name="cpf" type="text" active="no">
								<xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
								<xfweb:attribute name="mask" value="CPF_AJAX"/>
								<xfweb:attribute name="maxlength" value="100"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="size" value="50"/>
								<xfweb:attribute name="id" value="cpf"/>
							</xfweb:field>
							<span id="indicator" class="indicator" style="display: none;"></span>
							<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax" source="cpf" target="requerente.pkPessoa"
											   parameters="cpf={cpf},tipo={requerente}" className="autocomplete" indicator="indicator" minimumCharacters="14" />
						</td>
					</tr>
					<tr id="trCnpj">
						<td align="right" class="spc5" height="25">CNPJ:</td>
						<td>&nbsp;
							<xfweb:field name="cnpj" type="text" active="no">
								<xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
								<xfweb:attribute name="mask" value="CNPJ_AJAX"/>
								<xfweb:attribute name="maxlength" value="100"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="size" value="50"/>
								<xfweb:attribute name="id" value="cnpj"/>
							</xfweb:field>
							<span id="indicatorCNPJ" class="indicator" style="display: none;"></span>
							<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax" source="cnpj" target="requerente.pkPessoa"
											   parameters="cnpj={cnpj},tipo={requerente}" className="autocomplete" indicator="indicatorCNPJ" minimumCharacters="17" />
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
</form>
</xfweb:form>
</body>
</html>


</xfweb:template>