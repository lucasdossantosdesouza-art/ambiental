var defaultAction  = 'javascript:selectItem();';
var highlight = '';

function selectItem(sElementId,sText){
	document.getElementById("iframe").src='processa-arvore.jsp?sElementId='+sElementId+'&sText='+sText;
}

function selecionaItem(sElementId,sText){
	opener.document.getElementById("TreesearchAtividadePotencialmentePoluidora").value = sText;
	opener.document.all['searchAtividadePotencialmentePoluidora'].value = sElementId;
}

function fechar(){
	if (opener.document.getElementById("TreesearchAtividadePotencialmentePoluidora").value == ''){
		util.WindowExclamation("Você deve selecionar uma Atividade do último nível.");
	}
}