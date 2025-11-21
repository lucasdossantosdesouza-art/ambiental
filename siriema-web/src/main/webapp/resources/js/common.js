/*
 * Arquivo comum a todas as telas crud do sistema
 * 
 * @author lcmaia
 * @since 2012
 */

// escopo do document ready javascript

$(function() {
	$(".cpfCnpj").livequery(function(){
		var labelNumero = document.getElementById ("formConsulta:cpfCnpjLabel");
		if(labelNumero.textContent == 'CPF'){
			$(".cpfCnpj").mask("999.999.999-99");
		}else{
			if(labelNumero.textContent == 'CNPJ'){
				$(".cpfCnpj").mask("99.999.999/9999-99");	
			}
		}
	});
	
	$(".rendered-hide").livequery(function() {
		$(this).hide();
	});
	$(".rendered-show").livequery(function() {
		$(this).show();
	});
	
	$.ajaxSetup({
		contentType: 'application/x-www-form-urlencoded; charset=UTF-8'
	});
	
	/*
	 * Função que adiciona handlers toda vez que a requisição ajax completar
	 */
	$(document).bind('pfAjaxComplete', function(xhr, status, args) {
		   handleError(xhr, status, args);
		   //this.source = clientId of the source component
	});
	
	/* mascara numerica */
	$(".mask_number").livequery(function() {
		$(this).numeric();
	});
	/* mascara para cnpj */
	$(".cnpj").livequery(function(){
		addNormalCase($(this));
		$(this).mask("99.999.999/9999-99",{placeholder: " "});
	});
	/* mascara para cpf */
	$(".cpf").livequery(function(){
		addNormalCase($(this));
		$(this).mask("999.999.999-99",{placeholder: " "});
	});
	
	$("span.cpfAutocomplete > input.ui-autocomplete-input").livequery(function(){
		addNormalCase($(this));
		$(this).mask("999.999.999-99",{placeholder: ""});
	});
	
	$("span.cnpjAutocomplete > input.ui-autocomplete-input").livequery(function(){
		addNormalCase($(this));
		$(this).mask("99.999.999/9999-99",{placeholder: ""});
	});
	
	/* mascara para telefone */
	$(function(){
		$('.telefone').focusout(function(){
			var phone, element;
			element = $(this);
			element.unmask();
			phone = element.val().replace(/\D/g, '');
			if(phone.length > 10) {
				element.mask("(99) 99999-999?9");
			} else {
				element.mask("(99) 9999-9999?9");
			}
		}).trigger('focusout');
	});
	/* mascara para cep */
	$(".cep").livequery(function(){
		addNormalCase($(this));
		$(this).mask("99999-999",{placeholder: " "});
	});
	/* Máscara para data para o componente calendar do primefaces */
	$('span.mask_calendar > input.hasDatepicker').livequery(function() {
		$(this).keyup(function(event){
			var v = $(this).val();
			v=v.replace(/\D/g,"");
            v=v.replace(/(\d{2})(\d)/,"$1/$2");
            v=v.replace(/(\d{2})(\d)/,"$1/$2");
            v=v.substring(0,10);
		    $(this).val(v);
		});
	});

	/*
	 * Função que desabilita o submit quando pressionar a tecla ENTER
	 */
	$('input').livequery(function() {
		$(this).keydown(function(event){
			if (event.keyCode == 10 || event.keyCode == 13) 
		        event.preventDefault();
		});
	});

	/*
	 * Função que converte todos os caracteres para maiúsculo
	 */
	$("input[type=text]:not(.normalCase, .ui-autocomplete-input), textarea:not(.normalCase)").livequery(function() {
		$(this).bind("blur", function() {
	        $(this).val($(this).val().toUpperCase());
	    })
	    .bind("keydown", function(e) {
            e.shiftKey = true;
        });
	});

	$(".mask_int").livequery(function() {
		$(this).bind("keyup blur",function(event){
			$(this).val(replaceAll($(this).val(),'.',''));
			$(this).val(replaceAll($(this).val(),'-',''));
			$(this).val(replaceAll($(this).val(),'+',''));
		    while(isNaN($(this).val()) && ($(this).val() != "")){
		    	$(this).val(
					($(this).val()).substr(
						0,
						(($(this).val()).length)-1
					)
				);
			}
		});
	});
	
	$(".mask_double").livequery(function() {
		$(this).bind("keyup blur",function(event){
			$(this).val(replaceAll($(this).val(),'..','.'));
			$(this).val(replaceAll($(this).val(),',,',','));
			$(this).val(replaceAll($(this).val(),'-',''));
			$(this).val(replaceAll($(this).val(),'+',''));
			if($(this).val().indexOf(",") != -1 && $(this).val().lastIndexOf(",") != -1 && $(this).val().indexOf(",") != $(this).val().lastIndexOf(","))
				$(this).val(($(this).val()).substr(0,(($(this).val()).length)-1));
			if($(this).val().indexOf(".") != -1 && $(this).val().lastIndexOf(".") != -1 && $(this).val().indexOf(".") != $(this).val().lastIndexOf("."))
				$(this).val(($(this).val()).substr(0,(($(this).val()).length)-1));
			if($(this).val().indexOf(",") != -1 && $(this).val().indexOf(".") != -1){
				if($(this).val().indexOf(",") < $(this).val().indexOf("."))
					$(this).val(replaceAll($(this).val(),'.',''));
				else
					$(this).val(replaceAll($(this).val(),',',''));
			}
			var valor = $(this).val();
			valor = valor.replace(",",".");
			while(isNaN(valor) && ($(this).val() != "")){
		    	$(this).val(
					($(this).val()).substr(
						0,
						(($(this).val()).length)-1
					)
				);
		    	valor = $(this).val();
				valor = valor.replace(",",".");
			}
		});
	});
	
	$(".mask_double_complete").livequery(function() {
		$(this).bind("keyup blur",function(event){
			//$(this).val(replaceAll($(this).val(),'.',''));
			$(this).val(replaceAll($(this).val(),'-',''));
			$(this).val(replaceAll($(this).val(),'+',''));
		    while(isNaN($(this).val()) && ($(this).val() != "")){
		    	$(this).val(
					($(this).val()).substr(
						0,
						(($(this).val()).length)-1
					)
				);
			}
		    
		    if ($(this).val().length > 2 && $(this).val().indexOf('.') == -1) {
		    	var valor = $(this).val();
		    	$(this).val((valor).substr(0,2) + '.' + (valor).substr(2,2));
		    }
		    if ($(this).val().indexOf('.') != 2 && $(this).val().indexOf('.') != -1) {
		    	$(this).val(($(this).val()).substr(0,(($(this).val()).length)-1));
		    }
		});
	});
});

function addNormalCase(element){
	if(!element.hasClass('normalCase')){
		element.addClass('normalCase');
	}
}

function maskAutoCompleteCpf(object) {
	var v = $(object).val();
    v=v.replace(/\D/g,"");                    
    v=v.replace(/(\d{3})(\d)/,"$1.$2");       
    v=v.replace(/(\d{3})(\d)/,"$1.$2");                                       
    v=v.replace(/(\d{3})(\d{1,2})$/,"$1-$2"); 
    $(object).val(v);
}

//33.468.980/0003-56
function maskAutoCompleteCnpj(object) {
	var v = $(object).val();
    v = v.replace(/\D/g,"");                   
    v = v.replace(/^(\d{2})(\d)/,"$1.$2");     
    v = v.replace(/^(\d{2})\.(\d{3})(\d)/,"$1.$2.$3"); 
    v = v.replace(/\.(\d{3})(\d)/,".$1/$2");           
    v = v.replace(/(\d{4})(\d)/,"$1-$2"); 
    $(object).val(v);
}

function handleOnError(a) {
	alert(a);
}

function replaceAll(string, token, newtoken) {
	while (string.indexOf(token) != -1) {
 		string = string.replace(token, newtoken);
	}
	return string;
}


function disableButton(widget) {
	setTimeout(function(){widget.disable();}, 1);
}

function enableButton(widget) {
	widget.enable();
}

/*
 * Handler que redireciona a página para o topo quando houver um erro de validação
 */
function handleError(xhr, status, args) {
	if (typeof args != "undefined") {
		if (typeof args.args != "undefined") {
			if(args.args.validationFailed || args.args.scrollToTop) {
				$("html, body").animate({ scrollTop: 0 }, "slow");
			}
		}
	}
}

function isSystemKey(event) {
	if (
		(event.keyCode < 48) ||
		(event.ctrlKey == true && event.keyCode == 65) || // Ctrl + A
		(event.ctrlKey == true && event.keyCode == 67) || // Ctrl + C
		(event.ctrlKey == true && event.keyCode == 86) || // Ctrl + V
		//(event.keyCode == 110) || //. decimal
		//(event.keyCode == 188) || //,
		//(event.keyCode == 190) || //. texto
		(event.keyCode == 194)		
		//(event.keyCode == 8) || //backspace
		//(event.keyCode == 9) || //tab
		//(event.keyCode == 17) || // Ctrl
		//(event.keyCode == 27) || //espaço
		//(event.keyCode == 46) || //delete
		
	)
		return true;
	else
		return false;
}

function facesMessage(componentId, message, severity) {
	addClientMessage([{name: 'componentId', value: componentId},{name: 'message', value: message}, {name: 'severity', value: severity}]);
}

function doPopup(source, width, height, scroll) {
    popup = window.open(source, "", "height="+height+",width="+width+",scrollBars="+scroll);
    popup.focus();
}

function get(id){
	var target = "[id*='"+id+"']";
	return $(target);
}

function onChangeToggle(origin, id){
	var value = origin.value;
	var target = "[id*='"+id+"']";
	if(value == 'true') {
		$(target).show();
	} else {
		$(target).hide();
	}
}

function scrollToTop() {
	window.scrollTo(0,0);  
}

function validRequest(xhr, status, args) {
	return args && !args.validationFailed && !args.error && !args.warning;
}

function onKeyUpValid(event, component, componentFilter) {
	if(event.keyCode == 13 || event.keyCode == 20 || component.value.length == 0){
        if(component.value.length > 2 || component.value.length == 0 ){
            componentFilter.filter();
        }
	}

    return;
}

