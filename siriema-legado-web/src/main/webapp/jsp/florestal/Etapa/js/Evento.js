

///////////////////////////////////// EVENTOS DO STATUS /////////////////////////////////////

function addEvento(){
	oEventoModule = document.all['eventos'];
	oParametroEvento = document.all['paremetros'];
	oValor = document.all['valor'];
	if(oEventoModule.value == null || oEventoModule.value == ""){
		util.WindowExclamation("Favor preencher o campo evento.");
		return;
	}else if(oParametroEvento.value == null || oParametroEvento.value == ""){
		util.WindowExclamation("Favor preencher o campo parametro.");
		return;
	}else if(oValor.value == null || oValor.value == ""){
		util.WindowExclamation("Favor preencher o campo valor.");
		return;
	}
	dEventos = document.all['fkParametroEventoEtapa'];
	for (var o=0;o<dEventos.options.length;o++) {
		itemValue = dEventos.options.item(o).value.split("-")[1];
		if (oParametroEvento[oParametroEvento.selectedIndex].value==itemValue) {
			util.WindowExclamation("O parametro já está associado para a etapa.");
			return false;
		}
	}
	var texto = oEventoModule[oEventoModule.selectedIndex].text+" | "+oParametroEvento[oParametroEvento.selectedIndex].text+" | "+oValor.value;
	var id = oEventoModule[oEventoModule.selectedIndex].value+"-"+oParametroEvento[oParametroEvento.selectedIndex].value+"-"+oValor.value;
	var valor = getCookie("ckparametros");
	if (valor != " "){
		valor = valor + "#"+texto+"%"+id;
	}else{
		valor = texto+"%"+id;
	}
	setCookie("ckparametros",valor,1);
	addOption(dEventos,texto,id,false); 
}

function addOption(objLst,objOption,newValue,selected){
	if (arguments.length==4){
		selected = arguments[3];
	}else{
		selected = objOption.selected;
	}
	if (objLst.length != -1) {
		if (arguments[2]) {
	    	objLst.options[objLst.length] = new Option(objOption,newValue,false,selected);			
		}else{			
	    	objLst.options[objLst.length] = new Option(objOption,objOption.value,false,selected);
		}
	} else{
		if (arguments[2]) {
	    	objLst.options[0] = new Option(objOption,newValue,false,selected);
		}else{			
	    	objLst.options[0] = new Option(objOption,objOption.value,false,selected);
		}		
	}
}	

function delEvento(){
	dEventos = document.all['fkParametroEventoEtapa'];	
	while(dEventos.selectedIndex!=-1){
		dEventos[dEventos.selectedIndex]=null;
	}
	atualizaCookieEvento();
	return true;
}
function removeEvento(){
	dFonte = document.all['fkParametroEventoEtapa'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'DeleteEvento.jsp');
		}else{
			util.WindowExclamation("Selecione um parametro para remover.");
		}
	}else{
		util.WindowExclamation("Não existem parametros associadas para remover.");
	}
}
	

function changeParametro(evento){
	if(evento != null && evento != ""){
		document.getElementById("iframeParametro").style.display = "none";
		document.getElementById("iframeParametro").src='EventoParametro.jsp?fkEvento='+evento.value;
	}else{
		document.getElementById("iframeParametro").style.display = "block";
	}
}

function carregaCombo(divName,frameName){
	//document.getElementById(divName).innerHTML = document.frames(frameName).document.getElementById('divCombo').innerHTML;

    const frameName_conteudo = document.getElementById(frameName);
    const divCombo_conteudo = frameName_conteudo.contentWindow.document.getElementById('divCombo');
    document.getElementById(divName).innerHTML = divCombo_conteudo.innerHTML;
}

//RECUPERA OS VALORES DO COOKIE E SETA NA SELECT-MUTIPLE
function recuperaCookieEvento(){
	var a_all_cookies = getCookie("ckparametros").split( '#' );
	if (a_all_cookies != " "){
		var ck = '';
		var ck_name = '';
		var ck_value = '';
		dEventos = document.all['fkParametroEventoEtapa'];
		for ( i = 0; i < a_all_cookies.length; i++ ){
			ck = a_all_cookies[i].split( '%' );
			ck_name = ck[0];	
			ck_value = ck[1];
			util.addOptionItem(dEventos,ck_name,ck_value,false);
		}
	} 
}

//PESQUISA O EVENTO PELO NOME
function pesquisa_evento(nome){
	dEventos = document.all['fkParametroEventoEtapa'];
	for (var o=0;o<dEventos.options.length;o++) {
		itemValue = dEventos.options.item(o).value;
		if (itemValue==nome) {
			return true;
		}
	}
	return false;
}

//ATUALIZAÇÃO DO COOKIE
function atualizaCookieEvento(){
	var ck_nome = " ";
	var ck_value = " ";
	var ck = " ";
	var novo_valor = " ";
	var valor = getCookie("ckparametros").split( ',' );

	for ( i = 0; i < valor.length; i++ ){
		ck = valor[i].split( '#' );
		ck_name = ck[0];
		ck_value = ck[1];
		if (pesquisa_evento(ck_name) == false){
			if (novo_valor == " "){
				novo_valor = ck_name+"#"+ck_value;						
			}else{
				novo_valor = novo_valor + "|"+ck_name+"#"+ck_value;
			}

		}
	}
	setCookie("ckparametros",novo_valor,1);
}

///////////////////////////////////// FUNÇÕES //////////////////////////////////////