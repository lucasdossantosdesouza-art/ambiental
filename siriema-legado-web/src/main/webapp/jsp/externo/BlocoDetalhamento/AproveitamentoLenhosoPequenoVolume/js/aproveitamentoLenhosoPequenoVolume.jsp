<%@ page contentType="text/javascript; charset=ISO-8859-1" %>
	/**
	 * Adiciona uma Essencia a um processo de Aproveitamento Lenhoso de Pequeno Volume.
	 * @return void
	 */
	function adicionaEssencia() {
		var xmlResponse = null;
		var AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia = document.getElementById("AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia").value;
		var volumeExploravel = document.getElementById("AproveitamentoLenhosoPequenoVolumeQtdeExploravel_volumeExploravel").value;

		//Valida a Essencia		
		if (AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia == null || AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia == '') {
			util.WindowExclamation('Favor selecionar uma Espécie');
			return false;
		}
		//Valida o Volume Exploravel
		if (volumeExploravel == null || volumeExploravel == '') {
			util.WindowExclamation('Favor informar o Volume Explorável');
			return false;
		}

		if (parseFloat(volumeExploravel.replace(",", ".")) > 20) {
			util.WindowExclamation('O Limite Máximo é 20 m3 de Material Lenhoso');
			return false;
		}
			
		var noCache = Math.random();
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaEssenciaAproveitamentoLenhosoPequenoVolume', '', '',
				'${param.ModId}', 'AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia_on='+ AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia +
								  '&AproveitamentoLenhosoPequenoVolumeQtdeExploravel_volumeExploravel_on=' + volumeExploravel+'&random='+noCache);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					alert(transport.responseJSON.content);	
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					document.getElementById("AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia").value = '';
					document.getElementById("AproveitamentoLenhosoPequenoVolumeQtdeExploravel_volumeExploravel").value = '';
					document.getElementById('iframeEssencia').src='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/AproveitamentoLenhosoPequenoVolume/Essencia.jsp?random='+noCache;
				}
			}
		});
	}

	/**
	 * REMOVE UMA ESSÊNCIA DESSE PROCESSO DE APROVEITAMENTO LENHOSO DE PEQUENO VOLUME
	 * @param fkEssencia Essência a ser removida
	 * @return void
	 */
	function removeEssencia(fkEssencia) {
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveEssenciaAproveitamentoLenhosoPequenoVolume', '', '',
				'${param.ModId}',
				'pkEssencia_on=' + fkEssencia);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}
	


