

///////////////////////////////////// EVENTOS DO STATUS /////////////////////////////////////

function changeParametro(etapa){
	if(etapa != null && etapa != ""){
		document.getElementById("iframeParametro").style.display = "none";
		document.getElementById("iframeParametro").src='EtapaUsuarioResponsavel.jsp?fkEvento='+etapa.value;
	}else{
		document.getElementById("iframeParametro").style.display = "block";
	}
}

function carregaCombo(divName,frameName){
	document.getElementById(divName).innerHTML = document.frames(frameName).document.getElementById('divCombo').innerHTML;
	document.getElementById(divName).innerHTML = document.frames(frameName).document.getElementById('divComboEtapaCentroInformacao').innerHTML;
}

///////////////////////////////////// FUNÇÕES //////////////////////////////////////