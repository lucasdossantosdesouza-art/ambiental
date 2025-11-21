total = '';

/** ADICIONA O PRODUTO E SEUS VALORES */	
function adicionaProdutoOriginado(pkProduto){
	porte = 'volumePorte_' + pkProduto + '_on';
	unidade = 'unidade_' + pkProduto + '_on';
	if (verificaProduto(pkProduto)){
		removeProduto(pkProduto);
	}
	total = total + pkProduto + '*' + document.all[porte].value + '*' + document.all[unidade].value + '|';			
	parent.document.all['total_originados_on'].value = total;
}

function adicionaProdutoConsumido(pkProduto){
	porte = 'volumePorte_' + pkProduto + '_on';
	unidade = 'unidade_' + pkProduto + '_on';
	tipoOrigem = 'tipoOrigem_' + pkProduto + '_on';
	if (verificaProduto(pkProduto)){
		removeProduto(pkProduto);
	}
	total = total + pkProduto + '*' + document.all[porte].value + '*' + document.all[unidade].value + '*' + document.all[tipoOrigem].value + '|';
	parent.document.all['total_consumidos_on'].value = total;
}

/** RECUPERA O PRODUTO ATRAVES DO NOME DO CAMPO */
function recuperaProduto(str){
	produto = str.split("_");
	if (categoria == 1){
		adicionaProdutoOriginado(produto[1]);
	}else{
		adicionaProdutoConsumido(produto[1]);
	}
}

/** REMOVE O PRODUTO DO TOTAL */
function removeProduto(pkProduto){
	var produto;
	var novo_valor = '';
	var part = total.split("|");
	for ( i = 0; i < part.length; i++ ){
		produto = part[i].split("*");
		if (produto[0] != pkProduto && produto[i] != undefined){
			 novo_valor = novo_valor + part[i]  + '|';
		}
	}
	total = novo_valor;
	if (novo_valor == '|'){
		total = '';
	}
	if (categoria == 1){
		parent.document.all['total_originados_on'].value = total;
	}else{
		parent.document.all['total_consumidos_on'].value = total;
	}
}

/** VERIFICA SE O PRODUTO JÁ FOI ADICIONADO */
function verificaProduto(pkProduto){
	var produto;
	var part = total.split("|");
	for ( i = 0; i < part.length; i++ ){
		produto = part[i].split("*");	
		if (produto[0] == pkProduto){
			return true;
		}
	}
	return false;
}

/** ARRUMA OS CAMPO DEPENDENDO DO CHECK */
function arrumaCampos(produto){		
	if (produto.checked){
		document.getElementById("check").width = "5%";
		document.getElementById("nomeProduto").width = "20%";
	}else{
		document.getElementById("check").width = "1%";
		document.getElementById("nomeProduto").width = "99%";
	}
}

/** ESCONDE OS CAMPOS DE PORTE E UNIDADE DO PRODUTO */
function escondeDetalhes(produto){
	document.all['produtos_'+produto.value+'_on'].required = "no";
	document.all['vPorte_'+produto.value].style.display = "none";
	document.all['vUnidade_'+produto.value].style.display = "none";
	removeProduto(produto.value);
	if (total == '')
	{
		document.all['nomePorte'].style.display = "none";
		document.all['nomeUnidade'].style.display = "none";
	}
}

/** EXIBE OS CAMPOS DE PORTE E UNIDADE DO PRODUTO A PARTIR DA ATIVIDADE IDENTIFICADA*/
function mostraDetalhesConsumidos(produto){
	if (produto.checked) {
		document.all['produtos_'+produto.value+'_on'].required = "yes";
		document.all['nomePorte'].style.display = "block";
		document.all['vPorte_'+produto.value].style.display = "block";
		document.all['nomeUnidade'].style.display = "block";
		document.all['vUnidade_'+produto.value].style.display = "block";
		document.all['nomeTipo'].style.display = "block";
		document.all['vTipoOrigem_'+produto.value].style.display = "block";
		adicionaProdutoConsumido(produto.value);
	}else{
		document.all['vTipoOrigem_'+produto.value].style.display = "none";
		escondeDetalhes(produto);
		if (total == '')
		{
			document.all['nomeTipo'].style.display = "none";
		}
	}
	arrumaCampos(produto);
	/** REDIMENSIONA O TAMANHO DO FRAME */
	parent.document.getElementById("iframeProdutosConsumidos").height = 
		document.getElementById("tamanho").scrollHeight;
}

function mostraDetalhesOriginados(produto){
	if (produto.checked) {
		document.all['produtos_'+produto.value+'_on'].required = "yes";
		document.all['nomePorte'].style.display = "block";
		document.all['vPorte_'+produto.value].style.display = "block";
		document.all['nomeUnidade'].style.display = "block";
		document.all['vUnidade_'+produto.value].style.display = "block";
		adicionaProdutoOriginado(produto.value);
	}else{
		escondeDetalhes(produto);
	}
	arrumaCampos(produto);
	/** REDIMENSIONA O TAMANHO DO FRAME */
	parent.document.getElementById("iframeProdutosOriginados").height = 
		document.getElementById("tamanho").scrollHeight;
}