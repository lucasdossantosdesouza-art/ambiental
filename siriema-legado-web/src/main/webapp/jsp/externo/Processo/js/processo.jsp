/**
 * Funcao Ajax para pegar a url do empreenidmento no sisla e abrir um popup com
 * ela.
 * 
 * @param pkEmpreendimento
 * @returns
 */

function constroiURL(pkEmpreendimento) {

	var facadeURL = xFWeb
			.getFacadeURL(
					'FacadeViewMapSisla',
					'${request.pageContext.contextPath}/core/components/messages/AjaxMessage.jsp',
					'', '${param.ModId}', 'pkEmpreendimento_on='
							+ pkEmpreendimento);

	new Ajax.Request(facadeURL, {
		method : 'get',
		asynchronous : true,
		force : true,
		onSuccess : function(transport) {
			var obj = eval('(' + transport.responseText + ')');
			window.open(obj.content, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");			return obj.content;
		}
	});
}