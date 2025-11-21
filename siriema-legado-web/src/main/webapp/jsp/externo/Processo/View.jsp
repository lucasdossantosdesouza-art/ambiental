<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*, br.com.nexen.florestal.model.detalhe.*"%>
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

%>

<c:set var="processo" target="" value="<%=processo %>"></c:set>
<c:if test="${processo!=null}">
	<xfweb:method name="participantes" method="PessoaProcesso.findAll"  pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
	</xfweb:method>
	<xfweb:method name="caminhos" method="Caminho.findAll" sort="dataEntrada" pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
	</xfweb:method>
	<xfweb:method name="pareceres" method="ParecerProcesso.findAll" sort="data" pagesize="9999">
		<xfweb:filter name="pkProcesso" value="${processo.pkProcesso}"/>
	</xfweb:method>
	<xfweb:method name="pendencias" method="PendenciaProcesso.findAll" sort="data" pagesize="9999">
		<xfweb:filter name="processo.pkProcesso" value="${processo.pkProcesso}"/>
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

    function visualizaMapa(){
        var imovelID = "<%=imoveisId %>";
        if(imovelID.length < 1){
            imovelID = "0";
        }
        constroiURL('${processo.empreendimento.pkEmpreendimento}');
    }

    function visualizaMapaARCGIS() {
       var urlVisualizaMapaARCGIS = '${pageContext.request.contextPath}/mapa/draw/map.xhtml?&empreendimentoId=${processo.empreendimento.pkEmpreendimento}&munId=${processo.empreendimento.listMunicipios.get(0).pkMunicipio}';
       if (${!empty processo.empreendimento.car_id}) {
           urlVisualizaMapaARCGIS += '&carId=${processo.empreendimento.car_id}';
		}

        xFWeb.openWindow(850, 650, urlVisualizaMapaARCGIS);
    }

    function ajaxFileUpload(obj)
    {
        //nao deixa enviar em branco
        if($190('#documento_'+obj.id).val()==''){
            util.WindowExclamation('Favor selecionar o arquivo digital do documento.');
            $190("#documento_"+obj.id).focus();
            return false;
        }

        //dados do envio
        var dados = {
            XFWEB_FACADE:'DocumentoProcessoViewFacade',
            XFWEB_OID:'',
            XFWEB_MOD_ID:'${ModId}',
            XFWEB_MODEL:'DocumentoProcesso',
            XFWEB_DESTINY:'Etapa4.jsp',
            XFWEB_ORIGIN: 'Etapa3.jsp',
            pkDocumento_on: obj.id};

        //upload no modo ajax
        $190.ajaxFileUpload
        (
            {
                url:'/servlet/xuploadcontroller',
                secureuri:false,
                fileElementId: 'documento_'+obj.id,
                dataType: 'json',
                data:dados,
                beforeSend:function()
                {
                    //alert('send');
                },
                complete:function()
                {
                    // mostra os links de visualizar e remover
                    $190("#uploaded_"+obj.id).toggle();
                    $190("#toupload_"+obj.id).toggle();
                },
                success: function (data, status)
                {
                    //limpa os listeners de evento para evitar duplicacao de clicks
                    $190('#view_'+obj.id).attr("onclick","");
                    $190('#remove_'+obj.id).attr("onclick","");
                    $190('#view_'+obj.id).unbind();
                    $190('#remove_'+obj.id).unbind();


                    // adiciona as funcoes visualizar e excluir aos links
                    $190('#view_'+obj.id).click(function (){
                        window.open(data.content,'_blank','scrollbars=false, resizable=true, scrollbars=no, status=no');
                    });
                    $190('#remove_'+obj.id).click(
                        function (){
                            var facadeURL = xFWeb.getFacadeURL('DocumentoProcessoDeleteView','','',${ModId},'pkDocumento_on='+obj.id);
                            $190.getJSON(facadeURL, function(data){
                                if(data.content!=null){
                                    if(data.content!='ok'){
                                        alert(data.content);
                                    }
                                }
                                // esconde os links de visualizar e remover
                                $190("#uploaded_"+obj.id).toggle();
                                $190("#toupload_"+obj.id).toggle();
                            });
                        }
                    );
                },
                error: function (data, status, e)
                {
                    //alert(data);
                }
            }
        );
        return false;
    }

    function removeFile(id){
        var facadeURL = xFWeb.getFacadeURL('DocumentoProcessoDelete','','',${ModId},'pkDocumento_on='+id);
        $190.getJSON(facadeURL, function(data){
            if(data.content!=null){
                if(data.content!='ok'){
                    alert(data.content);
                }
            }
            // esconde os links de visualizar e remover
            $190("#uploaded_"+id).toggle();
            $190("#toupload_"+id).toggle();
        });
    }

    function viewFile(url){
        window.open(url,'_blank','scrollbars=false, resizable=true, scrollbars=no, status=no');
    }

	function gerarPdfProcessoDigital() {
        xFWeb.openWindow(700, 450, '${pageContext.request.contextPath}/gpla/processodigital/imprimir.xhtml?processo=${processo.pkProcesso}', '1', window, '0');
    }

</script>

<xfweb:template>
	<html>
	<head>
		<title>Detalhes do Processo</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
		</style>
		<xfweb:xfaces name="template.head"/>
		<script language="javascript" src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/js/processo.jsp?ModId=${param.ModId}" ></script>
		<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath }/jsp/js/jquery-1.4.min.js"></script>
		<script> $190 = jQuery.noConflict();</script>
		<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath }/jsp/js/ajaxfileuploadview.js"></script>
        <script language="javascript" src="${pageContext.request.contextPath}/jsp/commons/download/download.js"></script>

	</head>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0"
		  onload="maximizar()">

	<script type="application/javascript">
        window.onunload = refreshParent;

        function refreshParent() {
            window.opener.location.reload();
        }

        function maximizar() {
            window.moveTo(-4, -4);
            window.resizeTo(screen.availWidth + 8, screen.availHeight + 8);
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

						<c:if test="${empty processo.empreendimento.shapeFileSHP }" >
							<td>

								<table style="height:100%" border="0" cellpadding="0" cellspacing="0">
									<tr>
										<td class="toolBarButton" height="100%" id="btnMapFail" title="Mapa do empreendimento não informado."><img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/alert.gif">&nbsp;Mapa não informado.</td>
									</tr>
								</table>
							</td>
						</c:if>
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
							<td>
								<xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnPdfProcesso"/>
									<xfweb:attribute name="caption" value="Gerar PDF do Processo"/>
									<xfweb:attribute name="description" value="Gerar o PDF completo do processo."/>
									<xfweb:attribute name="action" value="gerarPdfProcessoDigital()"/>
									<xfweb:attribute name="icon"  value="icon_print.svg"/>
								</xfweb:xfaces>
							</td>
						</c:if>
						<td>
							<xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnOficioPendenciaExterna"/>
								<xfweb:attribute name="caption" value="Ofício de Pendência"/>
								<xfweb:attribute name="description" value="Visualizar um Ofício de Pendência no Processo"/>
								<xfweb:attribute name="action" value="xFWeb.openWindow(800, 600, '${pageContext.request.contextPath}/outside/oficiopendencia/default.xhtml?processo=${processo.pkProcesso}&OId=${param.OId}','1', window, '0');"/>
								<xfweb:attribute name="icon" value="page_white_paintbrush.png"/>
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
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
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
									<td width="14"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
									<td align="center">Pessoas</td>
									<td width="14"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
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
							<table border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
								<tr onClick="xFWeb.Tab(this,'tabDados',8)" id="tabAba_8">
									<td width="16"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
									<td align="center">Documentos</td>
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
				</table></td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<!-- / TABs -->

	<!-- DIV TABDADOS -->
	<div id="tabDados_1" class="tabDataDiv">
		<div>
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
	</div>

	<div id="tabDados_2" class="tabDataDiv">
		<div>
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td width="10">&nbsp;</td>
					<td>
						<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
							<tr>
								<td>
									<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
										<tr>
											<td>
												<c:choose>
													<c:when test="${fn:length(blocos) > 0}">
														<c:forEach var="item" items="${blocos}">
															<c:import url="${item.url}View.jsp" />
														</c:forEach>
													</c:when>
												</c:choose>
											</td>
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
		</div>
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
														<c:if test="${caminho.publico == 1}" >
															<tr>
																<td width="100%" align="left" colspan="2" ><i> ${caminho.comentario}</i><hr></hr> </td>
															</tr>
														</c:if>
													</c:if>
													<c:if test="${caminho.dataRetencao == null}" >
														<c:set var="statusEncaminhamento_Aceito" value="<%=Caminho.StatusEncaminhamento.ACEITO%>"/>
														<c:set var="statusEncaminhamento_Pendente" value="<%=Caminho.StatusEncaminhamento.PENDENTE%>"/>
														<c:set var="statusEncaminhamento_Recusado" value="<%=Caminho.StatusEncaminhamento.RECUSADO%>"/>
														<c:set var="statusEncaminhamento_Cancelado" value="<%=Caminho.StatusEncaminhamento.CANCELADO%>"/>
														<c:if test="${caminho.statusEncaminhamento == statusEncaminhamento_Aceito}">
															<td bgcolor="#DBE9E9" width="100%" align="left" colspan="2" height="20"><strong> ${caminho.caminhoAnterior.tecnico.propriedadesTecnico.centroInformacao.sigla }  </strong> <c:if test="${caminho.caminhoAnterior.tecnico !=null}">[${caminho.caminhoAnterior.tecnico.nomePessoa}]</c:if> Encaminhado para <strong> ${caminho.centroInformacao.sigla } </strong> <c:if test="${caminho.tecnico !=null}">[${caminho.tecnico.nomePessoa}]</c:if> em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/></td>
															<c:if test="${caminho.publico == 1}" >
																<tr>
																	<td width="100%" align="left" colspan="2" ><i> ${caminho.comentario}</i> </td>
																</tr>
																<tr>
																	<td width="100%" align="left" colspan="0" ><i><strong>${caminho.parecerRecusa}</strong></i><hr></hr> </td>
																</tr>
															</c:if>
															<c:if test="${caminho.publico == 0}" >
																<tr>
																	<td width="100%" align="left" colspan="2" ><hr></hr> </td>
																</tr>
															</c:if>
														</c:if>
														<c:if test="${caminho.statusEncaminhamento == statusEncaminhamento_Pendente}">
															<td bgcolor="#DBE9E9" width="100%" align="left" colspan="2" height="20"><strong> ${caminho.caminhoAnterior.tecnico.propriedadesTecnico.centroInformacao.sigla }  </strong> <c:if test="${caminho.caminhoAnterior.tecnico !=null}">[${caminho.caminhoAnterior.tecnico.nomePessoa}]</c:if> Encaminhado para <strong> ${caminho.centroInformacao.sigla } </strong> <c:if test="${caminho.tecnico !=null}">[${caminho.tecnico.nomePessoa}]</c:if> em <fmt:formatDate value="${caminho.dataEntrada}"  pattern="dd/MM/yyyy HH:mm"/> </td>
															<c:if test="${caminho.publico == 1}" >
																<tr>
																	<td width="100%" align="left" colspan="2" ><i> ${caminho.comentario}</i><hr></hr> </td>
																</tr>
															</c:if>
															<c:if test="${caminho.publico == 0}" >
																<tr>
																	<td width="100%" align="left" colspan="2" ><hr></hr> </td>
																</tr>
															</c:if>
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
									<tr></tr><tr></tr><tr></tr>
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

	<div id="tabDados_7" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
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

	<div id="tabDados_8" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="10">
						<tr>
							<td>
								<table id="ListHeader" width="100%" border="0" cellspacing="0" cellpadding="0">
									<tr>
										<td min-width="3%" max-width="10%" align="center" nowrap>
											<xfweb:xfaces name="grid.header">
												<xfweb:attribute name="search" value="documentos"/>
												<xfweb:attribute name="caption" value="Status"/>
											</xfweb:xfaces>
										</td>
										<td width="62%" nowrap>
											<xfweb:xfaces name="grid.header">
												<xfweb:attribute name="search" value="documentos"/>
												<xfweb:attribute name="caption" value="Documento"/>
											</xfweb:xfaces>
										</td>
										<td width="30%" align="center" nowrap>
											<xfweb:xfaces name="grid.header">
												<xfweb:attribute name="search" value="documentos"/>
												<xfweb:attribute name="caption" value="Visualizar"/>
											</xfweb:xfaces>
										</td>
									</tr>
								</table>
								<!-- REGISTROS -->
								<table id="trRegistros" class="List" border="0" width="100%" cellspacing="0" cellpadding="2">

									<c:if test="${not empty documentos}">
										<c:forEach var="entry" items="${documentos}">

											<tr height="50px" ondblclick="viewFile('${entry.value.arquivo}');" id="LN-${entry.value.pkProcessoDocumento}">

												<td min-width="3%" max-width="10%" align="center" nowrap><img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imgs/${entry.value.status}.gif" /></td>
												<td width="42%">
													<c:if test="${empty entry.value.pessoaGRF}">
														<strong>${entry.value.documento.nome} - ${entry.value.documento.descricao}</strong>
													</c:if>
													<c:if test="${not empty entry.value.pessoaGRF}">
														<strong>${entry.value.pessoaGRF.nomeCompleto} - ${entry.value.documento.nome} - ${entry.value.documento.descricao}</strong>
													</c:if>
													<c:choose>
														<c:when test="${not empty entry.value.documento.documentoTipoArquivos}">
															<c:set var="containsTipoArquivoPDF" value="false" />
															<c:set var="containsTipoArquivoImagem" value="false" />
															<c:set var="containsTipoArquivoEXCEL" value="false" />

															<c:forEach var="item" items="${entry.value.documento.documentoTipoArquivos}">
																<c:if test="${item.tipoArquivo.nome eq 'PDF'}">
																	<c:set var="containsTipoArquivoPDF" value="true" />
																</c:if>
																<c:if test="${item.tipoArquivo.nome eq 'IMAGEM'}">
																	<c:set var="containsTipoArquivoImagem" value="true" />
																</c:if>
																<c:if test="${item.tipoArquivo.nome eq 'EXCEL'}">
																	<c:set var="containsTipoArquivoEXCEL" value="true" />
																</c:if>
															</c:forEach>

															<c:if test="${containsTipoArquivoPDF}">
																<img src="${pageContext.request.contextPath}/jsp/core/imgs/TreeIcons/pdf.png" title="Aceita somente arquivos em formato PDF"/>
															</c:if>
															<c:if test="${containsTipoArquivoImagem}">
																<img src="${pageContext.request.contextPath}/jsp/core/imgs/TreeIcons/jpg.png" title="Aceita somente arquivos em formato JPG ou JPEG"/>
															</c:if>
															<c:if test="${containsTipoArquivoEXCEL}">
																<img src="${pageContext.request.contextPath}/jsp/core/imgs/TreeIcons/excel.png" title="Aceita somente arquivos em formato XLS"/>
															</c:if>
														</c:when>
														<c:otherwise>
															<img src="${pageContext.request.contextPath}/jsp/core/imgs/TreeIcons/new.gif" />
														</c:otherwise>
													</c:choose>
												</td>
												<td width="50%" align="right" style="padding: 6px;">
													<table cellspacing="0" cellpadding="6" border="0">

														<c:if test="${temPendenciaAberta && entry.value.status != 1}">
															<c:if test="${empty entry.value.arquivo}">
																<tr id="toupload_${entry.value.keyDocumentoParticipante}" style="display: block;">
															</c:if>
															<c:if test="${!(temPendenciaAberta && entry.value.status != 1 && empty entry.value.arquivo)}">
																<tr id="toupload_${entry.value.keyDocumentoParticipante}" style="display: none;">
															</c:if>

																<td>
																	<xfweb:field name="arquivo" type="file" load="no">
																		<xfweb:attribute name="validationmsg" value="Informe o documento digitalizado" />
																		<xfweb:attribute name="mask" value="TEXT" />
																		<xfweb:attribute name="required" value="no" />
																		<xfweb:attribute name="id" value="documento_${entry.value.keyDocumentoParticipante}" />
																		<xfweb:attribute name="maxlength" value="100" />
																		<xfweb:attribute name="size" value="50" />
																		<xfweb:attribute name="class" value="formulario_input" />
																		<xfweb:attribute name="showbuttons" value="no" />
																	</xfweb:field>
																	<input type="button" value="Enviar"
																		   class="formulario_input"
																		   onclick="return ajaxFileUpload(this);"
																		   id="${entry.value.keyDocumentoParticipante}"
																		   name="${entry.value.keyDocumentoParticipante}" />

																	<c:set var="docObrigatorio" value="${entry.value.docObrigatorio || not empty entry.value.pessoaGRF}" />
																	<c:if test="${docObrigatorio}">
																		<img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio.">
																	</c:if>
																</td>
															</tr>

															<c:if test="${empty entry.value.arquivo}">
																<tr id="uploaded_${entry.value.keyDocumentoParticipante}" style="display: none; padding: 0px;">
															</c:if>
															<c:if test="${not empty entry.value.arquivo}">
																<tr id="uploaded_${entry.value.keyDocumentoParticipante}" style="display: block; padding: 0px;">
															</c:if>

																<td valign="bottom">
																	<a id="view_${entry.value.keyDocumentoParticipante}" title="Visualizar" onclick="openWindowValid('${entry.value.arquivo}');" style="display:block;cursor:pointer;">
																		<img alt="visualizar"
																			 src="${pageContext.request.contextPath }/jsp/core/theme/Default/Icons/icon_localizar.gif"
																			 border="0" /></a>
																</td>
																<td valign="bottom">
																	<a id="remove_${entry.value.keyDocumentoParticipante}" title="Remover" onclick="removeFile('${entry.value.keyDocumentoParticipante}');" style="display:block;cursor:pointer;">
																		<img alt="remover"
																			 src="${pageContext.request.contextPath }/jsp/core/theme/Default/Icons/cross.png"
																			 border="0" /></a>
																</td>
																	<c:if test="${docObrigatorio || not empty entry.value.pessoaGRF}">
																		<td valign="bottom">
																			<img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio.">
																		</td>
																	</c:if>
															</tr>

														</c:if>

														<c:if test="${!(temPendenciaAberta && entry.value.status != 1)}">
															<tr>

																<c:if test="${empty entry.value.arquivo}">
																	<nobr><img alt="empty" title="Vazio" src="${pageContext.request.contextPath }/jsp/core/theme/Default/Icons/vazio.gif"/></nobr>
																</c:if>
																<c:if test="${not empty entry.value.arquivo}">
																	<td valign="bottom">
																		<a id="view_${entry.value.keyDocumentoParticipante}" title="Visualizar" onclick="openWindowValid('${entry.value.arquivo}');"  style="display:block;cursor:pointer;">
																			<img alt="visualizar"
																				 src="${pageContext.request.contextPath }/jsp/core/theme/Default/Icons/icon_localizar.gif"
																				 border="0" /></a>
																	</td>

																	<c:if test="${entry.value.docObrigatorio || not empty entry.value.pessoaGRF}">
																		<td valign="bottom">
																				<img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio.">
																		</td>
																	</c:if>
																</c:if>
															</tr>
														</c:if>
													</table>
												</td>
											</tr>
											<tr>
												<td height="1" width="100%" colspan="3" bgcolor="#FFFFFF"></td>
											</tr>

										</c:forEach>
									</c:if>
								</table>
								<!-- / REGISTROS -->
								<!-- SEM REGISTRO -->
								<c:if test="${empty documentos}">
									<table border="0" cellpadding="0" cellspacing="0" width="100%">
										<xfweb:method-no-result method="docs">
											<tr>
												<td align="center" height="50" width="100%">N&atilde;o 	existem itens cadastrados.</td>
											</tr>
										</xfweb:method-no-result>
									</table>
								</c:if>
								<!-- / SEM REGISTRO -->
							</td>
						</tr>
					</table>
					<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td background="${pageContext.request.contextPath}/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>
						</tr>
					</table>
				</td>
				<td width="10">&nbsp;</td>
			</tr>
		</table>
	</div>
	<!-- / DIV TABDADOS -->
	</body>
	</html>
</xfweb:template>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
    xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
