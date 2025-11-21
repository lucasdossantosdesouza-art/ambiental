function checaCPF() {	
	var CPF=null;
	if ((document.getElementById('cpf').value!=null) && (document.getElementById('cpf').value!='')) {
		CPF = document.getElementById('cpf').value;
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
	}
}

function changeCPF(){
	//ESCONDE
	document.getElementById('trPassaporte').style.display='none';
	document.getElementById('passaporte').value='';
	document.getElementById('passaporte').required =null;
	
	document.getElementById('trDataPassaporte').style.display='none';
	document.getElementById('dataPassaporte_on').value='';
	document.getElementById('dataPassaporte_on').required =null;
	
	//MOSTRA
	document.getElementById('trRG').style.display='block';
	document.getElementById('trOE').style.display='block';
	document.getElementById('trEE').style.display='block';
	document.getElementById('trNCP').style.display='block';
	document.getElementById('trCP').style.display='block';
	document.getElementById('trEECP').style.display='block';
	
	document.getElementById('trCPF').style.display='block';
	document.getElementById('cpf').required = '';  	
}
  
function changePassaporte(){
	//ESCONDE
	document.getElementById('trCPF').style.display='none';
	document.getElementById('cpf').value='';
	document.getElementById('cpf').required =null;

	document.getElementById('trRG').style.display='none';
	document.getElementById('rg').value='';
	document.getElementById('trOE').style.display='none';
	document.getElementById('orgEmi').value='';
	document.getElementById('trEE').style.display='none';
	document.getElementById('estEmi').value='';
	document.getElementById('trNCP').style.display='none';
	document.getElementById('numeroConselhoProfissional').value='';	
	document.getElementById('trCP').style.display='none';
	document.getElementById('conselhoProfissional').value='';
	document.getElementById('trEECP').style.display='none';
	document.getElementById('estEmiConselhoProfissional').value='';

	//MOSTRA	
	document.getElementById('trPassaporte').style.display='block';
	document.getElementById('passaporte').required = '';  

	document.getElementById('trDataPassaporte').style.display='block';
	document.getElementById('dataPassaporte_on').required = '';  
}
  
function changeTipoCadastro(){
	var valor = document.getElementById('tipoCadastro').options.selectedIndex;
	//tipo CPF
	if (valor == '0'){
		changeCPF();
	//tipo PASSAPORTE
	}else{
		changePassaporte();
	}
}

function limpaCookie(){
	setCookie("ckramos"," ",1);
	window.close();
}

function validaRG(){
	var rg = document.getElementById("rg").value;
	var orgaoEmissor = document.getElementById("orgEmi").value;
	var estadoEmissor = document.getElementById("estEmi").value;
	if(rg != null && rg != ""){
		if(orgaoEmissor == null || orgaoEmissor == ""){
			util.WindowExclamation("Informe o órgão emissor do RG.");
			return false;
		}else if(estadoEmissor == null || estadoEmissor == ""){
			util.WindowExclamation("Informe o estado emissor do RG.");
			return false;
		}
	}else if((orgaoEmissor != null && orgaoEmissor != "") || (estadoEmissor != null && estadoEmissor != "")){
		util.WindowExclamation("Informe o RG.");
		return false;
	}
}

function validaConselhoProfissional(){
	var ncp = document.getElementById("numeroConselhoProfissional").value;
	var conselhoProfissional = document.getElementById("conselhoProfissional").value;
	var estadoEmissor = document.getElementById("estEmiConselhoProfissional").value;
	if(ncp != null && ncp != ""){
		if(conselhoProfissional == null || conselhoProfissional == ""){
			util.WindowExclamation("Informe o Conselho Profissional.");
			return false;
		}
	}else if((conselhoProfissional != null && conselhoProfissional != "") || (estadoEmissor != null && estadoEmissor != "")){
		util.WindowExclamation("Informe o Numero do Conselho Profissional.");
		return false;
	}
}

function salvar() {	
	var valido = true;
	valido = checaCPF();	
	if (valido != false){
		valido = verificaPais();
		if(valido != false){
			valido = validaRG();
			if(valido != false){
				valido = validaConselhoProfissional();
				if (valido!=false){
					valido = validaRamos();
					if (valido!=false){
						selecionaRamos();
						xFWeb.formSubmit('FacadeInsertPessoaFisica');
					}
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
