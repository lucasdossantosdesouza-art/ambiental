<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<xfweb:template>
<xfweb:security type="request" action="VIEW" notification="yes">
<% 
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	String responsavelAtual = request.getParameter("responsavelAtual");
	Integer fkTecnicoPauta;
	if ( request.getParameter("todos")!=null){
		 fkTecnicoPauta = (responsavelAtual==null || responsavelAtual.equals("") ? null : new Integer(responsavelAtual));
		 }else{
			 fkTecnicoPauta  = (responsavelAtual==null || responsavelAtual.equals("") ? pessoa.getPkPessoa() : new Integer(responsavelAtual));
		 }
%>
<xfweb:method name="items" method="PessoaProcesso.findAllPlus" pagesize="15" >
    <xfweb:filter name="papel" value="<%=Papel.findByName("REQUERENTE").getPkPapel()%>" /> 
	<xfweb:filter name="papelOutros" value="${param.papelOutros}" type="Integer" />
	<xfweb:filter name="fkPessoa" value="${pessoaProcesso.fkPessoa}" type="Integer"/>
	<xfweb:filter name="tipoIdentificacao" value="${param.tipoIdentificacao}"/>
	<xfweb:filter name="cpf" value="${param.cpf}"/>
	<xfweb:filter name="passaporte" value="${param.passaporte}"/>
	<xfweb:filter name="cnpj" value="${param.cnpj}"/>
	<xfweb:filter name="identificacaoEstrangeira" value="${param.identificacaoEstrangeira}"/>
	<xfweb:filter name="requerente" value="${param.requerente}"/>
	<xfweb:filter name="spi" value="${param.spi}"/>
	<xfweb:filter name="numero" value="${param.numero}"/>
	<xfweb:filter name="tipoEmpreendimento" value="${param.tipoEmpreendimento}" type="Integer"/>
	<xfweb:filter name="tipoProcesso" value="${param.tipoProcesso}" type="Integer"/>
    <xfweb:filter name="licencaEmitida" value="${param.licencaEmitida}" type="Boolean"/>
    <xfweb:filter name="licencaAssinada" value="${param.licencaAssinada}" type="Boolean"/>
    <xfweb:filter name="numeroLicenca" value="${param.numeroLicenca}"/>
	<xfweb:filter name="centroInformacao" value="${param.centroInformacao}" type="Integer"/> <!-- CI que está com a Carga do Processo -->
	<xfweb:filter name="centroInformacaoPendente" value="${param.centroInformacaoPendente}" type="Integer"/><!-- CI que está Pendente de Aceite da Carga do Processo -->
	<xfweb:filter name="etapa" value="${param.etapa}" type="Integer"/>
	<xfweb:filter name="tecnico" value="${param.tecnico}" type="Integer"/> <!-- Tecnico que está Pendente de Aceite da Carga do Processo -->
	<xfweb:filter name="tecnicoCaminhoAnterior" value="${param.tecnicoCaminhoAnterior}" type="Integer"/>
	<xfweb:filter name="responsavelAtual" value="<%=fkTecnicoPauta%>" type="Integer"/> <!-- Tecnico que está com a Carga do Processo -->
	<xfweb:filter name="statusProcesso" value="${param.statusProcesso}" type="Processo.StatusProcesso"/> <!-- Status do Processo (0=Cancelado;1=Ativo) -->
    <xfweb:filter name="statusPagamento" value="${param.statusPagamento}" type="Processo.StatusPagamento"/>
	<xfweb:filter name="statusEncaminhamento" value="${param.statusEncaminhamento}" type="Caminho.StatusEncaminhamento"/>
    <xfweb:filter name="preProcesso" value="${param.preProcesso}"/>
</xfweb:method>

<%
	String papelNome = "Requerente";
	if (request.getParameter("papelOutros") != null &&  !request.getParameter("papelOutros").isEmpty()){
		papelNome = Papel.findByPrimaryKey(new Integer(request.getParameter("papelOutros"))).getNome().toLowerCase();
	}
%>

<script type="text/javascript">

</script>

<HTML>
<head>
	<title></title>
	<xfweb:xfaces name="template.head"/>
</head>
<body background="${pageContext.request.contextPath}/jsp/core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll="no" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<script>
function viewDetails() {
	xFWeb.callFacadeWithRecord(800,600,'FacadeDetalheProcesso','florestal/ProcessoAmbiental/View.jsp','items','','',1);
}

function telaFormarDigital() {
    xFWeb.callFacadeWithRecord(850, 650, 'FacadeFormarDigital','/gpla/licenca/formar.xhtml','items','','',1);
}

function defaultMinhaPauta() {
	var url = "${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/Default.jsp?ModId=${param.ModId}&responsavelAtual=${sessionScope['FLORESTAL.PESSOA'].pkPessoa}";
	location.href = url; 
}

function defaultCaixaEntrada() {
	var url = "${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/Default.jsp?ModId=${param.ModId}&tecnico=${sessionScope['FLORESTAL.PESSOA'].pkPessoa}&todos=";
	location.href = url; 
}

function defaultCaixaEntradaCI() {
	var url = "${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/Default.jsp?ModId=${param.ModId}&centroInformacaoPendente=${sessionScope['FLORESTAL.PESSOA'].propriedadesTecnico.centroInformacao.pkCentroInformacao}&todos=";
	location.href = url; 
}

function defaultCaixaSaida() {
	var url = "${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/Default.jsp?ModId=${param.ModId}&tecnicoCaminhoAnterior=${sessionScope['FLORESTAL.PESSOA'].pkPessoa}&todos=";
	location.href = url; 
}

function encaminharLote() {
	xFWeb.openWindow( 800, 500, 'EncaminharProcessoLote.jsp?ModId=' + request.QueryString('ModId'), false, "", 1);
}

function aceitarRecusarLote() {
//	xFWeb.openWindowWithRecord(800,480,'${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/ReceberProcesso.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')
	xFWeb.openWindow( 800, 460, 'AceitarRecusarLote.jsp?ModId=' + request.QueryString('ModId'), false, "", 1);
}

function defaultPreProcessos() {
    var url = "${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/Default.jsp?ModId=${param.ModId}&preProcesso=1&statusPagamento=1&etapa=1&todos=";
    location.href = url;
}

LeftPosition = (screen.width) ? (screen.width-650)/2 : 0;
TopPosition = (screen.height) ? (screen.height-450)/2 : 0;

</script>


<!-- MENU SUB MÓDULO -->
<table id="toolbar" cellspacing="0"><tbody><tr><td> 
   <table cellspacing="0"><tbody><tr onselectstart="return false"> 
      <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>

      <xfweb:security type="request" action="VIEW" notification="no">
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnView"/>
         <xfweb:attribute name="caption" value="Detalhes"/>
         <xfweb:attribute name="description" value="Detalhes"/>			
         <xfweb:attribute name="action" value="viewDetails();"/>			
         <xfweb:attribute name="icon" value="icon_details.svg"/>
      </xfweb:xfaces>
      </td>
      </xfweb:security>   

      <xfweb:security type="request" action="ENCAMINHARPASTA" notification="no">
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnEncaminharPasta"/>
         <xfweb:attribute name="caption" value="Encaminhar Pasta"/>
         <xfweb:attribute name="description" value="Encaminhar Pasta"/>			
         <xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(580,580,'EncaminharPasta.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')"/>			
         <xfweb:attribute name="icon" value=""/>						
      </xfweb:xfaces>
      </td>
      </xfweb:security>
		
      <xfweb:security type="request" action="SOLICITARPASTA" notification="no">
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnSolicitarPasta"/>
         <xfweb:attribute name="caption" value="Solicitar Pasta"/>
         <xfweb:attribute name="description" value="Solicitar Pasta"/>			
         <xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(580,580,'SolicitarPasta.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')"/>			
         <xfweb:attribute name="icon" value=""/>						
      </xfweb:xfaces>
      </td>
      </xfweb:security>
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnEtiqueta"/>
         <xfweb:attribute name="caption" value="Etiqueta"/>
         <xfweb:attribute name="description" value="Impressão da Etiqueta para Capa do Processo"/>
         <xfweb:attribute name="id" value="btnEtiqueta"/>
         <xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(800,600,'FacadeImprimirEtiqueta','','items',${param.ModId})"/>			
         <xfweb:attribute name="icon"  value="icon_print.svg" />
      </xfweb:xfaces>
      </td>
      <xfweb:security type="request" action="CANCELAR" notification="no">
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnCancelar"/>
         <xfweb:attribute name="caption" value="Cancelar"/>
         <xfweb:attribute name="description" value="Cancelar Processo"/>
         <xfweb:attribute name="id" value="btnCancelar"/>
 		 <xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Cancelar.jsp?ModId='+request.getQueryString('ModId'),'items')"/>			
		 <xfweb:attribute name="icon" value="icon_disable.svg"/>
      </xfweb:xfaces>
      </td>
	  </xfweb:security>
      <td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle"></td>

      <xfweb:security type="request" action="RETERPROCESSO,ENCAMINHARPROCESSO,FORMARPROCESSO, FORMARPROCESSODIGITAL" operator="or" notification="no">
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnEncaminhamento"/>
         <xfweb:attribute name="caption" value="Encaminhamento"/>
         <xfweb:attribute name="description" value="Opções de encaminhamento de processos"/>
         <xfweb:attribute name="action" value="showDiv('divEncaminhamento','10px');hiddenDiv('divAceitacao');hiddenDiv('divPesquisa');"/>					
         <xfweb:attribute name="icon" value="icon_arrow_down.svg"/>
      </xfweb:xfaces>
      </td>
      </xfweb:security>

       <% /**
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnAceitacao"/>
         <xfweb:attribute name="caption" value="Aceite/Recusa"/>
         <xfweb:attribute name="description" value="Opções de aceitação e recusa de processos"/>
         <xfweb:attribute name="action" value="showDiv('divAceitacao','400px');hiddenDiv('divEncaminhamento');hiddenDiv('divPesquisa');"/>					
         <xfweb:attribute name="icon" value="icon_arrow_down.svg"/>
      </xfweb:xfaces>
      </td>
        **/
        %>

      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnPesquisa"/>
         <xfweb:attribute name="caption" value="Pesquisa"/>
         <xfweb:attribute name="description" value="Opções de pesquisa de processos"/>
         <xfweb:attribute name="action" value="showDiv('divPesquisa','150px');hiddenDiv('divAceitacao');hiddenDiv('divEncaminhamento');"/>					
         <xfweb:attribute name="icon" value="icon_arrow_down.svg"/>
      </xfweb:xfaces>
      </td>
      
      <td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle"></td>
      
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnRefresh"/>
         <xfweb:attribute name="caption" value="Atualizar"/>
         <xfweb:attribute name="description" value="Atualizar Página"/>			
         <xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
         <xfweb:attribute name="icon"  value="icon_update.svg"/>
      </xfweb:xfaces>
      </td>
   </tr></tbody></table>
</td></tr></tbody></table>
<!-- / MENU SUB MÓDULO -->
<!-- SUB MENU -->
<div class="tipDiv" id="divEncaminhamento" onclick="hiddenDiv(this)">
    <table class="toolbar" cellspacing="2"><tr>
 
      <xfweb:security type="request" action="RETERPROCESSO" notification="no">
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnReterProcesso"/>
         <xfweb:attribute name="caption" value="Reter Processo"/>
         <xfweb:attribute name="description" value="Reter Processo"/>			
         <xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(580,350,'ReterProcesso.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')"/>			
         <xfweb:attribute name="icon" value="button_call.gif"/>						
      </xfweb:xfaces>
      </td>
      </xfweb:security>
      
      <xfweb:security type="request" action="ENCAMINHARPROCESSO" notification="no">
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnEncaminharProcesso"/>
         <xfweb:attribute name="caption" value="Encaminhar Processo"/>
         <xfweb:attribute name="description" value="Encaminhar Processo"/>			
         <xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(580,580,'EncaminharProcesso.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')"/>			
         <xfweb:attribute name="icon" value="button_forward.gif"/>		
      </xfweb:xfaces>
      </td>
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnEncaminharProcessoLote"/>
         <xfweb:attribute name="caption" value="Encaminhar em Lote"/>
         <xfweb:attribute name="description" value="Encaminhar Processo em Lote"/>			
         <xfweb:attribute name="action" value="encaminharLote();"/>			
         <xfweb:attribute name="icon" value="ico_nav_end.gif"/>		
      </xfweb:xfaces>
      </td>
      </xfweb:security>
      
      <xfweb:security type="request" action="FORMARPROCESSO" notification="no">
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnFormarProcesso"/>
         <xfweb:attribute name="caption" value="Formar Processo"/>
         <xfweb:attribute name="description" value="Formar Processo"/>			
         <xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(800,600,'FacadePreFormarProcesso','florestal/ProcessoAmbiental/FormarProcesso.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')"/>
         <xfweb:attribute name="icon" value="button_yes.gif"/>						
      </xfweb:xfaces>
      </td>
      </xfweb:security>

      <xfweb:security type="request" action="FORMARPROCESSODIGITAL" notification="no">
      <td>
         <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnFormarProcessoDigital"/>
         <xfweb:attribute name="caption" value="Formar Processo Digital"/>
         <xfweb:attribute name="description" value="Formar Processo Digital"/>
         <xfweb:attribute name="action" value="telaFormarDigital();"/>
         <xfweb:attribute name="icon" value="button_yes.gif"/>
         </xfweb:xfaces>
      </td>
      </xfweb:security>

      <% /**
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnCancelarEncaminhamento"/>
         <xfweb:attribute name="caption" value="Cancelar Encaminhamento"/>
         <xfweb:attribute name="description" value="Cancelar Encaminhamento"/>			
         <xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(800,600,'FacadePreCancelarEncaminhamento','florestal/ProcessoAmbiental/CancelarEncaminhamento.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1')"/>
         <xfweb:attribute name="icon"  value="icon_close.svg"/>
      </xfweb:xfaces>
      </td>
          **/
       %>

   </tr></table>
</div>
<!-- / SUB MENU -->
<!-- SUB MENU -->
<div class="tipDiv" id="divAceitacao" onclick="hiddenDiv(this)">
    <table class="toolbar" cellspacing="2"><tr>

      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnAceitar"/>
         <xfweb:attribute name="caption" value="Aceitação"/>
         <xfweb:attribute name="description" value="Aceitar/Recusar o recebimento do processo"/>
         <xfweb:attribute name="id" value="btnAceitar"/>
         <xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(500, 280, 'CaminhoLoad', 'florestal/ProcessoAmbiental/ReceberProcesso.jsp?ModId='+request.QueryString('ModId'), 'items', ${param.ModId})"/>			
         <xfweb:attribute name="icon" value="info.gif" />
      </xfweb:xfaces>
      </td>
      
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnAceitarRecusarLote"/>
         <xfweb:attribute name="caption" value="Aceitar/Recusar"/>
         <xfweb:attribute name="description" value="Aceitar/Recusar o recebimento dos processo informados"/>
         <xfweb:attribute name="id" value="btnAceitarRecusarLote"/>
         <xfweb:attribute name="action" value="aceitarRecusarLote();"/>
         <xfweb:attribute name="icon" value="info.gif" />
      </xfweb:xfaces>
      </td>
      
   </tr></table>
</div>
<!-- / SUB MENU -->
<!-- SUB MENU -->
<div class="tipDiv" id="divPesquisa" onclick="hiddenDiv(this)">
   <table class="toolbar" cellspacing="2"><tr>

      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnSearch"/>
         <xfweb:attribute name="caption" value="Localizar Processo"/>
         <xfweb:attribute name="description" value="Localizar Processo"/>			
         <xfweb:attribute name="icon"  value="icon_search.svg"/>
         <xfweb:attribute name="action" value="location.href='Search.jsp?ModId='+request.QueryString('ModId')+'&title='+request.QueryString('title')"/>		
      </xfweb:xfaces>
      </td>

      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnMinhaPauta"/>
         <xfweb:attribute name="caption" value="Minha pauta"/>
         <xfweb:attribute name="description" value="Minha pauta"/>			
         <xfweb:attribute name="icon" value="xp-icons/fr0004/gif/wi0054-16.gif"/>						
         <xfweb:attribute name="action" value="defaultMinhaPauta();"/>
      </xfweb:xfaces>
      </td>

       <% /**
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnCaixaEntrada"/>
         <xfweb:attribute name="caption" value="Caixa de Entrada"/>
         <xfweb:attribute name="description" value="Processos Encaminhados que Estão Pendentes de Aceitação"/>			
         <xfweb:attribute name="icon" value="inbox.gif"/>						
         <xfweb:attribute name="action" value="defaultCaixaEntrada();"/>		
      </xfweb:xfaces>
      </td>

      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnCaixaSaida"/>
         <xfweb:attribute name="caption" value="Caixa de Saída"/>
         <xfweb:attribute name="description" value="Processos que possuem Situação de Encaminhamento Pendentes"/>			
         <xfweb:attribute name="icon" value="inbox.gif"/>						
         <xfweb:attribute name="action" value="defaultCaixaSaida();"/>		
      </xfweb:xfaces>
      </td>
        **/%>
      <td>
      <xfweb:xfaces name="menu.button">
         <xfweb:attribute name="name" value="btnCaixaEntradaCI"/>
         <xfweb:attribute name="caption" value="Pauta Geral"/>
         <xfweb:attribute name="description" value="Processos Encaminhados para o Centro de Informação que Estão Pendentes de Aceitação"/>			
         <xfweb:attribute name="icon" value="inbox.gif"/>						
         <xfweb:attribute name="action" value="defaultCaixaEntradaCI();"/>		
      </xfweb:xfaces>
      </td>


       <xfweb:security type="request" action="VISUALIZARLISTAPREPROCESSO">
           <td>
               <xfweb:xfaces name="menu.button">
                   <xfweb:attribute name="name" value="btnViewPreProcesso"/>
                   <xfweb:attribute name="caption" value="Pré-Processos"/>
                   <xfweb:attribute name="description" value="visualizar pré-processos"/>
                   <xfweb:attribute name="action" value="defaultPreProcessos()"/>
                   <xfweb:attribute name="icon" value="clipbord.gif"/>
               </xfweb:xfaces>
           </td>
       </xfweb:security>

       <td>
           <xfweb:xfaces name="menu.button">
               <xfweb:attribute name="name" value="btnCopia"/>
               <xfweb:attribute name="caption" value="Cópia"/>
               <xfweb:attribute name="description" value="Cópia"/>
               <xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(400,200,'ZipProcesso.jsp?ModId='+request.getQueryString('ModId'),'items')"/>
               <xfweb:attribute name="icon" value="button_yes.gif"/>
           </xfweb:xfaces>
       </td>

   </tr></table>
</div>
<!-- / SUB MENU -->
<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="Processos"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id="ListHeader" border="0" cellspacing="0" cellpadding="0" width="100%">
  <tr> 
	<td width="27%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>	
			<xfweb:attribute name="column" value="processo.numero"/>			
			<xfweb:attribute name="caption" value="Processo"/>					
		</xfweb:xfaces>		
	</td>
	<td width="25%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value=""/>	
			<xfweb:attribute name="caption" value="<%=papelNome%>"/>					
		</xfweb:xfaces>
	</td>
	<td width="18%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value=""/>
			<xfweb:attribute name="caption" value="Respons&aacute;vel Atual"/>					
		</xfweb:xfaces>
	</td>
	<td width="18%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="processo.caminho.etapa.nome"/>	
			<xfweb:attribute name="caption" value="Etapa"/>					
		</xfweb:xfaces>
	</td>
	<td width="8%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>			
			<xfweb:attribute name="column" value="processo.caminho.dataEntrada"/>	
			<xfweb:attribute name="caption" value="&Uacute;lt.Intera&ccedil;&atilde;o"/>					
		</xfweb:xfaces>
	</td>
    <td width="4%" nowrap>
          <xfweb:xfaces name="grid.header">
              <xfweb:attribute name="search" value="items"/>
              <xfweb:attribute name="column" value="processo.caminho.etapa.nome"/>
              <xfweb:attribute name="description" value="Pendência Respondida"/>
              <xfweb:attribute name="caption" value=" "/>
          </xfweb:xfaces>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items" variableName="item"> 
    <tr onDblClick="xFWeb.callFacadeWithRecord(800,600,'FacadeDetalheProcesso','florestal/ProcessoAmbiental/View.jsp','items','','',1);" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkPessoaProcesso"/>"> 
      <td width="27%" align="left" nowrap>
      	<nobr><xfweb:objectAttribute name="processo.numero"/> - </nobr>
      	<nobr><xfweb:objectAttribute name="processo.empreendimento.tipoEmpreendimento.nome"/></nobr>
      </td>
      <td width="25%" align="left" nowrap><nobr><xfweb:objectAttribute name="pessoa.nomePessoa"/></nobr></td>
        <td width="20%" align="left" nowrap>
 	    <c_rt:choose>
				<c_rt:when test="${item.processo.caminho.tecnico.nome != null &&
									item.processo.caminho.tecnico.propriedadesTecnico.centroInformacao.nome != null}">
						<nobr><xfweb:objectAttribute name="processo.caminho.tecnico.nome"/> - </nobr>
				    	<nobr><xfweb:objectAttribute name="processo.caminho.tecnico.propriedadesTecnico.centroInformacao.sigla"/></nobr>

				</c_rt:when>
				<c_rt:when test="${item.processo.caminho.centroInformacao.nome != null}">
				      	<nobr><xfweb:objectAttribute name="processo.caminho.centroInformacao.nome"/></nobr>
				</c_rt:when>
				<c_rt:otherwise>
				      	<nobr> --- </nobr>
				</c_rt:otherwise>
		</c_rt:choose>
        </td>
      <td width="16%" align="left" nowrap><nobr><xfweb:objectAttribute name="processo.caminho.etapa.nome"/></nobr></td>
      <td width="8%" align="right" nowrap><nobr><xfweb:objectAttribute name="processo.caminho.dataEntrada" mask="Date"/></nobr></td>

        <td width="4%" align="center" nowrap>
            <nobr>
                <c:choose>
                    <c:when test="${item.processo.aberta}">
                        <img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imagespendencia/0.gif" title="Pendência Aberta"/>
                    </c:when>
                    <c:when test="${item.processo.respondida}">
                        <img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imagespendencia/3.gif" title="Pendência Respondida"/>
                    </c:when>
                    <c:when test="${!item.processo.aberta and !item.processo.respondida and item.processo.temLicencaAssinada}">
                        <img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imgs/documentoAssinado.png"
                             width="20" title="Assinado Digitalmente"/>
                    </c:when>
                    <c:otherwise >
                        ---
                    </c:otherwise>
                </c:choose>
            </nobr>
        </td>
      <tr>
          <td height="1" colspan="8" width="100%" class="separatorLine"></td>
      </tr>

	</tr>
  </xfweb:method-result>
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
<xfweb:method-no-result method="items">
  <table border="0" cellpadding="0" cellspacing="0" width="100%">
	<TR>
	  <TD align="center" height="50" width="100%"> Não existem registros associados. </TD>
	</TR>
  </table>
</xfweb:method-no-result>
<!-- / SEM REGISTRO -->
</div>
<!-- RODAPÉ -->
<xfweb:method-pagination method="items" caption="registro(s)"/>
<!-- / RODAPÉ -->
</body>
</HTML>
</xfweb:security>
</xfweb:template>