<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ page import="java.util.*"%>

<c_rt:set var="diaAtual" value="<%= Calendar.getInstance().get(Calendar.DAY_OF_MONTH) %>" />

<xfweb:template>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<head>
<title>Novo Boleto Parcelado</title>
<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
<xfweb:xfaces name="template.head"/>
<script src="../../js/prototype.maskedinput.js"></script>
<script src="js/boleto.js"></script>
<script>
window.onload = function() {
	mascararCampo();
	document.getElementById("tipoContribuinte").value = "";
	changeContribuinte();
};

function verificarVencimento() {
	var diaAtual = '${diaAtual}';
	var diaCheck = document.getElementById('diaVencimentoCheck').checked;
	var diaSelecionado = document.getElementById('diaVencimento').value;
	
	// Marcado para iniciar o pagamento no mês atual
	if(diaCheck) {
		if(diaAtual != '') {
			// Se a data atual é menor que a data selecionada
			if(parseInt(diaSelecionado) < parseInt(diaAtual)) {
				util.WindowExclamation("O dia de vencimento não é válido para o mês corrente, selecione outro após o dia atual!");
				document.getElementById('diaVencimento').value = "";
				document.getElementById('diaVencimento').focus();
			}
		}
	}
}

function showLoading() {
	document.getElementById('loading').style.visibility = 'visible';
}

function hideLoading() {
	document.getElementById('loading').style.visibility = 'hidden';
}
</script>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Boleto" facade="FacadeInsertBoletoParcelado" destiny="core/CloseWindow.jsp">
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
                    <td width="91%" align="center"> Parcelar Boleto </td>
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
                        	<xfweb:field name="tipoContribuinte" type="select-one" active="no"> 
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
						  	<xfweb:field name="cpf" type="text" active="no"> 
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
					  		<xfweb:field name="cnpj" type="text" active="no"> 
								<xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
								<xfweb:attribute name="mask" value="CNPJ_AJAX"/>
						 		<xfweb:attribute name="maxlength" value="100"/>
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
                        	<xfweb:field name="tipoProtocolo" type="select-one" active="no"> 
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
					<tr id="trSPI" style="display: block;">
					  <td width="20%" nowrap><div align="right">N&uacute;mero Processo:</div></td>
					  <td colspan="2">&nbsp;
					     <xfweb:field name="numeroProcesso" type="text">
                          <xfweb:attribute name="id" value="numeroProcesso"/>
				          <xfweb:attribute name="validationmsg" value="Informe o número do processo."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="15"/>
					     </xfweb:field>
					  </td>
					</tr>	
					<tr id="trSIRIEMA" style="display: none;">
					  <td width="20%" nowrap><div align="right">N&uacute;mero Processo:</div></td>
					  <td colspan="2">&nbsp;
					     <xfweb:field name="numeroProcessoAjax" type="text" active="no">
                          <xfweb:attribute name="id" value="numeroProcessoAjax"/>
				          <xfweb:attribute name="validationmsg" value="Informe o número do processo."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="50"/>
					     </xfweb:field>
                         <span id="indicatorProcesso" class="indicator" style="display: none;"></span>
					  	 <ajax:autocomplete baseUrl="${pageContext.request.contextPath}/processoAjax" source="numeroProcessoAjax" target="pkProcesso"
							parameters="numeroProcesso={numeroProcessoAjax}" className="autocomplete" indicator="indicatorProcesso" minimumCharacters="10" /> 
					     <xfweb:field name="processo.pkProcesso" type="hidden">
					     	<xfweb:attribute name="id" value="pkProcesso"/>
					     </xfweb:field>
					  </td>
					</tr>	
					<tr id="trEmpreendimento">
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
                      <td width="20%" nowrap> <div align="right">Quantidade Parcelas:</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="quantidadeParcela" type="text" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a quantidade de parcelas. A quantidade deve ser um número natural positivo."/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="2"/>
                          <xfweb:attribute name="size" value="5"/>
                        </xfweb:field>
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%" colspan="2">Vencimento a partir deste mês?
				  	    <xfweb:field name="diaVencimentoCheck" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Marque se o 1ª boleto deverá vencer a partir deste mês."/>
                          <xfweb:attribute name="value" value="1"/>
                          <xfweb:attribute name="id" value="diaVencimentoCheck"/>
                          <xfweb:attribute name="onclick" value="verificarVencimento()"/>
                        </xfweb:field>
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%" nowrap> <div align="right">Dia Vencimento:</div></td>
                      <td>&nbsp; 
						<xfweb:field name="diaVencimento" type="select-one" load="no"> 
						<xfweb:attribute name="validationmsg" value="Informe o dia do vencimento das parcelas."/>
						<xfweb:attribute name="mask" value="SELECTED"/>
						<xfweb:attribute name="required" value="yes"/>
						<xfweb:attribute name="id" value="diaVencimento"/>
						<xfweb:attribute name="optiontitle" value="Selecione a data"/>
						<xfweb:attribute name="onchange" value="verificarVencimento()"/>
						<xfweb:attributes-options>
							<xfweb:option value="1" text="1"/>
							<xfweb:option value="2" text="2"/>
							<xfweb:option value="3" text="3"/>
							<xfweb:option value="4" text="4"/>
							<xfweb:option value="5" text="5"/>
							<xfweb:option value="6" text="6"/>
							<xfweb:option value="7" text="7"/>
							<xfweb:option value="8" text="8"/>
							<xfweb:option value="9" text="9"/>
							<xfweb:option value="10" text="10"/>
							<xfweb:option value="11" text="11"/>
							<xfweb:option value="12" text="12"/>
							<xfweb:option value="13" text="13"/>
							<xfweb:option value="14" text="14"/>
							<xfweb:option value="15" text="15"/>
							<xfweb:option value="16" text="16"/>
							<xfweb:option value="17" text="17"/>
							<xfweb:option value="18" text="18"/>
							<xfweb:option value="19" text="19"/>
							<xfweb:option value="20" text="20"/>
							<xfweb:option value="21" text="21"/>
							<xfweb:option value="22" text="22"/>
							<xfweb:option value="23" text="23"/>
							<xfweb:option value="24" text="24"/>
							<xfweb:option value="25" text="25"/>
						</xfweb:attributes-options>
                        </xfweb:field>
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%" nowrap> <div align="right">Valor (Uferms):</div></td>
                      <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
                      <tr>
                        <td width="10%">&nbsp;<xfweb:field name="valorUferms" type="text"> 
	                          <xfweb:attribute name="optiontitle" value=""/>                          
	                          <xfweb:attribute name="validationmsg" value="Informe o valor em UFERMS."/>
	                          <xfweb:attribute name="mask" value="REAL"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="id" value="valorUferms"/>
	                        </xfweb:field>
	                    </td>
	                    <td width="10%">&nbsp;<input type="button" value="Calcular" id="botaoCalcular"></td>
                        <td width="10%" align="right" nowrap="nowrap"><div id="labelValorReais">&nbsp;Valor (R$):&nbsp;</div></td>
                        <td align="left"><div id="valorReais">0,00</div></td>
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
                			<xfweb:attributes-model method="TipoArrecadacaoBoleto.findAllSemRaiz" text="nome" value="pkTipoArrecadacaoBoleto"/>
						</xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%" nowrap valign="top" style="padding-top: 4px;"> <div align="right">Descri&ccedil;&atilde;o:</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="observacao" type="textarea"> 
                          <xfweb:attribute name="optiontitle" value=""/>                          
                          <xfweb:attribute name="validationmsg" value="Informe a observação."/>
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
