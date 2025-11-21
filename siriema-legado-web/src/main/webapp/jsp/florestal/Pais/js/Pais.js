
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
	document.getElementById(divName).innerHTML = document.getElementById(frameName).contentWindow.document.getElementById('divCombo').innerHTML;
}


function changePais(codigoPais, codigoEstado, codigoMunicipio) {
	codigoEstado = codigoEstado == undefined ? '' : codigoEstado ;
	codigoMunicipio = codigoMunicipio == undefined ? '' : codigoMunicipio ;
	if ((document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].text == "BRASIL")
		|| (document.getElementById('pais').options.selectedIndex == 0)){
			document.getElementById('displayComboEstado').style.display = "block";
			document.getElementById('displayProvincia').style.display = "none";
			document.getElementById('displayComboMun').style.display = "block";
			document.getElementById('displayCidade').style.display = "none";	
			document.getElementById('iframeEstado').src='../../florestal/Pais/combo-estado.jsp?fkPais=' + codigoPais + "&fkEstado=" + codigoEstado;
			document.getElementById('iframeMunicipio').src='../../florestal/Pais/combo-municipio.jsp?fkEstado=' + codigoEstado + "&fkMunicipio=" + codigoMunicipio;
	}else{
			document.getElementById('displayComboEstado').style.display = "none";
			document.getElementById('displayProvincia').style.display = "block";
			document.getElementById('displayComboMun').style.display = "none";
			document.getElementById('displayCidade').style.display = "block";	
	}
}


function changePaisPesquisa(codigoPais, codigoEstado, codigoMunicipio){
	if ((document.getElementById('pais').options[document.getElementById('pais').options.selectedIndex].text == "BRASIL")
		|| (document.getElementById('pais').options.selectedIndex == 0)){
			document.getElementById('displayComboEstado').style.display = "block";
			document.getElementById('displayProvincia').style.display = "none";
			document.getElementById('displayComboMun').style.display = "block";
			document.getElementById('displayCidade').style.display = "none";	
			document.getElementById('iframeEstado').src='../../florestal/Pais/combo-estado.jsp?fkPais=' + codigoPais + "&fkEstado=" + codigoEstado;
			document.getElementById('iframeMunicipio').src='../../florestal/Pais/combo-municipio.jsp?fkEstado=' + codigoEstado + "&fkMunicipio=" + codigoMunicipio;
	}else{
			document.getElementById('displayComboEstado').style.display = "none";
			document.getElementById('displayProvincia').style.display = "block";
			document.getElementById('displayComboMun').style.display = "none";
			document.getElementById('displayCidade').style.display = "block";	
	}
}
