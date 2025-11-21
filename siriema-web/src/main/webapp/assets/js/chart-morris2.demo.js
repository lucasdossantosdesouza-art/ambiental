/*   
Template Name: Color Admin - Responsive Admin Dashboard Template build with Twitter Bootstrap 3.3.5
Version: 1.9.0
Author: Sean Ngu
Website: http://www.seantheme.com/color-admin-v1.9/admin/
*/

var blue		= '#348fe2',
    blueLight	= '#5da5e8',
    blueDark	= '#1993E4',
    aqua		= '#49b6d6',
    aquaLight	= '#6dc5de',
    aquaDark	= '#3a92ab',
	green		= '#00acac',
	greenLight	= '#33bdbd',
	greenDark	= '#008a8a',
	orange		= '#f59c1a',
	orangeLight	= '#f7b048',
	orangeDark	= '#c47d15',
    dark		= '#2d353c',
    grey		= '#b6c2c9',
    purple		= '#727cb6',
    purpleLight	= '#8e96c5',
    purpleDark	= '#5b6392',
    red         = '#ff5b57';
    
var handleMorrisBarChart = function () {
    Morris.Bar({
        element: 'morris-bar-chart',
        data: [
            {status: 'Em Analise', valor: 12},
            {status: 'Fora do Prazo', valor: 7},
            {status: 'Pendente', valor: 4}
        ],
        xkey: 'status',
        ykeys: ['valor'],
        labels: ['Quantidade'],
        barRatio: 0.4,
        xLabelAngle: 35,
        hideHover: 'auto',
        resize: true,
        barColors: [dark]
    }).on('click', function(i, row){
    	  console.log(i, row);
    	  location.href="tecnicos.xhtml";
    });
};

var handleGraficoGLA = function () {
    Morris.Bar({
        element: 'grafico_gla_empreendimento',
        data: [
            {status: 'Mineracao', valor: 10},
            {status: 'Turismo', valor: 2},
            {status: 'Infraestrutura', valor: 16},
            {status: 'Agropastoril', valor: 9},
            {status: 'Saneamento', valor: 9},
            {status: 'Industrial', valor: 5},
            {status: 'EIA/RIMA', valor: 18},
            {status: 'Carta Consulta', valor: 21}
        ],
        xkey: 'status',
        ykeys: ['valor'],
        labels: ['Quantidade'],
        barRatio: 0.4,
        xLabelAngle: 35,
        hideHover: 'auto',
        resize: true,
        barColors: function (row, series, type) {
        	console.log("--> "+row.label, series, type);
        	if(row.label == "Mineracao") return "#007C3D";
        	else if(row.label == "Turismo") return red;
        	else if(row.label == "Infraestrutura") return red;
        	else if(row.label == "Agropastoril") return "#FAE227";
        	else if(row.label == "Saneamento") return "#007C3D";
        	else if(row.label == "Industrial") return red;
        	else if(row.label == "EIA/RIMA") return "#007C3D";
        	else if(row.label == "Carta Consulta") return "#FAE227";
        }
    }).on('click', function(i, row){
    	  console.log(i, row);
    	  location.href="tecnicos.xhtml";
    });
};

var handleMorrisDonusChart = function() {
    Morris.Donut({
        element: 'morris-donut-chart',
        data: [
            {label: 'Em Analise', value: 25 },
            {label: 'Fora do Prazo', value: 10 },
            {label: 'Pendente', value: 15 }
        ],
        resize: true,
        colors: ['#007C3D', red, grey]
    }).on('click', function(i, row){
    	  console.log(i, row);
    	  location.href="tecnicos.xhtml";
    });
};

var handleMorrisDonusChart2 = function() {
    Morris.Donut({
        element: 'morris-donut-chart2',
        data: [
            {label: 'Em Analise', value: 10 },
            {label: 'Fora do Prazo', value: 5 }
        ],
        resize: true,
        colors: ['#007C3D',red]
    }).on('click', function(i, row){
    	  console.log(i, row);
    	  location.href="tecnicos.xhtml";
    });
};

var handleMorrisDonusChart3 = function() {
    Morris.Donut({
        element: 'morris-donut-chart3',
        data: [
            {label: 'Em Analise', value: 7 },
            {label: 'Fora do Prazo', value: 12 }
        ],
        resize: true,
        colors: ['#007C3D',red]
    }).on('click', function(i, row){
    	  console.log(i, row);
    	  location.href="tecnicos.xhtml";
    });
};


var MorrisChart = function () {
	"use strict";
    return {
        //main function
        init: function () {
            //handleMorrisLineChart();
            //handleMorrisBarChart();
            handleGraficoGLA();
            //handleMorrisAreaChart();
            //handleMorrisDonusChart();
            //handleMorrisDonusChart2();
            //handleMorrisDonusChart3();
        }
    };
}();