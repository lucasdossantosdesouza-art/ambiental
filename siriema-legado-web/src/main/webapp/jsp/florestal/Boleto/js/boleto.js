function changeContribuinte() {
	var tipo = document.getElementById('tipoContribuinte').value;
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

function changeProtocolo() {
	var tipo = document.getElementById('tipoProtocolo').value;
	if (tipo == '0') { // CPF
		document.getElementById('trSPI').style.display = '';
		document.getElementById('trEmpreendimento').style.display = '';
		document.getElementById('trSIRIEMA').style.display = 'none';
		document.getElementById('numeroProcessoAjax').value = '';
		document.getElementById('pkProcesso').value = '';
	} else if (tipo == '1') { // CNPJ
		document.getElementById('trSPI').style.display = 'none';
		document.getElementById('trEmpreendimento').style.display = 'none';
		document.getElementById('trSIRIEMA').style.display = '';
	} 
}
function mascararCampo() {
	var mi = new MaskedInput('#numeroProcesso', '99/999999/9999');
	mi.unmask().mask('99/999999/9999');
}