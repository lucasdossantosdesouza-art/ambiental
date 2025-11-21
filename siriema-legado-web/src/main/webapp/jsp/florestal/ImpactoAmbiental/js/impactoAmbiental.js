function changeRequerente() {
	var tipo = document.getElementById('requerente').value;
	if (tipo == '0') { // CPF
		document.getElementById('trCpf').style.display = '';
		document.getElementById('trCnpj').style.display = 'none';
		document.getElementById('cnpj').value = '';
	} else if (tipo == '2') { // CNPJ
		document.getElementById('trCpf').style.display = 'none';
		document.getElementById('trCnpj').style.display = '';
		document.getElementById('cpf').value = '';
	} else if (tipo == '') {
		document.getElementById('trCpf').style.display = 'none';
		document.getElementById('trCnpj').style.display = 'none';
		document.getElementById('cpf').value = '';
		document.getElementById('cnpj').value = '';
	}
}

function showHideRequerente(obj) {
	if (obj.checked) {
		showRequerente();
	} else {
		hideRequerente();
	}
}

function showRequerente() {
	document.getElementById('trNomeRequerente').style.display = 'none';
	document.getElementById('trRequerenteNaoCadastrado').style.display = 'none';
	document.getElementById('trIdRequerente').style.display = 'none';
	document.getElementById('tipoRequerenteNaoCadastrado').value='';
	document.getElementById('trRequerente').style.display = '';
	document.getElementById('trCpf').style.display = 'none';
	document.getElementById('trCnpj').style.display = 'none';
	document.getElementsByName('tipoRequerente')[0].value = '';
}

function hideRequerente() {
	document.getElementById('trNomeRequerente').style.display = '';
	document.getElementById('trRequerenteNaoCadastrado').style.display = '';
	document.getElementById('trRequerente').style.display = 'none';
	document.getElementById('trCpf').style.display = 'none';
	document.getElementById('trCnpj').style.display = 'none';
	document.getElementById('cnpj').value = '';
	document.getElementById('cpf').value = '';
}

function mascararCampo() {
	 var mi = new MaskedInput('#numeroProcesso', '99/999999/9999');
	 mi.unmask().mask('99/999999/9999');
}

function hideIdRequerente(){
	document.getElementById('trIdRequerente').style.display = 'none';
}
function showHideTipoEmpreendimento(obj) {

	if (obj.value == 0) { // Empreendimentos do Seto Público
		document.getElementById("tabelaB4B5").style.display = "";
		document.getElementById("tabelaB6").style.display = "";
		document.getElementById("tabelaC").style.display = "";
	} else if (obj.value == 1) { // Supressão Vegetal
		document.getElementById("tabelaB4B5").style.display = "none";
		uncheckQuestion("B4");
		uncheckQuestion("B5");
		document.getElementById("tabelaB6").style.display = "none";
		uncheckQuestion("B6");
		document.getElementById("tabelaC").style.display = "none";
		uncheckQuestion("C");
	} else if (obj.value == 2) { // Outros
		document.getElementById("tabelaB4B5").style.display = "";
		document.getElementById("tabelaB6").style.display = "";
		document.getElementById("tabelaC").style.display = "";
	}
}

/**
 * Função para limpar os objetos selecionados
 * 
 * @param String
 *            letraQuestao
 * @return void
 */
function uncheckQuestion(letraQuestao) {
	if (letraQuestao != '') {
		var formulario = document.forms[0];
		var totalElementos = formulario.elements.length;
		if (totalElementos > 0) {
			for ( var i = 0; i < totalElementos; i++) {
				// Se o nome for encontrado no objeto
				if (formulario.elements[i].name.indexOf("questao"
						+ letraQuestao, 0) != -1) {
					formulario.elements[i].checked = false;
				}
			}
		}
	}
}

/**
 * Função para mudar a mascara do campo cpf/cnpj do requerente nao cadastrado
 * 
 * @return void
 */
function changeRequerenteNaoCadastrado() {
	var tipo = document.getElementById('tipoRequerenteNaoCadastrado').value;
	if (tipo == '0') { // CPF
		 document.getElementById('trIdRequerente').style.display = '';
		 var mi = new MaskedInput('#idRequerente', '999.999.999-99');
		 mi.unmask().mask('999.999.999-99');
	} else if (tipo == '2') { // CNPJ
		document.getElementById('trIdRequerente').style.display = '';
		 var mi = new MaskedInput('#idRequerente', '99.999.999/9999-99');
		 mi.unmask().mask('99.999.999/9999-99');
	} else if (tipo == '') {
		document.getElementById('idRequerente').value='';
		document.getElementById('trIdRequerente').style.display = 'none';
	}
}
