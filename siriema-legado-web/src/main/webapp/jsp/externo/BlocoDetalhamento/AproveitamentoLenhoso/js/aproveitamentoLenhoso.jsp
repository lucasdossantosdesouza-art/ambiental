<%@ page contentType="text/javascript; charset=ISO-8859-1" %>
	/**
	 * Adiciona uma Essencia a um processo de Aproveitamento de Material Lenhoso.
	 * @return void
	 */
	function adicionaEssencia() {
		var xmlResponse = null;
		var AproveitamentoLenhosoDestinoMaterial_essencia = document.getElementById("AproveitamentoLenhosoDestinoMaterial_essencia").value;
		var serraria = document.getElementById('AproveitamentoLenhosoDestinoMaterial_serraria').value;
		var palanquesMouroes = document.getElementById("AproveitamentoLenhosoDestinoMaterial_palanquesMouroes").value;
		var postesLascas = document.getElementById("AproveitamentoLenhosoDestinoMaterial_postesLascas").value;
		var esticadoresFirmes = document.getElementById("AproveitamentoLenhosoDestinoMaterial_esticadoresFirmes").value;
		var lenha = document.getElementById("AproveitamentoLenhosoDestinoMaterial_lenha").value;
		var total = serraria+palanquesMouroes+postesLascas+esticadoresFirmes+lenha;
		
		//Valida a Essencia		
		if (AproveitamentoLenhosoDestinoMaterial_essencia == null || AproveitamentoLenhosoDestinoMaterial_essencia == '') {
			util.WindowExclamation('Favor selecionar uma Espécie');
			return false;
		}
		if (total == 0){
			util.WindowExclamation('Você não digitou os Volumes dos Materiais');
			return false;
			}
			
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaEssenciaAproveitamentoLenhoso', '', '',
				'${param.ModId}', 'AproveitamentoLenhosoDestinoMaterial_essencia_on='+ AproveitamentoLenhosoDestinoMaterial_essencia +
								  '&AproveitamentoLenhosoDestinoMaterial_serraria_on=' + serraria+
								  '&AproveitamentoLenhosoDestinoMaterial_palanquesMouroes_on=' + palanquesMouroes+
								  '&AproveitamentoLenhosoDestinoMaterial_postesLascas_on=' + postesLascas+
								  '&AproveitamentoLenhosoDestinoMaterial_esticadoresFirmes_on=' + esticadoresFirmes+
								  '&AproveitamentoLenhosoDestinoMaterial_lenha_on=' + lenha);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					document.getElementById("AproveitamentoLenhosoDestinoMaterial_essencia").value = '';
				    document.getElementById('AproveitamentoLenhosoDestinoMaterial_serraria').value = '';
				    document.getElementById("AproveitamentoLenhosoDestinoMaterial_palanquesMouroes").value = '';
					document.getElementById("AproveitamentoLenhosoDestinoMaterial_postesLascas").value= '';
					document.getElementById("AproveitamentoLenhosoDestinoMaterial_esticadoresFirmes").value = '';
					document.getElementById("AproveitamentoLenhosoDestinoMaterial_lenha").value = '';
					document.getElementById('iframeEssencia').src='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/AproveitamentoLenhoso/Essencia.jsp?random='+noCache;
				}
			}
		});
	}

	/**
	 * REMOVE UMA ESSÊNCIA DESSE PROCESSO DE APROVEITAMENTO DE MATERIAL LENHOSO
	 * @param fkEssencia Essência a ser removida
	 * @return void
	 */
	function removeEssencia(fkEssencia) {
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveEssenciaAproveitamentoLenhoso', '', '',
				'${param.ModId}',
				'pkEssencia_on=' + fkEssencia);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}
	


