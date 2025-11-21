//RECUPERA OS VALORES DO COOKIE E SETA NA SELECT-MUTIPLE
function recuperaCookieBacias(){
	var a_all_cookies = null;
	if (getCookie("ckbacias") != null ) {
		a_all_cookies = getCookie("ckbacias").split( ',' );
	}
		
	if (a_all_cookies != "" && a_all_cookies != null){
		var ck = '';
		var ck_name = '';
		var ck_value = '';
		dBacias = document.all['bacias'];
		for (var i = 0; i < a_all_cookies.length; i++ ){
			ck = a_all_cookies[i].split( '#' );		
			ck_name = ck[0];	
			ck_value = ck[1];
			util.addOptionItem(dBacias,ck_name,ck_value,false);
		}
	}
}
//ADICIONA OS VALORES SELECIONADOS A SELECT-MUTIPLE E AO COOKIE
function addBacia(){
	dBacias = document.all['bacias'];
	var valor = getCookie("ckbacias");
	inputBacia = document.all['TreesearchBacia'];
	oBacia = document.all['searchBacia'];

	if (oBacia.value == ""){
		util.WindowExclamation("Escolha uma bacia para inserir.");
		return false;						
	}


	if (pesquisa_bacia(oBacia.value) != false){
		util.WindowExclamation("A bacia já foi inserida.");
		return false;						
	}

	if (valor != " "){
		valor = valor + ","+inputBacia.value+"#"+oBacia.value;
	}else{
		valor = inputBacia.value+"#"+oBacia.value;
	}

	setCookie("ckbacias",valor,1);
	util.addOptionItem(dBacias,inputBacia.value,oBacia.value,false);
}

//REMOVE A BACIA DO SELECT-MUTIPLE
function removeBacia(){
	dFonte = document.all['bacias'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,  GlobalContext + '/florestal/Empreendimento/DeleteBacia.jsp');
		}else{
			util.WindowExclamation("Selecione uma bacia para remover.");
		}
	}else{
		util.WindowExclamation("Não existe bacias associadas para remover.");
	}
}

//PESQUISA A BACIA PELO NOME
function pesquisa_bacia(nome){
	dBacias = document.all['bacias'];
	for (var o=0;o<dBacias.options.length;o++) {
		itemValue = dBacias.options.item(o).value;
		if (itemValue==nome) {
			return true;
		}
	}
	return false;
}


function selecionaBacias(){
	dBacias = document.all['bacias'];
	for (var o=0;o<dBacias.options.length;o++) {
		dBacias.options.item(o).selected = true;
	}
	return false;
}

//ATUAIZAÇÃO DO COOKIE
function atualizaCookie(){
	var ck_name = " ";
	var ck_value = " ";
	var ck = " ";
	var novo_valor = "";
	var valor = null;
	if (getCookie("ckbacias") != null) {
		valor = getCookie("ckbacias").split( ',' );
		for (var i = 0; i < valor.length; i++ ){
			ck = valor[i].split( '#' );
			ck_name = ck[0];
			ck_value = ck[1];
			if (pesquisa_bacia(ck_name) == false){
				if (novo_valor == " "){
					novo_valor = ck_name+"#"+ck_value;						
				}else{
					novo_valor = novo_valor + ","+ck_name+"#"+ck_value;
				}

			}
		}
	} 
	setCookie("ckbacias",novo_valor,1);
}

//REMOVE A BACIA DO SELECT-MUTIPLE
function delBacia(){
	dBacias = document.all['bacias'];
	while(dBacias.selectedIndex!=-1){
		dBacias[dBacias.selectedIndex]=null;
	}
	atualizaCookie();
	return true;
}