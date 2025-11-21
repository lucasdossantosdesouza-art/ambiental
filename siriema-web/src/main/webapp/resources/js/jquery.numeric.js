/*
 * Plugin que desabilita caracteres a serem digitados em uma lista de elementos jquery
 * @author Leandro Maia
 * @since 2012
 * 
 * known bugs:
 * - os botoes de comando do browser (F5, F11, etc) sao desabilitados enquanto foco estiver no elemento 
 * 
 *  @todo habilitar os botoes mais usados como F5, F11, Ctrl + P, etc...
 */

(function($){
	$.fn.numeric = function() {
	    return $(this).each(function() {
	    	$(this).keydown(function(event) {
	    		if(
	    			isSystemKey(event) ||
				    event.keyCode == 110 ||	event.keyCode == 194 || 
		        	event.keyCode == 188 ||	event.keyCode == 190 
		        	//event.keyCode == 46 || event.keyCode == 8 || 
		        	//event.keyCode == 9 || event.keyCode == 27
		        ){
	    			return true;
		        }
		        else {
		            /* garante que é um número e interrompe o keypress */
		            if ((event.keyCode < 48 || event.keyCode > 57) && (event.keyCode < 96 || event.keyCode > 105 )) {
		                event.preventDefault(); 
		            }   
		        }
	    	});
	    });
	};
})(jQuery);
