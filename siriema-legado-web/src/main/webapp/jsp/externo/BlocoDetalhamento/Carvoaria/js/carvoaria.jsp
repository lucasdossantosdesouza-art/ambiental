<%@ page contentType="text/javascript; charset=ISO-8859-1" %>

	function adicionaBateriaForno() {
			xFWeb.openWindow(800,705,'/jsp/externo/BlocoDetalhamento/Carvoaria/NewBateria.jsp',0,window,1);
	}


	function visualizaBateria(name){
			xFWeb.openWindow(800,705,'/jsp/externo/BlocoDetalhamento/Carvoaria/ViewBateria.jsp?nome='+name,0,window,1);
	}
	
	/**
	 * REMOVE UMA BATERIA DE FORNOS DESSE PROCESSO DE CARVOARIA
	 * @param nome Bateria de Forno a ser removido
	 * @return void
	 */
	function removeBateriaForno(nome) {
		// numero randomico utilizado para evitar cache
		var randomnumber=Math.floor(Math.random()*11);
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveBateriaForno', '', '',
				'${param.ModId}',
				'nome_on=' + nome);
		facadeURL = facadeURL+"&random="+randomnumber;
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
				xFWeb.refreshPage();
			}
		});
	}	
	
	/**
	 * Adiciona um tipo de forno a um processo de carvoaria.
	 * @return void
	 */
	 
	function adicionaTipoForno() {
		// numero randomico utilizado para evitar cache
		var randomnumber=Math.floor(Math.random()*11);
		var xmlResponse = null;
		var CarvoariaTipoForno_tipoForno = document.getElementById("CarvoariaTipoForno_tipoForno").value;
		var qtdeForno = document.getElementById('CarvoariaTipoForno_qtdeForno').value;
		var areaFornos = document.getElementById("CarvoariaTipoForno_areaFornos").value;
		var producaoForno = document.getElementById("CarvoariaTipoForno_producaoForno").value;
		var qtdeFornada = document.getElementById("CarvoariaTipoForno_qtdeFornada").value;
		var capacidadeMes = document.getElementById("CarvoariaTipoForno_capacidadeMes").value;
		var capacidadeAno = document.getElementById("CarvoariaTipoForno_capacidadeAno").value;

		//Valida o tipo de forno		
		if (CarvoariaTipoForno_tipoForno == null || CarvoariaTipoForno_tipoForno == '') {
			util.WindowExclamation('Favor selecionar um tipo de forno');
			return false;
		}
		//Valida a qtde de fornos
		if (qtdeForno == null || qtdeForno == '') {
			util
					.WindowExclamation('Favor informar a quantidade de fornos');
			return false;
		}
		
		if (areaFornos == null || areaFornos == '') {
			util
					.WindowExclamation('Favor informar a área (m2) do forno para esse tipo de forno');
			return false;
		}
		if (producaoForno == null || producaoForno == '') {
			util
					.WindowExclamation('Favor informar a produção dos fornos desse tipo de forno');
			return false;
		}
		if (qtdeFornada == null || qtdeFornada == '') {
			util
					.WindowExclamation('Favor informar a quantidade de fornadas');
			return false;
		}
		if (capacidadeMes == null || capacidadeMes == '') {
			util
					.WindowExclamation('Favor informar a capacidade de produção mensal');
			return false;
		}
		if (capacidadeAno == null || capacidadeAno == '') {
			util
					.WindowExclamation('Favor informar a capacidade de produção anual');
			return false;
		}

		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaTipoForno', '${request.pageContext.contextPath}/core/components/messages/AjaxMessage.jsp', '',
				'${param.ModId}', 'CarvoariaTipoForno_tipoForno_on='+ CarvoariaTipoForno_tipoForno +
								  '&CarvoariaTipoForno_qtdeForno_on=' + qtdeForno+
								  '&CarvoariaTipoForno_areaFornos_on=' + areaFornos+
								  '&CarvoariaTipoForno_producaoForno_on=' + producaoForno+
								  '&CarvoariaTipoForno_qtdeFornada_on=' + qtdeFornada+
								  '&CarvoariaTipoForno_capacidadeMes_on=' + capacidadeMes+
								  '&CarvoariaTipoForno_capacidadeAno_on=' + capacidadeAno);
		facadeURL = facadeURL+"&random="+randomnumber;
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					var url = '${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/TipoForno.jsp?random='+noCache;
					document.getElementById("CarvoariaTipoForno_tipoForno").value = '';
					document.getElementById('CarvoariaTipoForno_qtdeForno').value = '';
					document.getElementById("CarvoariaTipoForno_areaFornos").value = '';
					document.getElementById("CarvoariaTipoForno_producaoForno").value = '';
					document.getElementById("CarvoariaTipoForno_qtdeFornada").value = '';
					document.getElementById("CarvoariaTipoForno_capacidadeMes").value = '';
					document.getElementById("CarvoariaTipoForno_capacidadeAno").value = '';
					document.getElementById('iframeTipoForno').src=url;
				}
			}
		});
	}

	/**
	 * REMOVE UM TIPO DE FORNO DESSE PROCESSO DE CARVOARIA
	 * @param fkTipoForno Tipo de Forno a ser removido
	 * @return void
	 */
	function removeTipoForno(fkTipoForno) {
		// numero randomico utilizado para evitar cache
		var randomnumber=Math.floor(Math.random()*11);
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveTipoForno', '', '',
				'${param.ModId}',
				'pkTipoForno_on=' + fkTipoForno);
		facadeURL = facadeURL+"&random="+randomnumber;
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
				xFWeb.refreshPage();
			}
		});
	}
	
	/**
	 * Adiciona um tipo de forno a um processo de carvoaria.
	 * @return void
	 */
	function adicionaFonteMateriaPrima() {
		var xmlResponse = null;
		// numero randomico utilizado para evitar cache
		var randomnumber=Math.floor(Math.random()*11);
		var CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria = document.getElementById("CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria").value;
		
		//Valida o tipo de materia prima		
		if (CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria == null || CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria == '') {
			util.WindowExclamation('Favor selecionar um tipo de materia prima');
			return false;
		}
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaFonteMateriaPrimaCarvoaria', '', '',
				'${param.ModId}', 'CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria_on='+ CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria );
		facadeURL = facadeURL+"&random="+randomnumber;
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var noCache = Math.random();
					document.getElementById('iframeFonteMateriaPrima').src=document.getElementById('iframeFonteMateriaPrima').src+'?random='+noCache;
				}
			}
		});
	}

	/**
	 * REMOVE UM TIPO DE FORNO DESSE PROCESSO DE CARVOARIA
	 * @param fkTipoForno Tipo de Forno a ser removido
	 * @return void
	 */
	function removeFonteMateriaPrima(fkFonteMateriaPrima) {
		// numero randomico utilizado para evitar cache
		var randomnumber=Math.floor(Math.random()*11);
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveFonteMateriaPrimaCarvoaria', '', '',
				'${param.ModId}',
				'pkFonteMateriaPrima_on=' + fkFonteMateriaPrima);
		facadeURL = facadeURL+"&random="+randomnumber;
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
			xFWeb.refreshPage();
			}
		});
	}

	
	
	function showOutros(selectone, outrosId) {
		if (selectone.options[selectone.selectedIndex].text == 'Outros') {
			document.getElementById(outrosId).style.display = '';
		} else {
			document.getElementById(outrosId).style.display = 'none';
		}
	}

