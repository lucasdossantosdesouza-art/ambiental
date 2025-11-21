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

	document.getElementById('trInscricaoEstadual').style.display='block';

	document.getElementById('trInscricaoMunicipal').style.display='block';

	document.getElementById('trNaturezaJuridica').style.display='block';
	document.getElementById('fkNaturezaJuridica').required = '';  	

//	document.getElementById('trCnaeFiscal').style.display='block';

	document.getElementById('trCep').style.display='block';

	document.getElementById('nacionalidade').disabled=true;
	document.getElementById('nacionalidade').value='BRASILEIRA';
}
  
function changeEstrangeira(){
	//ESCONDE
	document.getElementById('trNomeFantasia').style.display='none';
	document.getElementById('nomeFantasia').value = '';


	document.getElementById('trCnpj').style.display='none';
	document.getElementById('cnpj').value = '';
	document.getElementById('cnpj').required = null;


	document.getElementById('trInscricaoEstadual').style.display='none';
	document.getElementById('inscricaoEstadual').value = '';

	document.getElementById('trInscricaoMunicipal').style.display='none';
	document.getElementById('inscricaoMunicipal').value = '';

	document.getElementById('trUFInscricaoEstadual').style.display='none';
	document.getElementById('ufInscricaoEstadual').style.display='none';
	document.getElementById('ufInscricaoEstadual').value = '';
	
	document.getElementById('trNaturezaJuridica').style.display='none';
	document.getElementById('fkNaturezaJuridica').value = '';
	document.getElementById('fkNaturezaJuridica').required = null;  	


//	document.getElementById('trCnaeFiscal').style.display='none';
//	document.getElementById('cnaeFiscal').value = '';


	document.getElementById('trCep').style.display='none';
	document.getElementById('cep').value = '';
	document.getElementById('cep').required = null;

	//MOSTRA	

	document.getElementById('trTipoIdentificacaoEstrangeira').style.display='block';
	document.getElementById('tipoIdentificacaoEstrangeira').required = '';

	document.getElementById('trIdentificacaoEstrangeira').style.display='block';
	document.getElementById('identificacaoEstrangeira').required = '';

	document.getElementById('nacionalidade').disabled=false;
}

function changeTipoCadastro(){

	var valor = document.getElementById('tipoCadastro').options.selectedIndex;
	//tipo NACIONAL
	if (valor == '0'){
		changeNacional();
	//tipo ESTRANGEIRA
	}else{
		document.getElementById('nacionalidade').value='';
		changeEstrangeira();
	}
}

function limpaCookie(){
	setCookie("ckramos"," ",1);
	window.close();
}

//** CARREGA OS COMBOS DE ESTADO E MUNICIPIO
function carregaCombo(divName,frameName){
	document.getElementById(divName).innerHTML = document.getElementById(frameName).contentWindow.document.getElementById('divCombo').innerHTML;
}