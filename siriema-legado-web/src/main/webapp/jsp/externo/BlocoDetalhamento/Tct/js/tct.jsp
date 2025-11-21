<%@ page contentType="text/javascript; charset=ISO-8859-1" %>

	/**
	 * Adiciona um Imóvel Beneficiado (se houver) a um Processo de Título de Cotas - TCT
	 * @return void
	 */
	function adicionaTctImovelBeneficiado() {
		var xmlResponse = null;
		var TctImovelBeneficiado_imovel = document.getElementById("pkImovel").value;
		var TctImovelBeneficiado_cotas = document.getElementById("TctImovelBeneficiado_cotas").value;
		var TctImovelBeneficiado_bacia = document.getElementById("searchBacia").value;
		var TctImovelBeneficiado_microbaciaImovel = document.getElementById("TctImovelBeneficiado_microbaciaImovel").value;

		//Valida o Imovel		
		if (TctImovelBeneficiado_imovel == null || TctImovelBeneficiado_imovel == '') {
			util.WindowExclamation('Favor Adicionar o Imóvel');
			return false;
		}
		
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeAdicionaTctImovelBeneficiado', '', '',
				'${param.ModId}', 'TctImovelBeneficiado_imovel_on='+ TctImovelBeneficiado_imovel +
								  '&TctImovelBeneficiado_cotas_on=' + TctImovelBeneficiado_cotas+
								  '&TctImovelBeneficiado_bacia_on=' + TctImovelBeneficiado_bacia+
								  '&TctImovelBeneficiado_microbaciaImovel_on=' + TctImovelBeneficiado_microbaciaImovel);
		new Ajax.Request(facadeURL, {
			method : 'get',
			asynchronous : true,
			force : true,
			onSuccess : function(transport) {
				if (transport.responseJSON != null) {
					util.WindowExclamation(transport.responseJSON.content);
				} else {
					var randomnumber=Math.random();
					document.getElementById("pkImovel").value = '';
				    document.getElementById("TctImovelBeneficiado_cotas").value = '';
				    document.getElementById("TctImovelBeneficiado_microbaciaImovel").value = '';
					document.getElementById("pkBacia").value = '';
					document.getElementById("tipoIdentificacao").value = '';
					document.getElementById("numeroIdentificacao").value = '';
					document.getElementById("numeroIdentificacao1").value = '';
					document.getElementById("numeroIdentificacao2").value = '';
					document.getElementById("cpf_beneficiado").value = '';
					document.getElementById("cnpj_beneficiado").value = '';
					document.getElementById('iframeImovel').src='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Tct/Imovel.jsp?rand='+randomnumber;
				}
			}
		});
	}

	/**
	 * REMOVE UM IMÓVEL BENEFICIÁRIO DESSE PROCESSO DE TÍTULO DE COTAS - TCT
	 * @param fkImovel Imovel ser removido
	 * @return void
	 */
	function removeTctImovelBeneficiado(fkImovel) {
		var facadeURL = xFWeb.getFacadeURL(
				'FacadeRemoveTctImovelBeneficiado', '', '',
				'${param.ModId}',
				'pkImovel_on=' + fkImovel);
		new Ajax.Request(facadeURL, {
			method : 'get',
			onSuccess : function(transport) {
					var randomnumber=Math.random();
					location.href='${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Tct/Imovel.jsp?rand='+randomnumber;
			}
		});
	}
	


