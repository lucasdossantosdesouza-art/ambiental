<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*, br.com.nexen.xfweb.util.XContext; " %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>

<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<script language="JavaScript" type="text/javascript" src="../Pais/js/Pais.js"></script>
<script language="JavaScript" type="text/javascript" src="js/PessoaJuridica.js"></script>
<script language="JavaScript" type="text/javascript" src="../../js/prototype.maskedinput.js"></script>

<%
	//**RECUPERA PESSOA
	Pessoa pessoa = (Pessoa) Pessoa.findPessoaByPrimaryKey(new Integer(request.getParameter("OId")));
	Integer tipoIdentificacao = pessoa.getTipoIdentificacao();
	String estado = (pessoa.getEstado() != null?pessoa.getEstado().getPkEstado().toString():"");
	String municipio = (pessoa.getMunicipio() != null?pessoa.getMunicipio().getPkMunicipio().toString():"");

	
	//** ATUALIZA A ABA ULTILIZADA
	String aba = "1";
	if (request.getParameter("aba") != null && !request.getParameter("aba").equalsIgnoreCase("")) { 
		aba = request.getParameter("aba");
	}
%>	

<head>
	<title>Editar Pessoa Jurídica</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script>
function salvar(CNPJ) 
{	
	var valido = true;	  

	valido = checaCNPJ(CNPJ);

	if (valido != false){	

		valido = verificaPais();

		if (valido!=false){
			selecionaRamos();
			document.getElementById('nacionalidade').disabled=false;
			document.getElementById('cnpj').disabled=false;
			document.getElementById('identificacaoEstrangeira').disabled=false;
			xFWeb.formSubmit('FacadeUpdatePessoaJuridica');
		}
	}
 }

//** EXIBE OS CAMPOS CORRETOS DE ESTADO E MUNICIPIO DEPEDENDO DO PAIS ESCOLHIDO
function changePais(pais){
	if (document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].text == "BRASIL"){
			document.all['displayComboEstado'].style.display = "block";
			document.all['displayProvincia'].style.display = "none";
			document.all['displayComboMun'].style.display = "block";
			document.all['displayCidade'].style.display = "none";	
			document.all['iframeEstado'].src='../Pais/combo-estado.jsp?fkPais='+pais+'&fkEstado=<%=estado%>';
			document.all['iframeMunicipio'].src='../Pais/combo-municipio.jsp?fkEstado=<%=estado%>&fkMunicipio=<%=municipio%>';
	}else{
			document.all['displayComboEstado'].style.display = "none";
			document.all['displayProvincia'].style.display = "block";
			document.all['displayComboMun'].style.display = "none";
			document.all['displayCidade'].style.display = "block";	

			//** LIMPA OS CAMPOS DE ESTADO E MUNICIPIO CASO SEJA ESCOLHIDO OUTRO PAIS
			if (pais != <%=pessoa.getPais().getPkPais()%>){
				document.getElementById('provincia').value = "";
				document.getElementById('cidade').value = "";
			}else{
				document.getElementById('provincia').value = "<%=pessoa.getProvincia()%>";
				document.getElementById('cidade').value = "<%=pessoa.getCidade()%>";
			}
	}
}

function masktelefone(object) {
	numero=object.value;
	numero=numero.replace(/\D/g,""); 					//Remove tudo o que não é dígito
	numero=numero.replace(/^(\d\d)(\d)/g,"($1) $2");	//Coloca parênteses em volta dos dois primeiros dígitos
	numero=numero.replace(/(\d{4})(\d)/,"$1-$2");		//Coloca hífen entre o quarto e o quinto dígitos
	object.value=numero;
}

Event.observe(window, 'load', function() {

    new MaskedInput('#inscricaoEstadual', '99.99.9999');
});

</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">


<xfweb:form model="PessoaJuridica" facade="FacadeUpdatePessoaJuridica" destiny="core/CloseWindow.jsp">

<xfweb:field name="status" type="hidden" load="no">
  <xfweb:attribute name="value" value="1"/> 
</xfweb:field>

<xfweb:field name="tipo" type="hidden" load="no">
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
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
						<xfweb:attribute name="action" value="salvar();"/>
					  </xfweb:xfaces>
		  			</td>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnCancel"/>
						<xfweb:attribute name="caption" value="Cancelar"/>
						<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
						<xfweb:attribute name="action" value="limpaCookie()"/>			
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
            <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                      <%--  <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                            <td width="91%" align="center"> Dados Pessoais </td>
                              <%--    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                           </tr>
                         </table>
                         <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                           <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2">
                             <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                 <td width="91%" align="center"> Contatos </td>
                                 <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                           </tr>
                         </table>
                         <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                           <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3">
                             <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                             <td width="91%" align="center"> Endere&ccedil;o </td>
                             <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                           </tr>
                         </table>
                         <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                           <tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabAba_4">
                             <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                             <td width="91%" align="center"> Ramo de Atividade </td>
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

<!-- DIV TAB - DADOS PESOAIS-->
<div id="tabDados_1" class="tabDataDiv">
	<%@ include file="DadosPessoais.jsp"%>
</div>
<!-- / DIV TAB - DADOS PESSOAIS-->

<!-- DIV TAB - CONTATOS-->
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="../Pessoa/Contatos.jsp"%>
</div>
<!-- / DIV TAB - CONTATOS-->

<!-- DIV TAB - ENDERECO-->
<div id="tabDados_3" class="tabDataDiv">
	<%@ include file="../Pessoa/Endereco.jsp"%>
</div>
<!-- / DIV TAB - ENDERECO-->

<!-- DIV TAB - RAMOATIVIDADE-->
<div id="tabDados_4" class="tabDataDiv">
	<%@ include file="../Pessoa/RamoAtividade.jsp"%>
</div>
<!-- / DIV TAB - RAMOATIVIDADE-->

</xfweb:form>

<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',<%=aba%>);
	changePais(<%=pessoa.getPais().getPkPais()%>);
	<%if (pessoa.getNomeTipoIdentificacao().equals("CNPJ")){%>
		changeNacional();
	<%}else{%>
		changeEstrangeira();
	<%}%>
</script>

</body>
</html>
</xfweb:template>
