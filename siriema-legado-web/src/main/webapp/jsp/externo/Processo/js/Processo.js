	function changeLogin(){
			var tipo = document.getElementById('requerente').value;
			if(tipo == '0'){
				
				//MOSTRA
				document.getElementById('trCpf').style.display='';
				document.getElementById('cpf').required ='';
				
				//ESCONDE
				document.getElementById('trPassaporte').style.display='none';
				document.getElementById('passaporte').value='';
				document.getElementById('passaporte').required =null;

				//ESCONDE
				document.getElementById('trCnpj').style.display='none';
				document.getElementById('cnpj').value='';
				document.getElementById('cnpj').required =null;
				
				//ESCONDE
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
				document.getElementById('tipoIdentificacaoEstrangeira').value='';
				document.getElementById('tipoIdentificacaoEstrangeira').required =null;

				document.getElementById('trIdentificacaoEstrangeira').style.display='none';
				document.getElementById('identificacaoEstrangeira').value='';
				document.getElementById('identificacaoEstrangeira').required =null;

			} else if(tipo == '1') {

				//ESCONDE
				document.getElementById('trCpf').style.display='none';
				document.getElementById('cpf').value='';
				document.getElementById('cpf').required =null;

				
				//MOSTRA
				document.getElementById('trPassaporte').style.display='';
				document.getElementById('passaporte').required ='';

				//ESCONDE
				document.getElementById('trCnpj').style.display='none';
				document.getElementById('cnpj').value='';
				document.getElementById('cnpj').required =null;
				
				//ESCONDE
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
				document.getElementById('tipoIdentificacaoEstrangeira').value='';
				document.getElementById('tipoIdentificacaoEstrangeira').required =null;

				document.getElementById('trIdentificacaoEstrangeira').style.display='none';
				document.getElementById('identificacaoEstrangeira').value='';
				document.getElementById('identificacaoEstrangeira').required =null;
			
			} else if(tipo == '2') {
			
				//ESCONDE
				document.getElementById('trCpf').style.display='none';
				document.getElementById('cpf').value='';
				document.getElementById('cpf').required =null;
				
				//ESCONDE
				document.getElementById('trPassaporte').style.display='none';
				document.getElementById('passaporte').value='';
				document.getElementById('passaporte').required =null;

				//MOSTRA
				document.getElementById('trCnpj').style.display='';
				document.getElementById('cnpj').required ='';
				
				//ESCONDE
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
				document.getElementById('tipoIdentificacaoEstrangeira').value='';
				document.getElementById('tipoIdentificacaoEstrangeira').required =null;

				document.getElementById('trIdentificacaoEstrangeira').style.display='none';
				document.getElementById('identificacaoEstrangeira').value='';
				document.getElementById('identificacaoEstrangeira').required =null;

			} else if(tipo == '3') {

				//ESCONDE
				document.getElementById('trCpf').style.display='none';
				document.getElementById('cpf').value='';
				document.getElementById('cpf').required =null;
				
				//ESCONDE
				document.getElementById('trPassaporte').style.display='none';
				document.getElementById('passaporte').value='';
				document.getElementById('passaporte').required =null;

				//ESCONDE
				document.getElementById('trCnpj').style.display='none';
				document.getElementById('cnpj').value='';
				document.getElementById('cnpj').required =null;
				
				//MOSTRA
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='';
				document.getElementById('tipoIdentificacaoEstrangeira').required ='';

				document.getElementById('trIdentificacaoEstrangeira').style.display='';
				document.getElementById('identificacaoEstrangeira').required ='';
			
			}else if(tipo == ''){
				//ESCONDE
				document.getElementById('trCpf').style.display='none';
				document.getElementById('cpf').value='';
				document.getElementById('cpf').required =null;
				
				//ESCONDE
				document.getElementById('trPassaporte').style.display='none';
				document.getElementById('passaporte').value='';
				document.getElementById('passaporte').required =null;

				//ESCONDE
				document.getElementById('trCnpj').style.display='none';
				document.getElementById('cnpj').value='';
				document.getElementById('cnpj').required =null;

				//ESCONDE
				document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
				document.getElementById('tipoIdentificacaoEstrangeira').value='';
				document.getElementById('tipoIdentificacaoEstrangeira').required =null;

				document.getElementById('trIdentificacaoEstrangeira').style.display='none';
				document.getElementById('identificacaoEstrangeira').value='';
				document.getElementById('identificacaoEstrangeira').required =null;
			}	
		}

	function inicializaRequerente(){
		var valor = document.getElementById('requerente').value;
		if (valor ==""){
			//ESCONDE
			document.getElementById('trCpf').style.display='none';
			document.getElementById('cpf').value ='';
			document.getElementById('cpf').required =null;
			
			//ESCONDE
			document.getElementById('trPassaporte').style.display='none';
			document.getElementById('passaporte').value='';
			document.getElementById('passaporte').required =null;

			//ESCONDE
			document.getElementById('trCnpj').style.display='none';
			document.getElementById('cnpj').value='';
			document.getElementById('cnpj').required =null;
			
			//ESCONDE
			document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
			document.getElementById('tipoIdentificacaoEstrangeira').value='';
			document.getElementById('tipoIdentificacaoEstrangeira').required =null;

			//ESCONDE
			document.getElementById('trIdentificacaoEstrangeira').style.display='none';
			document.getElementById('tipoIdentificacaoEstrangeira').value='';
			document.getElementById('tipoIdentificacaoEstrangeira').required =null;
		}else{
			changeLogin();
		}
	}

	function mudarRequerenteProcesso(){
		var valor = document.getElementById('requerenteProcesso').value;
		if(valor == '1'){
			//ESCONDE
			document.getElementById('trPapelProcesso').style.display='none';
			document.getElementById('papelProcesso').value='';
			document.getElementById('papelProcesso').required =null;

			//ESCONDE
			document.getElementById('trRequerente').style.display='none';
			document.getElementById('requerente').value='';
			document.getElementById('requerente').required =null;

			//ESCONDE
			document.getElementById('trCpf').style.display='none';
			document.getElementById('cpf').value ='';
			document.getElementById('cpf').required =null;
			
			//ESCONDE
			document.getElementById('trPassaporte').style.display='none';
			document.getElementById('passaporte').value='';
			document.getElementById('passaporte').required =null;

			//ESCONDE
			document.getElementById('trCnpj').style.display='none';
			document.getElementById('cnpj').value='';
			document.getElementById('cnpj').required =null;
			
			//ESCONDE
			document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
			document.getElementById('tipoIdentificacaoEstrangeira').value='';
			document.getElementById('tipoIdentificacaoEstrangeira').required =null;

			//ESCONDE
			document.getElementById('trIdentificacaoEstrangeira').style.display='none';
			document.getElementById('tipoIdentificacaoEstrangeira').value='';
			document.getElementById('tipoIdentificacaoEstrangeira').required =null;

		}else{
			//MOSTRA
			document.getElementById('trPapelProcesso').style.display='';
			document.getElementById('papelProcesso').required ='';

			//MOSTRA
			document.getElementById('trRequerente').style.display='';
			document.getElementById('requerente').required ='';

			//MOSTRA
			document.getElementById('trCpf').style.display='none';
			document.getElementById('cpf').required ='';
			
			//ESCONDE
			document.getElementById('trPassaporte').style.display='none';
			document.getElementById('passaporte').value='';
			document.getElementById('passaporte').required =null;

			//ESCONDE
			document.getElementById('trCnpj').style.display='none';
			document.getElementById('cnpj').value='';
			document.getElementById('cnpj').required =null;
			
			//ESCONDE
			document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
			document.getElementById('tipoIdentificacaoEstrangeira').value='';
			document.getElementById('tipoIdentificacaoEstrangeira').required =null;

			document.getElementById('trIdentificacaoEstrangeira').style.display='none';
			document.getElementById('identificacaoEstrangeira').value='';
			document.getElementById('identificacaoEstrangeira').required =null;
		}
		
	}