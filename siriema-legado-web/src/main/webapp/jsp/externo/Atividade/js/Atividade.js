var defaultAction  = 'javascript:selectItem();';
var highlight = '';

function selectItem(sElementId,sText){
	document.getElementById("iframe").src='processa-arvore.jsp?sElementId='+sElementId+'&sText='+sText;
}

function selecionaItem(sElementId,sText){
	opener.document.getElementById("Treeatividade.pkAtividade").value = sText;
	opener.document.getElementById("fkAtividade").value = sElementId;
}

function sair(){
	opener.document.getElementById("Treeatividade.pkAtividade").value = ' ';
	opener.document.getElementById("fkAtividade").value = ' ';
	window.close();
}

function verificarNivel(){
	if (opener.document.getElementById("Treeatividade.pkAtividade").value == ''){
		util.WindowExclamation("Você deve selecionar uma Atividade do último nível.");
	}
}