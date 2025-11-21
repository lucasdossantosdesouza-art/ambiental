//ADICIONA OS VALORES SELECIONADOS A SELECT-MUTIPLE
function addAtividadePotencialmentePoluidora(){
	dAtividadePotencialmentePoluidora = document.all['atividadePotencialmentePoluidora'];	
	inputAtividadePotencialmentePoluidora = document.all['TreesearchAtividadePotencialmentePoluidora'];
	oAtividadePotencialmentePoluidora = document.all['searchAtividadePotencialmentePoluidora'];

	if (oAtividadePotencialmentePoluidora.value == ""){
		util.WindowExclamation("Escolha uma atividade potencialmente poluidora para inserir.");
		return false;						
	}


	if (pesquisa_atividade(oAtividadePotencialmentePoluidora.value) != false){
		util.WindowExclamation("A atividade potencialmente poluidora já foi inserida.");
		return false;
	}
	util.addOptionItem(dAtividadePotencialmentePoluidora,inputAtividadePotencialmentePoluidora.value,oAtividadePotencialmentePoluidora.value,false); 
}

//REMOVE A ATIVIDADE DO SELECT-MUTIPLE
function removeAtividadePotencialmentePoluidora(){
	dFonte = document.all['atividadePotencialmentePoluidora'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'../AtividadePotencialmentePoluidora/Delete.jsp');
		}else{
			util.WindowExclamation("Selecione uma atividade potencialmente poluidora para remover.");
		}
	}else{
		util.WindowExclamation("Não existem atividades potencialmente poluidoras associadas para remover.");
	}
}

//PESQUISA A ATIVIDADE PELO NOME
function pesquisa_atividade(nome){
	dAtividadePotencialmentePoluidora = document.all['atividadePotencialmentePoluidora'];
	for (var o=0;o<dAtividadePotencialmentePoluidora.options.length;o++) {
		itemValue = dAtividadePotencialmentePoluidora.options.item(o).value;
		if (itemValue==nome) {
			return true;
		}
	}
	return false;
}


function selecionaAtividades(){
	dAtividadePotencialmentePoluidora = document.all['atividadePotencialmentePoluidora'];
	for (var o=0;o<dAtividadePotencialmentePoluidora.options.length;o++) {
		dAtividadePotencialmentePoluidora.options.item(o).selected = true;
	}
	return false;
}

//REMOVE A ATIVIDADE DO SELECT-MUTIPLE
function delAtividadePotencialmentePoluidora(){
	dActions = document.all['atividadePotencialmentePoluidora'];	
	while(dActions.selectedIndex!=-1){
		dActions[dActions.selectedIndex]=null;
	}
	return true;
}

function salvar(){
	selecionaAtividades();
	var parametro = '?atividades=';
	dAtividadePotencialmentePoluidora = document.all['atividadePotencialmentePoluidora'];
	
	for (var o=0;o<dAtividadePotencialmentePoluidora.options.length;o++) {
		parametro = parametro + dAtividadePotencialmentePoluidora.options.item(o).value + ','
	}

	if (document.all['receitaAnual_on'] != null){
		parametro = parametro + '&receitaAnual=' +document.all['receitaAnual_on'].value;
	}


	xFWeb.openWindow(380,150,'ConfirmarSolicitacao.jsp'+parametro);
}

function validaReceita(){
	if (document.all['receitaAnual_on'].value == ''){
		util.WindowExclamation("Informe a receita bruta anual.");
		return false;
	}
	salvar();
}