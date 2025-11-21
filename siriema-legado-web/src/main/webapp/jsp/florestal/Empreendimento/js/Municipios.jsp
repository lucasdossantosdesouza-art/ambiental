//RECUPERA OS VALORES DO COOKIE E SETA NA SELECT-MUTIPLE
function recuperaCookie(){
	var a_all_cookies = null;
	if (getCookie("ckmunicipios") != null && getCookie("ckmunicipios")!=" " ) {
		a_all_cookies = getCookie("ckmunicipios").split( ',' );
		var ck = '';
		var ck_name = '';
		var ck_value = '';
		dMunicipios = document.all['municipios'];
		for (var i = 0; i < a_all_cookies.length; i++ ){
			ck = a_all_cookies[i].split( '#' );		
			ck_name = ck[0];	
			ck_value = ck[1];
			util.addOptionItem(dMunicipios,ck_name,ck_value,false);
		}
	}	
}

//ADICIONA OS VALORES SELECIONADOS A SELECT-MUTIPLE E AO COOKIE
function addMunicipio(){
	dMunicipios = document.all['municipios'];
	var valor = getCookie("ckmunicipios");
	inputMunicipio = document.all['SearchObjectsearchMunicipio'];
	oMunicipio = document.all['searchMunicipio'];

	if (oMunicipio.value == ""){
		util.WindowExclamation("Escolha um município para inserir.");
		return false;						
	}

	if (pesquisa_municipio(oMunicipio.value) != false){
		util.WindowExclamation("O município já foi inserido.");
		return false;						
	}

	if (valor != " "){
		valor = valor + ","+inputMunicipio.value+"#"+oMunicipio.value;
	}else{
		valor = inputMunicipio.value+"#"+oMunicipio.value;
	}

	setCookie("ckmunicipios",valor,1);
	util.addOptionItem(dMunicipios,inputMunicipio.value,oMunicipio.value,false);
}


//REMOVE O MUNICIPIO DO SELECT-MUTIPLE
function removeMunicipio(){
	dFonte = document.all['municipios'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'${pageContext.request.contextPath}/jsp/florestal/Empreendimento/DeleteMunicipio.jsp');
		}else{
			util.WindowExclamation("Selecione um município para remover.");
		}
	}else{
		util.WindowExclamation("Não existe municípios associados para remover.");
	}
}


//PESQUISA O MUNICIPIO PELO NOME
function pesquisa_municipio(valor){
	dMunicipios = document.all['municipios'];
	for (var o=0;o<dMunicipios.options.length;o++) {
		itemValue = dMunicipios.options.item(o).value;
		if (itemValue==valor) {
			return true;
		}
	}
	return false;
}


function selecionaMunicipio(){
	dMunicipios = document.all['municipios'];
	for (var o=0;o<dMunicipios.options.length;o++) {
		dMunicipios.options.item(o).selected = true;
	}
	return false;
}


//ATUAIZAÇÃO DO COOKIE
function atualiza(){
	var ck_name = " ";
	var ck_value = " ";
	var ck = " ";
	var novo_valor = " ";
	var valor = getCookie("ckmunicipios").split( ',' );
	for (var i = 0; i < valor.length; i++ ){
		ck = valor[i].split( '#' );
		ck_name = ck[0];
		ck_value = ck[1];
		if (pesquisa_municipio(ck_value) == true){
			if (novo_valor == " "){
				novo_valor = ck_name+"#"+ck_value;						
			}else{
				novo_valor = novo_valor + ","+ck_name+"#"+ck_value;
			}

		}
	}
	setCookie("ckmunicipios",novo_valor,1);
}

//REMOVE O MUNICIPIO DO SELECT-MUTIPLE
function delMunicipio(){
	dMunicipios = document.all['municipios'];
	while(dMunicipios.selectedIndex!=-1){
		dMunicipios[dMunicipios.selectedIndex]=null;
	}
	atualiza();
	return true;
}

