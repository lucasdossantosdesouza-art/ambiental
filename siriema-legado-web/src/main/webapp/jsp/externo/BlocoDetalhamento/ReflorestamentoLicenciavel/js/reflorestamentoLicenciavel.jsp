<%@ page contentType="text/javascript; charset=ISO-8859-1" %>
	/**
	 * Adiciona uma essência com os dados do plantio a um processo de Reflorestamento Licenciavel (LIO).
	 * @return void
	 */
	 
	function adicionaPlantio() {
		var xmlResponse = null;
		var ReflorestamentoLicenciavelPlantio_essencia = document.getElementById("ReflorestamentoLicenciavelPlantio_essencia").value;
		var areaEfetivoPlantio = document.getElementById('ReflorestamentoLicenciavelPlantio_areaEfetivoPlantio').value;
		var numeroMudaHectare = document.getElementById("ReflorestamentoLicenciavelPlantio_numeroMudaHectare").value;
		var cicloCorte = document.getElementById("ReflorestamentoLicenciavelPlantio_cicloCorte").value;
		var sistemaSilvicultural = document.getElementById("ReflorestamentoLicenciavelPlantio_sistemaSilvicultural").value;
		var clone =   document.getElementById("ReflorestamentoLicenciavelPlantio_clone").value;
		var semente = document.getElementById("ReflorestamentoLicenciavelPlantio_semente").value;

		//Valida a Essencia		
		if (ReflorestamentoLicenciavelPlantio_essencia == null || ReflorestamentoLicenciavelPlantio_essencia == '') {
			util.WindowExclamation('Favor selecionar uma Espécie');
			return false;
		}

		//Valida dados obrigatórios do plantio
		if (areaEfetivoPlantio == null || areaEfetivoPlantio == '') {
			util.WindowExclamation('Favor Informar a Área de Efetivo Plantio');
			return false;
		}
		if (numeroMudaHectare == null || numeroMudaHectare == '') {
			util.WindowExclamation('Favor Informar a Quantidade de Mudas por Hectare');
			return false;
		}
		if (cicloCorte == null || cicloCorte == '') {
			util.WindowExclamation('Favor Informar o Ciclo de Corte');
			return false;
		}
		if (sistemaSilvicultural == null || sistemaSilvicultural == '') {
			util.WindowExclamation('Favor Informar o Sistema Silvicultural');
			return false;
		}

		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaEssenciaReflorestamentoLicenciavelPlantio', '', '',
				'${param.ModId}', 'ReflorestamentoLicenciavelPlantio_essencia_on='+ ReflorestamentoLicenciavelPlantio_essencia +
								  '&ReflorestamentoLicenciavelPlantio_areaEfetivoPlantio_on=' + areaEfetivoPlantio+
								  '&ReflorestamentoLicenciavelPlantio_numeroMudaHectare_on=' + numeroMudaHectare+
								  '&ReflorestamentoLicenciavelPlantio_cicloCorte_on=' + cicloCorte+
								  '&ReflorestamentoLicenciavelPlantio_sistemaSilvicultural_on=' + sistemaSilvicultural+
								  '&ReflorestamentoLicenciavelPlantio_clone_on=' + clone+
								  '&ReflorestamentoLicenciavelPlantio_semente_on=' + semente);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					var url = '${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/ReflorestamentoLicenciavel/Plantio.jsp?random='+noCache;
					document.getElementById("ReflorestamentoLicenciavelPlantio_essencia").value = '';
					document.getElementById('ReflorestamentoLicenciavelPlantio_areaEfetivoPlantio').value = '';
					document.getElementById("ReflorestamentoLicenciavelPlantio_numeroMudaHectare").value = '';
					document.getElementById("ReflorestamentoLicenciavelPlantio_cicloCorte").value = '';
					document.getElementById("ReflorestamentoLicenciavelPlantio_sistemaSilvicultural").value = '';
					document.getElementById("ReflorestamentoLicenciavelPlantio_clone").value = '';
					document.getElementById("ReflorestamentoLicenciavelPlantio_semente").value = '';
					
					document.getElementById('iframePlantio').src=url;
				}
			}
		});
	}

	/**
	 * Remove uma essência com os dados do plantio a um processo de Reflorestamento Licenciavel (LIO)
	 * @param fkEssencia Essencia a ser removida
	 * @return void
	 */
	function removePlantio(fkEssencia) {
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveEssenciaReflorestamentoLicenciavelPlantio', '', '',
				'${param.ModId}',
				'pkEssencia_on=' + fkEssencia);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}
	

