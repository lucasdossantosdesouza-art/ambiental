//RECUPERA OS VALORES DO COOKIE E SETA NA SELECT-MUTIPLE
function recuperaCookie(){
	var a_all_cookies = getCookie("ckramosrep").split( '|' );
	if (a_all_cookies != " "){
		var ck = '';
		var ck_name = '';
		var ck_value = '';
		dRamoAtividade = document.all['ramoAtividade'];
		for ( i = 0; i < a_all_cookies.length; i++ ){
			ck = a_all_cookies[i].split( '#' );		
			ck_name = ck[0];	
			ck_value = ck[1];
			util.addOptionItem(dRamoAtividade,ck_name,ck_value,false);
		}
	} 
}

//ADICIONA OS VALORES SELECIONADOS A SELECT-MUTIPLE E AO COOKIE
function addRamoAtividade(){
	dRamoAtividade = document.all['ramoAtividade'];	
	var valor = getCookie("ckramosrep");
	inputRamoAtividade = document.all['TreesearchRamoAtividade'];
	oRamoAtividade = document.all['searchRamoAtividade'];
	
	if (oRamoAtividade.value == ""){
		util.WindowExclamation("Escolha um ramo de atividade para inserir.");
		return false;						
	}

	if (pesquisa_ramo(oRamoAtividade.value) != false){
		util.WindowExclamation("O ramo de atividade já foi inserido.");
		return false;						
	}
	
	if (valor != " "){
		valor = valor + "|"+inputRamoAtividade.value+"#"+oRamoAtividade.value;
	}else{
		valor = inputRamoAtividade.value+"#"+oRamoAtividade.value;
	}

	setCookie("ckramosrep",valor,1);
	util.addOptionItem(dRamoAtividade,inputRamoAtividade.value,oRamoAtividade.value,false); 
}

//REMOVE A BACIA DO SELECT-MUTIPLE
function removeRamoAtividade(){
	dFonte = document.all['ramoAtividade'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'../Pessoa/DeleteRamoAtividade.jsp');
		}else{
			util.WindowExclamation("Selecione uma ramo de atividade para remover.");
		}
	}else{
		util.WindowExclamation("Não existem ramos de atividade associados para remover.");
	}
}

//PESQUISA O RAMO DE ATIVIDADE PELO NOME
function pesquisa_ramo(nome){
	dRamoAtividade = document.all['ramoAtividade'];
	for (var o=0;o<dRamoAtividade.options.length;o++) {
		itemValue = dRamoAtividade.options.item(o).value;
		if (itemValue==nome) {
			return true;
		}
	}
	return false;
}

//SELECIONA TODOS OS CAMPOS DO SELECT MULTIPLE
function selecionaRamos(){
	dRamoAtividade = document.all['ramoAtividade'];
	for (var o=0;o<dRamoAtividade.options.length;o++) {
		dRamoAtividade.options.item(o).selected = true;
	}
	return false;
}

//ATUALIZAÇÃO DO COOKIE
function atualizaCookie(){
	var ck_nome = " ";
	var ck_value = " ";
	var ck = " ";
	var novo_valor = " ";
	var valor = getCookie("ckramosrep").split( '|' );

	for ( i = 0; i < valor.length; i++ ){
		ck = valor[i].split( '#' );
		ck_name = ck[0];
		ck_value = ck[1];
		if (pesquisa_ramo(ck_name) == false){
			if (novo_valor == " "){
				novo_valor = ck_name+"#"+ck_value;						
			}else{
				novo_valor = novo_valor + "|"+ck_name+"#"+ck_value;
			}

		}
	}
	setCookie("ckramosrep",novo_valor,1);
}

//REMOVE O RAMO DE ATIVIDADE DO SELECT-MUTIPLE
function delRamoAtividade(){
	dRamoAtividade = document.all['ramoAtividade'];	
	while(dRamoAtividade.selectedIndex!=-1){
		dRamoAtividade[dRamoAtividade.selectedIndex]=null;
	}
	atualizaCookie();
	return true;
}

//VERIFICA SE AO MENOS UM ITEM FOI ADICIONADO AO CAMPO RAMO ATIVIDADE
function validaRamos(){
	dRamoAtividade = document.all['ramoAtividade'];
	if (dRamoAtividade.options.length > 0) {
		return true;	
	}else{
		util.WindowExclamation("Informe pelo menos um Ramo de Atividade.");
		return false;
	}
}