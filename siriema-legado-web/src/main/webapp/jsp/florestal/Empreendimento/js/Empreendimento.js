
//** CARREGA OS COMBOS DE ESTADO E MUNICIPIO
function carregaCombo(divName,frameName){
	document.getElementById(divName).innerHTML = document.getElementById(frameName).contentWindow.document.getElementById('divCombo').innerHTML;
}


function changeEstado(estado){
	document.getElementById('iframeMunicipio').src=GlobalContext + '/florestal/Pais/combo-municipio.jsp?fkEstado='+estado;
}

function excluir(OId){
	xFWeb.openWindow(300,150,'DeleteFile.jsp?OId=' + OId);
}

function verificaCampos(){

	if (document.getElementById('nome').value == ""){
		util.WindowExclamation("Informe o Nome do Empreendimento.");	
		return false;
	}

	if (document.getElementById('investimento').value == ""){
		util.WindowExclamation("Informe o Valor do Investimento.");	
		return false;
	}

	if (document.getElementById('tipoEmpreendimento.pkTipoEmpreendimento').options.selectedIndex == 0){
		util.WindowExclamation("Informe o Tipo do Empreendimento.");	
		return false;
	}

	if (document.getElementById('situacaoEmpreendimento.pkSituacaoEmpreendimento').options.selectedIndex == 0){
		util.WindowExclamation("Informe a Situação do Empreendimento.");	
		return false;
	}

	if (document.getElementById('areaInformada').value == ""){
		util.WindowExclamation("Informe a Área Total do Empreendimento (ha).");	
		return false;
	}

	if (document.getElementById('perimetroInformado').value == ""){
		util.WindowExclamation("Informe o Perímetro do Empreendimento.");	
		return false;
	}

	if (document.getElementById('telefone').value == ""){
		xFWeb.Tab(tabAba,tabDados,2);
		util.WindowExclamation("Informe o Telefone para Contato.");	
		return false;
	}

	if (document.getElementById('email').value == ""){
		util.WindowExclamation("Informe o E-mail para Contato.");	
		return false;
	}

	if (document.getElementById('tipoLogradouro').options.selectedIndex == 0){
		util.WindowExclamation("Informe o Tipo do Logradouro do Endereço.");	
		return false;
	}

	if (document.getElementById('nomeLogradouro').value == ""){
		util.WindowExclamation("Informe o Nome do Logradouro do Endereço.");	
		return false;
	}

	if (document.getElementById('numero').value == ""){
		util.WindowExclamation("Informe o Número do Endereço.");	
		return false;
	}

	if (document.getElementById('bairro').value == ""){
		util.WindowExclamation("Informe o Bairro do Endereço.");	
		return false;
	}

	if (document.getElementById('fkEstado').options.selectedIndex == 0){
		util.WindowExclamation("Informe o Estado do Endereço.");	
		return false;
	}

	if (document.getElementById('municipio').options.selectedIndex == 0){
		util.WindowExclamation("Informe o Município do Endereço.");	
		return false;
	}
	return true;
}

function cancelar(){
//	setCookie('ckmunicipios',' ',1);
//	window.close();
}

function salvar(){
	setCookie('ckmunicipios',' ',1);
	xFWeb.submitForm('FacadeUpdateEmpreendimento');
}

