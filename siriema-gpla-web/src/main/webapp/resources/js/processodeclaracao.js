 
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
