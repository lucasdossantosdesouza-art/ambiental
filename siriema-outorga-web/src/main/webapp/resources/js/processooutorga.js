function dysplayMapaOutorga(urlSisla, id) {
	urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_empreendimento_durh?id=" + id ;
	window
			.open(
					urlSisla,
					"",
					"left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");
}

function organizaGaleria() {

	$(".ui-galleria-frame-image").each(function(index) {
		var caminho = $(this).attr('src');

		if (caminho === 'undefined') {
			$(this).attr('src', '/resources/img/document.png');
		}

	});
}
 
 function displayMapaPontoInterferencia(id, urlSisla, urlServer,jsessionid) {
	urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_outorga_analise?url="+urlServer+"&idProcesso="+id+"&jsessionid="+jsessionid;
	window.open(urlSisla, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");
}
 
$(document).ready(function(){
$(".cpf.select-pessoa").livequery(function(){
		$(this).keypress(function(event){
				var value = $(this).val();
				if(value.replace( /\s/g, '' ).length == 14){
					if (value.length == 14) {
						buscarPessoa();
					}
				}
		});
	});

	$(".cnpj.select-pessoa").livequery(function(){
		$(this).keypress(function(event){
				var value = $(this).val();
				if(value.replace( /\s/g, '' ).length == 18){
					if (value.length == 18) {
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
