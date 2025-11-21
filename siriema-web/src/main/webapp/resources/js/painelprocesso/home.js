

var dentroprazo	= '#007c3d',
	pendente	= '#b6c2c9',
	foraprazo   = '#ff5b57',
	dark		= '#2d353c';

var tipoProcesso = {
	gla : "IMASUL/GLA",
	cat : "IMASUL/CAT",
	gabinete : "IMASUL/GABINETE",
	grf : "IMASUL/GRF",
	dilic : "IMASUL/DILIC",
	juridico : "IMASUL/JURIDICO",
	gcf : "IMASUL/GCF",
	guc : "IMASUL/GUC",
	ceca : "IMASUL/CECA"
}

var totalPorSituacao = {
	totalEmAnalise : 0,
	totalForaDoPrazo : 0
}

var carregaCargaProcessosGLA = function() {
	getCargaProcessoByTipo(tipoProcesso.gla);
};

var carregaCargaProcessosCAT = function() {
	getCargaProcessoByTipo(tipoProcesso.cat);
};

var carregaCargaProcessosGabinete = function() {
	getCargaProcessoByTipo(tipoProcesso.gabinete);
};

var carregaCargaProcessosGRF = function() {
	getCargaProcessoByTipo(tipoProcesso.grf);
};

var carregaCargaProcessosDILIC = function() {
	getCargaProcessoByTipo(tipoProcesso.dilic);
};

var carregaCargaProcessosJuridico = function() {
	getCargaProcessoByTipo(tipoProcesso.juridico);
};

var carregaCargaProcessosGCF = function() {
	getCargaProcessoByTipo(tipoProcesso.gcf);
};

var carregaCargaProcessosGUC = function() {
	getCargaProcessoByTipo(tipoProcesso.guc);
};

var carregaCargaProcessosCECA = function() {
	getCargaProcessoByTipo(tipoProcesso.ceca);
};

function getCargaProcessoByTipo(tipo) {
	$.ajax({
		type: "POST",
		url: getBaseUrlServer()+"/painel/resource/painelProcessoRS/getCargaProcessosByTipo",
		contentType: "application/json; charset=utf-8",
        dataType: "json",
        async: false,
		data: tipo,
		beforeSend: function( xhr ) {
			xhr.overrideMimeType( "text/plain; charset=UTF-8" );
		}
	})
	.done(function( msg ) {

		var erro = "";
		
		if ( msg.error.length > 0 ) {

			for ( var int = 0; int < msg.error.length; int++ ) {
				erro += "<li>" + msg.error[ int ] + "</li>";
			}

			$( ".alert-danger .call-back" ).html( erro );
			$( ".alert-danger" ).slideDown( "slow" );
		} else {
			var data = [];
			var total = 0;
			
			if(msg.listSelectItem === null) {
				data.push({label: 'Em Analise', value: 0});
				data.push({label: 'Fora do Prazo', value: 0});
				total = 0;
			} else {
				$.each(msg.listSelectItem, function( index, value ) {
					if(value.statusProcesso === "EM_ANALISE") {
						data.push({label: 'Em Analise', value: value.quantidadeProcessos});
						totalPorSituacao.totalEmAnalise += value.quantidadeProcessos; 
						total += value.quantidadeProcessos;
					}
					
				});
				
				$.each(msg.listSelectItem, function( index, value ) {
					if(value.statusProcesso === "FORA_DO_PRAZO") {
						data.push({label: 'Fora do Prazo', value: value.quantidadeProcessos});
						totalPorSituacao.totalForaDoPrazo += value.quantidadeProcessos;
						total += value.quantidadeProcessos;
					}

				});
			}

			if(tipo === tipoProcesso.gla) {
				handleChartDonut(data, "chart-donut-gla", "SIGLA_IMASUL_GLA");
				$("#chart-donut-gla-total").html(total); 
			} else if(tipo === tipoProcesso.cat) {
				handleChartDonut(data, "chart-donut-cat", "SIGLA_IMASUL_CAT");
				$("#chart-donut-cat-total").html(total); 
			} else if(tipo === tipoProcesso.gabinete) {
				handleChartDonut(data, "chart-donut-gabinete", "SIGLA_IMASUL_GABINETE");
				$("#chart-donut-gabinete-total").html(total); 
			} else if(tipo === tipoProcesso.grf) {
				handleChartDonut(data, "chart-donut-grf", "SIGLA_IMASUL_GRF");
				$("#chart-donut-grf-total").html(total); 
			} else if(tipo === tipoProcesso.dilic) {
				handleChartDonut(data, "chart-donut-dilic", "SIGLA_IMASUL_DILIC");
				$("#chart-donut-dilic-total").html(total); 
			} else if(tipo === tipoProcesso.juridico) {
				handleChartDonut(data, "chart-donut-juridico", "SIGLA_IMASUL_JURIDICO");
				$("#chart-donut-juridico-total").html(total); 
			} else if(tipo === tipoProcesso.gcf) {
				handleChartDonut(data, "chart-donut-gcf", "SIGLA_IMASUL_GCF");
				$("#chart-donut-gcf-total").html(total); 
			} else if(tipo === tipoProcesso.guc) {
				handleChartDonut(data, "chart-donut-guc", "SIGLA_IMASUL_GUC");
				$("#chart-donut-guc-total").html(total); 
			} else if(tipo === tipoProcesso.ceca) {
				handleChartDonut(data, "chart-donut-ceca", "SIGLA_IMASUL_CECA");
				$("#chart-donut-ceca-total").html(total); 
			}	
		}

	})
	.fail(function( msg ) {
		$( ".alert-danger .call-back" ).html( msg );
		$( ".alert-danger" ).slideDown( "slow" );
	});
}

function handleChartDonut(data, element, codeTipoProcesso) {
    Morris.Donut({
        element: element,
        data: data,
        resize: true,
        colors: [dentroprazo, foraprazo]
    }).on('click', function(i, row){
    	if(row.label === "Fora do Prazo" && row.value > 0) {
    		location.href="pauta.xhtml?status=FORA_DO_PRAZO&tipo="+codeTipoProcesso;
    	} else if(row.label === "Em Analise" && row.value > 0) {
    		location.href="pauta.xhtml?status=EM_ANALISE&tipo="+codeTipoProcesso;
    	}    	  
    });
}

var handleChartTotalPorArea = function () {
    Morris.Bar({
        element: 'chart-bar-totais',
        data: [
            {status: 'Em Analise', valor: totalPorSituacao.totalEmAnalise},
            {status: 'Fora do Prazo', valor: totalPorSituacao.totalForaDoPrazo}
        ],
        xkey: 'status',
        ykeys: ['valor'],
        labels: ['Quantidade'],
        barRatio: 0.4,
        xLabelAngle: 35,
        hideHover: 'auto',
        resize: true,
        barColors: [dark]
    });
    
    $("#chart-bar-total")
    	.html(
    			totalPorSituacao.totalEmAnalise
    			+totalPorSituacao.totalForaDoPrazo
    ); 
};

function getBaseUrlServer() {
    var url = location.href; //pega endereço que esta no navegador
    url = url.split("/"); //quebra o endeço de acordo com a / (barra)
    url = url[2].split(":");
    return window.location.protocol + "//" + url[0] + ":9090";
}

var PainelProcessoDefault = function () {
	"use strict";
    return {
        init: function () {
        	carregaCargaProcessosGLA();
        	carregaCargaProcessosCAT();
        	carregaCargaProcessosGabinete()
        	carregaCargaProcessosGRF();
        	carregaCargaProcessosDILIC();
        	carregaCargaProcessosJuridico();
        	carregaCargaProcessosGCF();
        	carregaCargaProcessosGUC();
        	carregaCargaProcessosCECA();
        	handleChartTotalPorArea();
        }
    };
}();