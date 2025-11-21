<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*, java.util.*,br.com.nexen.xfweb.util.*,br.com.nexen.xfweb.security.*,org.apache.commons.lang.StringUtils" %>
<%@ page contentType="text/html; charset=ISO-8859-1" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>

<c:set var="pkTecnicoSessao" target="" scope="session" value="${sessionScope['FLORESTAL.PESSOA'].pkPessoa}"></c:set>	

<c:set var="random" value="<%=Math.random() %>" />
<c:if test="${!empty sessionScope.listCaminho }">
	<c:set var="listCaminho" value="<%=null %>" scope="session" />
</c:if>

<xfweb:template>
<html>
<head>
	<meta content="text/html; charset=iso-8859-1" http-equiv="Content-Type">
	<title>Encaminhar Processo em Lote</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script type="text/javascript">
function recarregarIframe() {
	document.getElementById("gridEncaminharLote").src += "&${random}"; 	
}

function limparFormulario() {
	document.getElementById("txtSearch").value = "";
	trocarConteudo("divProcesso", "");
	trocarConteudo("divEtapa", "<input type='hidden' name='etapa.pkEtapa_on' id='etapa.pkEtapa_on'>Selecione o processo.");
	trocarConteudo("divCentroInformacao", "<input type='hidden' name='centroInformacao.pkCentroInformacao_on' id='centroInformacao.pkCentroInformacao_on'>Selecione a etapa.");
	trocarConteudo("divTecnico", "<input type='hidden' name='tecnico.pkTecnico_on' id='tecnico.pkTecnico_on'>Selecione o centro de informação.");
	document.getElementById("parecerRecusa").value = "";
	document.getElementById("publico").checked = false;
}

function trocarConteudo(idCampo, conteudo) {
	if (document.getElementById(idCampo)) {
		document.getElementById(idCampo).innerHTML = conteudo;
	}
}

function showLoading(id, show) {
	document.getElementById(id).style.display = ( show ? "" : "none" );
}

function carregarProcesso() {
	var txtSearch = document.getElementById("txtSearch").value;
	var idCampo = "processo.pkProcesso_on";
	if(txtSearch != '') {
		showLoading("indicator", true);
		new Ajax.Request(
				"${pageContext.request.contextPath}/pesquisarProcessoAjax?idCampo="
						+ idCampo + "&textoSelect=Selecione o processo&txtSearch="
						+ txtSearch,
				{
					method : 'get',
					asynchronous : true,
					force : true,
					encoding : 'iso-8859-1',
					onSuccess : function(transport) {
						document.getElementById("divProcesso").innerHTML = transport.responseText;
						showLoading("indicator", false);
						addEvent(idCampo, "carregarEtapa", "onchange", true);
					}
				});
	} else {
		util.WindowExclamation("O campo da pesquisa de processo não pode estar vazio.");		
	}
	trocarConteudo("divEtapa", "<input type='hidden' name='etapa.pkEtapa_on' id='etapa.pkEtapa_on'>Selecione o processo.");
	trocarConteudo("divCentroInformacao", "<input type='hidden' name='centroInformacao.pkCentroInformacao_on' id='centroInformacao.pkCentroInformacao_on'>Selecione a etapa.");
	trocarConteudo("divTecnico", "<input type='hidden' name='tecnico.pkTecnico_on' id='tecnico.pkTecnico_on'>Selecione o centro de informação.");
}

function carregarEtapa() {
	var pkProcesso = document.getElementById("processo.pkProcesso_on").value;
	var idCampo = "etapa.pkEtapa_on";
	if(pkProcesso != '') {
		showLoading("indicator", true);
		new Ajax.Request(
				"${pageContext.request.contextPath}/pesquisarEtapaByProcessoAjax?idCampo="
						+ idCampo + "&textoSelect=Selecione a etapa&pkProcesso="
						+ pkProcesso,
				{
					method : 'get',
					asynchronous : true,
					force : true,
					encoding : 'iso-8859-1',
					onSuccess : function(transport) {
						document.getElementById("divEtapa").innerHTML = transport.responseText;
						showLoading("indicator", false);
						addEvent(idCampo, "carregarCentroInformacao", "onchange", true);
					}
				});
	} 
	trocarConteudo("divCentroInformacao", "<input type='hidden' name='centroInformacao.pkCentroInformacao_on' id='centroInformacao.pkCentroInformacao_on'>Selecione a etapa.");
	trocarConteudo("divTecnico", "<input type='hidden' name='tecnico.pkTecnico_on' id='tecnico.pkTecnico_on'>Selecione o centro de informação.");
}

function carregarCentroInformacao() {
	var pkEtapa = document.getElementById("etapa.pkEtapa_on").value;
	var idCampo = "centroInformacao.pkCentroInformacao_on";
	if(pkEtapa != '') {
		showLoading("indicator", true);
		new Ajax.Request(
				"${pageContext.request.contextPath}/etapaCentroInformacaoAjax?montarSelect=1&idCampo="
						+ idCampo
						+ "&textoSelect=Selecione o centro de informação&etapa="
						+ pkEtapa,
				{
					method : 'get',
					asynchronous : true,
					force : true,
					encoding : 'iso-8859-1',
					onSuccess : function(transport) {
						document.getElementById("divCentroInformacao").innerHTML = transport.responseText;
						showLoading("indicator", false);
						addEvent(idCampo, "carregarTecnico", "onchange", true);
					}
				});
	}
	trocarConteudo("divTecnico", "<input type='hidden' name='tecnico.pkTecnico_on' id='tecnico.pkTecnico_on'>Selecione o centro de informação.");
}

function carregarTecnico() {
	var pkEtapa = document.getElementById("etapa.pkEtapa_on").value;
	var pkCentroInformacao = document
			.getElementById("centroInformacao.pkCentroInformacao_on").value;
	var idCampo = "tecnico.pkTecnico_on";
	if(pkCentroInformacao != '') {
		showLoading("indicator", true);
		new Ajax.Request(
				"${pageContext.request.contextPath}/tecnicoAjax?montarSelect=1&idCampo="
						+ idCampo
						+ "&textoSelect=Selecione+o+t%E9cnico&centroInformacao="
						+ pkCentroInformacao + "&etapa=" + pkEtapa,
				{
					method : 'get',
					asynchronous : true,
					force : true,
					encoding : 'iso-8859-1',
					onSuccess : function(transport) {
						document.getElementById("divTecnico").innerHTML = transport.responseText;
						showLoading("indicator", false);
					}
				});
	}
}

var ENCAMINHAMENTO_CENTROINFORMACAO = 0;
var ENCAMINHAMENTO_OBRIGATORIO = 1;
var ENCAMINHAMENTO_OPCIONAL = 2;

function adicionarEncaminhamento() {
	var pkProcesso = document.getElementById("processo.pkProcesso_on").value;
	var pkEtapa = document.getElementById("etapa.pkEtapa_on").value;
	var pkCentroInformacao = document.getElementById("centroInformacao.pkCentroInformacao_on").value;
	var pkTecnico = document.getElementById("tecnico.pkTecnico_on").value;
	var parecerRecusa = document.getElementById("parecerRecusa").value;
	
	var publico = ( document.getElementById("publico").checked ? "1" : "0" );
	
	// Este componente de formulário (etapa.pessoal) será recuperado pelo ajax em carregarTecnico()
	var etapaPessoal = ( document.getElementById("etapa.pessoal") ? document.getElementById("etapa.pessoal").value : "" );
	var urlString = "pkProcesso=" + pkProcesso + "&pkEtapa=" + pkEtapa + "&pkCentroInformacao=" + pkCentroInformacao + "&pkTecnico=" + pkTecnico + "&parecer=" + parecerRecusa + "&publico=" + publico;
	var errorValidation = "";
	
	// O técnico não poderá ser selecionado
	if(etapaPessoal == ENCAMINHAMENTO_CENTROINFORMACAO) {
		if(pkTecnico != '') {
			errorValidation = "O técnico não poderá ser selecionado pela definição do fluxo do processo.";
		} 
	} else if(etapaPessoal == ENCAMINHAMENTO_OBRIGATORIO) {
		if(pkTecnico == '') {
			errorValidation = "O técnico deverá ser selecionado, situação definida pelo fluxo do processo.";
		}
	} else if(etapaPessoal != ENCAMINHAMENTO_OPCIONAL) {
		errorValidation = "Definição da obrigatoriedade do preenchimento do técnico/centro de informação não encontrada.";
	}
	
	if(pkProcesso != '' && pkEtapa != '' && pkCentroInformacao != '' && errorValidation == "" ) {
		showLoading("indicator", true);
		new Ajax.Request("${pageContext.request.contextPath}/inserirCaminhoSessaoAjax?" + urlString,
		{
			method : 'get',
			asynchronous : true,
			force : true,
			encoding : 'iso-8859-1',
			onSuccess : function(transport) {
				showLoading("indicator", false);
				recarregarIframe();
				if(transport.responseText != '') {
					util.WindowExclamation(transport.responseText);
				} else {
					limparFormulario();
					document.getElementById("txtSearch").focus();
				}
			}
		});
	} else {
		var error = "";
		if(pkProcesso == '') {
			error += "Processo obrigatório.<br>";
		}
		if(pkEtapa == '') {
			error += "Etapa obrigatória.<br>";
		}
		if(pkCentroInformacao == '') {
			error += "Centro de informação obrigatório.<br>";
		}
		error += errorValidation;
		util.WindowExclamation(error);	
	}
}	
</script>
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Caminho" facade="CaminhoLoteInsert" destiny="florestal/ProcessoAmbiental/EncaminharProcessoReport.jsp">

<!-- MENU -->
<table id="toolbar" cellspacing="0">
<tr>
	<td>
	<table cellspacing="0">
	<tr>
		<td>
		  <xfweb:xfaces name="menu.submit">
		  	<xfweb:attribute name="name" value="btnSave"/>
			<xfweb:attribute name="caption" value="Processar"/>
			<xfweb:attribute name="description" value="Processar encaminhamentos"/>			
			<xfweb:attribute name="icon"  value="icon_save.svg"/>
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
          <td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="1%" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="98%" align="center" style="padding-left: 3px; padding-right: 3px;" nowrap="nowrap"> Encaminhar </td>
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
					<td class="spc5"><xfweb:field name="txtSearch" type="text" active="no" load="no">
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
					<td height="25" class="spc5"><span id="divProcesso"><xfweb:field name="processo.pkProcesso" type="hidden" active="no" load="no">
					  	<xfweb:attribute name="id" value="processo.pkProcesso_on"/>
					</xfweb:field></span></td>
				</tr>
				<tr> 
					<td width="16%" nowrap="nowrap" height="25"> <div align="right">Etapa:&nbsp;</div></td>
					<td class="spc5"><span id="divEtapa"><xfweb:field name="etapa.pkEtapa" type="hidden" active="no" load="no">
					  	<xfweb:attribute name="id" value="etapa.pkEtapa_on"/>
					</xfweb:field>Selecione o processo.</span></td>
				</tr> 
				<tr> 
					<td width="16%" nowrap="nowrap" height="25"><div align="right">Centro de Informação:&nbsp;</div></td>
					<td class="spc5"><span id="divCentroInformacao"><xfweb:field name="centroInformacao.pkCentroInformacao" type="hidden" active="no" load="no">
					  	<xfweb:attribute name="id" value="centroInformacao.pkCentroInformacao_on"/>
					</xfweb:field>Selecione a etapa.</span></td>
				</tr> 
				<tr> 
					<td width="16%" nowrap="nowrap" height="25"><div align="right">Técnico:&nbsp;</div></td>
					<td class="spc5"><span id="divTecnico"><xfweb:field name="tecnico.pkTecnico" type="hidden" active="no" load="no">
					  	<xfweb:attribute name="id" value="tecnico.pkTecnico_on"/>
					</xfweb:field>Selecione o centro de informação.</span></td>
				</tr> 
				<tr> 
					<td width="16%" nowrap="nowrap" height="25" valign="top" style="padding-top: 3px;"> <div align="right">Parecer:&nbsp;</div></td>
					<td class="spc5"><xfweb:field name="parecerRecusa" load="no" type="text"> 
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="validationmsg" value="Informe a justificativa"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="maxlength" value="80"/>
							<xfweb:attribute name="size" value="80"/>
							<xfweb:attribute name="id" value="parecerRecusa"/>
						</xfweb:field>
					</td>
				</tr>
				<tr> 
					<td width="16%" nowrap="nowrap" valign="top" style="padding-top: 3px;"><div align="right">Público:&nbsp;</div></td>
					<td class="spc5"><xfweb:field name="publico" load="no" type="checkbox">
							<xfweb:attribute name="value" value="1"/>
							<xfweb:attribute name="id" value="publico"/>
							<xfweb:attribute name="validationmsg" value="Informe se o parecer é público"/>
						</xfweb:field>
					</td>
				</tr>
				<tr>
					<td colspan="2" height="30">
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnAdicionarEncaminhamentoLote"/>
						<xfweb:attribute name="caption" value="Adicionar encaminhamento"/>
						<xfweb:attribute name="description" value="Adicionar novo encaminhamento"/>
						<xfweb:attribute name="action" value="adicionarEncaminhamento()"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
					  </xfweb:xfaces>
					</td>
				</tr>
				<tr>
					<td colspan="2"><iframe name="gridEncaminharLote" id="gridEncaminharLote" src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/EncaminharProcessoGrid.jsp?${random}" style="width: 100%; height: 185px;" frameborder="0" marginheight="0" marginwidth="0" class="tabbox"></iframe></td>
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
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script type="text/javascript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
