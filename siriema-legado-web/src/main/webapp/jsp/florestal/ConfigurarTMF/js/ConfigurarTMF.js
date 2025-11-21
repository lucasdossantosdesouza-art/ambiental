function changeProduto(produto){
	document.getElementById("iframeUnidade").src='combo-unidade.jsp?fkProduto='+produto.value;
}

function carregaCombo(divName,frameName){
	document.getElementById(divName).innerHTML = document.getElementById(frameName).contentWindow.document.getElementById('divCombo').innerHTML;
}

function validaPreenchimento(){
	if (document.getElementById("produto.pkProduto").value == ""){
		util.WindowExclamation("Informe o Produto.");
		return false;
	}
	if (document.getElementById("unidade.pkUnidade").value == ""){
		util.WindowExclamation("Informe a Unidade de Medida.");
		return false;
	}
	if (document.getElementById("tipoOrigem.pkTipoOrigem").value == ""){
		util.WindowExclamation("Informe o Tipo de Origem.");
		return false;
	}
	if (document.getElementById("valor").value == ""){
		util.WindowExclamation("Informe o valor (UFERMS).");
		return false;
	}
	return true;
}

function confirmar(){
	if (validaPreenchimento()){
		xFWeb.openWindow(380,150,'Confirm.jsp');
	}
}

function salvar(){
	xFWeb.formSubmit('FacadeInsertConfiguracaoTMF');
}