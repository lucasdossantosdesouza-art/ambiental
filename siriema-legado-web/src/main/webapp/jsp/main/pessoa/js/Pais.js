
function verificaPais(){
	//** VERIFICA QUAIS CAMPOS DE ESTADO/MUNICIPIO SAO OBRIGATORIOS DEPENDENDO DO PAIS ESCOLHIDO
	if (document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].text == "BRASIL"){
		
		document.getElementById('cidade').setAttribute("required","no");
		document.getElementById('provincia').setAttribute("required","no");
		
		//** VERIFICA SE OS COMBOS DE ESTADO E MUNICIPIO FORAM PREENCHIDOS
		if (document.getElementById('estado').options.selectedIndex == 0){
			util.WindowExclamation("Informe o Estado.");	
			return false;
		}
		if (document.getElementById('municipio').options.selectedIndex == 0){
			util.WindowExclamation("Informe o Município.");	
			return false;
		}		
	}else{
		document.getElementById('estado').setAttribute("required","no");
		document.getElementById('municipio').setAttribute("required","no");	
	}

}

//** CARREGA OS COMBOS DE ESTADO E MUNICIPIO
function carregaCombo(divName,frameName){
	document.all[divName].innerHTML = document.frames(frameName).document.getElementById('divCombo').innerHTML;
}


function changePais(pais){
	if ((document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].text == "BRASIL")
		|| (document.getElementById('pais').options.selectedIndex == 0)){
			document.all['displayComboEstado'].style.display = "block";
			document.all['displayProvincia'].style.display = "none";
			document.all['displayComboMun'].style.display = "block";
			document.all['displayCidade'].style.display = "none";	
			document.all['iframeEstado'].src='../../florestal/Pais/combo-estado.jsp?fkPais='+pais;
			document.all['iframeMunicipio'].src='../../florestal/Pais/combo-municipio.jsp?fkEstado=';
	}else{
			document.all['displayComboEstado'].style.display = "none";
			document.all['displayProvincia'].style.display = "block";
			document.all['displayComboMun'].style.display = "none";
			document.all['displayCidade'].style.display = "block";	
	}
}


