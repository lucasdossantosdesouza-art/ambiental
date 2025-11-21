//** VERIFICA O TIPO DO POLIGONO
function verificaProcurador(){
	if (document.getElementById('fkPessoa').value == ""){
		util.WindowExclamation("Informe o Procurador do Imóvel.");
		return false;
	}
}


//** VERIFICA O RAMO DE ATIVIDADE
function verificaRamo(){
	if (document.getElementById('searchRamoAtividade').value == ""){
		util.WindowExclamation("Informe o Ramo de Atividade do Imóvel.");
		return false;
	}
}


//** VERIFICA QUAIS CAMPOS DE IPTU/ITR SAO OBRIGATORIOS DEPENDENDO DO TIPO ESCOLHIDO
function verificaTipo(){
	if (document.getElementById('tipo').options[document.getElementById('tipo').options.selectedIndex].value == "1"){
		document.getElementById('itr').required = "no";			
		document.getElementById('ccirIncra').required = "no";	
		document.getElementById('nome').required = "no";	
	}else{
		document.getElementById('iptu').required = "no";
	}
}




//** ESCONDE O CAMPO ITR CASO O TIPO DO IMPOSTO SEJA URBANO/ITR
function changeTipo(){
	//URBANO
	if (document.getElementById('tipo').options[document.getElementById('tipo').options.selectedIndex].value == "1"){
			document.all['displayITR'].style.display = "none";
			document.all['displayCCIR'].style.display = "none";
			document.all['displayRLegal'].style.display = "none";
			document.all['displayPPerm'].style.display = "none";
			document.all['displayAsinds'].style.display = "none";
			document.all['displayCertIncra'].style.display = "none";
			document.all['displayIPTU'].style.display = "block";
	}
	//RURAL
	else if (document.getElementById('tipo').options[document.getElementById('tipo').options.selectedIndex].value == "0"){
			document.all['displayITR'].style.display = "block";
			document.all['displayCCIR'].style.display = "block";
			document.all['displayRLegal'].style.display = "block";
			document.all['displayPPerm'].style.display = "block";
			document.all['displayAsinds'].style.display = "block";
			document.all['displayCertIncra'].style.display = "block";
			document.all['displayIPTU'].style.display = "none";
	}else{
			document.all['displayITR'].style.display = "none";
			document.all['displayCCIR'].style.display = "none";
			document.all['displayIPTU'].style.display = "none";	
			document.all['displayRLegal'].style.display = "none";
			document.all['displayPPerm'].style.display = "none";
			document.all['displayCertIncra'].style.display = "none";
			document.all['displayAsinds'].style.display = "none";
	}
}
