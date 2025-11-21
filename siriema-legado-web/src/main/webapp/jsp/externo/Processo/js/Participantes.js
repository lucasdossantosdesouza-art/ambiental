//RECUPERA OS VALORES DO COOKIE E SETA NA SELECT-MUTIPLE
function recuperaCookie(){
	var value = getCookie("ckparticipantes");
	if(value!='' && value !=null && value!="null"){
		value = value.replace('"','');
		value = value.replace('"','');
		var a_all_cookies = value.split( ',' );
		if ((a_all_cookies != " ") && (a_all_cookies!="null")){
			var ck = '';
			var ck_name = '';
			var ck_value = '';
			dParticipantes = document.all['participantes'];
			for ( i = 0; i < a_all_cookies.length; i++ ){
				ck = a_all_cookies[i].split( '&' );
				ck1 = ck[0].split('#');
				ck1_name = ck1[0];
				ck1_value = ck1[1];
				ck2 = ck[1].split('#');
				ck2_name = ck2[0];
				ck2_value = ck2[1];
				util.addOptionItem(dParticipantes,ck1_name+" - "+ck2_name,ck1_value+"#"+ck2_value,false);
			}
		}
	}
}

// ADICIONA OS VALORES SELECIONADOS A SELECT-MUTIPLE E AO COOKIE
function addParticipante(){
	var dParticipantes = document.all['participantes'];
	var valor = getCookie("ckparticipantes");
	var inputParticipante = document.all['SearchObjectsearchParticipante'];
	var oParticipante = document.all['searchParticipante'];
	var oPapel = document.getElementById('papel');
	
	if (oParticipante.value == ""){
		util.WindowExclamation("Escolha um Participante para inserir.");
		return false;						
	}

	if (pesquisa_participante(oParticipante.value) != false){
		util.WindowExclamation("O Participante já foi inserido.");
		return false;						
	}
	
	if(oPapel.selectedIndex == 0){
		util.WindowExclamation("Escolha um Papel para o participante no processo");
		return false;
	}

	if (valor != " "){
		valor = valor + ","+inputParticipante.value+"#"+oParticipante.value+"&"+oPapel.options[oPapel.selectedIndex].text+"#"+oPapel.options[oPapel.selectedIndex].value;
	}else{
		valor = inputParticipante.value+"#"+oParticipante.value+"&"+oPapel.options[oPapel.selectedIndex].text+"#"+oPapel.options[oPapel.selectedIndex].value;
	}
	setCookie("ckparticipantes",valor,1);
	util.addOptionItem(dParticipantes,inputParticipante.value+" - "+oPapel.options[oPapel.selectedIndex].text,oParticipante.value+"#"+oPapel.options[oPapel.selectedIndex].value,false);
}


// REMOVE O PARTICIPANTE DO SELECT-MUTIPLE
function removeParticipante(formado, pessoasProcessosPKExistentesJaFormadas){
    dFonte = document.all['participantes'];
    if (dFonte.length > 0) {
        if (dFonte.selectedIndex < 0) {
            util.WindowExclamation("Selecione um participante para remover.");
        }else {
            //var idPessoa = parseInt(dFonte[dFonte.selectedIndex].value.split("#")[0]);
            xFWeb.openWindow(380,150,GlobalContext+'externo/Processo/DeleteParticipante.jsp');
        }
    }else{
        util.WindowExclamation("Não existem participantes associados para remover.");
    }
}

// PESQUISA O PARTICIPANTE PELO NOME
function pesquisa_participante(valor){
	dParticipantes = document.all['participantes'];
	for (var o=0;o<dParticipantes.options.length;o++) {
		itemValue = dParticipantes.options.item(o).value;
		itemValuePkPessoa = itemValue.split('#');
		if (itemValuePkPessoa[0]==valor) {
			return true;
		}
	}
	return false;
}


function selecionaParticipante(){
	dParticipantes = document.all['participantes'];
	for (var o=0;o<dParticipantes.options.length;o++) {
		dParticipantes.options.item(o).selected = true;
	}
	return false;
}


// ATUALIZação DO COOKIE
function atualiza(){
	var ck_nome = " ";
	var ck_value = " ";
	var ck = " ";
	var novo_valor = " ";
	var valor = getCookie("ckparticipantes");
	if(valor!=null){
		var valor = valor.split( ',' );
		for ( i = 0; i < valor.length; i++ ){
			ck = valor[i].split( '&' );
			ck1 = ck[0].split('#');
			ck1_name = ck1[0];
			ck1_value = ck1[1];
			ck2 = ck[1].split('#');
			ck2_name = ck2[0];
			ck2_value = ck2[1];
			if (pesquisa_participante(ck1_value) == true){
				if (novo_valor == " "){
					novo_valor = ck1_name+"#"+ck1_value+"&"+ck2_name+"#"+ck2_value;						
				}else{
					novo_valor = novo_valor + ","+ck1_name+"#"+ck1_value+"&"+ck2_name+"#"+ck2_value;
				}
	
			}
		}
		setCookie("ckparticipantes",novo_valor,1);
	}
}

// REMOVE O PARTICIPANTE DO SELECT-MUTIPLE
function delParticipante(){
	dParticipantes = document.all['participantes'];
	while(dParticipantes.selectedIndex!=-1){
		dParticipantes[dParticipantes.selectedIndex]=null;
	}
//	atualiza();
	return true;
}

