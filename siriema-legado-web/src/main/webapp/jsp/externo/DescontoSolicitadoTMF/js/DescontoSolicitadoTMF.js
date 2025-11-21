var total = '';
var totalFinal = '';

/** EXIBE O CAMPO VALOR */
function mostraDetalhes(desconto){
	if (desconto.checked) {
		document.getElementById("desconto_"+desconto.value).required = "no";
		document.getElementById("nomeValor_"+desconto.value).style.display = "block";
		document.getElementById("tdValor_"+desconto.value).style.display = "block";
		adicionaDesconto(desconto.value);
	}else{
		escondeDetalhes(desconto);
	}
	arrumaCampos(desconto);
}

/** ADICIONA O DESCONTO E SEU VALOR */	
function adicionaDesconto(pkDesconto){
	valor = "valor_" + pkDesconto;
	if (verificaDesconto(pkDesconto)){
		removeDesconto(pkDesconto);
	}
	total = total + pkDesconto + '*' + document.getElementById(valor).value + '|';
	document.getElementById("total").value = total;
}

/** VERIFICA SE O DESCONTO JÁ FOI ADICIONADO */
function verificaDesconto(pkDesconto){
	var desconto;
	var part = total.split("|");
	for ( i = 0; i < part.length; i++ ){
		desconto = part[i].split("*");	
		if (desconto[0] == pkDesconto){
			return true;
		}
	}
	return false;
}

/** ESCONDE O CAMPO VALOR */
function escondeDetalhes(desconto){
	document.getElementById("desconto_"+desconto.value).required = "no";
	document.getElementById("nomeValor_"+desconto.value).style.display = "none";
	document.getElementById("tdValor_"+desconto.value).style.display = "none";
	removeDesconto(desconto.value);
}

/** REMOVE O DESCONTO E SEU VALOR */
function removeDesconto(pkDesconto){
	var desconto;
	var novo_valor = '';
	var part = total.split("|");
	for ( i = 0; i < part.length; i++ ){
		desconto = part[i].split("*");
		if (desconto[0] != pkDesconto && desconto[1] != undefined){
			 novo_valor = novo_valor + part[i]  + '|';
		}
	}
	total = novo_valor;
	if (novo_valor == '|'){
		total = '';
	}
	document.getElementById("total").value = total;
}

/** ARRUMA OS CAMPO DEPENDENDO DO CHECK */
function arrumaCampos(desconto){
	if (desconto.checked){
		document.getElementById("check").width = "1%";
		document.getElementById("nomeDesconto").width = "20%";
	}else{
		document.getElementById("check").width = "1%";
		document.getElementById("nomeDesconto").width = "40%";
	}
}

/** RECUPERA O DESCONTO ATRAVES DO NOME DO CAMPO */
function recuperaDesconto(str){
	desconto = str.split("_");
	adicionaDesconto(desconto[1]);
}

// VALIDA SE OS CAMPOS OBRIGATÓRIOS FORAM PREENCHIDOS E CHAMA A PÁGINA DE CONFIRMAÇÃO
function salvar(){
	if (validaDesconto()){
		var parametro = '?total='+document.getElementById("total").value;
		var ano = "&ano="+document.getElementById("anoReferencia").options[document.getElementById("anoReferencia").options.selectedIndex].value;
		xFWeb.openWindow(380,150,'ConfirmarSolicitacao.jsp'+parametro+ano);
	}
}

function validaDesconto(){
	if (document.getElementById("total").value == ''){
		util.WindowExclamation("Informe pelo menos um Desconto.");
		return false;
	}
	totalFinal = document.getElementById("total").value;
	totalFinal = totalFinal.split("|");
	for ( i = 0; i < totalFinal.length; i++ ){
		desconto = totalFinal[i].split("*");
		if (desconto[1] == ''){
			util.WindowExclamation("Informe o valor do desconto <b>"+document.getElementById("nome_"+desconto[0]).value+"</b>.");
			return false;
		}
	}
	return true;
}

function reload(campo){
	location.href='Default.jsp?anoReferencia='+campo.options[campo.options.selectedIndex].value;
}


