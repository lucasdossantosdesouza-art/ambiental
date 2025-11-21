//RECUPERA OS VALORES DO COOKIE E SETA NA SELECT-MUTIPLE
function recuperaCookieDocumento(){
	var a_all_cookies = getCookie("ckdocumentos").split( '|' );
	if (a_all_cookies != " "){
		var ck = '';
		var ck_name = '';
		var ck_value = '';
		dDocumento = document.all['documento'];
		for ( i = 0; i < a_all_cookies.length; i++ ){
			ck = a_all_cookies[i].split( '#' );
			ck_name = ck[0];	
			ck_value = ck[1];
			util.addOption(dDocumento,ck_name,ck_value,false); 
		}
	} 
}

//ADICIONA OS VALORES SELECIONADOS A SELECT-MUTIPLE E AO COOKIE
function addDocumento (){
	dDocumento = document.all['documento'];	
	var valor = getCookie("ckdocumentos");
	oDocumento = document.all['fkDocumento'];
	
	if (oDocumento[oDocumento.selectedIndex].value == ""){
		util.WindowExclamation("Escolha um documento para inserir.");
		return false;
	}

	if (pesquisa_documento(oDocumento[oDocumento.selectedIndex].value) != false){
		util.WindowExclamation("O documento já foi inserido.");
		return false;						
	}
	
	if (valor != " "){
		valor = valor + "|"+oDocumento[oDocumento.selectedIndex]+"#"+oDocumento[oDocumento.selectedIndex].value;
	}else{
		valor = oDocumento[oDocumento.selectedIndex]+"#"+oDocumento[oDocumento.selectedIndex].value;
	}

	setCookie("ckdocumentos",valor,1);
	util.addOption(dDocumento,oDocumento[oDocumento.selectedIndex],oDocumento[oDocumento.selectedIndex].value,false); 
}

//REMOVE O DOCUMENTO DO SELECT-MUTIPLE
function removeDocumento(){
	dFonte = document.all['documento'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'DeleteDocumento.jsp');
		}else{
			util.WindowExclamation("Selecione um documento para remover.");
		}
	}else{
		util.WindowExclamation("Não existem documentos associados para remover.");
	}
}

//PESQUISA O DOCUMENTO PELO NOME
function pesquisa_documento(nome){
	dDocumento = document.all['documento'];
	for (var o=0;o<dDocumento.options.length;o++) {
		itemValue = dDocumento.options.item(o).value;
		if (itemValue==nome) {
			return true;
		}
	}
	return false;
}

//SELECIONA TODOS OS CAMPOS DO SELECT MULTIPLE
function selecionaBlocos(){
	dDocumento = document.all['documento'];
	for (var o=0;o<dDocumento.options.length;o++) {
		dDocumento.options.item(o).selected = true;
	}
	return false;
}

//ATUALIZAÇÃO DO COOKIE
function atualizaCookieDocumento(){
	var ck_nome = " ";
	var ck_value = " ";
	var ck = " ";
	var novo_valor = " ";
	var valor = getCookie("ckdocumentos").split( ',' );

	for ( i = 0; i < valor.length; i++ ){
		ck = valor[i].split( '#' );
		ck_name = ck[0];
		ck_value = ck[1];
		if (pesquisa_documento(ck_name) == false){
			if (novo_valor == " "){
				novo_valor = ck_name+"#"+ck_value;						
			}else{
				novo_valor = novo_valor + "|"+ck_name+"#"+ck_value;
			}

		}
	}
	setCookie("ckdocumentos",novo_valor,1);
}

//REMOVE O DOCUMENTO DO SELECT-MUTIPLE
function delDocumento(){
	dDocumento = document.all['documento'];	
	while(dDocumento.selectedIndex!=-1){
		dDocumento[dDocumento.selectedIndex]=null;
	}
	atualizaCookieDocumento();
	return true;
}

//VERIFICA SE AO MENOS UM ITEM FOI ADICIONADO AO CAMPO DOCUMENTO
function validaDocumentos(){
	dDocumento = document.all['documento'];
	if (dDocumento.options.length > 0) {
		return true;	
	}else{
		util.WindowExclamation("Informe pelo menos um Documento.");
		return false;
	}
}