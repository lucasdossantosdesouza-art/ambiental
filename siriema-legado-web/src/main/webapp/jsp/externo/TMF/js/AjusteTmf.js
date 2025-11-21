function getFloatValue(newValor){
	if (newValor.indexOf(".") > 0) {
		newValor = newValor.replace(".", "");	
	}
	if (newValor.indexOf(",") > 0) {
		newValor = util.replace(newValor, ",", ".");
	}
	return parseFloat(newValor);	
}

function formatCurrency( num ) {
	var nf = new NumberFormat(num);
	nf.setPlaces(2);
	nf.setSeparators(true, ".", ",");
	return nf.toFormatted();
}

function calculaTotal(pk){
	var campoTotal = "divTotalTMF_"+pk;
	var campoValor = "valorTMF_"+pk;
	var divValor = "divValorTMF_"+pk;
	var campoVolume = "volumeTMF_"+pk;
	var campoDiferenca = "diferenca_"+pk;
	var campoCoeficiente = "coeficienteTMF_"+pk;

	var diferenca = getFloatValue("0.0");
	if (document.getElementById(campoDiferenca).value != ''){
		diferenca = getFloatValue(document.getElementById(campoDiferenca).value);
	}
	
	var valor = diferenca * document.getElementById(campoCoeficiente).value;
	
	document.getElementById(divValor).innerHTML = formatCurrency(valor);
	document.getElementById(campoValor).value = formatCurrency(valor);

	var devido = getTotal();
	document.getElementById("divValorDevido").innerHTML = formatCurrency(devido);
	document.getElementById("vl").value = formatCurrency(devido);

	var desconto = (devido * getFloatValue(document.getElementById("percentualDesconto").value))/100;
	document.getElementById("divValorDesconto").innerHTML = formatCurrency(desconto);

	var pagar = devido - desconto;
	document.getElementById("divValorPagar").innerHTML = formatCurrency(pagar);
}