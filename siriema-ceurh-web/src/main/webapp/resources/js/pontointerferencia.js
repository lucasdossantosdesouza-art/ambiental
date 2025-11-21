/*
 * Arquivo comum a tela de cadastro de pontos de interferência
 * 
 * @author rcalves
 * @since 2012
 */
function abre_mapa_sisla(prefixo, sufixo, url) {
	var latSisla = segundoDecimalToGrauDecimalElemento(prefixo, 'lat', sufixo);
	var lonSisla = segundoDecimalToGrauDecimalElemento(prefixo, 'long', sufixo);
	abre_mapa(latSisla, lonSisla, url);
}

function abre_mapa_sisla_detail(lat, long, url, temas,tipoDePonto,nomeDoPonto) {
	if (!temas) temas = "";
	var latSisla = segundoDecimalToGrauDecimalString(lat);
	var lonSisla = segundoDecimalToGrauDecimalString(long);
	abre_mapa(latSisla, lonSisla, url, temas,tipoDePonto,nomeDoPonto);
}

function abre_mapa(latSisla, lonSisla, url, temas, tipoDePonto, nomeDoPonto){
	//#{facesContext.externalContext.getInitParameter('sisla.properties.URL')}
	url += "/sisla/index.php?verifica_mail=siriema@sisla.com.br";
	if(latSisla != "" && lonSisla != "" && latSisla != null && lonSisla != null)
		url += "&wkt=POINT(" + lonSisla + " " + latSisla + ")";
	if(temas != null && temas != "")
		url += "&temas=" + temas;
	if(tipoDePonto != null && tipoDePonto != "")
		url += "&tipoDePonto="+tipoDePonto;
	if(nomeDoPonto != null && nomeDoPonto != "")
		url += "&nomeDoPonto=" +nomeDoPonto;
	window.open(url, 'SISLA', 'menubar=no, toolbar=no, location=no, top=0, left=0');
	return false;
}

/**
 * @param Recebe como parâmetro o valor no formato segundo decimal (34N 40' 50.12") ou (34N40'50.12") ou (34 40' 50.12") ou (34°40'50.12")
 * @return Retorna um Double com o valor no formato grau decimal (-20.830162863477298)
 */
function segundoDecimalToGrauDecimalString(coordenada){
	var retorno = null;
	
	//Removendo espaços antes e depois da string
	coordenada = $.trim(coordenada);
	//Convertendo de Letras para sinal
	if(coordenada.indexOf("S") != -1 || coordenada.indexOf("W") != -1){
		coordenada = coordenada.replace("S"," ");
		coordenada = coordenada.replace("W"," ");
		coordenada = "-" + coordenada;
	}
	
	//Colocando espaços no lugar de caracteres especiais
	coordenada = coordenada.replace("N"," ");
	coordenada = coordenada.replace("E"," ");
	coordenada = coordenada.replace("º"," ");
	coordenada = coordenada.replace("°"," ");
	while(coordenada.indexOf("´") != -1)
		coordenada = coordenada.replace("´", " ");
	while(coordenada.indexOf("'") != -1)
		coordenada = coordenada.replace("'", " ");
	while(coordenada.indexOf("\"") != -1)
		coordenada = coordenada.replace("\"", " ");
	while(coordenada.indexOf("  ") != -1)
		coordenada = coordenada.replace("  ", " ");
	
	coordenada = $.trim(coordenada);
	//Detectando cada elemento
	coordenada = coordenada.split(" ");
	if(coordenada.length == 3){
		retorno = segundoDecimalToGrauDecimal(coordenada[0], coordenada[1], coordenada[2]);
	}
	return retorno;
}

/**
 * @param Recebe como parâmetro o prefixo, tipo e sufixo do id do elemento
 * @return Retorna um Double com o valor no formato grau decimal (-20.830162863477298)
 */
function segundoDecimalToGrauDecimalElemento(prefixo, tipo, sufixo){
	var graus = $.trim($("#" + prefixo + tipo + "Grau" + sufixo).val());
	var minutos = $.trim($("#" + prefixo + tipo + "Min" + sufixo).val());
	var segundos = $.trim($("#" + prefixo + tipo + "Seg" + sufixo).val());
	
	//Adicionando sinal negativo ao grau
	if(graus != "")	
		graus = "-" + graus;
	
	return segundoDecimalToGrauDecimal(graus, minutos, segundos);
}

/**
 * @param Recebe como parâmetro o valor em graus, minutos e segundos
 * @return Retorna um Double com o valor no formato grau decimal (-20.830162863477298)
 */
function segundoDecimalToGrauDecimal(graus, minutos, segundos){
	//Declarações
	var dms = "";
	var absGrau;
	
	if(graus != "" && minutos != "" && segundos != ""){
		//Trocando vírgula por ponto
		while(segundos.indexOf(",") != -1)
			segundos = segundos.replace(",", ".");
		//Filtrando outros valores
		while(segundos.indexOf("..") != -1)
			segundos = segundos.replace("..", ".");
		//Pega valor absoluto do grau
		absGrau = Math.abs(graus);
		//Calculando saída
		dms = absGrau +  (minutos / 60) + (segundos / 3600 );
		if(graus < 0)
			dms = dms * (-1);
	}
	return dms;
}