<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*, org.apache.commons.lang.StringUtils" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<xfweb:template>
<html>

<c:set var="random" value="<%=Math.random() %>" />

<head>
	<title>Aceitar/Recusar Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script>
function showLoading(id, show) {
	if(show) {
		document.getElementById(id).style.display = "";
	} else {
		document.getElementById(id).style.display = "none";	
	}
}

function carregarProcesso() {
	
	var txtSearch = document.getElementById("txtSearch").value;
	var idCampo = "processo.pkProcesso_on";
	showLoading("indicator", true);
	new Ajax.Request("${pageContext.request.contextPath}/pesquisarProcessoAjax?idCampo=" + idCampo + "&textoSelect=Selecione o processo&txtSearch=" + txtSearch, {
		method : 'get',
		asynchronous : true,
		force : true,
		onSuccess : function(transport) {
			document.getElementById("divProcesso").innerHTML = transport.responseText;
			showLoading("indicator", false);
		}
	});	
}

function AceitarRecusarProcesso(identificador) {
	//var facadeURL = xFWeb.getFacadeURL('FacadeRemoveTipoForno', '', '','${param.ModId}','pkTipoForno_on=' + fkTipoForno);
	//alert(document.getElementById("parecerRecusa").value);

	var pkProcesso = document.getElementById("processo.pkProcesso_on"); 
	
	if (pkProcesso == null) {
		util.WindowExclamation("Favor informar um processo!");
		return false;
	}
	location.href = xFWeb.getFacadeURL('AceitarRecusarLoteUpdate', '', '',	'${param.ModId}', 'processo.pkProcesso_on='+document.getElementById("processo.pkProcesso_on").value+'&statusEncaminhamento_on='+identificador+'&parecerRecusa_on='+document.getElementById("parecerRecusa").value);  
}

function closeAceitarRecusarProcesso() {
	
	window.close();
}

</script>
	
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">


<!-- MENU -->
<table id="toolbar" cellspacing="0">
<tr>
	<td>
	<table cellspacing="0">
	<tr>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnAceitar"/>
			<xfweb:attribute name="caption" value="Aceitar"/>
			<xfweb:attribute name="description" value="Aceitar Processo"/>
			<xfweb:attribute name="action" value="AceitarRecusarProcesso(0);"/>			
			<xfweb:attribute name="icon" value="button_yes.gif"/>						
		  </xfweb:xfaces>
		</td>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRecusar"/>
			<xfweb:attribute name="caption" value="Recusar"/>
			<xfweb:attribute name="description" value="Recusar Processo"/>
			<xfweb:attribute name="action" value="AceitarRecusarProcesso(2);"/>			
			<xfweb:attribute name="icon" value="cross.png"/>						
		  </xfweb:xfaces>
		</td>
		
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnCancel"/>
			<xfweb:attribute name="caption" value="Cancelar"/>
			<xfweb:attribute name="description" value="Cancelar e Fechar"/>
			<xfweb:attribute name="action" value="closeAceitarRecusarProcesso();"/>			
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
          <td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="1%" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="98%" align="center" style="padding-left: 3px; padding-right: 3px;" nowrap="nowrap"> Aceitar/Recusar Processos </td>
                    <td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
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
          <td background=".${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>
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
					<td width="16%" nowrap="nowrap" height="25" align="right">Processo:&nbsp;</td>
					<td>
				  	<xfweb:field name="txtSearch" type="text" active="no" load="no">
						<xfweb:attribute name="validationmsg" value="Informe o texto da pesquisa"/>
					  	<xfweb:attribute name="maxlength" value="130"/>
					  	<xfweb:attribute name="required" value="no"/>
					  	<xfweb:attribute name="size" value="70"/>
					  	<xfweb:attribute name="onkeypress" value="findKeyEnter(event, 'carregarProcesso()');"/>
					  	<xfweb:attribute name="id" value="txtSearch"/>
					</xfweb:field> 
					<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_search.gif" onClick="carregarProcesso()" style="cursor: pointer;" />
					<span id="indicator" class="indicator" style="display: none;"></span>
					</td>
				</tr>
				
				<tr>
					<td>&nbsp;</td>
					<td height="25"><div id="divProcesso"></div> ${param.resultadoExecucao}</td>
				</tr>
				
				<tr> 
					<td width="16%" nowrap="nowrap" valign="top" style="padding-top: 3px;" align="right" >Justificativa:&nbsp;</td>
					<td>&nbsp; 
						<xfweb:field name="parecerRecusa" active="no" load="no" type="text"> 
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="validationmsg" value="Informe a justificativa"/>
               				<xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="maxlength" value="80"/>
							<xfweb:attribute name="size" value="80"/>
							<xfweb:attribute name="id" value="parecerRecusa"/>
							<xfweb:attribute name="value" value="${param.parecerRecusa}"/>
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

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
