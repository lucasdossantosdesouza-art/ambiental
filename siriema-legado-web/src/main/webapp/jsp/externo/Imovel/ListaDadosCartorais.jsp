<xfweb:methodObject name="pais" method="Pais.findByName">
	<xfweb:filter name="nome" value="BRASIL"/>
</xfweb:methodObject>

<xfweb:method name="itemsEstado" method="Estado.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="pais.pkPais" value="${pais.pkPais}" criteria="==" type="Integer"/>		
</xfweb:method>
<c:set var="random" value="<%=Math.random() %>" />
<script>
function limparSelect(objName, texto) {
	var obj = document.getElementById(objName);
	if(obj != null && obj != undefined) {
		while (obj.length > 0) {
		    obj.remove(0);
		}
		var optn = document.createElement("OPTION");
		optn.text = texto;
		optn.value = "";
		obj.options.add(optn);
	}
}

function limparFormulario() {
	document.getElementById("tipoCartorio").value = "";
	document.getElementById("cartorio").value = "";
	document.getElementById("fkEstadoCartorioImovel").value = "";
	limparSelect("fkComarcaCartorioImovel",  "Selecione o estado");
	document.getElementById("numero").value = "";
	document.getElementById("livro").value = "";
	document.getElementById("folha").value = "";
	document.getElementById("areaTotalDocumentada").value = "";
	document.getElementById("indicatorCartorioImovel").innerHTML = "";
}

function preLoading() {
	document.getElementById('loading').style.visibility = 'visible';
}

function posLoading() {
	document.getElementById('loading').style.visibility = 'hidden';
	if(!hasError()) {
		document.getElementById("gridComarcaImovel").src = "${pageContext.request.contextPath}/jsp/florestal/Imovel/ListaDadosCartoraisGrid.jsp?${random}";
	}
}

function hasError() {
	var mensagemErro = document.getElementById("indicatorCartorioImovel").innerHTML; 
	if(mensagemErro != "") {
		util.WindowInformation(mensagemErro);
		return true;
	} else {
		limparFormulario();
		return false;
	}
}
</script>
<span id="indicatorCartorioImovel" class="indicatorCartorioImovel" style="display: none;"></span>
<table width="97%" border="0" cellspacing="0" cellpadding="0" align="center">
<tr>
	<td height="4">&nbsp;</td>
</tr>
<tr>
	<td height="4">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
				<tr>
					<td width="16%" nowrap> <div align="right">Tipo do Cart&oacute;rio&nbsp;</div></td>
					<td colspan="7">
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
					  <td width="40%">&nbsp;<xfweb:field name="tipoCartorio" type="select-one" active="no" load="no"> 
						<xfweb:attribute name="validationmsg" value="Informe o tipo de cartório em que o imóvel foi registrado"/>
						<xfweb:attribute name="mask" value="SELECTED"/>
						<xfweb:attribute name="required" value="no"/>
						<xfweb:attribute name="optiontitle" value=""/>
						<xfweb:attribute name="id" value="tipoCartorio"/>
						<xfweb:attributes-options>	
							<xfweb:option value="0" text="CARTÓRIO DE TÍTULOS, NOTAS E DOCUMENTOS"/>
							<xfweb:option value="1" text="CARTÓRIO DE REGISTRO DE IMÓVEIS E HIPOTECAS"/>
						</xfweb:attributes-options>
						<xfweb:attribute name="style" value="width: 90%"/>
						</xfweb:field><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
					  </td>
					  <td width="15%"><div align="right"> Nome do Cart&oacute;rio&nbsp;</div></td>
					  <td width="40%">&nbsp; 				  	                 		
						<xfweb:field name="cartorio" type="text" active="no" load="no">
						  <xfweb:attribute name="validationmsg" value="Informe o Cartório da Escritura do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="60"/>
						  <xfweb:attribute name="style"  value="width: 90%"/>
						  <xfweb:attribute name="id" value="cartorio"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
						</td>
					</tr>
					</table>
					</td>
				</tr>
				<tr>
					<td width="16%" nowrap ><div align="right">Estado da Comarca&nbsp;</div></td>
					<td colspan="7">&nbsp;
						<xfweb:field name="fkEstadoCartorioImovel" type="select-one" active="no" load="no">
							<xfweb:attribute name="validationmsg" value="Informe o estado da comarca"/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="id" value="fkEstadoCartorioImovel"/>
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attributes-method method="itemsEstado" text="nome" value="pkEstado"/>
						</xfweb:field><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
						<ajax:select baseUrl="${pageContext.request.contextPath}/municipioAjax" source="fkEstadoCartorioImovel" target="fkComarcaCartorioImovel" parameters="estado={fkEstadoCartorioImovel}" />					
					</td>
				</tr>
				<tr> 
					<td width="16%" nowrap> <div align="right">Munic&iacute;pio da Comarca&nbsp;</div></td>
					<td colspan="7">&nbsp;
						<xfweb:field name="fkComarcaCartorioImovel" type="select-one" active="no" load="no">
							<xfweb:attribute name="validationmsg" value="Informe o município"/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="id" value="fkComarcaCartorioImovel"/>
							<xfweb:attributes-options>	
								<xfweb:option value="" text="Selecione o estado"/>
							</xfweb:attributes-options>
						</xfweb:field><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
					</td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Matr&iacute;cula/Registro&nbsp;</div></td>
				  <td>&nbsp; 				  	                 		
						<xfweb:field name="numero" type="text" active="no" load="no"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Número da Escritura do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="25"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						  <xfweb:attribute name="id" value="numero"/>
						</xfweb:field><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
				  </td>
				  <td><div align="right">Livro&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="livro" type="text" active="no" load="no"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Livro da Escritura do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="15"/>
						  <xfweb:attribute name="size" value="6"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						  <xfweb:attribute name="id" value="livro"/>
						</xfweb:field><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
				  </td>
				  <td> <div align="right">Folha&nbsp;</div></td>
				  <td>&nbsp; 
						<xfweb:field name="folha" type="text" active="no" load="no"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Folha do Livro da Escritura do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="15"/>
						  <xfweb:attribute name="size" value="6"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						  <xfweb:attribute name="id" value="folha"/>
						</xfweb:field><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
				  </td>
				  <td> <div align="right">&Aacute;rea Total Documentada (ha)&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="areaTotalDocumentada" type="text" active="no" load="no"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Área Total Documentada do Imóvel (ha)."/>
						  <xfweb:attribute name="mask" value="FOURDECIMAL"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="16"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						  <xfweb:attribute name="id" value="areaTotalDocumentada"/>
						</xfweb:field><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif">
				  </td>
				</tr>
			  </table>
	  </td>
	</tr>
	<tr>
		<td align="right" height="35">
		<table cellspacing=0>
		<tr>
			<td class="bold">Após preencher os Dados Cartoriais, clique em:</td>
			<td>
			<table cellspacing=0 style="height:20px">
			<tr onselectstart="return false">
				<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
				<td>
					<table style="height:100%" border="0" cellpadding="0" cellspacing="0">
					<tr>
						<td class="toolBarButton" height="100%" title="Novo dado cartor&aacute;rio" id="tdNovoCartorio"><img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_newpost.gif" id="botaoNovoCartorio">&nbsp;<b>Adicionar Cart&oacute;rio</b></td>
					</tr>
					</table>
					<script language="JavaScript">
						var tdNovoCartorio = document.getElementById("tdNovoCartorio"); createButton(tdNovoCartorio); tdNovoCartorio.setEnabled(true);
					</script>
				</td>
			</tr>
			</table>
			</td>
			<td>&nbsp;<span id="loading" style="visibility: hidden;"><img src="${pageContext.request.contextPath}/jsp/core/imgs/loading.gif" width="15" height="15"></span></td>
		</tr>
		</table>
		</td>
	</tr>
	<tr>
    	<td><iframe name="gridComarcaImovel" id="gridComarcaImovel" src="${pageContext.request.contextPath}/jsp/externo/Imovel/ListaDadosCartoraisGrid.jsp?${random}" style="width: 100%; height: 300px;" frameborder="0" marginheight="0" marginwidth="0" class="tabbox"></iframe></td>
    </tr>
 	</table>
 	</td>
	</tr>
</table>
<ajax:htmlContent baseUrl="${pageContext.request.contextPath}/InserirCartorioImovelAjax" preFunction="preLoading" postFunction="posLoading" target="indicatorCartorioImovel" parameters="indiceCartorioImovel={indiceCartorioImovel},tipoCartorio={tipoCartorio},cartorio={cartorio},fkEstado={fkEstadoCartorioImovel},fkComarca={fkComarcaCartorioImovel},numero={numero},livro={livro},folha={folha},areaTotalDocumentada={areaTotalDocumentada}" source="tdNovoCartorio" />
