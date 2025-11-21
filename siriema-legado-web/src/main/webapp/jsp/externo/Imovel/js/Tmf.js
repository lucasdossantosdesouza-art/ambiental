function changeCPF(){
  		//ESCONDE
		document.getElementById('trCnpj').style.display='none';
		document.getElementById('cnpj').value='';
		document.getElementById('cnpj').required =null;
		
		//MOSTRA
		document.getElementById('trCPF').style.display='block';
		document.getElementById('cpf').required = '';  	
  }
  
  
  function changeCnpj(){
  		//ESCONDE
		document.getElementById('trCpf').style.display='none';
		document.getElementById('cpf').value='';
		document.getElementById('cpf').required =null;
			
		//MOSTRA	
		document.getElementById('trCnpj').style.display='block';
		document.getElementById('cnpj').required = '';  
  }


  
  function changeTipoCadastro(){
  var valor = document.getElementById('tipoCadastro').options.selectedIndex;
    //tipo CPF
	if (valor == '0'){
		changeCPF();
    //tipo PASSAPORTE
	}else{
        changeCnpj();
	}
 }