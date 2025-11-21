var total = '';

/** EXIBE O CAMPO VALOR */
function changeTotal(desconto){
	if (desconto.checked) {
		adicionaDesconto(desconto.value);
	}else{
		removeDesconto(desconto.value);
	}
}

/** ADICIONA O DESCONTO E SEU VALOR */	
function adicionaDesconto(pkDesconto){
	if (verificaDesconto(pkDesconto)){
		removeDesconto(pkDesconto);
	}
	total = total + pkDesconto + '|';
	document.getElementById("total").value = total;
}

/** VERIFICA SE O DESCONTO JÁ FOI ADICIONADO */
function verificaDesconto(pkDesconto){
	var desconto;
	var part = total.split("|");
	for ( i = 0; i < part.length; i++ ){
		if (part[i] == pkDesconto){
			return true;
		}
	}
	return false;
}

/** REMOVE O DESCONTO E SEU VALOR */
function removeDesconto(pkDesconto){
	var novo_valor = '';
	var part = total.split("|");
	for ( i = 0; i < part.length; i++ ){
		if (part[i] != pkDesconto && part[i] != ''){
			 novo_valor = novo_valor + part[i]  + '|';
		}
	}
	total = novo_valor;
	if (novo_valor == '|'){
		total = '';
	}
	document.getElementById("total").value = total;
}

// VALIDA SE OS CAMPOS OBRIGATÓRIOS FORAM PREENCHIDOS E CHAMA A PÁGINA DE CONFIRMAÇÃO
function salvar(){
	if (validaDesconto()){
		var parametro = '?total='+document.getElementById("total").value+'&fkPessoa='+document.getElementById("fkPessoa").value;
		xFWeb.openWindow(380,150,'ConfirmarSolicitacao.jsp'+parametro);
	}
}

function validaDesconto(){
	if (document.getElementById("total").value == ''){
		util.WindowExclamation("Informe pelo menos um Desconto."); 
		return false;
	}
	return true; 
}

function reload(campo){
	location.href='Default.jsp?ModId='+request.QueryString('ModId')+'&title='+request.QueryString('title')+'&anoReferencia='+campo.options[campo.options.selectedIndex].value;
}

function openDetalhes(){
	var ano = document.getElementById("anoReferencia").options[document.getElementById("anoReferencia").options.selectedIndex].value
	xFWeb.openWindowWithRecord(550,480,'View.jsp?ModId='+request.QueryString('ModId')+'&anoReferencia='+ano,'items','1',window,'1');
}

function openAprovar(){
	var ano = document.getElementById("anoReferencia").options[document.getElementById("anoReferencia").options.selectedIndex].value
	xFWeb.openWindowWithRecord(600,500,'Aprovar.jsp?ModId='+request.QueryString('ModId')+'&anoReferencia='+ano,'items','1',window,'1');
}

function openLocalizar(){
	var ano = document.getElementById("anoReferencia").options[document.getElementById("anoReferencia").options.selectedIndex].value
	location.href='Search.jsp?ModId='+request.QueryString('ModId')+'&title='+request.QueryString('title')+'&anoReferencia='+ano;
}
