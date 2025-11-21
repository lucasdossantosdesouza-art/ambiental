function changeLogin() {
	alert('1');

	var tipo = document.getElementById('TipoIdentificacaoEstrangeira').value;
	if (tipo == '0') {

		// MOSTRA
		document.getElementById('trCpf').style.display = 'block';
		document.getElementById('cpf').required = '';

		// ESCONDE
		document.getElementById('trPassaporte').style.display = 'none';
		document.getElementById('passaporte').value = '';
		document.getElementById('passaporte').required = null;

		// ESCONDE
		document.getElementById('trCnpj').style.display = 'none';
		document.getElementById('cnpj').value = '';
		document.getElementById('cnpj').required = null;

		// ESCONDE
		document.getElementById('trTipoIdentificacaoEstrangeira').style.display = 'none';
		document.getElementById('tipoIdentificacaoEstrangeira').value = '';
		document.getElementById('tipoIdentificacaoEstrangeira').required = null;

		document.getElementById('trIdentificacaoEstrangeira').style.display = 'none';
		document.getElementById('identificacaoEstrangeira').value = '';
		document.getElementById('identificacaoEstrangeira').required = null;

	} else if (tipo == '1') {

		// ESCONDE
		document.getElementById('trCpf').style.display = 'none';
		document.getElementById('cpf').value = '';
		document.getElementById('cpf').required = null;

		// MOSTRA
		document.getElementById('trPassaporte').style.display = 'block';
		document.getElementById('passaporte').required = '';

		// ESCONDE
		document.getElementById('trCnpj').style.display = 'none';
		document.getElementById('cnpj').value = '';
		document.getElementById('cnpj').required = null;

		// ESCONDE
		document.getElementById('trTipoIdentificacaoEstrangeira').style.display = 'none';
		document.getElementById('tipoIdentificacaoEstrangeira').value = '';
		document.getElementById('tipoIdentificacaoEstrangeira').required = null;

		document.getElementById('trIdentificacaoEstrangeira').style.display = 'none';
		document.getElementById('identificacaoEstrangeira').value = '';
		document.getElementById('identificacaoEstrangeira').required = null;

	} else if (tipo == '2') {

		// ESCONDE
		document.getElementById('trCpf').style.display = 'none';
		document.getElementById('cpf').value = '';
		document.getElementById('cpf').required = null;

		// ESCONDE
		document.getElementById('trPassaporte').style.display = 'none';
		document.getElementById('passaporte').value = '';
		document.getElementById('passaporte').required = null;

		// MOSTRA
		document.getElementById('trCnpj').style.display = 'block';
		document.getElementById('cnpj').required = '';

		// ESCONDE
		document.getElementById('trTipoIdentificacaoEstrangeira').style.display = 'none';
		document.getElementById('tipoIdentificacaoEstrangeira').value = '';
		document.getElementById('tipoIdentificacaoEstrangeira').required = null;

		document.getElementById('trIdentificacaoEstrangeira').style.display = 'none';
		document.getElementById('identificacaoEstrangeira').value = '';
		document.getElementById('identificacaoEstrangeira').required = null;

	} else if (tipo == '3') {

		// ESCONDE
		document.getElementById('trCpf').style.display = 'none';
		document.getElementById('cpf').value = '';
		document.getElementById('cpf').required = null;

		// ESCONDE
		document.getElementById('trPassaporte').style.display = 'none';
		document.getElementById('passaporte').value = '';
		document.getElementById('passaporte').required = null;

		// ESCONDE
		document.getElementById('trCnpj').style.display = 'none';
		document.getElementById('cnpj').value = '';
		document.getElementById('cnpj').required = null;

		// MOSTRA
		document.getElementById('trTipoIdentificacaoEstrangeira').style.display = 'block';
		document.getElementById('tipoIdentificacaoEstrangeira').required = '';

		document.getElementById('trIdentificacaoEstrangeira').style.display = 'block';
		document.getElementById('identificacaoEstrangeira').required = '';

	}
}
