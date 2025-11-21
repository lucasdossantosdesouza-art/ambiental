/**
 * Funcao Ajax para pegar a url do empreenidmento no sisla e abrir um popup com
 * ela.
 * 
 * @param pkEmpreendimento
 * @returns
 */

function constroiURL(pkEmpreendimento, ImovelId, car, relatorio) {
	if(relatorio == 1){
		var facadeURL = xFWeb
				.getFacadeURL(
						'FacadeViewMapSisla',
						'${request.pageContext.contextPath}/core/components/messages/AjaxMessage.jsp',
						'', '${param.ModId}', 'pkEmpreendimento_on='
								+ pkEmpreendimento );
	
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				var obj = eval('(' + transport.responseText + ')');
				obj.content = "${initParam['sisla.properties.URL']}/sisla/ferramentas_sisla/relatorio/relatorio_siriema.php?id="+pkEmpreendimento;
				if(car){
					obj.content += "&car="+car;
				}
				if(ImovelId){
					obj.content += "&ImovelId="+ImovelId;
				}
				window.open(obj.content, "", "width=800, height=600, left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=1,resizable=no");			return obj.content;
			}
		});
	}else{
		var facadeURL = xFWeb
				.getFacadeURL(
						'FacadeViewMapSisla',
						'${request.pageContext.contextPath}/core/components/messages/AjaxMessage.jsp',
						'', '${param.ModId}', 'pkEmpreendimento_on='
								+ pkEmpreendimento );
	
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				var obj = eval('(' + transport.responseText + ')');
				if(car){
					obj.content += "&car="+car;
				}
				if(ImovelId){
					obj.content += "&ImovelId="+ImovelId;
				}
				window.open(obj.content, "", "left=0, top=0, toolbar=0, location=0,directories=0,status=0,menuBar=0,scrollBars=0,resizable=0");
				return obj.content;
			}
		});
		
	}

}

function atualizaCienciaProcesso() {
		// numero randomico utilizado para evitar cache
		var randomnumber=Math.floor(Math.random()*11);
		var xmlResponse = null;
		var processo = document.getElementById("processoCiencia").value;

		var facadeURL = xFWeb.getFacadeURL(
				'ProcessoCienciaUpdate', '${request.pageContext.contextPath}/core/components/messages/AjaxMessage.jsp', '',
				'${param.ModId}', 'processo_on='+ processo);
		facadeURL = facadeURL+"&random="+randomnumber;
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				xFWeb.refreshPage();
				
				}
			}
		);
	}