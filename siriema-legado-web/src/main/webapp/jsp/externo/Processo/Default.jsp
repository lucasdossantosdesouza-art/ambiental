<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<xfweb:template>
<xfweb:security type="request" action="VIEWPROCESSOS" notification="yes">
<%String papelNome = (String) request.getAttribute("papelNome");%>
<xfweb:method name="items" method="PessoaProcesso.findAllPlus" pagesize="15" >
	<xfweb:filter name="pkPessoa" value="${sessionScope['FLORESTAL.PESSOA'].pkPessoa}" type="Integer"/>
	<xfweb:filter name="tipoIdentificacao" value="${param.tipoIdentificacao}" />
	<xfweb:filter name="spi" value="${param.spi}" />
	<xfweb:filter name="requerente" value="${param.requerente}" />
	<xfweb:filter name="papel" value="${papel}" type="Integer" />
	<xfweb:filter name="numero" value="${param.numero}" />
	<xfweb:filter name="cpf" value="${param.cpf}" />
	<xfweb:filter name="cnpj" value="${param.cnpj}" />
	<xfweb:filter name="numeroImasul" value="${param.numeroImasul}" />
	<xfweb:filter name="tipoEmpreendimento" value="${param.tipoEmpreendimento}" type="Integer"/>
	<xfweb:filter name="tipoProcesso" value="${param.tipoProcesso}" type="Integer"/>
	<xfweb:filter name="centroInformacao" value="${param.centroInformacao}" type="Integer" />
	<xfweb:filter name="etapa" value="${param.etapa}" type="Integer" />
	<xfweb:filter name="tecnico" value="${param.tecnico}" type="Integer" />
	<xfweb:filter name="statusProcesso" value="${statusProcesso}" />
</xfweb:method>

<script type="text/javascript">
	
	function newProcesso(){
		xFWeb.openWindow(800, 705, '${pageContext.request.contextPath}/jsp/externo/Processo/Etapa1.jsp?ModId=${param.ModId}', '1', window, '1');
	}
	function viewDetails() {
		xFWeb.callFacadeWithRecord(800, 600, 'FacadeDetalheProcesso', 'externo/Processo/View.jsp', 'items', '', '', 1, '${param.ModId}');
	}

	// exibi e esconde divs
	LeftPosition = (screen.width) ? (screen.width-650)/2 : 0;
	TopPosition = (screen.height) ? (screen.height-450)/2 : 0;
	
	function printLicenca() {
		xFWeb.openWindow(850, 650, '${pageContext.request.contextPath}/outside/licenca/imprimir.xhtml?OId='+xFWebSearch.getRecordId('items'), 0, window, '1');
	}

    function guiaRecolhimento() {
        xFWeb.openWindow(850, 650, '${pageContext.request.contextPath}/outside/licenca/guia_recolhimento.xhtml?OId='+xFWebSearch.getRecordId('items'), 0, window, '1');
    }
</script>

<HTML>
<head>
	<title></title>
	<xfweb:xfaces name="template.head"/>
</head>
<body background="${pageContext.request.contextPath}/jsp/core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll="no" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU SUB MÓDULO -->
<table id="toolbar" cellspacing="0">
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing="0">
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
	    <xfweb:security type="request" action="VIEWPROCESSOS" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNewProcesso"/>
			<xfweb:attribute name="caption" value="Novo"/>	
			<xfweb:attribute name="description" value="Novo Processo"/>			
			<xfweb:attribute name="action" value="newProcesso()"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>   
		<xfweb:security type="request" action="VIEWPROCESSOS" notification="no">
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEditProcesso"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Processo"/>			
			<xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(800,600,'FacadePreEditProcesso','externo/Processo/Edit.jsp','items','','',1,'${param.ModId}');"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>   
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnView"/>
			<xfweb:attribute name="caption" value="Detalhes"/>
			<xfweb:attribute name="description" value="Detalhes"/>			
			<xfweb:attribute name="action" value="viewDetails();"/>			
			<xfweb:attribute name="icon" value="icon_details.svg"/>
		  </xfweb:xfaces>
		</td>
	    <xfweb:security type="request" action="VIEWPROCESSOS" notification="no">
		 <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnSearch"/>
			<xfweb:attribute name="caption" value="Localizar"/>
			<xfweb:attribute name="description" value="Localizar Processo"/>			
			<xfweb:attribute name="action" value="window.location.href='${pageContext.request.contextPath}/jsp/externo/Processo/Search.jsp?ModId=${param.ModId }'"/>
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
		  </xfweb:xfaces>
		</td>
		</xfweb:security>
			<xfweb:security type="request" action="VIEWPROCESSOS" notification="no">
				<td>
					<xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnGuia"/>
						<xfweb:attribute name="caption" value="Guia Recolhimento"/>
						<xfweb:attribute name="description" value="Guia Recolhimento"/>
						<xfweb:attribute name="action" value="guiaRecolhimento(); "/>
						<xfweb:attribute name="icon" value="barcode.gif"/>
					</xfweb:xfaces>
				</td>
			</xfweb:security>
		<td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle"></td>

		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnImprimir"/>
				<xfweb:attribute name="caption" value="Imprimir"/>
				<xfweb:attribute name="description" value="Opções de impressão de processos"/>
				<xfweb:attribute name="action" value="showDiv('divImprimir','150px');"/>
				<xfweb:attribute name="icon" value="icon_arrow_down.svg"/>
			</xfweb:xfaces>
		</td>
       <td><img height="20" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width="12" align="absMiddle"></td>
		 <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnExcluir"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir PRÉ-PROCESSO"/>			
			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'${pageContext.request.contextPath}/jsp/externo/Processo/Delete.jsp','items')"/>
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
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
        </tr>
        </tbody>
      </table>
    </td>
  </tr>
  </tbody>
</table>
<!-- MENU NEW -->
<!-- SUB MENU -->
<div class="tipDiv" id="divImprimir" onclick="hiddenDiv(this)">
	<table class="toolbar" cellspacing="2"><tr>

		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnImprimirCertificadoFormalizado"/>
				<xfweb:attribute name="caption" value="Certificado de Formalização"/>
				<xfweb:attribute name="description" value="Certificado de Formalização"/>
				<xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(800,600,'FacadeImprimeCertificadoFormalizado','','items','','',1,${param.ModId})"/>
				<xfweb:attribute name="icon"  value="icon_print.svg"/>
			</xfweb:xfaces>
		</td>
		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnImprimir"/>
				<xfweb:attribute name="caption" value="Requerimento"/>
				<xfweb:attribute name="description" value="Requerimento"/>
				<xfweb:attribute name="action" value="xFWeb.callFacadeWithRecord(800,600,'FacadeImprimeRequerimento','','items','','',1,${param.ModId})"/>
				<xfweb:attribute name="icon"  value="icon_print.svg"/>
			</xfweb:xfaces>
		</td>
		<td>
			<xfweb:xfaces name="menu.button">
				<xfweb:attribute name="name" value="btnImprimirLicenca"/>
				<xfweb:attribute name="caption" value="Licença"/>
				<xfweb:attribute name="description" value="Licença"/>
				<xfweb:attribute name="action" value="printLicenca();"/>
				<xfweb:attribute name="icon"  value="icon_print.svg"/>
			</xfweb:xfaces>
		</td>

	</tr></table>
</div>
<!-- / SUB MENU -->


<!-- / MENU SUB MÓDULO -->
<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="Processos"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id="ListHeader" border="0" cellspacing="0" cellpadding="0" width="100%">
  <tr> 
	<td width="9%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>	
			<xfweb:attribute name="column" value="processo.numero"/>			
			<xfweb:attribute name="caption" value="Processo"/>					
		</xfweb:xfaces>		
	</td>
	<td width="19%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="processo.tipoProcesso.nome"/>	
			<xfweb:attribute name="caption" value="Tipo"/>
		</xfweb:xfaces>
	</td>
	<td width="30%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>
			<xfweb:attribute name="column" value="processo.empreendimento.nome"/>	
			<xfweb:attribute name="caption" value="Empreendimento"/>					
		</xfweb:xfaces>
	</td>
	<td width="20%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="column" value="pessoa.nomePessoa"/>	
			<xfweb:attribute name="caption" value="<%=papelNome%>"/>	
		</xfweb:xfaces>
	</td>
	<td width="10%" nowrap>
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
			  <xfweb:attribute name="column" value="processo.caminho.dataEntrada"/>
			  <xfweb:attribute name="caption" value=" "/>
		  </xfweb:xfaces>
	  </td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList">
<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items" variableName="item">  
    <tr onDblClick="xFWeb.callFacadeWithRecord(800,600,'FacadeDetalheProcesso','externo/Processo/View.jsp','items','','',1,'${param.ModId}');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkPessoaProcesso"/>">
      <td width="9%" align="left" nowrap>
      	<nobr><xfweb:objectAttribute name="processo.numero"/></nobr>
      </td>
      <td width="19%" align="left" nowrap> 
      	<nobr><xfweb:objectAttribute name="processo.tipoProcesso.nome"/></nobr>
      </td>
      <td width="30%" align="left" nowrap>
      	<nobr><xfweb:objectAttribute name="processo.empreendimento.nome"/></nobr>
      </td>
      <td width="20%" align="left" nowrap> <nobr><xfweb:objectAttribute name="pessoa.nomePessoa"/></nobr></td>
      <td width="10%" align="left" nowrap><nobr><xfweb:objectAttribute name="processo.caminho.etapa.nome"/></nobr></td>
      <td width="8%" align="left" nowrap><nobr><xfweb:objectAttribute name="processo.caminho.dataEntrada" mask="Date"/></nobr></td>
	  <td width="4%" align="center" colspan="2">
		  <c:choose>
			  <c:when test="${item.processo.aberta}">
				  <img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imagespendencia/0.gif" title="Pendência Aberta"/>
			  </c:when>
			  <c:when test="${!item.processo.aberta and !item.processo.respondida and item.processo.temLicencaAssinadaVisaoExterna}">
				  <img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imgs/documentoAssinado.png"
					   width="20" title="Assinado Digitalmente"/>
			  </c:when>
			  <c:otherwise >
				  ---
			  </c:otherwise>
		  </c:choose>
		</td>

	</tr>
	<tr>
		<td height="1" colspan="9" width="100%" class="separatorLine"></td>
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
<!-- RODAPÉ -->${participes }
<xfweb:method-pagination method="items" caption="registro(s)"/>
<!-- / RODAPÉ -->
</body>

<script language="javascript">
setCookie("ckparticipantes"," ",1);
</script>
<c_rt:set scope="session" var="participes" value="<%=null %>" />
</HTML>
</xfweb:security>
</xfweb:template>
