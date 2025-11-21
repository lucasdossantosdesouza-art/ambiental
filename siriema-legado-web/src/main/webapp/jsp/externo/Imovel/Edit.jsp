<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt"%>
<%@ page
	import="br.com.nexen.florestal.model.*,org.apache.commons.lang.*"%>
<%@ include file="../../core/theme/Default/themeINI.jsp"%>
<xfweb:template>
	<xfweb:security type="request" action="UPDATEIMOVELEXTERNO"
		notification="yes">
		<%
			/*RECUPERA IMOVEL*/
					Imovel imovel = (Imovel) Imovel
							.findByPrimaryKey(new Integer(request
									.getParameter("OId")));
					PessoaImovel pessoaImovel = PessoaImovel
							.findByImovel(imovel.getPkImovel());
					Pessoa pessoa = null;
					if (pessoaImovel != null) {
						pessoa = pessoaImovel.getPessoa();
					}
					String estado = (imovel.getEstado() != null ? imovel
							.getEstado().getPkEstado().toString() : "");
					String municipio = (imovel.getMunicipio() != null ? imovel
							.getMunicipio().getPkMunicipio().toString() : "");

					String municipioComarca = (imovel.getComarca() != null
							? imovel.getComarca().getPkMunicipio().toString()
							: "");
					String estadoComarca = (imovel.getComarca() != null
							? imovel.getComarca().getEstado().getPkEstado()
									.toString()
							: "");

					//** ATUALIZA A ABA ULTILIZADA
					String aba = "1";
					if (request.getParameter("aba") != null
							&& !request.getParameter("aba")
									.equalsIgnoreCase("")) {
						aba = request.getParameter("aba");
					}
		%>
		<c_rt:set var="pessoa" scope="page"
			value="${sessionScope['FLORESTAL.PESSOA']}" />

		<head>
		<title>Editar Im&oacute;vel</title>
		<style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
		<xfweb:xfaces name="template.head" />
		</head>
		<script language="JavaScript" type="text/javascript"
			src="js/Imovel.js"></script>
		<script language="JavaScript" type="text/javascript"
			src="../Pais/js/Pais.js"></script>
		<script language="JavaScript" type="text/javascript"
			src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>

		<script>


//** VERIFICAÇÕES ANTES DE SUBMETER O FACADE
function salvar(){

	var valido = verificaRamo();

	verificaTipo();
	
	if (valido != false){
		valido = verificaPais();

		if (valido != false){
			xFWeb.formSubmit('FacadeUpdateImovel');
		}
	}
}

//** CARREGA OS COMBOS DE ESTADO E MUNICIPIO
function carregaCombo(divName,frameName){
	document.getElementById(divName).innerHTML = document.getElementById(frameName).contentWindow.document.getElementById('divCombo').innerHTML;
}

//** EXIBE OS CAMPOS CORRETOS DE ESTADO E MUNICIPIO DEPEDENDO DO PAIS ESCOLHIDO
function changePais(pais){
	if (document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].text == "BRASIL"){
			document.getElementById('displayComboEstado').style.display = "block";
			document.getElementById('displayProvincia').style.display = "none";
			document.getElementById('displayComboMun').style.display = "block";
			document.getElementById('displayCidade').style.display = "none";	
			document.getElementById('iframeEstado').src='../Pais/combo-estado.jsp?fkPais='+pais+'&fkEstado=<%=estado%>';
			document.getElementById('iframeMunicipio').src='../Pais/combo-municipio.jsp?fkEstado=<%=estado%>&fkMunicipio=<%=municipio%>';
	}else{
			document.getElementById('displayComboEstado').style.display = "none";
			document.getElementById('displayProvincia').style.display = "block";
			document.getElementById('displayComboMun').style.display = "none";
			document.getElementById('displayCidade').style.display = "block";

			//** LIMPA OS CAMPOS DE ESTADO E MUNICIPIO CASO SEJA ESCOLHIDO OUTRO PAIS
			if (pais != <%=imovel.getPais().getPkPais()%>){
				document.getElementById('provincia').value = "";
				document.getElementById('cidade').value = "";
			}else{
				document.getElementById('provincia').value = "<%=imovel.getProvincia()%>";
				document.getElementById('cidade').value = "<%=imovel.getCidade()%>";				
			}
	}
}
function limpaCookie(){
	setCookie("ckbacias"," ",1);
	window.close();
}

function maskCertificacaoIncra(object) {
	numero=object.value;
	numero=numero.replace(/\D/g,""); 					//Remove tudo o que não é dígito
//	numero=numero.replace(/^(\d\d)(\d)/g,"($1) $2");	//Coloca parênteses em volta dos dois primeiros dígitos
	numero=numero.replace(/(\d{12})(\d)/,"$1-$2");		//Coloca hífen entre o décimo segundo e décimo terceiro dígitos
	object.value=numero;
}

</script>


		<body bgcolor="#FFFFFF" text="#000000"
			 leftmargin="0"
			topmargin="0" marginwidth="0" marginheight="0">



		<xfweb:form model="Imovel" facade="FacadeUpdateImovel" destiny="core/CloseWindow.jsp" controller="cUPLOAD" type="MULTIPART">
			<!-- MENU -->
			<table id=toolbar cellspacing="0">
				<tr>
					<td>
					<table cellspacing="0">
						<tr>
							<td><xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnSave" />
								<xfweb:attribute name="caption" value="Salvar" />
								<xfweb:attribute name="description" value="Salvar e Fechar" />
								<xfweb:attribute name="icon"  value="icon_save.svg" />
								<xfweb:attribute name="action" value="salvar()" />
							</xfweb:xfaces></td>
							<td><xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnCancel" />
								<xfweb:attribute name="caption" value="Cancelar" />
								<xfweb:attribute name="description" value="Cancelar e Fechar" />
								<xfweb:attribute name="action" value="limpaCookie()" />
								<xfweb:attribute name="icon"  value="icon_close.svg" />
							</xfweb:xfaces></td>
						</tr>
					</table>
					</td>
				</tr>
			</table>
			<!-- / MENU -->

			<!-- TABs -->
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
						height="5"></td>
				</tr>
				<tr>
					<td width="10">&nbsp;</td>
					<td>
					<table width="100%" border="0" cellspacing="0" cellpadding="0"
						align="center">
						<tr>
							<td align="left" nowrap
								background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="194" border="0" align="left" cellpadding="0"
								cellspacing="0" class="tabData">
								<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
									<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
										height="24" width="16"></td>
									<td width="91%" align="center">Dados Im&oacute;vel</td>
									<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
										height="24" width="16"></td>
								</tr>
							</table>
							<table width="194" border="0" align="left" cellpadding="0"
								cellspacing="0" class="tabData">
								<tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2">
									<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
										height="24" width="16"></td>
									<td width="91%" align="center">Endereço</td>
									<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
										height="24" width="16"></td>
								</tr>
							</table>
							<table width="194" border="0" align="left" cellpadding="0"
								cellspacing="0" class="tabData">
								<tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3">
									<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
										height="24" width="16"></td>
									<td width="91%" align="center">Dados Cartoriais</td>
									<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
										height="24" width="16"></td>
								</tr>
							</table>
							<table width="194" border="0" align="left" cellpadding="0"
								cellspacing="0" class="tabData">
								<tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabAba_4">
									<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
										height="24" width="16"></td>
									<td width="91%" align="center">Arquivos Shape</td>
									<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif"
										height="24" width="16"></td>
								</tr>
							</table>
							</td>
						</tr>
					</table>
					<table class="tabrunner" width="100%" border="0" cellspacing="0"
						cellpadding="0" align="center">
						<tr>
							<%--<td background="../../core/theme/Default/Tabs/tabrunner.gif"--%>
								<%--height="7" colspan="3"></td>--%>
						</tr>
					</table>
					<table class="tabshadow" width="100%" border="0" cellspacing="0"
						cellpadding="0" align="center">
						<tr>
							<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif"--%>
								<%--height="4"></td>--%>
						</tr>
					</table>
					</td>
					<td width="10">&nbsp;</td>
				</tr>
			</table>
			<!-- / TABs -->

			<!-- DIV TAB -->
			<div id="tabDados_1" class="tabDataDiv"><%@ include
				file="DadosImovel.jsp"%></div>
			<!-- / DIV TAB -->

			<!-- DIV TAB -->
			<div id="tabDados_2" class="tabDataDiv"><%@ include
				file="Endereco.jsp"%></div>
			<!-- / DIV TAB -->

			<!-- DIV TAB -->
			<div id="tabDados_3" class="tabDataDiv"><%@ include
				file="DadosCartoriais.jsp"%></div>
			<!-- / DIV TAB -->
			<!-- DIV TAB -->
			<div id="tabDados_4" class="tabDataDiv"><%@ include
				file="ArquivosShape.jsp"%></div>
			<!-- / DIV TAB -->


		</xfweb:form>


		<script>
	//** AO CARREGAR A PÁGINA RECUPERA A ABA QUE ESTAVA SENDO UTILIZADA
	xFWeb.Tab('tabAba','tabDados',<%=aba%>);


	//** AO CARREGAR A PÁGINA RECUPERA OS VALORES DE PAIS/ESTADO/MUNICIPIO DO MODEL
	changePais('<%=imovel.getPais().getPkPais()%>');

	document.all['comarca.estado.pkEstado'].value='<%=estadoComarca%>';
	document.all['iframeComarca'].src='combo-comarca.jsp?fkEstadoComarca=<%=estadoComarca%>&fkComarca=<%=municipioComarca%>';

	//** A DEPENDER DO TIPO DO IMPOSTO CARREGAR IPTU OU ITR
	changeTipo();
</script>

		</body>
		</html>
	</xfweb:security>
</xfweb:template>
