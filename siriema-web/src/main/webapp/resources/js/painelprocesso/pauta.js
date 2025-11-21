var situacaoSetor = "";
var dt;

function queryString(parameter) {  
	  var loc = location.search.substring(1, location.search.length);   
	  var param_value = false;   
	  var params = loc.split("&"); 
	  
	  for (i=0; i<params.length;i++) {
	      param_name = params[i].substring(0,params[i].indexOf('='));   
		  if (param_name == parameter) {                                          
		      param_value = params[i].substring(params[i].indexOf('=')+1); 
	      }
	  }
	  if (param_value) {
	      return param_value;   
	  }
	  else {
	      return false;   
	  }
}

function carregaGraficoGrupoAtividadeGLA() {
	getCargaProcessosByGrupoAtividade();
}

function getCargaProcessosByGrupoAtividade() {
	ajaxDialog.show();
	
	$.ajax({
		type: "POST",
		url: getBaseUrlServer()+"/painel/resource/painelProcessoRS/getCargaProcessosByGrupoAtividade",
		contentType: "application/json; charset=utf-8",
        dataType: "json",
        async: false,
		data: [],
		beforeSend: function( xhr ) {
			xhr.overrideMimeType( "text/plain; charset=UTF-8" );
		}
	})
	.done(function( msg ) {
		ajaxDialog.hide();
		var erro = "";
		
		if ( msg.error.length > 0 ) {

			for ( var int = 0; int < msg.error.length; int++ ) {
				erro += "<li>" + msg.error[ int ] + "</li>";
			}

			$( ".alert-danger .call-back" ).html( erro );
			$( ".alert-danger" ).slideDown( "slow" );
		} else {
			
			handleGraficoGrupoAtividade(msg.listSelectItem);
			
			ajaxDialog.hide();
		}
	})
	.fail(function( msg ) {
		$( ".alert-danger .call-back" ).html( msg );
		$( ".alert-danger" ).slideDown( "slow" );
	});
}

function handleGraficoGrupoAtividade(data) {
    Morris.Bar({
        element: 'grafico_gla_empreendimento',
        data: data,
        xkey: 'grupoAtividade',
        ykeys: ['quantidade'],
        labels: ['Quantidade'],
        barRatio: 0.4,
        xLabelAngle: 35,
        hideHover: 'auto',
        resize: true,
        barColors: function (row, series, type) {
        	var color = "green";
        	
			$.each(data, function( index, ga ) {
				if(ga.grupoAtividade === row.label) {
					color = ga.colorStatus;
				}
			});
        	
			return color;
        }
    }).on('click', function(i, row){
    	$("#painel_pauta_tecnicos").show();
    	getPautaTecnicosByStatusAndTipo("EM_ANALISE,SIGLA_IMASUL_GLA,"+row.grupoAtividade);
    });
};

function getPautaTecnicosByStatusAndTipo(typeDataPainel) {
	ajaxDialog.show();
	
	$.ajax({
		type: "POST",
		url: getBaseUrlServer()+"/painel/resource/painelProcessoRS/getPautaTecnicosBySituacao",
		contentType: "application/json; charset=utf-8",
        dataType: "json",
        async: false,
		data: typeDataPainel,
		beforeSend: function( xhr ) {
			xhr.overrideMimeType( "text/plain; charset=UTF-8" );
		}
	})
	.done(function( msg ) {
		ajaxDialog.hide();
		var erro = "";
		
		if ( msg.error.length > 0 ) {

			for ( var int = 0; int < msg.error.length; int++ ) {
				erro += "<li>" + msg.error[ int ] + "</li>";
			}

			$( ".alert-danger .call-back" ).html( erro );
			$( ".alert-danger" ).slideDown( "slow" );
		} else {
			var accordion = $("#accordionPautaTecnico");
			var dataTable = [];
			var itemDataTable = [];
			$( ".overflow-hidden" ).remove();

			$.each(msg.listSelectItem, function( index, value ) {
				
				accordion.append(
					getItemAccordion(
						value.responsavelWrapper.quantidadeProcessos, 
						value.responsavelWrapper.nome, 
						"datatable"+index,
						index
					)
				);
				
				dataTable = [];
				
				$.each(value.listProcessos, function( index, painelProcesso ) {
					itemDataTable = [];
					itemDataTable.push(painelProcesso.numeroProcesso);
					itemDataTable.push(painelProcesso.tipoProcesso);
					itemDataTable.push(moment(painelProcesso.dataFormacao).format('DD/MM/YYYY'));
					itemDataTable.push(painelProcesso.diasFormacao);
					itemDataTable.push(moment(painelProcesso.dataUltimaMovimentacao).format('DD/MM/YYYY'));
					itemDataTable.push(painelProcesso.diasNaCarga);
					itemDataTable.push(painelProcesso.diasNoSetor);
					
					console.log(painelProcesso.diasNaCarga);
					
					dataTable.push(itemDataTable);
				});
				

				handleDataTableProcessos(dataTable, "datatable"+index);
			});
			
			ajaxDialog.hide();
		}
	})
	.fail(function( msg ) {
		$( ".alert-danger .call-back" ).html( msg );
		$( ".alert-danger" ).slideDown( "slow" );
	});
}

function getItemAccordion(quantidadeProcessos, nomeResponsavel, idTable, count) {
	return '<div class="panel panel-siriema overflow-hidden">'+
		'<div class="panel-heading">'+
			'<h3 class="panel-title">'+
				'<a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordionPautaTecnico" href="#collapse'+count+'">'+
				    '<i class="fa fa-plus-circle pull-right"></i>'+
				    '<span class="badge badge-inverse">'+quantidadeProcessos+'</span> '+
					nomeResponsavel+
				'</a>'+
			'</h3>'+
		'</div>'+
		'<div id="collapse'+count+'" class="panel-collapse collapse">'+
			'<div class="panel-body">'+
				'<table id="'+idTable+'" class="table table-striped table-bordered"></table>'+
			'</div>'+
		'</div>'+
	'</div>';
}

function handleDataTableProcessos(dataTable, idTable) {
	"use strict";

    dt = $('#'+idTable).DataTable({
    	"language": {
            "lengthMenu": "Mostrar _MENU_ Registros por Pagina",
            "zeroRecords": "Não existem registros.",
            "info": "Exibindo pagina _PAGE_ de _PAGES_",
            "infoEmpty": "No records available",
            "infoFiltered": "(filtered from _MAX_ total records)",
            "search": "Buscar:",
            "paginate": {
                "first":      "Primeira",
                "last":       "Ultima",
                "next":       "Proxima",
                "previous":   "Anterior"
            }
        },
    	responsive: true,
    	"data": dataTable,
        "columns": [
            { "title": "Número" },
            { "title": "Tipo do Processo" },
            { "title": "Data Formação" },
            { "title": "Dias desde a Formação" },
            { "title": "Entrada em Pauta" },
            { "title": "Dias na Pauta" },
            { "title": "Dias no Setor" }
        ]
    });

};

function getBaseUrlServer() {
    var url = location.href; //pega endereço que esta no navegador
    url = url.split("/"); //quebra o endeço de acordo com a / (barra)
    url = url[2].split(":");
    return window.location.protocol + "//" + url[0] + ":9090";
}

var PainelProcessoPauta = function () {
	"use strict";
    return {
        init: function () {
        	var status = queryString("status");
        	var tipo = queryString("tipo")
        	
        	if(status === "EM_ANALISE" && tipo === "SIGLA_IMASUL_GLA") {
        		$("#grafico_grupo_atividade").show();
        		$("#painel_pauta_tecnicos").hide();
        		
        		carregaGraficoGrupoAtividadeGLA();
        	} else {
        		$("#grafico_grupo_atividade").hide();
        		$("#painel_pauta_tecnicos").show();
        		
        		getPautaTecnicosByStatusAndTipo(status+","+tipo);
        	}
        }
    };
}();