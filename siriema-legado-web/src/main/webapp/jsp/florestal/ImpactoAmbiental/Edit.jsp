<%@ page import="br.com.nexen.florestal.model.ImpactoAmbiental" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<xfweb:template>
<xfweb:security action="UPDATE" type="request">

<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script src="../../js/prototype.maskedinput.js"></script>
<html>
<head>
	<title>Editar Manifestação de Grau Impacto Ambiental</title>
<style>
	BODY { 
		border: 0; 
		margin: 0; 
		cursor: default; 
	}
	.spc5 {
		padding-left: 5px;
		padding-right: 5px;
	}
</style> 
<xfweb:xfaces name="template.head"/>

<script src="js/impactoAmbiental.js"></script>
</head>
<body onload="mascararCampo();" bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="ImpactoAmbiental" facade="FacadeUpdateImpactoAmbiental" destiny="core/CloseWindow.jsp">
<c:if test="${not empty modelForm.nomeRequerente && not empty modelForm.idRequerente}">
	<c:set var="tamanhoIdentificacao" scope="page" value="<%=((ImpactoAmbiental)pageContext.getAttribute("modelForm")).getIdRequerente().length() %>"></c:set>
	<c:if test="${tamanhoIdentificacao > 14}">
		<c:set var="tipoIdentificacao" scope="page" value="2"/> 	
	</c:if>
	<c:if test="${tamanhoIdentificacao == 14}">
		<c:set var="tipoIdentificacao" scope="page" value="0"/> 	
	</c:if>
</c:if>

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
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1);" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Componente A - Localização </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2);xFWeb.Tab('tabAbaB','tabDadosB',1);" id="tabAba_2"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Componente B - Fatores Amb. </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData" id="tabelaC">
              <tr onClick="xFWeb.Tab(this,'tabDados',3);" id="tabAba_3"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Componente C - Sociocultural </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',4);" id="tabAba_4"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Componente D - Nat. Impactos </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>            
          </td>
        </tr>
      </table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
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
                      <td width="17%" align="right" class="spc5">Valor Investimento:</td>
                      <td>&nbsp; 
				  	    <xfweb:field name="valorInvestimento" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o campo [Valor Investimento]."/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="20"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td align="right" class="spc5">Numero Processo:</td>
                      <td>&nbsp; 
				  	    <xfweb:field name="numeroProcesso" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o campo [Numero Processo]."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="14"/>
                          <xfweb:attribute name="id" value="numeroProcesso"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td align="left" colspan="2" class="spc5">Tipo Empreendimento
                      <xfweb:field name="tipoEmpreendimento" type="radio"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <xfweb:attribute name="id" value="tipoEmpreendimento"/>
                          <xfweb:attribute name="onclick" value="showHideTipoEmpreendimento(this)"/>
                        </xfweb:field>Obras lineares de infra-estrutura consideradas de utilidade pública 
				  	    <xfweb:field name="tipoEmpreendimento" type="radio"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="value" value="1"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <xfweb:attribute name="id" value="tipoEmpreendimentoSupressaoVegetal"/>
                          <xfweb:attribute name="onclick" value="showHideTipoEmpreendimento(this)"/>
                        </xfweb:field>Atividade de supress&atilde;o vegetal&nbsp; 
				  	    <xfweb:field name="tipoEmpreendimento" type="radio"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="value" value="2"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <xfweb:attribute name="id" value="tipoEmpreendimento"/>
                          <xfweb:attribute name="onclick" value="showHideTipoEmpreendimento(this)"/>
                        </xfweb:field>Outros 
                      </td>
                    </tr>
                    <tr>
                      <td class="spc5" colspan="2">Requerente já cadastrado? 
                      <xfweb:field name="requerenteCadastrado" type="checkbox" active="no" load="no"> 
                          <xfweb:attribute name="value" value="1"/>
                          <xfweb:attribute name="onclick" value="showHideRequerente(this)"/>
                          <c:if test="${empty modelForm.nomeRequerente}">
                          <xfweb:attribute name="checked" value="yes"/>
                          </c:if>
                        </xfweb:field>             
                      </td>
                    </tr>
					<xfweb:field name="requerente.pkPessoa" type="hidden">
						<xfweb:attribute name="id" value="requerente.pkPessoa"/>
					</xfweb:field>
					<tr id="trRequerenteNaoCadastrado" <c:if test="${empty modelForm.nomeRequerente}">style="display:none"</c:if>> 
                      <td align="right" class="spc5" height="25">Tipo Documento:</td>
                      <td>&nbsp;
                        	<xfweb:field name="tipoRequerenteNaoCadastrado" type="select-one" active="no" load="no"> 
	                        	<xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
	                            <xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="onchange" value="changeRequerenteNaoCadastrado();"/>
	                            <xfweb:attribute name="required" value="no"/>
	                            <xfweb:attribute name="maxlength" value="20"/>
								<xfweb:attribute name="id" value="tipoRequerenteNaoCadastrado"/>
								<c:if test="${(not empty modelForm.nomeRequerente)}">
								<xfweb:attribute name="value" value="${tipoIdentificacao}"/>
								</c:if>
	                            <xfweb:attribute name="size" value="20"/>
                 					<xfweb:attribute name="optiontitle" value="Selecione o Tipo de Identificação"/>
									<xfweb:attributes-options>
										<xfweb:option value="0" text="CPF"/>
										<xfweb:option value="2" text="CNPJ"/>
								 </xfweb:attributes-options>
                           	</xfweb:field> 
				  	  </td>
                   	</tr>
					<tr id="trNomeRequerente" <c:if test="${empty modelForm.nomeRequerente}">style="display:none"</c:if>> 
                      <td align="right" class="spc5" nowrap="nowrap" height="25">Nome Requerente:</td>
                      <td>&nbsp;
                        	<xfweb:field name="nomeRequerente" type="text"> 
	                        	<xfweb:attribute name="validationmsg" value="Informe o nome do requerente."/>
	                            <xfweb:attribute name="mask" value="TEXT"/>
	                            <xfweb:attribute name="required" value="no"/>
	                            <xfweb:attribute name="maxlength" value="80"/>
								<xfweb:attribute name="id" value="nomeRequerente"/>
								<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
	                            <xfweb:attribute name="size" value="20"/>
                           	</xfweb:field> 
				  	  </td>
                   	</tr>
					<tr id="trIdRequerente" <c:if test="${empty modelForm.nomeRequerente}">style="display:none"</c:if> > 
                      <td align="right" class="spc5" nowrap="nowrap" height="25">CPF/CNPJ Requerente:</td>
                      <td>&nbsp;
                        	<xfweb:field name="idRequerente" type="text"> 
	                        	<xfweb:attribute name="validationmsg" value="Informe o CPF/CNPJ do requerente."/>
	                            <xfweb:attribute name="mask" value="TEXT"/>
	                            <xfweb:attribute name="required" value="no"/>
	                            <xfweb:attribute name="maxlength" value="80"/>
								<xfweb:attribute name="id" value="idRequerente"/>
	                            <xfweb:attribute name="size" value="20"/>
                           	</xfweb:field> 
				  	  </td>
                   	</tr>
					<tr id="trRequerente" <c:if test="${not empty modelForm.nomeRequerente}">style="display:none"</c:if>> 
                      <td align="right" class="spc5" height="25">Tipo Documento:</td>
                      <td>&nbsp;
                        	<xfweb:field name="tipoRequerente" type="select-one" active="no" load="no"> 
	                        	<xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
	                            <xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="onchange" value="changeRequerente();"/>
	                            <xfweb:attribute name="required" value="no"/>
	                            <xfweb:attribute name="maxlength" value="20"/>
								<xfweb:attribute name="id" value="requerente"/>
								<c:if test="${empty modelForm.nomeRequerente}">
								<xfweb:attribute name="value" value="${modelForm.requerente.tipo}"/>
								</c:if>
	                            <xfweb:attribute name="size" value="20"/>
                 					<xfweb:attribute name="optiontitle" value="Selecione o Tipo de Identificação"/>
									<xfweb:attributes-options>
										<xfweb:option value="0" text="CPF"/>
										<xfweb:option value="2" text="CNPJ"/>
								 </xfweb:attributes-options>
                           	</xfweb:field> 
				  	  </td>
                   	</tr>
                    <tr id="trCpf" <c:if test="${(not empty modelForm.nomeRequerente)||(modelForm.requerente.tipo!=0)}">style="display:none"</c:if>> 
                      <td align="right" class="spc5" height="25">CPF:</td>
					  <td>&nbsp;
						  	<xfweb:field name="cpf" type="text" active="no" load="no"> 
								<xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
							  	<xfweb:attribute name="mask" value="CPF_AJAX"/>
							  	<xfweb:attribute name="maxlength" value="100"/>
							  	<xfweb:attribute name="required" value="no"/>
							  	<xfweb:attribute name="size" value="50"/>
							  	<xfweb:attribute name="id" value="cpf"/>
							  	<c:if test="${(empty modelForm.nomeRequerente)&&(modelForm.requerente.tipo==0)}">
							  	<xfweb:attribute name="value" value="${modelForm.requerente.nomeCompleto}"/>
							  	</c:if>
							</xfweb:field> 
							<span id="indicator" class="indicator" style="display: none;"></span>
						  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax" source="cpf" target="requerente.pkPessoa" 
						  		parameters="cpf={cpf},tipo={requerente}" className="autocomplete" indicator="indicator" minimumCharacters="14" />
					  </td>
					</tr>
					<tr id="trCnpj" <c:if test="${(not empty modelForm.nomeRequerente)||(modelForm.requerente.tipo!=1)}">style="display:none"</c:if>> 
                      <td align="right" class="spc5" height="25">CNPJ:</td>
					  <td>&nbsp;
					  		<xfweb:field name="cnpj" type="text" active="no" load="no"> 
								<xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
								<xfweb:attribute name="mask" value="CNPJ_AJAX"/>
						 		<xfweb:attribute name="maxlength" value="100"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="size" value="50"/>
								<xfweb:attribute name="id" value="cnpj"/>
								<c:if test="${(empty modelForm.nomeRequerente)&&(modelForm.requerente.tipo==1)}">
								<xfweb:attribute name="value" value="${modelForm.requerente.nomeCompleto}"/>
								</c:if>
							</xfweb:field>
							<span id="indicatorCNPJ" class="indicator" style="display: none;"></span>
						  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/requerenteAjax" source="cnpj" target="requerente.pkPessoa"
								parameters="cnpj={cnpj},tipo={requerente}" className="autocomplete" indicator="indicatorCNPJ" minimumCharacters="17" /> 
					  </td>
					</tr>
			        <tr> 
			          <%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
			        </tr>
					<tr>
					  <td colspan="2">A1- proximidade com Ucs de prote&ccedil;&atilde;o integral e RPPN - ${modelForm.questaoA1}</td>
					</tr>
					<tr>
					  <td colspan="2">
					  	    <xfweb:field name="questaoA1" type="radio" load="no"> 
	                          <xfweb:attribute name="validationmsg" value=""/>
	                          <xfweb:attribute name="mask" value="TEXT"/>
	                          <xfweb:attribute name="value" value="0,1"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="maxlength" value="25"/>
	                          <xfweb:attribute name="size" value="25"/>
	                          <c:if test="${modelForm.questaoA1==0.1}">
	                          <xfweb:attribute name="checked" value="yes"/>
	                          </c:if>
	                        </xfweb:field>&nbsp; &lt;= 4km
					  	    <xfweb:field name="questaoA1" type="radio" load="no"> 
	                          <xfweb:attribute name="validationmsg" value="" />
	                          <xfweb:attribute name="mask" value="TEXT"/>
	                          <xfweb:attribute name="value" value="0,07"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="maxlength" value="25"/>
	                          <xfweb:attribute name="size" value="25"/>
	                          <c:if test="${modelForm.questaoA1==0.07}">
	                          <xfweb:attribute name="checked" value="yes"/>
	                          </c:if>
	                        </xfweb:field>&nbsp; &gt; 4km e &lt;= 6km 
					  	    <xfweb:field name="questaoA1" type="radio" load="no"> 
	                          <xfweb:attribute name="validationmsg" value=""/>
	                          <xfweb:attribute name="mask" value="TEXT"/>
	                          <xfweb:attribute name="value" value="0,05"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="maxlength" value="80"/>
	                          <xfweb:attribute name="size" value="70"/>
	                          <c:if test="${modelForm.questaoA1==0.05}">
	                          <xfweb:attribute name="checked" value="yes"/>
	                          </c:if>
	                        </xfweb:field>&nbsp; &gt; 6km e &lt;= 8km
					  	    <xfweb:field name="questaoA1" type="radio" load="no"> 
	                          <xfweb:attribute name="validationmsg" value=""/>
	                          <xfweb:attribute name="mask" value="TEXT"/>
	                          <xfweb:attribute name="value" value="0,02"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="maxlength" value="80"/>
	                          <xfweb:attribute name="size" value="70"/>
	                          <c:if test="${modelForm.questaoA1==0.02}">
	                          <xfweb:attribute name="checked" value="yes"/>
	                          </c:if>
	                        </xfweb:field>&nbsp; &gt; 8km e &lt;= 10km
					  	    <xfweb:field name="questaoA1" type="radio" load="no"> 
	                          <xfweb:attribute name="validationmsg" value=""/>
	                          <xfweb:attribute name="mask" value="TEXT"/>
	                          <xfweb:attribute name="value" value="0"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="maxlength" value="80"/>
	                          <xfweb:attribute name="size" value="70"/>
	                          <c:if test="${modelForm.questaoA1==0}">
	                          <xfweb:attribute name="checked" value="yes"/>
	                          </c:if>
	                        </xfweb:field>&nbsp; &gt;10km
					  </td>
					</tr>
                    <tr> 
                      <td colspan="2">A2 - interior de UC do grupo de uso sustent&aacute;vel</td>
					</tr>
					<tr>
                      <td colspan="2"> 
					  	    <xfweb:field name="questaoA2" type="radio" load="no"> 
	                          <xfweb:attribute name="validationmsg" value=""/>
	                          <xfweb:attribute name="mask" value="TEXT"/>
	                          <xfweb:attribute name="value" value="0,1"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="maxlength" value="80"/>
	                          <xfweb:attribute name="size" value="70"/>
	                          <c:if test="${modelForm.questaoA2==0.1}">
	                          <xfweb:attribute name="checked" value="yes"/>
	                          </c:if>
	                        </xfweb:field>&nbsp; Situada dentro de UC
					  	    <xfweb:field name="questaoA2" type="radio" load="no"> 
	                          <xfweb:attribute name="validationmsg" value=""/>
	                          <xfweb:attribute name="mask" value="TEXT"/>
	                          <xfweb:attribute name="value" value="0"/>
	                          <xfweb:attribute name="required" value="no"/>
	                          <xfweb:attribute name="maxlength" value="80"/>
	                          <xfweb:attribute name="size" value="70"/>
	                          <c:if test="${modelForm.questaoA2==0}">
	                          <xfweb:attribute name="checked" value="yes"/>
	                          </c:if>
	                        </xfweb:field>&nbsp; N&atilde;o situada dentro de UC
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">A3 - corredores de biodiversidade * definidos no ZEE-MS</td>
                    </tr>
                    <tr>  
                      <td colspan="2">
				  	    <xfweb:field name="questaoA3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
					      <c:if test="${modelForm.questaoA3==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o inserido em corredor
				  	    <xfweb:field name="questaoA3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,1"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA3==0.1}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp;  Parcialmente inserido em corredor
				  	    <xfweb:field name="questaoA3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,2"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA3==0.2}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Totalmente inserido em corredor                         
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">A4 - bacias hidrogr&aacute;ficas</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoA4" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,05"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA4==0.05}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Apor&eacute; ou Nabileque
				  	    <xfweb:field name="questaoA4" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,1"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA4==0.1}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Apa, Amamba&iacute;, Santana, Quit&eacute;ria, Iguatemi, Negro ou Correntes
				  	    <xfweb:field name="questaoA4" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,15"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA4==0.15}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Sucuri&ucirc; ou Verde
				  	    <xfweb:field name="questaoA4" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,2"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA4==0.2}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Ivinhema, Pardo, Miranda ou Taquari						
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">A5 - &Aacute;reas priorit&aacute;rias federais</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoA5" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA5==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&aacute;o h&aacute; ocorr&ecirc;ncia ou h&aacute; sobreposi&ccedil;&atilde;o da APF com UC<br>
				  	    <xfweb:field name="questaoA5" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,1"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA5==0.1}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Prioridade alta<br>
				  	    <xfweb:field name="questaoA5" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,15"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA5==0.15}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Prioridade muito alta<br>
				  	    <xfweb:field name="questaoA5" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,2"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoA5==0.2}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; insuficientemente conhecida ou prioridade extremamente alta<br>
					  </td>
                    </tr>
					<tr>
					  <td colspan="2"> * Considera-se uma faixa de 10 km de largura, sendo 5 km de cada lado dos eixos propostos.<br></td>
					</tr>
                  </table>
				</td>
 			</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	</div>
<div id="tabDados_2" class="tabDataDiv">
 <table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDadosB',1)" id="tabAbaB_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center">B1 - Frag. de Habitats </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDadosB',2)" id="tabAbaB_2"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center">B2 e B3</td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData" id="tabelaB4B5">
              <tr onClick="xFWeb.Tab(this,'tabDadosB',3)" id="tabAbaB_3"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center">B4 e B5</td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDadosB',4)" id="tabAbaB_4"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> B6 e B7 </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>            
          </td>
        </tr>
      </table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
</div>
<div id="tabDadosB_1" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
					<tr>
					  <td colspan="2">B1 - Fragmenta&ccedil;&aacute;o de habitats (RA + RC)</td>
					</tr>
                    <tr> 
                      <td colspan="2">RA - Redução de &aacute;rea por supress&atilde;o vegetal<br>(%) RA = (área suprimida ÷ &aacute;rea total do remanescente) x 100</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB1_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB1_1==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o se aplica
				  	    <xfweb:field name="questaoB1_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,01"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB1_1==0.01}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; &lt; 10%
				  	    <xfweb:field name="questaoB1_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,03"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB1_1==0.03}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; 10-15%
				  	    <xfweb:field name="questaoB1_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,05"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB1_1==0.05}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; &gt; 15%
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">RC - Redu&ccedil;&atilde;o de conectividade</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB1_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB1_2==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o se aplica ou o bloco remanescente ser&acute; &uacute;nico e o fluxo permanecer&aacute; cont&iacute;nuo<br>
				  	    <xfweb:field name="questaoB1_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,03"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB1_2==0.03}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; A fragmenta&ccedil;&atilde;o formar&aacute; grandes blocos e a conex&atilde;o ser&aacute; parcial entre os fragmentos<br>
				  	    <xfweb:field name="questaoB1_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,04"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB1_2==0.04}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; A fragmenta&ccedil;&atilde;o formar&aacute; v&aacute;rios blocos pequenos e isolados com conex&atilde;o parcial entre os fragmentos<br>
				  	    <xfweb:field name="questaoB1_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,05"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB1_2==0.05}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; A fragmenta&ccedil;&atilde;o formar&aacute; dois ou mais blocos, mas colocar&aacute; em risco a integridade dos remanescentes (a exemplo de estradas de rodagem e ferrovias)<br>
					  </td>
                    </tr>
                  </table>
				</td>
 			</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
</div>
<div id="tabDadosB_2" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                      <td colspan="2">B2 - Flora</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB2==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o h&aacute; ocorr&ecirc;ncia 
				  	    <xfweb:field name="questaoB2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,1"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB2==0.1}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; H&aacute; ocorr&ecirc;ncia
					  </td>
                    </tr>
   					<tr> 
                      <td colspan="2">B3 - Fauna</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB3_1" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB3_1==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; H&aacute; ocorr&ecirc;ncia, tr&acirc;nsito ou reprodu&ccedil;&atilde;o de esp&eacute;cies da fauna end&ecirc;mica, rara, vulner&aacute;vel ou amea&ccedil;ada de extin&ccedil;&atilde;o?<br>
				  	    <xfweb:field name="questaoB3_2" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,03"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB3_2==0.03}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Haver&aacute; interrup&ccedil;&atilde;o da circula&ccedil;&atilde;o da fauna nativa terrestre?<br>
				  	    <xfweb:field name="questaoB3_3" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,03"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB3_3==0.03}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Haver&aacute; preju&iacute;zo ou interrup&ccedil;&atilde;o da migra&ccedil;&atilde;o e ou reprodu&ccedil;&atilde;o da ictiofauna?<br>
				  	    <xfweb:field name="questaoB3_4" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,005"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB3_4==0.005}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Haver&aacute; introdu&ccedil;&atilde;o de esp&eacute;cies al&oacute;ctones?<br>
				  	    <xfweb:field name="questaoB3_5" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,005"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB3_5==0.005}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; A instala&ccedil;&atilde;o do empreendimento facilitar&acute; a dispers&atilde;o de esp&eacute;cies al&oacute;ctones?<br>
				  	    <xfweb:field name="questaoB3_6" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,01"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB3_6==0.01}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; A instala&ccedil;&atilde;o do empreendimento causar&aacute; altera&ccedil;&atilde;o na din&acirc;mica de vetores?                        
					  </td>
                    </tr>
                  </table>
				</td>
 			</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
</div>
<div id="tabDadosB_3" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                   <tr> 
                      <td colspan="2">B4 - Solo e Subsolo</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB4_1" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB4_1==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Interven&ccedil;&otilde;es nos solos poder&atilde;o gerar consequencias negativas irrevers&iacute;veis &agrave; permeabilidade do solo e sua macro e micro drenagem?<br>
				  	    <xfweb:field name="questaoB4_2" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB4_2==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; As interven&ccedil;&otilde;es nos solos poder&atilde;o potencializar a erodibilidade e carreamento de sedimentos que possam provocar assoreamentos nos cursos d'&aacute;gua?<br> 
				  	    <xfweb:field name="questaoB4_3" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB4_3==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; O empreendimento &eacute; incompat&iacute;vel com os usos do solo no entorno, tais como recrea&ccedil;&atilde;o, agricultuta, florestas?<br>  
				  	    <xfweb:field name="questaoB4_4" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB4_4==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Haver&aacute; deposi&ccedil;&atilde;o de produtos que possam gerar contamina&ccedil;&atilde;o dos solos?<br>
				  	    <xfweb:field name="questaoB4_5" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB4_5==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Haver&aacute; perda da camada superficial do solo, com preju&iacute;zo ao banco de sementes e fauna associada?   
					  </td>
                    </tr>
					<tr>
					  <td colspan="2">B5 - Recursos H&iacute;dricos (B51 + B52 + B53)</td>
					</tr>
                    <tr> 
                      <td colspan="2">B51 - Altera&ccedil;&atilde;o do sistema hidrol&oacute;gico, ecossistema aqu&aacute;tico e associado</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB5_1_1" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,008"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_1_1==0.008}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; O empreendimento causar&aacute; a diminui&ccedil;&atilde;o da vaz&atilde;o ou do volume de &aacute;gua dos corpos de &aacute;gua?
						<br/>
				  	    <xfweb:field name="questaoB5_1_2" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,009"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_1_2==0.009}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Poder&aacute; afetar irreversivelmente o padr&atilde;o de drenagem da &aacute;rea?
						<br/>
				  	    <xfweb:field name="questaoB5_1_3" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,009"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_1_3==0.009}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; O empreendimento causar&aacute; altera&ccedil;&otilde;es nos padr&otilde;es de qualidade da &aacute;gua?
						<br/>
				  	    <xfweb:field name="questaoB5_1_4" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,009"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_1_4==0.009}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Poder&aacute; ocorrer o rebaixamento do len&ccedil;ol fre&aacute;tico, com preju&iacute;zo &agrave; recarga do aqu&iacute;fero?                        
						<br/>
				  	    <xfweb:field name="questaoB5_1_5" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,005"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_1_5==0.005}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Haver&aacute; altera&ccedil;&atilde;o no curso original do corpo h&iacute;drico superficial?                         
						<br/>
				  	    <xfweb:field name="questaoB5_1_6" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,005"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_1_6==0.005}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Poder&aacute; resultar em altera&ccedil;&otilde;es no leito e margens dos cursos d'&aacute;gua?                         
						<br/>
				  	    <xfweb:field name="questaoB5_1_7" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,005"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_1_7==0.005}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Haver&aacute; preju&iacute;zo à din&acirc;mica da popula&ccedil;&atilde;o de ictiofauna e demais comunidades de organismos do meio aqu&aacute;tico?                         
						<br/>
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">B52 - Usos da &aacute;gua</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB5_2_1" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,001"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_2_1==0.001}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Dom&eacute;stico
				  	    <xfweb:field name="questaoB5_2_2" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,006"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_2_2==0.006}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Industrial
				  	    <xfweb:field name="questaoB5_2_3" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,005"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_2_3==0.005}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Irriga&ccedil;&atilde;o
				  	    <xfweb:field name="questaoB5_2_4" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,009"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_2_4==0.009}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Recep&ccedil;&atilde;o e dilui&ccedil;&atilde;o de efluente l&iacute;quido
				  	    <xfweb:field name="questaoB5_2_5" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,002"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_2_5==0.002}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Gera&ccedil;&atilde;o de energia
				  	    <xfweb:field name="questaoB5_2_6" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,002"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_2_6==0.002}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Navega&ccedil;&atilde;o
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">B53 - Efici&ecirc;ncia de gera&ccedil;&atilde;o de energia el&eacute;trica (para empreendimentos Hidrel&eacute;tricos) Rela&ccedil;&atilde;o AI/P - &aacute;rea inundada (ha) dividida pela pot&ecirc;ncia </td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB5_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_3==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Não se aplica
				  	    <xfweb:field name="questaoB5_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,005"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_3==0.005}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; AI/P &lt;= 1,0
				  	    <xfweb:field name="questaoB5_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,010"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_3==0.010}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; 1,0 &lt; AI/P &lt;= 20,0
				  	    <xfweb:field name="questaoB5_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,015"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_3==0.015}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; 20,0 &lt; AI/P &lt;= 40,0
				  	    <xfweb:field name="questaoB5_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,020"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_3==0.020}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; 40,0 &lt; AI/P &lt;= 60,0
				  	    <xfweb:field name="questaoB5_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,025"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB5_3==0.025}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; &gt;= 60,0
					  </td>
                    </tr>
                  </table>
				</td>
 			</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
</div>
<div id="tabDadosB_4" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left" id="tabelaB6">
                    <tr> 
                      <td colspan="2">B6 - Recursos Atmosf&eacute;ricos (AR)  (B61 + B62 + B63)</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB6_1" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,025"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_1==0.025}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; B61 - Emiss&atilde;o de material particulado
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">B62 - Emiss&atilde;o de gases</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB6_2_1" type="checkbox" load="no">
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,01"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_2_1==0.01}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; NOx
				  	    <xfweb:field name="questaoB6_2_2" type="checkbox" load="no">
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,01"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_2_2==0.01}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; SOx
				  	    <xfweb:field name="questaoB6_2_3" type="checkbox" load="no">
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,01"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_2_3==0.01}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; CH4
				  	    <xfweb:field name="questaoB6_2_4" type="checkbox" load="no">
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,01"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_2_4==0.01}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; CO                        
				  	    <xfweb:field name="questaoB6_2_5" type="checkbox" load="no">
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,01"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_2_5==0.01}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; CO2
				  	    <xfweb:field name="questaoB6_2_6" type="checkbox" load="no">
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,01"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_2_6==0.01}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; COV
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">B63 - Demais vari&aacute;veis</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB6_3_1" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,05"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_3_1==0.05}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; A dire&ccedil;&atilde;o predominante dos ventos &eacute; em relação a cidade ou aglomerados populacionais?
						<br/>
				  	    <xfweb:field name="questaoB6_3_2" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,03"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB6_3_2==0.03}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; H&aacute; algum fator climm&aacute;tico que possa influenciar a dispers&atilde;o de poluentes? (inversão t&eacute;rmica, velocidade do vento, calmaria, classe de estabilidade atmosf&eacute;rica)
					  </td>
                    </tr>
                    </table>
				  </td>
 				</tr>
 				<tr>
 				  <td colspan="2">
                    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                      <td colspan="2">B7 - Paisagem</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoB7" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,10"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB7==0.10}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Pouco comprometida 
				  	    <xfweb:field name="questaoB7" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,05"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB7==0.05}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Medianamente comprometida 
				  	    <xfweb:field name="questaoB7" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoB7==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Muito comprometida 
					  </td>
                    </tr>
                  </table>
 				  </td>
 				</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
</div>
<div id="tabDados_3" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                      <td colspan="2">C1- Remanejamento ou assentamento</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoC1" type="checkbox" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,1"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC1==0.1}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Haver&aacute; remanejamento e/ou assentamento da comunidade em fun&ccedil;&atilde;o da instala&ccedil;&atilde;o do empreendimento?  
					  </td>
                    </tr>
					<tr>
					  <td colspan="2">C2- Patrim&ocirc;nio Cultural</td>
					</tr>
                    <tr> 
                      <td colspan="2">Bens imateriais</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoC2_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,06"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_1==0.06}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Perda total
				  	    <xfweb:field name="questaoC2_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,04"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_1==0.04}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Redu&ccedil;&atilde;o
				  	    <xfweb:field name="questaoC2_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_1==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Altera&ccedil;&atilde;o
				  	    <xfweb:field name="questaoC2_1" type="radio" load="no">
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_1==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o se aplica
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">Patrim&ocirc;nio hist&oacute;rico e art&iacute;stico</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoC2_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,06"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_2==0.06}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Perda total 
				  	    <xfweb:field name="questaoC2_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,04"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_2==0.04}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Redu&ccedil;&atilde;o 
				  	    <xfweb:field name="questaoC2_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_2==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Altera&ccedil;&atilde;o
				  	    <xfweb:field name="questaoC2_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_2==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o se aplica
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">Patrim&ocirc;nio espeleol&oacute;gico</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoC2_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,06"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_3==0.06}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Perda total 
				  	    <xfweb:field name="questaoC2_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,04"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_3==0.04}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Redu&ccedil;&atilde;o 
				  	    <xfweb:field name="questaoC2_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_3==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Altera&ccedil;&atilde;o
				  	    <xfweb:field name="questaoC2_3" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_3==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o se aplica
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">Mat&eacute;ria-Prima</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoC2_4" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,06"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_4==0.06}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Perda total 
				  	    <xfweb:field name="questaoC2_4" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,04"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_4==0.04}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Redu&ccedil;&atilde;o 
				  	    <xfweb:field name="questaoC2_4" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_4==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Altera&ccedil;&atilde;o
				  	    <xfweb:field name="questaoC2_4" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_4==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o se aplica
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">Acessibilidade ao patrim&ocirc;nio cultural</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoC2_5" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,06"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_5==0.06}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Perda total 
				  	    <xfweb:field name="questaoC2_5" type="radio" load="no">  
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,04"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_5==0.04}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Redu&ccedil;&atilde;o 
				  	    <xfweb:field name="questaoC2_5" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,02"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_5==0.02}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Altera&ccedil;&atilde;o
				  	    <xfweb:field name="questaoC2_5" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoC2_5==0}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; N&atilde;o se aplica
					  </td>
                    </tr>
                  </table>
				</td>
 			</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
</div>
<div id="tabDados_4" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                      <td colspan="2">D1 Ab - Abrang&ecirc;ncia territorial</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoD1_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,03"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoD1_1==0.03}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp;Impactos limitados &agrave; &aacute;rea de uma microbacia<br> 
				  	    <xfweb:field name="questaoD1_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,06"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoD1_1==0.06}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp;Impactos que ultrapassem a &aacute;rea de uma microbacia, mas limitados &agrave; &aacute;rea de uma bacia de 3ª ordem<br> 
				  	    <xfweb:field name="questaoD1_1" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,10"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoD1_1==0.10}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Impactos que ultrapassem a &aacute;rea de uma bacia de 3ª ordem
					  </td>
                    </tr>
                    <tr> 
                      <td colspan="2">D2 T - temporalidade (referente &agrave; resili&ecirc;ncia do ambiente)</td>
                    </tr>
                    <tr>  
                      <td colspan="2"> 
				  	    <xfweb:field name="questaoD1_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,03"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoD1_2==0.03}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Imediata: at&eacute; 5 anos ap&oacute;s a instala&ccedil;&atilde;o do empreendimento<br>
				  	    <xfweb:field name="questaoD1_2" type="radio" load="no">
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,05"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoD1_2==0.05}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Curta: superior a 5 e at&eacute; 15 anos ap&oacute;s a instala&ccedil;&atilde;o do empreendimento<br>
				  	    <xfweb:field name="questaoD1_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,07"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoD1_2==0.07}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; M&eacute;dia: superior a 15 e at&eacute; 30 anos ap&oacute;s a instala&ccedil;&atilde;o do empreendimento<br>
				  	    <xfweb:field name="questaoD1_2" type="radio" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="0,10"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <c:if test="${modelForm.questaoD1_2==0.10}">
	                      <xfweb:attribute name="checked" value="yes"/>
	                      </c:if>
                        </xfweb:field>&nbsp; Longa: superior a 30 anos ap&oacute;s a instala&ccedil;&atilde;o do empreendimento
					  </td>
                    </tr>
                  </table>
				</td>
 			</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
</div>	
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
	<c:if test="${modelForm.tipoEmpreendimento==1}">
	showHideTipoEmpreendimento(document.getElementById('tipoEmpreendimentoSupressaoVegetal'));
	</c:if>
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:security>
</xfweb:template>
