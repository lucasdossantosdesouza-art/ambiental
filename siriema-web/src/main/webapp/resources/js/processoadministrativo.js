/**
 * processoadministrativo.js
 * 
 * @author dbsilva
 * @type javascript
 */

function dysplayMapaAreaRecomposicao(id, urlSisla) {
	urlSisla += "/sisla/ferramentas_sisla/webservices/visualiza_area_recomposicao?id="+id;
	window.open(urlSisla, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");
}

$(".select-pessoa .cpf").livequery(function() {
	$(this).keypress(function(event) {
		var value = $(this).val();
		if (value.replace(/\s/g, '').length == 14) {
			if (value.length == 14) {
				buscarPessoa();
			}
		}
	});
});

$(".select-pessoa .cnpj ").livequery(function() {
	$(this).keypress(function(event) {
		var value = $(this).val();
		if (value.replace(/\s/g, '').length == 18) {
			if (value.length == 18) {
				buscarPessoa();
			}
		}
	});
});