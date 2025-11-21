<%@ page contentType="text/javascript; charset=ISO-8859-1" %>
	/**
	 * Adiciona uma Essencia a um processo de Aproveitamento de Material Lenhoso de AA Vencida.
	 * @return void
	 */
	function adicionaEssencia() {
		var xmlResponse = null;
		var AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia = document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia").value;
		var serraria = document.getElementById('AproveitamentoLenhosoAAVencidaDestinoMaterial_serraria').value;
		var palanquesMouroes = document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_palanquesMouroes").value;
		var postesLascas = document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_postesLascas").value;
		var esticadoresFirmes = document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_esticadoresFirmes").value;
		var lenha = document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_lenha").value;
		var total = serraria+palanquesMouroes+postesLascas+esticadoresFirmes+lenha;
		
		//Valida a Essencia		
		if (AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia == null || AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia == '') {
			util.WindowExclamation('Favor selecionar uma Espécie');
			return false;
		}
		if (total == 0){
			util.WindowExclamation('Você não digitou os Volumes dos Materiais');
			return false;
			}
			
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaEssenciaAproveitamentoLenhosoAAVencida', '', '',
				'${param.ModId}', 'AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia_on='+ AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia +
								  '&AproveitamentoLenhosoAAVencidaDestinoMaterial_serraria_on=' + serraria+
								  '&AproveitamentoLenhosoAAVencidaDestinoMaterial_palanquesMouroes_on=' + palanquesMouroes+
								  '&AproveitamentoLenhosoAAVencidaDestinoMaterial_postesLascas_on=' + postesLascas+
								  '&AproveitamentoLenhosoAAVencidaDestinoMaterial_esticadoresFirmes_on=' + esticadoresFirmes+
								  '&AproveitamentoLenhosoAAVencidaDestinoMaterial_lenha_on=' + lenha);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_essencia").value = '';
				    document.getElementById('AproveitamentoLenhosoAAVencidaDestinoMaterial_serraria').value = '';
				    document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_palanquesMouroes").value = '';
					document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_postesLascas").value= '';
					document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_esticadoresFirmes").value = '';
					document.getElementById("AproveitamentoLenhosoAAVencidaDestinoMaterial_lenha").value = '';
					document.getElementById('iframeEssencia').src='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/AproveitamentoLenhosoAAVencida/Essencia.jsp?random='+noCache;
				}
			}
		});
	}

	/**
	 * REMOVE UMA ESSÊNCIA DESSE PROCESSO DE APROVEITAMENTO DE MATERIAL LENHOSO DE AA VENCIDA
	 * @param fkEssencia Essência a ser removida
	 * @return void
	 */
	function removeEssencia(fkEssencia) {
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveEssenciaAproveitamentoLenhosoAAVencida', '', '',
				'${param.ModId}',
				'pkEssencia_on=' + fkEssencia);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}
	


