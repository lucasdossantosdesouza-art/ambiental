<%@ page contentType="text/javascript; charset=ISO-8859-1" %>
	/**
	 * Adiciona uma Essencia a um processo de Plano de Manejo Florestal Sustentavel.
	 * @return void
	 */
	function adicionaEssencia() {
		var xmlResponse = null;
		var ManejoFlorestalVolumeExploravel_essencia = document.getElementById("ManejoFlorestalVolumeExploravel_essencia").value;
		var volumeExploravel = document.getElementById("ManejoFlorestalVolumeExploravel_volumeExploravel").value;
		
		//Valida a Essencia		
		if (ManejoFlorestalVolumeExploravel_essencia == null || ManejoFlorestalVolumeExploravel_essencia == '') {
			util.WindowExclamation('Favor selecionar uma Espécie');
			return false;
		}
		//Valida o Volume Exploravel
		if (volumeExploravel == null || volumeExploravel == '') {
			util.WindowExclamation('Favor informar o Volume Explorável');
			return false;
		}
			
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaEssenciaManejoFlorestal', '', '',
				'${param.ModId}', 'ManejoFlorestalVolumeExploravel_essencia_on='+ ManejoFlorestalVolumeExploravel_essencia +
								  '&ManejoFlorestalVolumeExploravel_volumeExploravel_on=' + volumeExploravel);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					document.getElementById("ManejoFlorestalVolumeExploravel_essencia").value = '';
					document.getElementById("ManejoFlorestalVolumeExploravel_volumeExploravel").value = '';
					document.getElementById('iframeEssencia').src='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ManejoFlorestal/Essencia.jsp?random='+noCache;
				}
			}
		});
	}

	/**
	 * REMOVE UMA ESSÊNCIA DESSE PROCESSO DE PLANO DE MANEJO FLORESTAL SUSTENTÁVEL
	 * @param fkEssencia Essência a ser removida
	 * @return void
	 */
	function removeEssencia(fkEssencia) {
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveEssenciaManejoFlorestal', '', '',
				'${param.ModId}',
				'pkEssencia_on=' + fkEssencia);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}
	


