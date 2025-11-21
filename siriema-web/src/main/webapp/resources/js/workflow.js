jsPlumb.ready(function() {
	$("#loading").show();
	
	instance = jsPlumb.getInstance({
		Endpoint : ["Dot", {radius:2}],
		HoverPaintStyle : {strokeStyle:"#1e8151", lineWidth:2 },
		ConnectionOverlays : [
			[ "Arrow", {
				location:1,
				id:"arrow",
                length:14,
                foldback:0.8
			} ],
            [ "Label", { label:"", id:"label", cssClass:"aLabel" }]
		],
		Container:"statemachine-demo"
	});

	var windows = jsPlumb.getSelector(".statemachine-demo .w");

    instance.draggable(windows);

    instance.bind("click", function(c) {
    	instance.detach(c);
	});


	instance.doWhileSuspended(function() {
		var isFilterSupported = instance.isDragFilterSupported();
		if (isFilterSupported) {
			instance.makeSource(windows, {
				filter:".ep",
				anchor:"Continuous",
				connector:[ "StateMachine", { curviness:20 } ],
				connectorStyle:{ strokeStyle:"#5c96bc", lineWidth:2, outlineColor:"transparent", outlineWidth:4 },
				maxConnections:5,
				onMaxConnections:function(info, e) {
					alert("Maximum connections (" + info.maxConnections + ") reached");
				}
			});
		}
		else {
			var eps = jsPlumb.getSelector(".ep");
			for (var i = 0; i < eps.length; i++) {
				var e = eps[i], p = e.parentNode;
				instance.makeSource(e, {
					parent:p,
					anchor:"Continuous",
					connector:[ "StateMachine", { curviness:20 } ],
					connectorStyle:{ strokeStyle:"#5c96bc",lineWidth:2, outlineColor:"transparent", outlineWidth:4 },
					maxConnections:5,
					onMaxConnections:function(info, e) {
						alert("Maximum connections (" + info.maxConnections + ") reached");
					}
				});
			}
		}
	});

	instance.makeTarget(windows, {
		dropOptions:{ hoverClass:"dragHover" },
		anchor:"Continuous",
		allowLoopback:true,
		anchor:"Continuous"
	});
	
	var divs = document.getElementsByTagName("div");
	
	for (var i = 0;i < divs.length;i++){
		if (divs[i].id.match("id_") != null){
			
			idInicial = divs[i].id.replace("id_","");
			
			arrayIds = getIdsParaConectar(idInicial);
			
			if(arrayIds != null){
				 booIsArray = false;
	    		 if(arrayIds.toString().match(",") != null){
	    			 arrayIds = arrayIds.toString().split(",");
	    			 booIsArray = true;
	    		 }else{
	    			 arrayIds = arrayIds.toString();
	    		 }
	    		 
	    		 if(booIsArray){
						for(c =  0 ; c < arrayIds.length; c++){
							instance.connect({source: "id_"+idInicial, target: "id_"+arrayIds[c]});
						}
					}else if(!booIsArray){
						instance.connect({source: "id_"+idInicial, target: "id_"+arrayIds.toString()});
				}
			}
		}
	}
	
	jsPlumb.fire("jsPlumbDemoLoaded", instance);
	$("#loading").hide();

});

function getIdsParaConectar(id){
	
	try {
		
		var url = "/rest/etapa/getJsonDePksDasProximasEtapas/"+id;
		
		var client = getServiceConnection(url, "GET");
		
		client.send(null);
		
	} catch (e) {
		alert("Ocorreu um erro ao montar as ligações das etapas do fluxo: "+e.toString());
	}
	
	var array = [];
	for (elem in JSON.parse(client.responseText)) {
	   array.push(JSON.parse(client.responseText)[elem]);
	}
	
	if(array.length == null || array.length == 0){
		return null;
	}
	
	return array;
}

function getServiceConnection(url, method) {
	var client = null;
	try {
		
		client = new XMLHttpRequest(); 
		
		client.open(method, url, false);

		client.setRequestHeader("Content-Type", "text/plain");
	} catch (e) {
		throw e;
	}
	
	return client;
}

function salvarConfiguracaoDasEtapas(){
    $("#loading").show();
    
	conexoes = instance.getConnections();
	
	etapas = [];
	
	etapasProcessadas = []; 
	
	transicoes = {};
	
	t = 0;
	
	for(j = 0 ; j< conexoes.length; j++){
		
		if(!contains(etapasProcessadas, conexoes[j].sourceId)){
			
			etapasProcessadas[j] = conexoes[j].sourceId;
			
			for(i = 0 ; i < conexoes.length; i++){
				
				if(conexoes[j].sourceId == conexoes[i].sourceId){
					transicoes[t] = {proximaEtapa: getArrayConfiguracoesEtapa(conexoes[i].targetId)};
					t++;
				}
			}
			
			etapas[j] = {etapa: getArrayConfiguracoesEtapa(conexoes[j].sourceId), 
							transicoes: JSON.parse(JSON.stringify(transicoes))};
			transicoes = {};
			t = 0;
		}
	}
	
	idsEtapas = "";
	
	var divs = document.getElementsByTagName("div");
	
	for (var i = 0;i < divs.length;i++){
		if (divs[i].id.match("id_") != null){
			if(idsEtapas != ""){
				idsEtapas += ",";
			}
			idsEtapas += divs[i].id.replace("id_","");
		}
	}
	
	try {
		url = "/rest/etapa/saveConfiguracaoEtapa";
		
		client = getServiceConnection(url, "POST");
		
		client.send("etapasConfiguradas="+JSON.stringify(etapas)+"&etapaIds="+idsEtapas);
		$("#loading").hide();
	} catch (e) {
		alert("Ocorreu um erro ao salvar o fluxo configurado. Por favor entre em contato com nosso suporte e especifique o ocorrido.");
		$("#loading").hide();
	}
}

function sleep(milliseconds) {
	  var start = new Date().getTime();
	  for (var i = 0; i < 1e7; i++) {
	    if ((new Date().getTime() - start) > milliseconds){
	      break;
	    }
	  }
}

function getArrayConfiguracoesEtapa(id){
	array = {id : id.replace("id_",""), 
				posx: document.getElementById(id).style.left.replace("px", ""), 
				posy: document.getElementById(id).style.top.replace("px", "")
			};
	return array;
}

function deleteEtapa(etapaID){
	try {
		url = "/rest/etapa/deleteEtapa";
		
		client = getServiceConnection(url, "POST");
		
		client.send("etapaID="+etapaID);
	} catch (e) {
		alert(e.toString());
	}
}

function contains(array, value){
	for(i = 0 ; i< array.length; i++){
		if(array[i] == value){
			return true;
		}
	}
	
	return false;
}
