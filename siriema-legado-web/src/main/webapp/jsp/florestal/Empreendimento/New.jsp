<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*, br.com.nexen.florestal.util.* ,java.util.Date,java.util.Calendar, org.apache.commons.lang.*" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<xfweb:template>

<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>

<xfweb:security module="#1088" action="INSERTEMPREENDIMENTO" notification="yes">

<head>
	<title>Novo Empreendimento</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/js/prototype.maskedinput.js"></script>
</head>

<% 	String fkEstado = new String();
	String fkMunicipio = new String();
	Empreendimento empreendimento = new Empreendimento();

	if(session.getAttribute("XFWEB_MESSAGE") == null){
		request.getSession().removeAttribute("imoveis"); %>
		<script> 
			setCookie("ckmunicipios","",1);
			setCookie("ckbacias","",1);
		</script>
	<%}
%>
<c:if test="${not empty param.processo}">
	<c:set var="destiny" value="externo/Processo/NewEmpreedimentoDone.jsp"></c:set>
</c:if>
<c:if test="${empty param.processo}">
	<c:set var="destiny" value="core/CloseWindow.jsp"></c:set>
</c:if>

<c:set var="listPessoaEmpreendimento" value="<%=null %>" scope="session"></c:set>

<script language="JavaScript" type="text/javascript" src="js/Empreendimento.js"></script>
<script>

	function fechar(){
		delCookie("ckmunicipios");
		window.close();
	}

	 function createXMLHttpRequest() {
	   try { return new XMLHttpRequest(); } catch(e) {}
	   try { return new ActiveXObject("Msxml2.XMLHTTP"); } catch (e) {}
	   try { return new ActiveXObject("Microsoft.XMLHTTP"); } catch (e) {}
	   alert("XMLHttpRequest not supported");
	   return null;
	}

	function salvar(){
		if (verificaCampos()){

			//var resposta = verificaShapeFile();

			
		//	if (resposta == 'falseArea'){
		//		resposta = util.WindowYesNoPlus("A área informada no formulário é diferente da área calculada através dos arquivos shape. Deseja continuar a criação do empreendimento?");
		//	}else if (resposta == 'falsePerimetro'){
		//		resposta = util.WindowYesNoPlus("O perímetro informado no formulário é diferente do perímetro calculado através dos arquivos shape. Deseja continuar a criação do empreendimento?");
		//	}


		//	if ((resposta == 'ok') || (resposta == 'sim')){
				xFWeb.formSubmit('FacadeInsertEmpreendimento');
		//	}
		}
	}

</script>


<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<xfweb:form model="Empreendimento" facade="FacadeInsertEmpreendimento" controller="cUPLOAD" type="MULTIPART"  destiny="${destiny }">

<xfweb:field name="active" type="hidden"> 
  <xfweb:attribute name="value" value="1"/>
</xfweb:field> 

<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Salvar"/>
						<xfweb:attribute name="description" value="Salvar e Fechar"/>	
						<xfweb:attribute name="action" value="salvar();"/>
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
					  </xfweb:xfaces>
		  			</td>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnCancel"/>
						<xfweb:attribute name="caption" value="Cancelar"/>
						<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
						<xfweb:attribute name="action" value="fechar();"/>		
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
          <td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="170" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                <td width="91%" align="center"> Dados do Empreendimento </td>
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>

            <table width="80" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Responsável </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
            
            <table width="170" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Contato do Empreendimento </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
			<table width="80" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabAba_4"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center"> Im&oacute;veis </td> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
              </tr> 
            </table>     
			<table width="140" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',5)" id="tabAba_5"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center"> Bacias Hidrogr&aacute;fricas </td> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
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

<!-- DIV TAB - DADOS PESOAIS-->
<div id="tabDados_1" class="tabDataDiv">
	<%@ include file="DadosEmpreendimento.jsp"%>

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
		</tr>
		<tr>
			<td width="10">&nbsp;</td>
			<td> 
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="140" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
									<td width="91%" align="center" >Munic&iacute;pios
									</td>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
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

	<%@ include file="Municipios.jsp"%>
</div>
<!-- / DIV TAB - DADOS PESSOAIS-->

<!-- DIV TAB - RESPONSAVEIS PELO EMPREENDIMENTO -->
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="ResponsavelEmpreendimento.jsp"%>
</div>
<!-- / DIV TAB - RESPONSAVEIS PELO EMPREENDIMENTO -->

<!-- DIV TAB - CONTATOS E ENDEREÇO -->
<div id="tabDados_3" class="tabDataDiv">
	<%@ include file="Contatos.jsp"%>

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
							<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
									<td width="91%" align="center" >Endere&ccedil;o do Empreendimento
									</td>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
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
	<%@ include file="Endereco.jsp"%>
</div>
<!-- / DIV TAB - CONTATOS E ENDEREÇO-->

<!-- DIV TAB - IMOVEIS-->
<div id="tabDados_4" class="tabDataDiv">
	<iframe width="100%" name="iImoveis" height="100%" src="Imoveis.jsp"></iframe>
</div>
<!-- / DIV TAB - IMOVEIS-->

<!-- DIV TAB - BACIAS-->
<div id="tabDados_5" class="tabDataDiv">
	<%@ include file="Bacias.jsp"%>
</div>
<!-- / DIV TAB - BACIAS-->

</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:security> 
</xfweb:template>
