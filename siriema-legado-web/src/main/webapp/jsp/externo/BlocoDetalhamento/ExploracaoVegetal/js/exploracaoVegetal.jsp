<%@ page contentType="text/javascript; charset=ISO-8859-1" %>
	/**
	 * Adiciona uma Essencia a um processo de Exploração Vegetal
	 * @return void
	 */
	function adicionaEssencia() {
		var xmlResponse = null;
		var ExploracaoVegetalDestinoMaterial_essencia = document.getElementById("ExploracaoVegetalDestinoMaterial_essencia").value;
		var serraria = document.getElementById("ExploracaoVegetalDestinoMaterial_serraria").value;
		var palanquesMouroes = document.getElementById("ExploracaoVegetalDestinoMaterial_palanquesMouroes").value;
		var postesLascas = document.getElementById("ExploracaoVegetalDestinoMaterial_postesLascas").value;
		var esticadoresFirmes = document.getElementById("ExploracaoVegetalDestinoMaterial_esticadoresFirmes").value;
		var lenha = document.getElementById("ExploracaoVegetalDestinoMaterial_lenha").value;
		var total = serraria+palanquesMouroes+postesLascas+esticadoresFirmes+lenha;
		var noCache = Math.random();
		//Valida a Essencia		
		if (ExploracaoVegetalDestinoMaterial_essencia == null || ExploracaoVegetalDestinoMaterial_essencia == '') {
			util.WindowExclamation('Favor selecionar uma Espécie');
			return false;
		}
		if (total == 0){
			util.WindowExclamation('Você não digitou os Volumes dos Materiais');
			return false;
			}
			
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaEssenciaExploracaoVegetal', '', '',
				'${param.ModId}', 'ExploracaoVegetalDestinoMaterial_essencia_on='+ ExploracaoVegetalDestinoMaterial_essencia +
								  '&ExploracaoVegetalDestinoMaterial_serraria_on=' + serraria+
								  '&ExploracaoVegetalDestinoMaterial_palanquesMouroes_on=' + palanquesMouroes+
								  '&ExploracaoVegetalDestinoMaterial_postesLascas_on=' + postesLascas+
								  '&ExploracaoVegetalDestinoMaterial_esticadoresFirmes_on=' + esticadoresFirmes+
								  '&ExploracaoVegetalDestinoMaterial_lenha_on=' + lenha +
								  '&random='+noCache);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					
					document.getElementById("ExploracaoVegetalDestinoMaterial_essencia").value = '';
				    document.getElementById('ExploracaoVegetalDestinoMaterial_serraria').value = '';
				    document.getElementById("ExploracaoVegetalDestinoMaterial_palanquesMouroes").value = '';
					document.getElementById("ExploracaoVegetalDestinoMaterial_postesLascas").value= '';
					document.getElementById("ExploracaoVegetalDestinoMaterial_esticadoresFirmes").value = '';
					document.getElementById("ExploracaoVegetalDestinoMaterial_lenha").value = '';
					document.getElementById('iframeEssencia').src='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ExploracaoVegetal/Essencia.jsp?random='+noCache;
				}
			}
		});
	}

	/**
	 * REMOVE UMA ESSÊNCIA DESSE PROCESSO DE EXPLORAÇÃO VEGETAL
	 * @param fkEssencia Essência a ser removida
	 * @return void
	 */
	function removeEssencia(fkEssencia) {
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveEssenciaExploracaoVegetal', '', '',
				'${param.ModId}',
				'pkEssencia_on=' + fkEssencia);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}
	


