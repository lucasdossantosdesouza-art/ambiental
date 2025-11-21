<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<xfweb:template>
	<c:set var="random" value="<%=Math.random() %>" />
	<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Tct/js/tct.jsp?ModId=${ModId}"></script>

	<script type="text/javascript">
        function changeLogin(){
            var tipo = document.getElementById('tipoIdentificacao').value;
            if(tipo == '0'){
                //MOSTRA
                document.getElementById('trCpf').style.display='block';
                document.getElementById('cpf_beneficiado').required ='';
                //ESCONDE
                document.getElementById('trCnpj').style.display='none';
                document.getElementById('cnpj_beneficiado').value='';
                document.getElementById('cnpj_beneficiado').required =null;
            } else if(tipo == '2') {
                //ESCONDE
                document.getElementById('trCpf').style.display='none';
                document.getElementById('cpf_beneficiado').value='';
                document.getElementById('cpf_beneficiado').required =null;
                //MOSTRA
                document.getElementById('trCnpj').style.display='block';
                document.getElementById('cnpj_beneficiado').required ='';
            }else if(tipo == ''){
                //ESCONDE
                document.getElementById('trCpf').style.display='none';
                document.getElementById('cpf_beneficiado').value='';
                document.getElementById('cpf_beneficiado').required =null;
                //ESCONDE
                document.getElementById('trCnpj').style.display='none';
                document.getElementById('cnpj_beneficiado').value='';
                document.getElementById('cnpj_beneficiado').required =null;
            }
        }
        function inicializaRequerente(){
            var valor = document.getElementById('tipoIdentificacao').value;
            if (valor ==""){
                //ESCONDE
                document.getElementById('trCpf').style.display='none';
                document.getElementById('cpf_beneficiado').value ='';
                document.getElementById('cpf_beneficiado').required =null;
                //ESCONDE
                document.getElementById('trCnpj').style.display='none';
                document.getElementById('cnpj_beneficiado').value='';
                document.getElementById('cnpj_beneficiado').required =null;
            }else{
                changeLogin();
            }
        }


        function preLoading() {
            document.getElementById('loading').style.visibility = 'visible';
        }

        function posLoading() {
            document.getElementById('loading').style.visibility = 'hidden';
            var randomnumber=Math.random();
            if(!hasError()) {
                document.getElementById("iframeImovel").src = "${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Tct/Imovel.jsp?"+randomnumber;
            }
        }


        function hasError() {
            var mensagemErro = document.getElementById("indicatorImovel").innerHTML;
            if(mensagemErro != "") {
                util.WindowInformation(mensagemErro);
                return true;
            } else {
                document.getElementById("indicatorImovel").innerHTML = "";
                return false;
            }
        }
	</script>
	<span id="indicatorImovel" class="indicatorImovel" style="display: none;"></span>
	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
		<tr>

			<td width="16%" nowrap>
				<div align="left">
					<table>
						<h3>Título de Cotas - TCT</h3>
					</table>
				</div>
			</td>
			<td></td>

		</tr>
		<fmt:formatNumber var="cotas" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Tct.cotas}"></fmt:formatNumber>
		<fmt:formatNumber var="cotasImovelBeneficiado" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.TctImovelBeneficiado.cotas}"></fmt:formatNumber>
		<tr>
			<td width="16%" nowrap>
				<div align="right">Área Requerida (NºCotas) (ha):&nbsp;</div></td>
			<td>&nbsp; <xfweb:field name="Tct_cotas" type="text" load="no">
				<xfweb:attribute name="validationmsg"	value="Informe a Área Requerida (Número de Cotas) (ha)" />
				<xfweb:attribute name="mask" value="FOURDECIMAL" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="maxlength" value="16" />
				<xfweb:attribute name="size" value="14" />
				<xfweb:attribute name="value" value="${cotas}" />
			</xfweb:field></td>
		</tr>

		<tr>
			<td width="16%" nowrap>
				<div align="right">Desmembramento ou Retificação do Título Nº:&nbsp;</div></td>
			<td width="10%">&nbsp; <xfweb:field	name="Tct_tituloDesmembramentoRetificacao" type="text" load="no">
				<xfweb:attribute name="validationmsg"
								 value="Informe o Número do Título Original (TCT) caso esteja Solicitando um Desmembramento ou Retificação de Título" />
				<xfweb:attribute name="mask" value="TEXT" />
				<xfweb:attribute name="required" value="no" />
				<xfweb:attribute name="maxlength" value="10" />
				<xfweb:attribute name="value" value="${detalhe.Tct.tituloDesmembramentoRetificacao}" />
				<xfweb:attribute name="size" value="10" />
			</xfweb:field></td>
		</tr>
		<tr>
			<td width="16%" nowrap>
				<div align="right">Regime:&nbsp;</div></td>
			<td>&nbsp; <xfweb:field name="Tct_regime" load="no" type="select-one">
				<xfweb:attribute name="validationmsg" value="Informe o Tipo de Regime" />
				<xfweb:attribute name="mask" value="SELECTED" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="size" value="10" />
				<xfweb:attribute name="optiontitle" value="Informe o Tipo de Regime" />
				<xfweb:attributes-enum enumClass="Tct.Regime" text="nome"/>
				<c:if test="${detalhe.Tct.regime == 'SERVIDAO_FLORESTAL'}">
					<xfweb:attribute name="value" value="<%=String.valueOf(Tct.Regime.SERVIDAO_FLORESTAL.ordinal())%>"/>
				</c:if>
				<c:if test="${detalhe.Tct.regime == 'RESERVA_LEGAL'}">
					<xfweb:attribute name="value" value="<%=String.valueOf(Tct.Regime.RESERVA_LEGAL.ordinal())%>"/>
				</c:if>

			</xfweb:field></td>
		</tr>

		<tr>
			<td width="16%" nowrap>
				<div align="right">Tipologia(s) Vegetal(is):&nbsp;</div></td>
			<td>&nbsp; <xfweb:field name="Tct_tipologiaVegetal" type="text" load="no">
				<xfweb:attribute name="validationmsg" value="Informe a Tipologia(s) Vegetal(is)" />
				<xfweb:attribute name="mask" value="TEXT" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="maxlength" value="80" />
				<xfweb:attribute name="size" value="80" />
				<xfweb:attribute name="value" value="${detalhe.Tct.tipologiaVegetal}" />
			</xfweb:field></td>
		</tr>

		<tr>
			<td width="16%" nowrap>
				<div align="right">Microbacia Hidrográfica:&nbsp;</div></td>
			<td>&nbsp; <xfweb:field name="Tct_microbaciaImovel" type="text" load="no">
				<xfweb:attribute name="validationmsg" value="Informe a Microbacia Hidrográfica do Imóvel Objeto do Título" />
				<xfweb:attribute name="mask" value="TEXT" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="maxlength" value="50" />
				<xfweb:attribute name="size" value="50" />
				<xfweb:attribute name="value" value="${detalhe.Tct.microbaciaImovel}" />
			</xfweb:field></td>
		</tr>

		<tr>
			<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
			<td>&nbsp; <xfweb:field name="Tct_distanciaImasul" load="no" type="text">
				<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
				<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
				<xfweb:attribute name="required" value="yes" />
				<xfweb:attribute name="maxlength" value="3" />
				<xfweb:attribute name="size" value="3" />
				<xfweb:attribute name="value" value="${detalhe.Tct.distanciaImasul}" />
			</xfweb:field></td>
		</tr>
		<tr>
			<td width="16%" nowrap><div align="right">Validade (anos*):&nbsp;</div></td>
			<td>&nbsp; <xfweb:field name="Tct_validade" load="no" type="text">
				<xfweb:attribute name="validationmsg" value="Informe a Validade do Título em Anos. Para Título com Validade Perpétua, não preencha esse campo!" />
				<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
				<xfweb:attribute name="required" value="no" />
				<xfweb:attribute name="maxlength" value="2" />
				<xfweb:attribute name="value" value="${detalhe.Tct.validade}" />
				<xfweb:attribute name="size" value="5" />
			</xfweb:field>
			</td>
		</tr>
		<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
		<tr>
			<td width="16%" nowrap>
				<div align="left"><i><strong>(*) Para Título com Validade Perpétua,</strong></i></div>
				<div align="left"><i><strong>    não preencha o campo VALIDADE!</strong></i></div>
			</td>
		</tr>
		<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>

		<tr>
			<td colspan="6">
				<table width="100%" border="0" cellspacing="0" cellpadding="0"
					   align="center">
					<tr>
						<td align="left" nowrap
							background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="194" border="0" align="left" cellpadding="0"
								   cellspacing="0" class="tabData"
								   style="Filter: Alpha(opacity = 100)">
								<tr id="tabAbaImovel" class="tabDataDivActive">
									<td width="3%"><img
											src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif"
											height="24" width="16"></td>
									<td width="91%" align="center"
									>
										Imóvel(is) Beneficiado(s)</td>
									<td width="3%"><img
											src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif"
											height="24" width="16"></td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
				<table class="tabrunner" width="100%" border="0" cellspacing="0"
					   cellpadding="0" align="center">
					<tr>
							<%--<td
                                background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif"
                                height="7" colspan="3"></td>--%>
					</tr>
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0"
					   cellpadding="0" align="center">
					<tr>
							<%--<td
                                background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
                                height="4"></td>--%>
					</tr>
				</table>
			</td>
		</tr>

		<xfweb:field name="numeroIdentificacao" type="hidden">
			<xfweb:attribute name="id" value="numeroIdentificacao"/>
		</xfweb:field>

		<tr>
			<td width="16%" nowrap> <div align="right">Proprietário Beneficiado:&nbsp;</div></td>
			<td>&nbsp;
				<xfweb:field name="tipoIdentificacao" type="select-one" active="no">
					<xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
					<xfweb:attribute name="mask" value="SELECTED"/>
					<xfweb:attribute name="onchange" value="changeLogin();"/>
					<xfweb:attribute name="required" value="no"/>
					<xfweb:attribute name="maxlength" value="20"/>
					<xfweb:attribute name="id" value="tipoIdentificacao"/>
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
			<td width="16%" nowrap> <div align="right">CPF:&nbsp;</div></td>
			<td>&nbsp;
				<xfweb:field name="cpf_beneficiado" type="text" active="no">
					<xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
					<xfweb:attribute name="mask" value="CPF_AJAX"/>
					<xfweb:attribute name="maxlength" value="130"/>
					<xfweb:attribute name="required" value="no"/>
					<xfweb:attribute name="size" value="70"/>
					<xfweb:attribute name="id" value="numeroIdentificacao1"/>
				</xfweb:field>
				<span id="indicator" class="indicator" style="display: none;"></span>
				<ajax:autocomplete  baseUrl="${pageContext.request.contextPath}/pessoaAjax"
									source="numeroIdentificacao1"
									target="numeroIdentificacao"
									parameters="tipoIdentificacao={tipoIdentificacao},numeroIdentificacao={numeroIdentificacao1}"
									className="autocomplete"
									preFunction="preLoading"
									postFunction="posLoading"
									indicator="indicator"
									minimumCharacters="14"/>
			</td>
		</tr>

		<tr id="trCnpj">
			<td width="16%" nowrap> <div align="right">CNPJ:&nbsp;</div></td>
			<td>&nbsp;
				<xfweb:field name="cnpj_beneficiado" type="text" active="no">
					<xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
					<xfweb:attribute name="mask" value="CNPJ_AJAX"/>
					<xfweb:attribute name="maxlength" value="130"/>
					<xfweb:attribute name="required" value="no"/>
					<xfweb:attribute name="size" value="70"/>
					<xfweb:attribute name="id" value="numeroIdentificacao2"/>
				</xfweb:field>
				<span id="indicator" class="indicator" style="display: none;"></span>
				<ajax:autocomplete   baseUrl="${pageContext.request.contextPath}/pessoaAjax"
									 parameters="tipoIdentificacao={tipoIdentificacao},numeroIdentificacao={numeroIdentificacao2}"
									 source="numeroIdentificacao2"
									 target="numeroIdentificacao"
									 className="autocomplete"
									 preFunction="preLoading"
									 postFunction="posLoading"
									 indicator="indicator"
									 minimumCharacters="17"/>
			</td>
		</tr>

		<tr>
			<td width="16%" nowrap> <div align="right">Im&oacute;vel Beneficiado:&nbsp;</div></td>
			<td>&nbsp;
				<xfweb:field name="TctImovelBeneficiado_imovel" type="select-one">
					<xfweb:attribute name="optiontitle" value="Informe o Imóvel Beneficiado pelo Título de Cotas"/>
					<xfweb:attribute name="style" value="width:300px;"/>
					<xfweb:attribute name="validationmsg" value="Informe o Imóvel Beneficiado pelo Título de Cotas"/>
					<xfweb:attribute name="mask" value="SELECTED"/>
					<xfweb:attribute name="required" value="no"/>
					<xfweb:attribute name="id" value="pkImovel"/>
				</xfweb:field>
				<span id="progressMsg" style="display:none;"><img alt="Indicator" src="${pageContext.request.contextPath}/jsp/commons/ajax/indicator.gif" /></span>
				<ajax:select
						baseUrl="${pageContext.request.contextPath}/imovelAjax"
						parameters="tipoIdentificacao={tipoIdentificacao},numeroIdentificacao={numeroIdentificacao1}"
						source="numeroIdentificacao1"
						target="pkImovel"
						preFunction="preLoading"
						postFunction="posLoading"
						errorFunction="reportError"/>
				<ajax:select
						baseUrl="${pageContext.request.contextPath}/imovelAjax"
						parameters="tipoIdentificacao={tipoIdentificacao},numeroIdentificacao={numeroIdentificacao2}"
						source="numeroIdentificacao2"
						target="pkImovel"
						preFunction="preLoading"
						postFunction="posLoading"
						errorFunction="reportError"/>
			</td>
		</tr>

		<tr>
			<td width="10%" nowrap><div align="right">Nº Cotas (ha):&nbsp;</div></td>
			<td width="16%">&nbsp;
				<xfweb:field name="TctImovelBeneficiado_cotas" type="text" active="no">
					<xfweb:attribute name="validationmsg"	value="Informe o Número de Cotas (ha)" />
					<xfweb:attribute name="mask" value="FOURDECIMAL" />
					<xfweb:attribute name="required" value="no" />
					<xfweb:attribute name="maxlength" value="16" />
					<xfweb:attribute name="size" value="14" />
					<xfweb:attribute name="value" value="${cotasImovelBeneficiado}" />
				</xfweb:field>
			</td>
		</tr>
		<tr>
			<td width="10%" nowrap><div align="right">Bacia/UPG:&nbsp;</div></td>
			<td>&nbsp;
				<xfweb:field name="searchBacia"	type="arvore-bacia" active="no" load="no">
					<xfweb:attribute name="validationmsg"	value="Informe a Bacia/UPG do Imóvel Beneficiado." />
					<xfweb:attribute name="id" value="searchBacia" />
					<xfweb:attribute name="size" value="40" />
					<xfweb:attribute name="required" value="yes" />
					<c:if test="${sessionScope['XFWEB_MESSAGE'] == null}">
						<xfweb:attribute name="text" value="${modelForm.bacia.nomeCompleto}" />
						<xfweb:attribute name="value" value="${modelForm.bacia.pkBacia}" />
					</c:if>
					<c:if test="${sessionScope['XFWEB_MESSAGE'] != null}">
						<xfweb:attribute name="text" value="${modelForm.bacia.nomeCompleto}" />
						<xfweb:attribute name="value" value="${modelForm.bacia.pkBacia}" />
					</c:if>
				</xfweb:field>
			</td>
		</tr>
		<tr>
			<td width="5%" nowrap><div align="right">Microbacia Hidrográfica:&nbsp;</div>
			</td>
			<td width="10%">&nbsp;
				<xfweb:field name="TctImovelBeneficiado_microbaciaImovel" type="text" active="no">
					<xfweb:attribute name="validationmsg" value="Informe a Microbacia Hidrográfica do Imóvel Beneficiado" />
					<xfweb:attribute name="mask" value="TEXT" />
					<xfweb:attribute name="required" value="no" />
					<xfweb:attribute name="maxlength" value="50" />
					<xfweb:attribute name="size" value="50" />
				</xfweb:field></td>
		</tr>

		<tr>
			<td>&nbsp;</td>
			<td>&nbsp;
				<div align="left">
					<table width="50%" border="0">
						<tr>
							<td width="10%"><xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnSaveImovel" />
								<xfweb:attribute name="caption" value="Adicionar Imóvel" />
								<xfweb:attribute name="description" value="Adicionar Imóvel" />
								<xfweb:attribute name="icon"  value="icon_save.svg" />
								<xfweb:attribute name="action" value="adicionaTctImovelBeneficiado()" />
							</xfweb:xfaces></td>
						</tr>
					</table>
				</div>
			</td>
			<td>&nbsp;<span id="loading" style="visibility: hidden;"><img src="${pageContext.request.contextPath}/jsp/core/imgs/loading.gif" width="15" height="15"></span></td>

		</tr>
		<tr>
			<td colspan="6">
				<iframe name="iframeImovel"  id="iframeImovel"
						src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Tct/Imovel.jsp?random=${random}" style="width: 100%; height: 300px;" frameborder="0" marginheight="0" marginwidth="0" class="tabbox"></iframe>
			</td>
		</tr>

		<tr>
			<td colspan="6">
				<table class="tabshadow" width="100%" border="0" cellspacing="0"
					   cellpadding="0" align="center">
					<tr>
							<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
                                height="4"></td>--%>
					</tr>
				</table>
			</td>
		</tr>

		<!-- / TABs -->
	</table>
	<script language="JavaScript">
        inicializaRequerente();
	</script>
</xfweb:template>