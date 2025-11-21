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
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Boleto" facade="FacadeUpdateProcessoBoleto" destiny="core/CloseWindow.jsp">
<script>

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
					<tr> 
                      <td align="right" height="25">Guia:</td>
                      <td>&nbsp;${modelForm.pkBoleto }
				  	  </td>
                   	</tr>
					<tr id="trContribuinte"> 
                      <td align="right" height="25">Contribuinte:</td>
                      <td>&nbsp;${modelForm.pessoa.nomeCompleto }
				  	  </td>
                   	</tr>
					<tr id="trContribuinte"> 
                      <td align="right" height="25">Processo:</td>
                      <td>&nbsp;${modelForm.processo.numero }
				  	  </td>
                   	</tr>
					<tr id="trSIRIEMA" >
					  <td width="20%" nowrap><div align="right">Novo Processo:</div></td>
					  <td colspan="2">&nbsp;
					     <xfweb:field name="numeroProcessoAjax" type="text" active="no" load="no">
                          <xfweb:attribute name="id" value="numeroProcessoAjax"/>
				          <xfweb:attribute name="validationmsg" value="Informe o número do processo."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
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
                    <tr> 
                      <td width="20%" nowrap> <div align="right">Valor (R$):</div></td>
                      <td>&nbsp;${modelForm.valorReal }</td>
                    </tr>
                    <tr> 
                      <td width="20%" nowrap valign="top" style="padding-top: 4px;"> <div align="right">Descri&ccedil;&atilde;o:</div></td>
                      <td>&nbsp;${modelForm.observacao } 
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
