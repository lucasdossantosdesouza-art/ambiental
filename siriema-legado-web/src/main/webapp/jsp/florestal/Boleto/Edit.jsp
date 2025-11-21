<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>

<xfweb:template>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<head>
<title>Editar Boleto</title>
<style>
BODY { 
	border: 0; 
	margin: 0; 
	cursor: default; 
}
</style> 
<xfweb:xfaces name="template.head"/>
<script src="${pageContext.request.contextPath}/jsp/js/prototype.maskedinput.js"></script>
<script src="${pageContext.request.contextPath}/jsp/florestal/Boleto/js/boleto.js"></script>
<script>
window.onload = function() {
	mascararCampo();
	document.getElementById("tipoContribuinte").value = "";
	setContribuinte();
	changeContribuinte();
	setTipoProtocolo();
};

function showLoading() {
	document.getElementById('loading').style.visibility = 'visible';
}

function hideLoading() {
	document.getElementById('loading').style.visibility = 'hidden';
}
</script>
</head>
<body text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Boleto" facade="FacadeUpdateBoleto" destiny="core/CloseWindow.jsp">
<script>
function setContribuinte() {	
<c:if test="${modelForm.pessoa.tipoIdentificacao == 0}">
	document.getElementById('tipoContribuinte').value = "0";
	document.getElementById('cpf').value = "${modelForm.pessoa.cpf} - ${modelForm.pessoa.nome}";
</c:if>
<c:if test="${modelForm.pessoa.tipoIdentificacao == 2 }">
	document.getElementById('tipoContribuinte').value = "2";
	document.getElementById('cnpj').value = "${modelForm.pessoa.cnpj} - ${modelForm.pessoa.razaoSocial}";
</c:if>
}

function setTipoProtocolo() {	
	<c:if test="${empty modelForm.numeroProcesso}">
		document.getElementById('tipoProtocolo').value = "1";
	</c:if>
	<c:if test="${not empty modelForm.numeroProcesso }">
		document.getElementById('tipoProtocolo').value = "0";
	</c:if>
}
</script>
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Salvar"/>
						<xfweb:attribute name="description" value="Salvar e Fechar"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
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
<div style="background: white; padding-bottom: 10px">

<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Editar Boleto </td>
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
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                	<tr>
                	  <td height="15" align="right" colspan="2"><span id="loading" style="visibility: hidden;"><img src="${pageContext.request.contextPath}/jsp/core/imgs/loading.gif" width="15" height="15"></span></td>
                	</tr>
                	<xfweb:field name="pessoa.pkPessoa" type="hidden">
						<xfweb:attribute name="id" value="pessoa.pkPessoa"/>
					</xfweb:field>
					<tr id="trContribuinte"> 
                      <td align="right" class="spc5" height="25">Contribuinte:</td>
                      <td>&nbsp;
                        	<xfweb:field name="tipoContribuinte" type="select-one" active="no" load="no"> 
	                        	<xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
	                            <xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="onchange" value="changeContribuinte();"/>
	                            <xfweb:attribute name="required" value="no"/>
	                            <xfweb:attribute name="maxlength" value="20"/>
								<xfweb:attribute name="id" value="tipoContribuinte"/>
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
                      <td align="right" class="spc5" height="25">CPF:</td>
					  <td>&nbsp;
						  	<xfweb:field name="cpf" type="text" active="no" load="no"> 
								<xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
							  	<xfweb:attribute name="mask" value="CPF_AJAX"/>
							  	<xfweb:attribute name="maxlength" value="100"/>
							  	<xfweb:attribute name="required" value="no"/>
							  	<xfweb:attribute name="size" value="50"/>
							  	<xfweb:attribute name="id" value="cpf"/>
							</xfweb:field> 
							<span id="indicator" class="indicator" style="display: none;"></span>
						  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax" source="cpf" target="pessoa.pkPessoa" 
						  		parameters="cpf={cpf},tipo={tipoContribuinte}" className="autocomplete" indicator="indicator" minimumCharacters="14" />
					  </td>
					</tr>
					<tr id="trCnpj" > 
                      <td align="right" class="spc5" height="25">CNPJ:</td>
					  <td>&nbsp;
					  		<xfweb:field name="cnpj" type="text" active="no" load="no"> 
								<xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
								<xfweb:attribute name="mask" value="CNPJ_AJAX"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="size" value="50"/>
								<xfweb:attribute name="id" value="cnpj"/>
							</xfweb:field>
							<span id="indicatorCNPJ" class="indicator" style="display: none;"></span>
						  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax" source="cnpj" target="pessoa.pkPessoa"
								parameters="cnpj={cnpj},tipo={tipoContribuinte}" className="autocomplete" indicator="indicatorCNPJ" minimumCharacters="17" /> 
					  </td>
					</tr>
					<tr id="trTipoProcesso"> 
                      <td align="right" class="spc5" height="25">Tipo de Protocolo:</td>
                      <td colspan="2">&nbsp;
                        	<xfweb:field name="tipoProtocolo" type="select-one" active="no" load="no"> 
	                        	<xfweb:attribute name="validationmsg" value="Informe o tipo de protocolo."/>
	                            <xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="onchange" value="changeProtocolo();"/>
	                            <xfweb:attribute name="required" value="no"/>
	                            <xfweb:attribute name="maxlength" value="20"/>
								<xfweb:attribute name="id" value="tipoProtocolo"/>
	                            <xfweb:attribute name="size" value="20"/>
									<xfweb:attributes-options>
										<xfweb:option value="0" text="SPI"/>
										<xfweb:option value="1" text="S.I.R.I.E.M.A."/>
								 </xfweb:attributes-options>
                           	</xfweb:field> 
				  	  </td>
                   	</tr>
					<c:if test="${not empty modelForm.numeroProcesso}">
					<tr id="trSPI">
					</c:if>
					<c:if test="${empty modelForm.numeroProcesso}">
					<tr id="trSPI" style="display: none;">
					</c:if>
					  <td width="20%" nowrap><div align="right">N&uacute;mero Processo:</div></td>
					  <td colspan="2">&nbsp;
					     <xfweb:field name="numeroProcesso" type="text">
                          <xfweb:attribute name="id" value="numeroProcesso"/>
				          <xfweb:attribute name="validationmsg" value="Informe o número do processo."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="50"/>
                          <xfweb:attribute name="size" value="15"/>
					     </xfweb:field>
					  </td>
					</tr>
					<c:if test="${not empty modelForm.numeroProcesso}">
					<tr id="trSIRIEMA" style="display: none;">
					</c:if>
					<c:if test="${empty modelForm.numeroProcesso}">
					<tr id="trSIRIEMA">
					</c:if>
					  <td width="20%" nowrap><div align="right">N&uacute;mero Processo:</div></td>
					  <td colspan="2">&nbsp;
					     <xfweb:field name="numeroProcessoAjax" type="text" active="no" load="no">
                          <xfweb:attribute name="id" value="numeroProcessoAjax"/>
				          <xfweb:attribute name="validationmsg" value="Informe o número do processo."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="value" value="${modelForm.processo.numero} - ${modelForm.processo.tipoProcesso.nome}"/>
					     </xfweb:field>
                         <span id="indicatorProcesso" class="indicator" style="display: none;"></span>
					  	 <ajax:autocomplete baseUrl="${pageContext.request.contextPath}/processoAjax" source="numeroProcessoAjax" target="pkProcesso"
							parameters="numeroProcesso={numeroProcessoAjax}" className="autocomplete" indicator="indicatorProcesso" minimumCharacters="10" /> 
					     <xfweb:field name="processo.pkProcesso" type="hidden">
					     	<xfweb:attribute name="id" value="pkProcesso"/>
					     </xfweb:field>
					  </td>
					</tr>	
					<c:if test="${not empty modelForm.numeroProcesso}">
					<tr id="trEmpreendimento">
					</c:if>
					<c:if test="${empty modelForm.numeroProcesso}">
					<tr id="trEmpreendimento" style="display: none;">
					</c:if>
					  <td width="20%" nowrap><div align="right">Empreendimento:</div></td>
					  <td colspan="2">&nbsp;
					     <xfweb:field name="empreendimento" type="text">
                          <xfweb:attribute name="id" value="numeroProcesso"/>
				          <xfweb:attribute name="validationmsg" value="Informe a descrição do empreendimento."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="30"/>
					     </xfweb:field>
					  </td>
					</tr>						
                    <tr> 
                      <td width="20%" nowrap> <div align="right">Data Vencimento</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="dataVencimento" type="date"> 
                          <xfweb:attribute name="validationmsg" value="Informe a data de vencimento."/>
                          <xfweb:attribute name="mask" value="DATE"/>
                          <xfweb:attribute name="required" value="yes"/>
                        </xfweb:field>
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%" nowrap> <div align="right">Valor (Uferms):</div></td>
                      <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
                      <tr>
                        <td width="10%"><xfweb:field name="valorUferms" type="text">
	                          <xfweb:attribute name="optiontitle" value=""/>                          
	                          <xfweb:attribute name="validationmsg" value="Informe o valor em UFERMS."/>
	                          <xfweb:attribute name="mask" value="REAL"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="id" value="valorUferms"/>
	                        </xfweb:field>
	                    </td>
	                    <td width="10%">&nbsp;<input type="button" value="Calcular" id="botaoCalcular"></td>
                        <td width="10%" align="right" nowrap="nowrap"><div id="labelValorReais">&nbsp;Valor (R$):&nbsp;</div></td>
                        <td align="left"><div id="valorReais"><fmt:formatNumber maxFractionDigits="2" minFractionDigits="2">0</fmt:formatNumber></div></td>
                      </tr>
                      </table>
                      <ajax:htmlContent baseUrl="${pageContext.request.contextPath}/boletoValorAjax" preFunction="showLoading" postFunction="hideLoading" target="valorReais" parameters="valorUferms={valorUferms}" source="botaoCalcular" />
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%" nowrap> <div align="right">Valor (R$):</div></td>
                      <td>&nbsp;<xfweb:field name="valorReal" type="text"> 
	                          <xfweb:attribute name="optiontitle" value=""/>                          
	                          <xfweb:attribute name="validationmsg" value="Informe o valor em Real."/>
	                          <xfweb:attribute name="mask" value="REAL"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="id" value="valorReal"/>
	                        </xfweb:field>
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%" nowrap> <div align="right">Tipo Arrecada&ccedil;&atilde;o:</div></td>
                      <td>&nbsp; 
                       	<xfweb:field name="tipoArrecadacaoBoleto.pkTipoArrecadacaoBoleto" type="select-one"> 
                        	<xfweb:attribute name="validationmsg" value="Informe o tipo de arrecadação."/>
                            <xfweb:attribute name="mask" value="SELECTED"/>
                            <xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="id" value="tipoArrecadacaoBoleto.pkTipoArrecadacaoBoleto"/>
                            <xfweb:attribute name="style" value="width: 90%"/>
                			<xfweb:attribute name="optiontitle" value="Selecione o Tipo de Arrecadação"/>
							<xfweb:attributes-model method="TipoArrecadacaoBoleto.findAllSemRaiz" text="codigoComNome" value="pkTipoArrecadacaoBoleto"/>
						</xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%" nowrap valign="top" style="padding-top: 4px;"> <div align="right">Descri&ccedil;&atilde;o:</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="observacao" type="textarea"> 
                          <xfweb:attribute name="optiontitle" value=""/>                          
                          <xfweb:attribute name="validationmsg" value="Informe a observação."/>
							<xfweb:attribute name="maxlength" value="500"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="size" value="30"/>
                          <xfweb:attribute name="rows" value="3"/>
                          <xfweb:attribute name="style" value="width: 90%"/>
                        </xfweb:field>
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
	</div>
</div>

	<!-- / DIV TAB -->
<xfweb:field name="situacaoBoleto" type="hidden"> 
  <xfweb:attribute name="required" value="yes"/>
  <xfweb:attribute name="value" value="0"/>
</xfweb:field> 
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
