/**
 * Funcao Ajax para pegar a url do empreenidmento no sisla e abrir um popup com
 * ela.
 * 
 * @param pkEmpreendimento
 * @returns
 */
function dysplayMapaImovel(id, urlSisla) {
    if($('#idsEmpreendimentos').val() != null){
        urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_imovel?id="+id+"&idsEmpreendimentos="+$('#idsEmpreendimentos').val();
    } else {
        urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_imovel?id="+id;
	}
	window.open(urlSisla, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");
}

function dysplayMapaImovelAnalise(id, urlSisla) {
    if($('#idsEmpreendimentos').val() != null){
        urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_imovel_analise?id="+id+"&idsEmpreendimentos="+$('#idsEmpreendimentos').val();
    } else {
        urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_imovel_analise?id="+id;
    }
	window.open(urlSisla, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");
}

function dysplayImagemMapaImovel(id, urlSisla) {
	urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_imagem_imovel?id="+id;
	window.open(urlSisla, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0, width=800px,height=600px");
}

function dysplayMapaConflitoImovel(id, tipo, urlSisla) {
	id = id.replace(",","&");
	urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_conflito_imovel?id="+id+"&tipo="+tipo;
	window.open(urlSisla, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");
}

function dysplayMapaAreaRecomposicao(id, urlSisla) {
	urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_area_recomposicao?id="+id;
	window.open(urlSisla, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");
}

function onChangeTipoDocumento(origin){
	var value = origin.value;
	var target = $("[id*='docTC']");
	if(value=="TCTC" || value=="TCUC"){
		target.show();
	} else {
		target.hide();
	}	
}

function onToggleClass(origin){
	var value = origin.source;
	var target;
	var aux;
	if(/aceitarDoc/.test(value)){
		aux = value.replace("aceitarDoc","recusarDoc");
		target = $("[id='"+aux+"']");
	} else {
		aux = value.replace("recusarDoc","aceitarDoc");
		target = $("[id='"+aux+"']");
	}
	value = $("[id='"+value+"']");
	value.toggleClass("doc-nao-selecionado", false);
	target.toggleClass("doc-nao-selecionado", true);
}
 
function onToggleAllClass(origin){
	var aceitar = $("[id*='aceitarDoc']");;
	var recusar = $("[id*='recusarDoc']");;
	if(origin == "aceitar"){
		aceitar.toggleClass("doc-nao-selecionado", false);
		recusar.toggleClass("doc-nao-selecionado", true);
	} else {
		aceitar.toggleClass("doc-nao-selecionado", true);
		recusar.toggleClass("doc-nao-selecionado", false);
	}
}

$(document).ready(function(){
	$("[id*='docTC']").livequery(function() {
		$(this).hide();
	});
	
	$(".select-pessoa").livequery(function(){
		$(this).keypress(function(event){
				var value = $(this).val();
				if(value.replace( /\s/g, '' ).length == 14){
					if (value.length == 14) {
						buscarPessoa();
					}
				}
		});
	});
	$(".ui-inplace-pessoa > button.ui-inplace-save").livequery(function(){
		$(this).css("vertical-align", "middle");
		$(this).click(function(event){
			buscarPessoa();
		});
	});
	$(".ui-inplace-pessoa > button.ui-inplace-cancel").livequery(function(){
		$(this).css("vertical-align", "middle");
	});

	
	$(".select-responsaveltecnico").livequery(function(){
		$(this).keypress(function(event){
			var value = $(this).val();
			if(value.replace( /\s/g, '' ).length == 14){
				if (value.length == 14) {
					buscarResponsavelTecnico();
				}
			}
		});
	});
	$(".inplace-responsaveltecnico > button.ui-inplace-save").livequery(function(){
		$(this).css("margin-top", "16px");
		$(this).click(function(event){
			buscarResponsavelTecnico();
		});
	});
	$(".inplace-responsaveltecnico > button.ui-inplace-cancel").livequery(function(){
		$(this).css( "margin-top", "16px");
	});
});
