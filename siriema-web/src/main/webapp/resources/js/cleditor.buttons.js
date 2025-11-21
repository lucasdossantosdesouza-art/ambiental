/*
 * Definição de novos botões para o componente p:editor - primefaces
 * <p:editor ... controls="micro szlig..."/>   
 */
(function($) {
	// Define the micro button
	$.cleditor.buttons.micro = {
		name: "micro",
		image: "micro.gif",
		title: "Incluir &micro; (Micro)",
		command: "inserthtml",
		buttonClick: includeMicro
	};
 
	$.cleditor.buttons.szlig = {
		name: "szlig",
		image: "",
		title: "Incluir &szlig; ()",
		command: "inserthtml",
		buttonClick: includeSzlig
	};
  
	// Handle the micro button click event
	function includeMicro(e, data) {
		// Insert some html into the document
		var editor = data.editor;
		var html = "&micro; ";
		editor.execCommand(data.command, html, null, data.button);
		editor.focus();
		return false;
	}
  
	function includeSzlig(e, data) {
		// Insert some html into the document
		var editor = data.editor;
		var html = "&szlig; ";
		editor.execCommand(data.command, html, null, data.button);
		editor.focus();
		return false;
	}
})(jQuery);
