//ADICIONA OS VALORES SELECIONADOS A SELECT-MUTIPLE E AO COOKIE
function addRamoAtividade(){
	dRamoAtividade = document.all['ramoAtividade'];	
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

	util.addOptionItem(dRamoAtividade,inputRamoAtividade.value,oRamoAtividade.value,false); 
}

//REMOVE O RAMO DE ATIVIDADE DO SELECT-MUTIPLE
function removeRamoAtividade(){
	dFonte = document.all['ramoAtividade'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'../pessoa/DeleteRamoAtividade.jsp');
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

//REMOVE O RAMO DE ATIVIDADE DO SELECT-MUTIPLE
function delRamoAtividade(){
	dRamoAtividade = document.all['ramoAtividade'];	
	while(dRamoAtividade.selectedIndex!=-1){
		dRamoAtividade[dRamoAtividade.selectedIndex]=null;
	}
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