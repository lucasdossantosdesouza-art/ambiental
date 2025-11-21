<%@ page contentType="text/javascript; charset=ISO-8859-1" %>
	/**
	 * Adiciona uma Essencia a um processo de Supressao Vegetal.
	 * @return void
	 */
	function adicionaEssenciaFaixaServidao() {
		var xmlResponse = null;
		var SupressaoVegetalFaixaServidao_essencia = document.getElementById("SupressaoVegetalFaixaServidao_essencia").value;
		var serraria = document.getElementById('SupressaoVegetalFaixaServidao_serraria').value;
		var palanquesMouroes = document.getElementById("SupressaoVegetalFaixaServidao_palanquesMouroes").value;
		var postesLascas = document.getElementById("SupressaoVegetalFaixaServidao_postesLascas").value;
		var esticadoresFirmes = document.getElementById("SupressaoVegetalFaixaServidao_esticadoresFirmes").value;
		var lenha = document.getElementById("SupressaoVegetalFaixaServidao_lenha").value;
		var total = serraria+palanquesMouroes+postesLascas+esticadoresFirmes+lenha;
		
		//Valida a Essencia		
		if (SupressaoVegetalFaixaServidao_essencia == null || SupressaoVegetalFaixaServidao_essencia == '') {
			util.WindowExclamation('Favor selecionar uma Espécie');
			return false;
		}
		if (total == 0){
			util.WindowExclamation('Você não digitou os Volumes dos Materiais');
			return false;
			}
			
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaEssenciaSupressaoVegetalFaixaServidao', '', '',
				'${param.ModId}', 'SupressaoVegetalFaixaServidao_essencia_on='+ SupressaoVegetalFaixaServidao_essencia +
								  '&SupressaoVegetalFaixaServidao_serraria_on=' + serraria+
								  '&SupressaoVegetalFaixaServidao_palanquesMouroes_on=' + palanquesMouroes+
								  '&SupressaoVegetalFaixaServidao_postesLascas_on=' + postesLascas+
								  '&SupressaoVegetalFaixaServidao_esticadoresFirmes_on=' + esticadoresFirmes+
								  '&SupressaoVegetalFaixaServidao_lenha_on=' + lenha);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					document.getElementById("SupressaoVegetalFaixaServidao_essencia").value = '';
				    document.getElementById('SupressaoVegetalFaixaServidao_serraria').value = '';
				    document.getElementById("SupressaoVegetalFaixaServidao_palanquesMouroes").value = '';
					document.getElementById("SupressaoVegetalFaixaServidao_postesLascas").value= '';
					document.getElementById("SupressaoVegetalFaixaServidao_esticadoresFirmes").value = '';
					document.getElementById("SupressaoVegetalFaixaServidao_lenha").value = '';
					document.getElementById('iframeEssencia').src='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/SupressaoVegetalFaixaServidao/Essencia.jsp?random='+noCache;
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
				'FacadeRemoveEssenciaSuprecaoVegetalFaixaServidao', '', '',
				'${param.ModId}',
				'pkEssencia_on=' + fkEssencia);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}
	


