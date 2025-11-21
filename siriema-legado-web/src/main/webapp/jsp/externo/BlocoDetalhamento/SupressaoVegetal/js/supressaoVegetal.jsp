<%@ page contentType="text/javascript; charset=ISO-8859-1" %>
	/**
	 * Adiciona uma Essencia a um processo de Supressao Vegetal.
	 * @return void
	 */
	function adicionaEssencia() {
		var xmlResponse = null;
		var SupressaoVegetalDestinoMaterial_essencia = document.getElementById("SupressaoVegetalDestinoMaterial_essencia").value;
		var serraria = document.getElementById('SupressaoVegetalDestinoMaterial_serraria').value;
		var palanquesMouroes = document.getElementById("SupressaoVegetalDestinoMaterial_palanquesMouroes").value;
		var postesLascas = document.getElementById("SupressaoVegetalDestinoMaterial_postesLascas").value;
		var esticadoresFirmes = document.getElementById("SupressaoVegetalDestinoMaterial_esticadoresFirmes").value;
		var lenha = document.getElementById("SupressaoVegetalDestinoMaterial_lenha").value;
		var total = serraria+palanquesMouroes+postesLascas+esticadoresFirmes+lenha;
		
		//Valida a Essencia		
		if (SupressaoVegetalDestinoMaterial_essencia == null || SupressaoVegetalDestinoMaterial_essencia == '') {
			util.WindowExclamation('Favor selecionar uma Espécie');
			return false;
		}
		if (total == 0){
			util.WindowExclamation('Você não digitou os Volumes dos Materiais');
			return false;
			}
			
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaEssencia', '', '',
				'${param.ModId}', 'SupressaoVegetalDestinoMaterial_essencia_on='+ SupressaoVegetalDestinoMaterial_essencia +
								  '&SupressaoVegetalDestinoMaterial_serraria_on=' + serraria+
								  '&SupressaoVegetalDestinoMaterial_palanquesMouroes_on=' + palanquesMouroes+
								  '&SupressaoVegetalDestinoMaterial_postesLascas_on=' + postesLascas+
								  '&SupressaoVegetalDestinoMaterial_esticadoresFirmes_on=' + esticadoresFirmes+
								  '&SupressaoVegetalDestinoMaterial_lenha_on=' + lenha);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					document.getElementById("SupressaoVegetalDestinoMaterial_essencia").value = '';
				    document.getElementById('SupressaoVegetalDestinoMaterial_serraria').value = '';
				    document.getElementById("SupressaoVegetalDestinoMaterial_palanquesMouroes").value = '';
					document.getElementById("SupressaoVegetalDestinoMaterial_postesLascas").value= '';
					document.getElementById("SupressaoVegetalDestinoMaterial_esticadoresFirmes").value = '';
					document.getElementById("SupressaoVegetalDestinoMaterial_lenha").value = '';
					document.getElementById('iframeEssencia').src='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/SupressaoVegetal/Essencia.jsp?random='+noCache;
				}
			}
		});
	}

	/**
	 * REMOVE UMA ESSÊNCIA DESSE PROCESSO DE SUPRESSÃO VEGETAL
	 * @param fkEssencia Essência a ser removida
	 * @return void
	 */
	function removeEssencia(fkEssencia) {
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveEssencia', '', '',
				'${param.ModId}',
				'pkEssencia_on=' + fkEssencia);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}
	
	function areaDeSapecagemMaxima(){
		var sapecagem = document.getElementById("SupressaoVegetal_areaSapecagem_on");
		var autorizada = document.getElementById("SupressaoVegetal_areaAutorizada_on");

		var sapecagemFloat = sapecagem.value.replace(/\./g,'');
    	sapecagemFloat = sapecagemFloat.replace(/,/g, '.');
    	
    	var sapecagemFloat = parseFloat(sapecagemFloat);
    	
    	var autorizadaFloat = autorizada.value.replace(/\./g,'');
    	autorizadaFloat = autorizadaFloat.replace(/,/g, '.');
    	
    	var autorizadaFloat = parseFloat(autorizadaFloat);
    		
		if(sapecagemFloat > autorizadaFloat){
			return false;
		}
		
		return true;
	}
	


