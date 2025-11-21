function changeTipoCadastro(){
		var valor = document.getElementById('tipoCadastro').options.selectedIndex;

		//tipo CPF
		if (valor == '0'){
			//ESCONDE CNPJ
			document.getElementById('idCnpj').style.display='none';
			document.getElementById('idCnpj').value='';
			document.getElementById('idCnpj').required =null;
			
			//MOSTRA CPF
			document.getElementById('idCpf').style.display='';
			document.getElementById('idCpf').required = '';
		//tipo CNPJ
		}else if (valor == '1'){
			//ESCONDE CPF
			document.getElementById('idCpf').style.display='none';
			document.getElementById('idCpf').value='';
			document.getElementById('idCpf').required =null;
			
			//MOSTRA CNPJ
			document.getElementById('idCnpj').style.display='';
			document.getElementById('idCnpj').required = '';  
		}
}

 function checaCPF(CPF) {
	if ((CPF!=null) && (CPF!='')) {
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
			for (i=0; i < 9; i ++)
				soma += parseInt(CPF.charAt(i)) * (10 - i);
			resto = 11 - (soma % 11);
			if (resto == 10 || resto == 11){
				resto = 0;
			}	
			if (resto != parseInt(CPF.charAt(9))){
				util.WindowExclamation("CPF Inválido.");
				return false;
			}else{
				soma = 0;	
				for (i = 0; i < 10; i ++)
					soma += parseInt(CPF.charAt(i)) * (11 - i);
				resto = 11 - (soma % 11);
				if (resto == 10 || resto == 11)
					resto = 0;
				if (resto != parseInt(CPF.charAt(10))){
					util.WindowExclamation("CPF Inválido.");
					return false;
				}else{
					return true;	
				}
			}
		}
	}else{
		return false;
	}
 }

 function checaCNPJ(CNPJ) {

	if ((CNPJ!=null) && (CNPJ!='')) {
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
			}else{
				return true;
			}
		}
	}else{
		return false;
	}
}


function validaPreenchimento(){
	if (document.getElementById("fkProduto").value == ""){
		util.WindowExclamation("Informe o Produto.");
		return false;
	}
	if (document.getElementById("fkUnidade").value == ""){
		util.WindowExclamation("Informe a Unidade de Medida.");
		return false;
	}
	if (document.getElementById("fkTipoOrigem").value == ""){
		util.WindowExclamation("Informe o Tipo de Origem.");
		return false;
	}
	if (document.getElementById("volume").value == ""){
		util.WindowExclamation("Informe o volume.");
		return false;
	}
	return true;
}

function carregaUnidade(produto){
	document.getElementById("produto").value = produto;
	document.getElementById("iframeUnidade").src='combo-unidade.jsp?fkProduto='+produto;
}

function carregaCombo(divName,frameName){
	var iframe = document.getElementById(frameName);
	var innerDocument = iframe.contentDocument || iframe.contentWindow.document;
	
	document.getElementById(divName).innerHTML = innerDocument.getElementById('tamanho').innerHTML;
}

function carregaOrigem(unidade){
	document.getElementById("unidade").value = unidade;	document.getElementById('iframeOrigem').src='combo-origem.jsp?fkProduto='+document.getElementById('fkProduto').value+'&fkUnidade='+unidade;
}

function recuperaOrigem(origem){
	document.getElementById("origem").value = origem;
}

function exception(){
	document.getElementById("iframeUnidade").src='combo-unidade.jsp?fkProduto='+document.getElementById("produto").value+'&fkUnidade='+document.getElementById("unidade").value;
	document.getElementById('iframeOrigem').src='combo-origem.jsp?fkProduto='+document.getElementById("produto").value+'&fkUnidade='+document.getElementById("unidade").value+'&fkTipoOrigem='+document.getElementById("origem").value;
}


function adicionar(){
	var valido = true;
	valido = validaPreenchimento();
	if (valido!=false){
		var teste = xFWeb.formSubmit('FacadeAdicionaProdutoTmf');
		if(teste){
			document.getElementById("btnAdcionar").disabled = true;
		}
	}
}


function salvar(){
	var valido = true;
	var valor = document.getElementById('tipoCadastro').options.selectedIndex;
	//tipo CPF
	if (valor == '0'){
		valido = checaCPF();
	}else{//tipo CNPJ
		valido = checaCNPJ();
	}
	if (valido!=false){
		xFWeb.formSubmit('FacadeGerarTMF');
	}
}