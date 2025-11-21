function checaCPF(campo) {	
	var CPF = campo.value;
	
	CPF = CPF.replace(".", ""); 
	CPF = CPF.replace(".", "");
	CPF = CPF.replace("/", ""); 
	CPF = CPF.replace("-", "");
	if (CPF.length != 11 || CPF == "00000000000" || CPF == "11111111111" ||
		CPF == "22222222222" ||	CPF == "33333333333" || CPF == "44444444444" ||
		CPF == "55555555555" || CPF == "66666666666" || CPF == "77777777777" ||
		CPF == "88888888888" || CPF == "99999999999"){
		util.WindowExclamation("CPF Inválido.");
		return false;
	}else{
		soma = 0;
		for (i=0; i < 9; i ++){
			soma += parseInt(CPF.charAt(i)) * (10 - i);
		}
		resto = 11 - (soma % 11);
		if (resto == 10 || resto == 11){
			resto = 0;
		}	
		if (resto != parseInt(CPF.charAt(9))){
			util.WindowExclamation("CPF Inválido.");
			return false;
		}else{
			soma = 0;	
			for (i = 0; i < 10; i ++){
				soma += parseInt(CPF.charAt(i)) * (11 - i);
			}
			resto = 11 - (soma % 11);
			if (resto == 10 || resto == 11){
				resto = 0;
			}
			if (resto != parseInt(CPF.charAt(10))){
				util.WindowExclamation("CPF Inválido.");
				return false;
			}	
		}
	}
	return true;
}

//** CARREGA OS COMBOS DE ESTADO E MUNICIPIO
function carregaCombo(divName,frameName){
	document.getElementById(divName).innerHTML = document.frames(frameName).document.getElementById('divCombo').innerHTML;
}

function carregaCamposImovel(){
	
	document.getElementById("nomeImovel").value = document.frames("iframeFormImovel").document.getElementById("nome").value;
	document.getElementById("areaTotalImovel").value = document.frames("iframeFormImovel").document.getElementById("areaTotal").value;
	document.getElementById("fkPaisImovel").value = document.frames("iframeFormImovel").document.getElementById("fkPais").value;
	document.getElementById("fkEstadoImovel").value = document.frames("iframeFormImovel").document.getElementById("estado").value;
	document.getElementById("fkMunicipioImovel").value = document.frames("iframeFormImovel").document.getElementById("municipio").value;
	document.getElementById("ccirIncraImovel").value = document.frames("iframeFormImovel").document.getElementById("ccirIncra").value;
	document.getElementById("fkRamoAtividadeImovel").value = document.frames("iframeFormImovel").document.getElementById("searchRamoAtividade").value;
	
}


function validaCamposImovel(){
	if (document.getElementById("fkImovel").value == ''){
		util.WindowExclamation("Escolha o Imóvel.");
		xFWeb.Tab(tabAba,tabDados, 2);
		return false;
	}
	if (document.frames("iframeFormImovel").document.getElementById("nome").value == ''){
		util.WindowExclamation("Informe o nome do Imóvel.");
		return false;
	}
	if (document.frames("iframeFormImovel").document.getElementById("areaTotal").value == ''){
		util.WindowExclamation("Informe a área total do Imóvel.");
		return false;
	}
	if (document.frames("iframeFormImovel").document.getElementById("fkPais").value == ''){
		util.WindowExclamation("Informe o país do Imóvel.");
		return false;
	}
	if (document.frames("iframeFormImovel").document.getElementById("estado").value == ''){
		util.WindowExclamation("Informe o estado do Imóvel.");
		return false;
	}
	if (document.frames("iframeFormImovel").document.getElementById("municipio").value == ''){
		util.WindowExclamation("Informe o município do Imóvel.");
		return false;
	}
	if (document.frames("iframeFormImovel").document.getElementById("searchRamoAtividade").value == ''){
		util.WindowExclamation("Informe o ramo de atividade do Imóvel.");
		return false;
	}
	return true;
}

/*
 * Verifica se o campo obrigatório Representante Legal foi preenchido.
 */
function checaRepresentante(){
	if (document.getElementById('fkRepresentanteLegal').value == ''){
		util.WindowExclamation("Informe o campo CPF do Representante Legal.");
		return false;
	}
	if (document.getElementById('assinatura').value == '2' && document.getElementById('fkRepresentanteLegal2').value == ''){
		util.WindowExclamation("Se deseja que o Representante Legal 2 assine o TCC, informe o CPF dele.");
		return false;
	}
}
