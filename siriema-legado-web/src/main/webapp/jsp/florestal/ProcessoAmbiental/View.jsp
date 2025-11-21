<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib tagdir="/WEB-INF/tags/processo" prefix="processo" %>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
 
<% 
	Processo processo = PessoaProcesso.findByPrimaryKey(new Integer(request.getParameter("OId"))).getProcesso(); 
	request.setAttribute("processo", processo);
	request.setAttribute("processoCarga", processo); //Utilizado apenas para a verificação de Carga em Condicionantes Especifica
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
%>
<c:if test="${empty param.numeroAba}">
	<c:set var="aba" target="" value="1"></c:set>	
</c:if>
<c:if test="${!empty param.numeroAba}">
	<c:set var="aba" target="" value="${param.numeroAba}"></c:set>	
</c:if>

<c:if test="${empty param.activeParecer}">
	<c:set var="activeParecer" target="" value="1"></c:set>	
</c:if>
<c:if test="${!empty param.activeParecer}">
	<c:set var="activeParecer" target="" value="${param.activeParecer}"></c:set>	
</c:if>

<c:set var="processo" target="" value="<%=processo %>"></c:set>
<c:if test="${processo!=null}">
	<xfweb:method name="participantes" method="PessoaProcesso.findAll" sort="processo.numero" pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
	</xfweb:method>
	<xfweb:method name="caminhos" method="Caminho.findAll" sort="dataEntrada" pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
	</xfweb:method>
	<xfweb:method name="pareceres" method="ParecerProcesso.findAll" sort="data" pagesize="9999">
		<xfweb:filter name="pkProcesso" value="${processo.pkProcesso}"/>
		<xfweb:filter name="statusParecer" value="${activeParecer}" type="Integer"/>
	</xfweb:method>
	<xfweb:method name="documentos" method="ProcessoDocumento.findAll" sort="documento.nome" pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
		<xfweb:filter name="ativo" value="${true}" type="Boolean"/>
	</xfweb:method>
	<xfweb:method name="pendencias" method="PendenciaProcesso.findAll" sort="data" pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
	</xfweb:method>
	<xfweb:method name="licencas" method="Licenca.findAll" sort="dataExpedicao desc" pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
	</xfweb:method>
	<xfweb:method name="condicionantesEspecifica" method="CondicionanteEspecifica.findAll" sort="numero" pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
	</xfweb:method>
	<xfweb:method name="tipoProcessoTipoEmpreendimentoCondicionantesGerais" method="TipoProcessoTipoEmpreendimentoCondicionanteGeral.findAll" sort="condicionanteGeral.numero" pagesize="9999">
		<xfweb:filter name="tipoProcesso.pkTipoProcesso" value="${processo.tipoProcesso.pkTipoProcesso}"/>
		<xfweb:filter name="tipoEmpreendimento.pkTipoEmpreendimento" value="${processo.empreendimento.tipoEmpreendimento.pkTipoEmpreendimento}"/>
	</xfweb:method>
</c:if>
<c:if test="${processo!=null}">
	<xfweb:method name="imoveis" method="EmpreendimentoImovel.findAll" sort="imovel.nome" pagesize="9999">
		<xfweb:filter name="empreendimento.pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}"/>
	</xfweb:method>

	<xfweb:method name="empreendimentosCar" method="CarLegado.findByIdEmpreendimento" sort="id" pagesize="9999">
		<xfweb:filter name="idEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}"/>
	</xfweb:method>
</c:if>


<xfweb:template>
	<html>
	<head>
    	<title>Detalhes do Processo</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
		<script language="javascript" src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/js/processo.jsp?ModId=${param.ModId}" ></script>
		<script language="javascript" src="${pageContext.request.contextPath}/jsp/core/js/BitmapButtons.js"></script>
		<script language="javascript" src="${pageContext.request.contextPath}/jsp/commons/download/download.js"></script>
    	<link rel=stylesheet href="${pageContext.request.contextPath}/jsp/core/theme/Default/Css/xIntranetStyle.css" type="text/css">
    </head>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0"
	onload="maximizar()">

		<script language="javascript">
		<% 
			List<Imovel> imoveis = processo.getEmpreendimento().getListImoveis();
			String imoveisId = "";	
			for(Imovel i : imoveis){
				if(!imoveisId.contains(i.getPkImovel().toString())){
					imoveisId += i.getPkImovel().toString()+",";
				}
			}
		%>

        function maximizar() {
            window.moveTo(-4, -4);
            window.resizeTo(screen.availWidth + 8, screen.availHeight + 8);
        }

		function visualizaMapa(){
			var imovelID = "<%=imoveisId %>";
			if(imovelID.length < 1){
				imovelID = "0";
			}
			constroiURL('${processo.empreendimento.pkEmpreendimento}', imovelID);
		}

        function impedirEdicaoCAR(){
            xFWeb.openWindow(850, 650, '${pageContext.request.contextPath}/gpla/empreendimentocar/bloqueio_edicao_car.xhtml?CarId=${processo.empreendimento.car_id}&NumProcesso=${processo.numero}','', 0, window, '1');
        }

        function visualizaMapaARCGIS(){
            xFWeb.openWindow(850, 650,
                '${pageContext.request.contextPath}/mapa/draw/map.xhtml?&empreendimentoId=${processo.empreendimento.pkEmpreendimento}&munId=${processo.empreendimento.listMunicipios.get(0).pkMunicipio}&carId=${processo.empreendimento.car_id}&versao=${empty processo.empreendimento.listImoveis ? null : processo.empreendimento.listImoveis.get(0).versao}');
		}

		function alterarBlocoDetalhamento() {
			var url = xFWeb.getFacadeURL("BlocoDetalhamentoLoad", "florestal/ProcessoAmbiental/EditarBlocoDetalhamento.jsp", "", "", "ModId=${param.ModId}");
			url = url.replace( "XFWEB_OID=&", "XFWEB_OID=${processo.pkProcesso}&" );
			xFWeb.openWindow( 800, 600, url, false, "", 1);
		}
		
		function reload(numeroAba) {
			var url = location.href
			var pos = url.indexOf('numeroAba');
			
			if(pos != -1) {
				location.href = url.replace(/(numeroAba=[0-9]+)/,'numeroAba='+numeroAba) 
			} else {
				location.href = url + "&numeroAba=" + numeroAba;
			}
		}

        function deletarDocumento() {
            xFWeb.callFacadeWithRecord(800,350,'FacadeDeleteProcessoDocumento','florestal/ProcessoAmbiental/DeleteDocumento.jsp?ModId=${param.ModId}&OId=${param.OId}','documentos','','',1,'${param.ModId}');
        }

        function gerarPdfProcessoDigital(indice) {
            xFWeb.openWindow(700, 450, '${pageContext.request.contextPath}/gpla/processodigital/imprimir.xhtml?processo=${processo.pkProcesso}&indice='+indice, '1', window, '0');
        }

		</script>

		<!-- MENU -->
		<table id="toolbar" cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
								<xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnCancel"/>
									<xfweb:attribute name="caption" value="Fechar"/>
									<xfweb:attribute name="description" value="Fechar"/>
									<xfweb:attribute name="action" value="window.close()"/>
									<xfweb:attribute name="icon"  value="icon_close.svg"/>
								</xfweb:xfaces>
							</td>
							<c:if test="${not empty processo.empreendimento.shapeFileSHP }" >

								<td>
									<xfweb:xfaces name="menu.button">
										<xfweb:attribute name="name" value="btnMapArcGis"/>
										<xfweb:attribute name="caption" value="Mapa no ARCGIS"/>
										<xfweb:attribute name="description" value="Visualizar Mapa do Empreendimento com a ferramenta ARCGIS"/>
										<xfweb:attribute name="action" value="visualizaMapaARCGIS()"/>
										<xfweb:attribute name="icon" value="icon_edit.svg"/>
									</xfweb:xfaces>
								</td>
								<c:if test="${((processo.tipoProcesso.nome.equals('AA - AUTORIZAÇÃO AMBIENTAL')
									|| processo.tipoProcesso.nome.equals('RAA - RENOVAÇÃO DE AUTORIZAÇÃO AMBIENTAL'))
									&& processo.dataFormacao!=null) || processo.caminho.etapa.nome.equals('Etapa Única')}">
									<xfweb:security type="request" action="IMPRIMIRPROCESSODIGITAL"  notification="no">
										<td>
											<xfweb:xfaces name="menu.button">
												<xfweb:attribute name="name" value="btnImprimirProcesso"/>
												<xfweb:attribute name="caption" value="Gerar PDF do Processo"/>
												<xfweb:attribute name="description" value="Gerar o PDF completo do processo."/>
												<xfweb:attribute name="action" value="gerarPdfProcessoDigital(false)"/>
												<xfweb:attribute name="icon"  value="icon_print.svg"/>
											</xfweb:xfaces>
										</td>
									</xfweb:security>
								</c:if>

							</c:if>						
							<c:if test="${empty processo.empreendimento.shapeFileSHP }" >
								<td>
															
							  <table style="height:100%" border="0" cellpadding="0" cellspacing="0">
									<tr>
										<td class="toolBarButton" height="100%" id="btnMapFail" title="Mapa do empreendimento não informado."><img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/alert.gif">&nbsp;Mapa não informado.</td>
									</tr>
									</table>
								</td>
							</c:if>
							<c:if test="${not empty processo.empreendimento.car_id}">
								<td>
									<xfweb:xfaces name="menu.button">
										<xfweb:attribute name="name" value="btnStopEditCAR"/>
										<xfweb:attribute name="caption" value="Impedir edição do CAR"/>
										<xfweb:attribute name="description" value="Impedir a edição ou a retificação do CAR vinculado ao processo."/>
										<xfweb:attribute name="action" value="impedirEdicaoCAR()"/>
										<xfweb:attribute name="icon" value="page_white_paintbrush.png"/>
									</xfweb:xfaces>
								</td>
							</c:if>

							<xfweb:security type="request" action="INSERTCOMENTARIO" notification="no">
								<td>
									<xfweb:xfaces name="menu.button">
										<xfweb:attribute name="name" value="btnInserirDespacho"/>
										<xfweb:attribute name="caption" value="Despacho"/>
										<xfweb:attribute name="description" value="Inserir um Despacho no Processo"/>
										<xfweb:attribute name="action" value="xFWeb.openWindow(800, 600, '${pageContext.request.contextPath}/gpla/despacho/default.xhtml?processo=${param.OId}&OId=${param.OId}','1', window, '0');"/>
										<xfweb:attribute name="icon" value="page_white_paintbrush.png"/>
									</xfweb:xfaces>
								</td>
							</xfweb:security>

							<td>
								<xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnInserirOficioPendencia"/>
									<xfweb:attribute name="caption" value="Ofício de Pendência"/>
									<xfweb:attribute name="description" value="Inserir um Ofício de Pendência no Processo"/>
									<xfweb:attribute name="action" value="xFWeb.openWindow(800, 600, '${pageContext.request.contextPath}/gpla/oficiopendencia/default.xhtml?processo=${processo.pkProcesso}&OId=${param.OId}','1', window, '0');"/>
									<xfweb:attribute name="icon" value="page_white_paintbrush.png"/>
								</xfweb:xfaces>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<!-- / MENU -->
		<!-- SUB MENU -->
		<%--<div class="tipDiv" id="divImprimirProcessoDigital" onclick="hiddenDiv(this)">--%>
			<%--<table class="toolbar" cellspacing="2" align="center"><tr>--%>
				<%--&lt;%&ndash;<td>&ndash;%&gt;--%>
					<%--&lt;%&ndash;<xfweb:xfaces name="menu.button">&ndash;%&gt;--%>
						<%--&lt;%&ndash;<xfweb:attribute name="name" value="btnPdfProcesso"/>&ndash;%&gt;--%>
						<%--&lt;%&ndash;<xfweb:attribute name="caption" value="Gerar PDF com índice"/>&ndash;%&gt;--%>
						<%--&lt;%&ndash;<xfweb:attribute name="description" value="Gerar o PDF completo do processo com índice."/>&ndash;%&gt;--%>
						<%--&lt;%&ndash;<xfweb:attribute name="action" value="gerarPdfProcessoDigital(true)"/>&ndash;%&gt;--%>
						<%--&lt;%&ndash;<xfweb:attribute name="icon"  value="icon_print.svg"/>&ndash;%&gt;--%>
					<%--&lt;%&ndash;</xfweb:xfaces>&ndash;%&gt;--%>
				<%--&lt;%&ndash;</td>&ndash;%&gt;--%>
				<%--<td>--%>
					<%--<xfweb:xfaces name="menu.button">--%>
						<%--<xfweb:attribute name="name" value="btnPdfProcesso2"/>--%>
						<%--<xfweb:attribute name="caption" value="Gerar PDF sem índice"/>--%>
						<%--<xfweb:attribute name="description" value="Gerar o PDF completo do processo sem índice."/>--%>
						<%--<xfweb:attribute name="action" value="gerarPdfProcessoDigital(false)"/>--%>
						<%--<xfweb:attribute name="icon"  value="icon_print.svg"/>--%>
					<%--</xfweb:xfaces>--%>
				<%--</td>--%>
			<%--</tr></table>--%>
		<%--</div>--%>
		<!-- / SUB MENU -->
		<!-- Mensagem -->
   		<%
  			if(processo.getCienciaAlteracaoNome() != null){
				if(processo.getCienciaAlteracaoNome()){
					if(processo.getCaminho().getTecnico() != null){
						if(pessoa.getPkPessoa().equals(processo.getCaminho().getTecnico().getPkPessoa())){
		%>
			<xfweb:form model="Processo" facade="ProcessoCienciaUpdate" destiny="EncaminhasProcesso.jsp">
				<xfweb:field name="processoCiencia" load="no" type="hidden">
					<xfweb:attribute name="value" value="<%=processo.getPkProcesso().toString()%>"/>
					<xfweb:attribute name="id" value="processoCiencia" />
				</xfweb:field>

				<table width="100%" border="0" cellspacing="0" cellpadding="0">
				 	<tr>
				    	<td width="10">&nbsp;</td>
				    	<td>
							<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
							<tr>
								<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
							</tr>
							</table>
							<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="6" height="40" id="tblMain" >
								<tr>
									<td width="10">&nbsp;</td>
						            <td width="40" height="20%" >
							            <div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Information.gif" width='32' height='32'></div>
						            </td>
									<td style=" padding-right: 24px; font-weight:bold"  > O Requerente deste processo realizou uma Alteração de Nome / Razão Social. Caso deseje visualizar o Nome / Razão Social anterior, acesse os detalhes da Pessoa! </td>
									<td>
							
										<table border="0" cellspacing="0" cellpadding="0" align="left">
											<tr onselectstart="return false" onClick="atualizaCienciaProcesso()" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
			
	           									<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
												<td class="cursortext"  width="35" align="center"><span><nobr>OK</nobr></span></td>
			
	           									<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
											</tr>
										</table>
							
									</td>
								</tr>
							</table>
							<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
								<tr>
									<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
								</tr>
							</table>
				    	</td>
						<td width="10">&nbsp;</td>
					</tr>
				</table>
				
			</xfweb:form>
			<%
							}
						}
					}
				}
			%>
		<!-- / Mensagem -->
		<!-- TABs -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
<tr>
	<td>
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
    	<td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
 	</tr>
 	<tr>
    	<td width="10">&nbsp;</td>
    	<td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
		    <td align="left" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif" style="padding-left:12px;" nowrap>
		    <table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
		    <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		        <td align="center">Dados Gerais</td>
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		    </tr>
		    </table>
		    <table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
		    <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2">
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		        <td align="center">Resumo Técnico</td>
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		    </tr>
		    </table>
		    <table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
		    <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3">
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		        <td align="center">Empreendimento</td>
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		    </tr>
		    </table>
		    <table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
		    <tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabAba_4">
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		        <td align="center">Imóveis</td>
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		    </tr>
		    </table>
		    <table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
		    <tr onClick="xFWeb.Tab(this,'tabDados',5)" id="tabAba_5">
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		        <td align="center">Pessoas</td>
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		    </tr>
		    </table>
			<table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
			<tr onClick="xFWeb.Tab(this,'tabDados',6)" id="tabAba_6">
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
				<td align="center">Encaminhamentos</td>
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
			</tr>
			</table>
			<table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData" <c:if test="${not empty processo.dataFormacao}"> style="display: none" </c:if> >
			<tr onClick="xFWeb.Tab(this,'tabDados',7)" id="tabAba_7">
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
				<td align="center">Pendências</td>
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
			</tr>
			</table>
		    </td>
		</tr>
		</table>
		<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="2" colspan="3"></td>
		</tr>
		</table>
		<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
		</tr>
		</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
	</table>
	</td>
</tr>
</table>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
<tr>
	<td>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td height="2" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="2"></td>
	</tr>
	<tr>
    	<td width="10">&nbsp;</td>
    	<td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif" style="padding-left:6px;">
			<table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
			<tr onClick="xFWeb.Tab(this,'tabDados',8)" id="tabAba_8">
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
				<td align="center">Pareceres</td>
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
			</tr>
			</table>
			<table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
			<tr onClick="xFWeb.Tab(this,'tabDados',9)" id="tabAba_9">
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
				<td align="center">Documentos</td>
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
			</tr>
			</table>
			<table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
		    <tr onClick="xFWeb.Tab(this,'tabDados',10)" id="tabAba_10">
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		        <td align="center">Licenças/Autorizações</td>
		        <td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
		    </tr>
			</table>
			<table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
			<tr onClick="xFWeb.Tab(this,'tabDados',11)" id="tabAba_11">
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
				<td align="center">Condicionantes Especificas</td>
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
			</tr>
			</table>
			<table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
			<tr onClick="xFWeb.Tab(this,'tabDados',12)" id="tabAba_12">
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
				<td align="center">Condicionantes Gerais</td>
				<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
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
		</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
	</table>
	</td>
</tr>
</table>
    <!-- / DIV TAB -->
	<!-- DADOS GERAIS -->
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
											<td width="16%" nowrap="nowrap"> <div align="right">Tipo do Processo:&nbsp;</div></td>
											<td colspan="4">&nbsp;<strong> 
												<c:if test="${!empty processo}">
													 ${processo.tipoProcesso.nome}
												</c:if></strong>
											</td>
										</tr>
										<tr></tr><tr></tr><tr></tr>
										<tr> 
											<td width="16%" nowrap="nowrap"> <div align="right">Número:&nbsp;</div></td>
											<td colspan="4">&nbsp;<strong> 
												<c:if test="${!empty processo}">
													 ${processo.numero}
												</c:if></strong>
	
											</td>
										</tr>
										<tr></tr><tr></tr><tr></tr>
										<tr> 
											<td width="16%" nowrap="nowrap"> <div align="right">SPI:&nbsp;</div></td>
											<td colspan="4">&nbsp;<strong> 
												<c:if test="${!empty processo}">
													 ${processo.spi}
												</c:if></strong>
	
											</td>
										</tr>
										<tr></tr><tr></tr><tr></tr>
										<tr> 
											<td width="16%" nowrap="nowrap"> <div align="right">Data de Formação:&nbsp;</div></td>
											<td colspan="4">&nbsp;<strong> 
												<c:if test="${!empty processo}">
													<c:if test="${processo.dataFormacao != null}">
                                 						<fmt:formatDate pattern="dd/MM/yyyy" value="${processo.dataFormacao}" />
													</c:if>
													<c:if test="${processo.dataFormacao == null}">
														 Processo Não Formado
													</c:if>
												</c:if></strong>
	
											</td>
										</tr>
										<c:if test="${!empty processo && processo.tipoProcesso.cobranca=='Emissao_Boleto'}">
										<tr></tr><tr></tr><tr></tr>
										<tr> 
											<td width="16%" nowrap="nowrap"> <div align="right">Situação do Pagamento:&nbsp;</div></td>
											<td colspan="4">&nbsp;<strong> 
													<c:if test="${processo.statusPagamento != null}">
                                 						${processo.statusPagamento.nome }
													</c:if>
													<c:if test="${processo.statusPagamento == null}">
														Em Aberto
													</c:if>
												</strong>
	
											</td>
										</tr>
										</c:if>
										
										<c:if test="${processo.cienciaAlteracaoNome != null}">
										<tr>
											<td width="16%" nowrap="nowrap"> <div align="right">Informação:&nbsp;</div></td>
											<td colspan="4">&nbsp;<strong>
											<br>
                                				O Requerente deste processo realizou uma Alteração de Razão Social, caso deseje visualizar o Nome / Razão Social anterior, acesse os detalhes da Pessoa.
												</strong>
											</td>
										</tr>	
										</c:if>
										
										<tr></tr><tr></tr><tr></tr>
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
	<!-- DADOS GERAIS -->
	<!-- RESUMO TECNICO-->	
	<div id="tabDados_2" class="tabDataDiv">
    	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td>
						<c:forEach items="${blocos}" var="item">
					 		<processo:cargaProcesso processo="${processo}" >
							<div>
							<xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnAlterarBlocoDetalhamento"/>
								<xfweb:attribute name="id" value="botaoAlterarBlocoDetalhamento"/>
								<xfweb:attribute name="caption" value="Alterar"/>
								<xfweb:attribute name="description" value="Alterar Bloco de Detalhamento"/>			
								<xfweb:attribute name="icon"  value="icon_save.svg"/>
								<xfweb:attribute name="action" value="alterarBlocoDetalhamento()"/>
							</xfweb:xfaces>
							</div>
							</processo:cargaProcesso>
							<c:import url="${item.url}View.jsp" />
						</c:forEach>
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
	<!-- Empreendimento -->
	<div id="tabDados_3" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10"></td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td> <%@ include file="/jsp/florestal/Empreendimento/View.jsp" %> </td>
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
	<!-- imoveis -->
	<div id="tabDados_4" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10"></td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td>
								<c:if test="${empty processo.empreendimento.car_id}">
									<%@ include file="/jsp/florestal/ProcessoAmbiental/Imovel/View.jsp" %>
								</c:if>
								<c:if test="${not empty processo.empreendimento.car_id}">
									<%@ include file="/jsp/florestal/ProcessoAmbiental/Car/View.jsp" %>
								</c:if>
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
	<!-- pessoas -->
	<div id="tabDados_5" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10"></td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td> <%@ include file="/jsp/florestal/ProcessoAmbiental/Pessoa/View.jsp" %> </td>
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
	<!-- Encaminhamentos do Processo  -->	
	<div id="tabDados_6" class="tabDataDiv">
		<c:set var="processoFormado" value=""/>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td> 
								<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
									<xfweb:method-result method="caminhos" variableName="caminho">
										<tr>
											<c:choose>
												<c:when test="${caminho.caminhoAnterior == null}" >
  													  <tr bgcolor="#DBE9E9" width="100%" align="left" height="20" ><strong> Pré-Processo ${caminho.processo.numero} - </strong> Solicitado Via Internet por <strong>
  													  	${caminho.processo.pessoa.nomePessoa}
   													  </strong> em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/></tr>
													  <td width="100%" align="left" height="20" ><hr></hr></td>
												</c:when>

												<c:when test="${caminho.caminhoAnterior != null}" >
													<c:if test="${caminho.comentario == 'Processo formado.'}" >
  													 	 <c:set var="processoFormado" value="yes"/> 
	  	 										    </c:if>
													<c:if test="${empty processoFormado}"> 
														<c:if test="${caminho.dataRetencao != null}" >
															<td bgcolor="#DBE9E9" width="100%" align="left" colspan="2" height="20"><strong> ${caminho.tecnico.propriedadesTecnico.centroInformacao.sigla } - Retido por </strong> ${caminho.tecnico.nome } em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/></td>
															<tr>
																<td width="100%" align="left" colspan="2" ><i> ${caminho.comentario}</i><hr></hr> </td>
															</tr>													 
														</c:if>
														<c:if test="${caminho.dataRetencao == null}" >
															<c:set var="statusEncaminhamento_Aceito" value="<%=Caminho.StatusEncaminhamento.ACEITO%>"/>
															<c:set var="statusEncaminhamento_Pendente" value="<%=Caminho.StatusEncaminhamento.PENDENTE%>"/>
															<c:set var="statusEncaminhamento_Recusado" value="<%=Caminho.StatusEncaminhamento.RECUSADO%>"/>
															<c:set var="statusEncaminhamento_Cancelado" value="<%=Caminho.StatusEncaminhamento.CANCELADO%>"/>
															<c:if test="${caminho.statusEncaminhamento == statusEncaminhamento_Aceito}">
																<td bgcolor="#DBE9E9" width="100%" align="left" colspan="2" height="20"><strong> ${caminho.caminhoAnterior.tecnico.propriedadesTecnico.centroInformacao.sigla }  </strong> <c:if test="${caminho.caminhoAnterior.tecnico !=null}">[${caminho.caminhoAnterior.tecnico.nomePessoa}]</c:if> Encaminhado para <strong> ${caminho.centroInformacao.sigla } </strong> <c:if test="${caminho.tecnico !=null}">[${caminho.tecnico.nomePessoa}]</c:if> em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/></td>
																<tr>
																	<td width="100%" align="left" colspan="2" ><i> ${caminho.comentario}</i> </td>
																</tr>													 
																<tr>
																	<td width="100%" align="left" colspan="0" ><i><strong>${caminho.parecerRecusa}</strong></i><hr></hr> </td>
																</tr>													 
															</c:if>
															<c:if test="${caminho.statusEncaminhamento == statusEncaminhamento_Pendente}">
																<td bgcolor="#DBE9E9" width="100%" align="left" colspan="2" height="20"><strong> ${caminho.caminhoAnterior.tecnico.propriedadesTecnico.centroInformacao.sigla }  </strong> <c:if test="${caminho.caminhoAnterior.tecnico !=null}">[${caminho.caminhoAnterior.tecnico.nomePessoa}]</c:if> Encaminhado para <strong> ${caminho.centroInformacao.sigla } </strong> <c:if test="${caminho.tecnico !=null}">[${caminho.tecnico.nomePessoa}]</c:if> em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/> <strong><i>Aguardando Aceite</i> </strong></td>
																<tr>
																	<td width="100%" align="left" colspan="2" ><i> ${caminho.comentario}</i><hr></hr> </td>
																</tr>													 
															</c:if>
															<c:if test="${caminho.statusEncaminhamento == statusEncaminhamento_Recusado}">
																<td bgcolor="#DBE9E9" width="100%" align="left" colspan="2" height="20"><strong> ${caminho.caminhoAnterior.tecnico.propriedadesTecnico.centroInformacao.sigla }  </strong> <c:if test="${caminho.caminhoAnterior.tecnico !=null}">[${caminho.caminhoAnterior.tecnico.nomePessoa}]</c:if> Encaminhado para <strong> ${caminho.centroInformacao.sigla } </strong> <c:if test="${caminho.tecnico !=null}">[${caminho.tecnico.nomePessoa}]</c:if> em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/></td>
																<tr>
																	<td width="100%" align="left" colspan="2" ><i> ${caminho.comentario}</i> </td>
																</tr>
																<tr>
																	<td width="100%" align="left" colspan="2" ><i><strong>RECUSADO</strong> em <fmt:formatDate value="${caminho.dataSaida}" pattern="dd/MM/yyyy HH:mm"/>, <strong>Motivo:</strong> ${caminho.parecerRecusa}</i><hr></hr> </td>
																</tr>													 
															</c:if>
															<c:if test="${caminho.statusEncaminhamento == statusEncaminhamento_Cancelado}">
																<td bgcolor="#DBE9E9" width="100%" align="left" colspan="2" height="20"><strong> ${caminho.caminhoAnterior.tecnico.propriedadesTecnico.centroInformacao.sigla }  </strong> <c:if test="${caminho.caminhoAnterior.tecnico !=null}">[${caminho.caminhoAnterior.tecnico.nomePessoa}]</c:if> Encaminhado para <strong> ${caminho.centroInformacao.sigla } </strong> <c:if test="${caminho.tecnico !=null}">[${caminho.tecnico.nomePessoa}]</c:if> em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/></td>
																<tr>
																	<td width="100%" align="left" colspan="2" ><i> ${caminho.comentario}</i> </td>
																</tr>
																<tr>
																	<td width="100%" align="left" colspan="0" ><i><strong>${caminho.parecerRecusa}</strong> em <fmt:formatDate value="${caminho.dataSaida}" pattern="dd/MM/yyyy HH:mm"/></i><hr></hr> </td>
																</tr>													 
															</c:if>
														</c:if>
													</c:if>
													<c:if test="${not empty processoFormado}">  
														<td bgcolor="#DBE9E9" width="100%" align="left" colspan="2" height="20"><strong> Processo Formado por:  ${caminho.tecnico.propriedadesTecnico.centroInformacao.sigla }   </strong>[${caminho.tecnico.nomePessoa}] em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/></td>
														<tr></tr>
														<td width="100%" align="left" height="20" ><hr></hr></td>
														<c:set var="processoFormado" value=""/>
													</c:if>
												</c:when>
												<c:otherwise>
													<td width="100%" align="left" colspan="2"><nobr>---</nobr></td>
												</c:otherwise>
											</c:choose>
										</tr>									
									</xfweb:method-result>
							  </table>
							</td>
						</tr>
						<tr>

							<td>
								<c:choose>
									<c:when test = "${processo.temOficioPendencia != null}">
										<b><p><c:out value = "${processo.temOficioPendencia}"/></p></b>
									</c:when>
									<c:when test = "${processo.temCarInscritoEtapas != null}">
										<b><p><c:out value = "${processo.temCarInscritoEtapas}"/></p></b>
									</c:when>
								</c:choose>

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
	<!-- Pendências do Processo -->
	<div id="tabDados_7" class="tabDataDiv" >
		<table width="100%" border="0" cellspacing="0" cellpadding="0" >
			<tr>
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td>
								<%@ include file="/jsp/florestal/PendenciaProcesso/View.jsp" %>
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
	<!-- Pareceres do Processo -->
	<div id="tabDados_8" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td> 
								<%@ include file="/jsp/florestal/ParecerProcesso/View.jsp" %>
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
	
	<!-- Documentos do Processo -->
	<div id="tabDados_9" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td>
							<table width="100%" border="0" cellspacing="0" cellpadding="0" id="toolbar">
							  <tbody> 
							  <tr> 
							    <td> 
							      <table cellspacing=0>
							        <tbody> 
							        <tr onselectstart="return false"> 
							        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
									<xfweb:security type="request" action="INSERT">
							        <td>
							 		<processo:cargaProcesso processo="${processo}" >
									  <xfweb:xfaces name="menu.button">
									  	<xfweb:attribute name="name" value="btnNewDocumentoProcesso"/>
										<xfweb:attribute name="caption" value="Novo"/>
										<xfweb:attribute name="description" value="Novo Documento"/>
										<xfweb:attribute name="action" value="xFWeb.openWindow(800, 350, '${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/NovoDocumento.jsp?ModId=${param.ModId }&pkProcesso='+${processo.pkProcesso}, '1', window, '1');"/>
										<xfweb:attribute name="icon" value="icon_new.svg"/>
									  </xfweb:xfaces>
							 		</processo:cargaProcesso>
									</td>
									</xfweb:security>
							        <xfweb:security type="request" action="DELETE">
									<td>
							 		<processo:cargaProcesso processo="${processo}" >
									  <xfweb:xfaces name="menu.button">
									  	<xfweb:attribute name="name" value="btnDeleteDocumentoProcesso"/>
							            <xfweb:attribute name="caption" value="Excluir"/>
										<xfweb:attribute name="description" value="Excluir Documento"/>			
										<xfweb:attribute name="action" value="deletarDocumento()"/>
										<xfweb:attribute name="icon" value="icon_disable.svg"/>
									  </xfweb:xfaces>
							 		</processo:cargaProcesso>
									</td>
									<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
							        </xfweb:security>
							        <td>
									  <xfweb:xfaces name="menu.button">
									  	<xfweb:attribute name="name" value="btnRefreshDocumentoProcesso"/>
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
							<!-- / MENU SUB MÓDULO -->	
							<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
								<tr>
									<td>
										<!-- CABEÇALHO LISTAGEM -->
										<table id="ListHeader" border="0" cellspacing="0" cellpadding="0" width="100%">
										  <tr> 
											<td width="5%" align="center" nowrap>
												<xfweb:xfaces name="grid.header">
													<xfweb:attribute name="search" value="documentos"/>				
													<xfweb:attribute name="caption" value="Status"/>					
												</xfweb:xfaces>
											</td>
											<td width="47%" nowrap>
												<xfweb:xfaces name="grid.header">
													<xfweb:attribute name="search" value="documentos"/>				
													<xfweb:attribute name="caption" value="Documento"/>
												</xfweb:xfaces>
											</td>
											<td width="25%" nowrap>
												<xfweb:xfaces name="grid.header">
													<xfweb:attribute name="search" value="documentos"/>				
													<xfweb:attribute name="caption" value="Recebido por"/>
												</xfweb:xfaces>
											</td>
											<td width="8%" nowrap>
												<xfweb:xfaces name="grid.header">
													<xfweb:attribute name="search" value="documentos"/>				
													<xfweb:attribute name="caption" value="Recebimento"/>
												</xfweb:xfaces>
											</td>
											<td width="7%" align="center" nowrap>
												<xfweb:xfaces name="grid.header">
													<xfweb:attribute name="search" value="documentos"/>				
													<xfweb:attribute name="caption" value="Visualizar"/>
												</xfweb:xfaces>
											</td>
										  </tr>
										</table>
										<!-- / CABEÇALHO LISTAGEM --> 
										<!-- REGISTROS -->
										
										<c:set var="pkTecnicoSessao" target="" value="${sessionScope['FLORESTAL.PESSOA'].pkPessoa}"></c:set>	
										
										<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
											<xfweb:method-result method="documentos" variableName="documento">
											<c:set var="pkTecnico" target="" value="${documento.tecnico.pkPessoa}"></c:set>
												<!--  c_rtaa: if test="${pkTecnico == pkTecnicoSessao}" > -->
												<tr <c_rt:choose>
														<c_rt:when test="${documento.arquivo == null}">
															ondblclick="xFWeb.openWindow(550,280,'${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/Receber.jsp?ModId='+${param.ModId}+'&OId=<xfweb:objectAttribute name="pkProcessoDocumento"/>')"
														</c_rt:when>
													</c_rt:choose>
														onclick="selectLine(this,'documentos')" id="LN-<xfweb:objectAttribute name="pkProcessoDocumento"/>" class="line" height="20" >
													<td width="5%" align="center" nowrap>
														<img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imgs/<xfweb:objectAttribute name="status"/>.gif" />
													</td>
													<td width="47%" nowrap><strong><xfweb:objectAttribute name="documento.nome" /></strong></td>
													<td width="25%" nowrap><strong><xfweb:objectAttribute name="tecnico.nome" /></strong></td>
													<td width="8%" nowrap><strong><xfweb:objectAttribute name="dataRecebimento" mask="Date" /></strong></td>
													<c_rt:choose>
														<c_rt:when test="${documento.arquivo == null}">
															<td width="7%" align="center" nowrap><nobr>-</nobr></td>
														</c_rt:when>
														<c_rt:otherwise>
															<td width="7%" align="center" title="Visualizar"
																onclick="openWindowValid('${documento.arquivo}');"
																id="btnVisualizarImagem" nowrap><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_search.gif" align="middle"></td>
														</c_rt:otherwise>
													</c_rt:choose>
												</tr>
												<tr>
			                                        <td height="1" width="100%" colspan="5" class="separatorLine"></td>
			                                    </tr>
			                                    <!-- /c_rtaa: if>  -->
											</xfweb:method-result>
										</table>  
										<!-- / REGISTROS -->
										<!-- SEM REGISTRO -->
										<table border="0" cellpadding="0" cellspacing="0" width="100%">
											<xfweb:method-no-result method="documentos"> 
												<tr>
													<td align="center" height="50" width="100%">
													N&atilde;o existem itens cadastrados.
													</td>
												</tr>
											</xfweb:method-no-result>
										</table>
										<!-- / SEM REGISTRO -->
										<!-- RODAPÉ -->
											<xfweb:method-pagination method="documentos" caption="registro(s)"/>
										<!-- / RODAPÉ -->
									</td>
								</tr>	
							</table>
							<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
								<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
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
	
	<!-- Licença Ambiental -->
	<div id="tabDados_10" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td> 
								<%@ include file="/jsp/florestal/Licenca/View.jsp" %>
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
	
	<!-- Condicionante Especifica -->
	<div id="tabDados_11" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td> 
								<%@ include file="/jsp/florestal/CondicionanteEspecifica/View.jsp" %>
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

	<!-- Condicionante Geral -->
	<div id="tabDados_12" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td> <%@ include file="/jsp/florestal/CondicionanteGeral/View.jsp" %> </td>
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

	</body>
</html>
</xfweb:template>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',${aba});
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
