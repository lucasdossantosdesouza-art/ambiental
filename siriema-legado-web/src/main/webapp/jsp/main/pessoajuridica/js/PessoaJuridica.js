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


function checaCNPJ() {	
	var CNPJ=null;

	if ((document.getElementById('cnpj').value!=null) && (document.getElementById('cnpj').value!='')) {
		CNPJ = document.getElementById('cnpj').value;
		CNPJ = CNPJ.replace(".", ""); 
		CNPJ = CNPJ.replace(".", ""); 
		CNPJ = CNPJ.replace("/", ""); 
		CNPJ = CNPJ.replace("-", "");
		if (CNPJ.length < 14){
			util.WindowExclamation("CNPJ Inválido.");
			return false;
		}else{
			var a = [];
			var b = new Number;
			var c = [6,5,4,3,2,9,8,7,6,5,4,3,2];
			for (i=0; i<12; i++){
				a[i] = CNPJ.charAt(i);
				b += (a[i] * c[i+1]);
			}
			if ((x = b % 11) < 2) { 
				a[12] = 0 
			} else { 
				a[12] = 11-x 
			}

			b = 0;
			for (y=0; y<13; y++) {
				b += (a[y] * c[y]);
			}
			if ((x = b % 11) < 2) { 
				a[13] = 0; 
			} else { 
				a[13] = 11-x; 
			}

			if ((CNPJ.charAt(12) != a[12]) || (CNPJ.charAt(13) != a[13])){
				util.WindowExclamation("CNPJ Inválido.");
				return false;
			}
		}
	}
	document.getElementById('cep').required='yes';
}

/*
 * Verifica se o campo obrigatório Representante Legal foi preenchido.
 */
function checaRepresentante(){
	if (document.getElementById('cpf').value == ''){
		util.WindowExclamation("Informe o campo CPF do Representante Legal.");
		return false;
	}
}

function changeNacional(){
	//ESCONDE
	document.getElementById('trTipoIdentificacaoEstrangeira').style.display='none';
	document.getElementById('tipoIdentificacaoEstrangeira').value='';
	document.getElementById('tipoIdentificacaoEstrangeira').required =null;
	
	document.getElementById('trIdentificacaoEstrangeira').style.display='none';
	document.getElementById('identificacaoEstrangeira').value='';
	document.getElementById('identificacaoEstrangeira').required =null;
	
	//MOSTRA
	document.getElementById('trNomeFantasia').style.display='block';
	
	document.getElementById('trCnpj').style.display='block';
	document.getElementById('cnpj').required = '';
	
	document.getElementById('trUFInscricaoEstadual').style.display='block';
	document.getElementById('trInscricaoEstadual').style.display='block';
	document.getElementById('trInscricaoMunicipal').style.display='block';
	
	document.getElementById('trNaturezaJuridica').style.display='block';
	document.getElementById('fkNaturezaJuridica').required = '';  	
	
	//document.getElementById('trCnaeFiscal').style.display='block';
	
	document.getElementById('trCep').style.display='block';
	
	//document.getElementById('nacionalidade').disabled=true;
	document.getElementById('nacionalidade').value='BRASILEIRA';
	document.getElementById('nacBrasileira').style.display='block';
	document.getElementById('nacEstrangeira').style.display='none';
}
  
function changeEstrangeira(){
	//ESCONDE
	document.getElementById('trNomeFantasia').style.display='none';
	document.getElementById('nomeFantasia').value = '';
	
	document.getElementById('trCnpj').style.display='none';
	document.getElementById('cnpj').value = '';
	document.getElementById('cnpj').required = null;
	
	document.getElementById('trUFInscricaoEstadual').style.display='none';
	document.getElementById('trInscricaoEstadual').style.display='none';
	document.getElementById('inscricaoEstadual').value = '';
	
	document.getElementById('trInscricaoMunicipal').style.display='none';
	document.getElementById('inscricaoMunicipal').value = '';
	
	document.getElementById('trNaturezaJuridica').style.display='none';
	document.getElementById('fkNaturezaJuridica').value = '';
	document.getElementById('fkNaturezaJuridica').required = null;  	
	
	//document.getElementById('trCnaeFiscal').style.display='none';
	//document.getElementById('cnaeFiscal').value = '';
	
	document.getElementById('trCep').style.display='none';
	document.getElementById('cep').value = '';
	document.getElementById('cep').required = null;
	
	//MOSTRA	
	
	document.getElementById('trTipoIdentificacaoEstrangeira').style.display='block';
	document.getElementById('tipoIdentificacaoEstrangeira').required = '';
	
	document.getElementById('trIdentificacaoEstrangeira').style.display='block';
	document.getElementById('identificacaoEstrangeira').required = '';
	
	//document.getElementById('nacionalidade').disabled=false;
	//document.getElementById('nacionalidade').value='';
	document.getElementById('nacionalidade').value='';
	document.getElementById('nacBrasileira').style.display='none';
	document.getElementById('nacEstrangeira').style.display='block';
}

function changeTipoCadastro(){

	var valor = document.getElementById('tipoCadastro').options.selectedIndex;
	//tipo NACIONAL
	if (valor == '0'){
		changeNacional();
	//tipo ESTRANGEIRA
	}else{
		changeEstrangeira();
	}
}

function limpaCookie(){
	setCookie("ckramos"," ",1);
	window.close();
}


function salvar() {	
	var valido = true;
	valido = checaCNPJ();
	if (valido != false){	
		valido = checaRepresentante();
		if (valido != false){
			valido = verificaPais();
			if (valido!=false){
				valido = validaRamos();
				if (valido!=false){
					selecionaRamos();
					xFWeb.formSubmit('FacadeInsertPessoaJuridica');
				}
			}
		}
	}
}

function dadosPessoais(){
	document.getElementById('tabDadosPessoais').style.display = "block";
	document.getElementById('tabContato').style.display = "none";
	document.getElementById('tabEndereco').style.display = "none";
	document.getElementById('tabRamoatividade').style.display = "none";
}

function contato(){
	document.getElementById('tabDadosPessoais').style.display = "none";
	document.getElementById('tabContato').style.display = "block";
	document.getElementById('tabEndereco').style.display = "none";
	document.getElementById('tabRamoatividade').style.display = "none";
}

function endereco(){
	document.getElementById('tabDadosPessoais').style.display = "none";
	document.getElementById('tabContato').style.display = "none";
	document.getElementById('tabEndereco').style.display = "block";
	document.getElementById('tabRamoatividade').style.display = "none";
}

function ramoDeAtividade(){
	document.getElementById('tabDadosPessoais').style.display = "none";
	document.getElementById('tabContato').style.display = "none";
	document.getElementById('tabEndereco').style.display = "none";
	document.getElementById('tabRamoatividade').style.display = "block";
}