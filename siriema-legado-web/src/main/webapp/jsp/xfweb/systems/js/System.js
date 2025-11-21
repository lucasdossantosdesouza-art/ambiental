///////////////////////////////////// AÇÕES DO MÓDULO /////////////////////////////////////

function addAction(){
	oActionModule = document.all['actionModule'];
	dActions = document.all['actions'];	
	for (var o=0;o<dActions.options.length;o++) {
		itemValue = dActions.options.item(o).value;
		if (oActionModule[oActionModule.selectedIndex].value==itemValue) {
			util.WindowExclamation("A regra de segurança já está definida para o módulo.");
			return false;
		}
	}
	util.addOption(dActions,oActionModule[oActionModule.selectedIndex],oActionModule[oActionModule.selectedIndex].value,false); 
}

/****** CARREGA AS REGRAS PADRÕES: INSERT, UPDATE, DELETE e VIEW ******/
function addInitAction(){
	oActionModule = document.all['actionModule'];
	dActions = document.all['actions'];	
	for (var o=0;o<oActionModule.options.length;o++) {
		itemValue = oActionModule.options.item(o).value;
		// detele - 6
		// insert - 10
		// update 19
		// view 21
		if (itemValue=="6" || itemValue=="10" || itemValue=="19" || itemValue=="21" ) {
			util.addOption(dActions,oActionModule[o],oActionModule[o].value,false); 
		}
	}
}

function delAction(){
	dActions = document.all['actions'];	
	while(dActions.selectedIndex!=-1){
		dActions[dActions.selectedIndex]=null;
	}
	return true;
}
function removeAction(){
	dFonte = document.all['actions'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'DeleteAction.jsp');
		}else{
			util.WindowExclamation("Selecione uma regra de segurança para remover.");
		}
	}else{
		util.WindowExclamation("Não existe regras de segurança associadas para remover.");
	}
}

///////////////////////////////////// FUNÇÕES //////////////////////////////////////

function Synchronize(oSource,oDestiny){
	if (oSource.length == 0) {
		return false;
	}
	pos = oSource.selectedIndex;
	obj = document.all[oDestiny];
	for (var o=0;o<oSource.options.length;o++) {
		oSource.options.item(o).selected = false;
	}
	
	oSource.options[pos].selected = true;
	
	for (i=1;i < arguments.length;i++) {
		for (var o=0;o<obj.options.length;o++) {
			obj.options.item(o).selected = false;
		}
		obj.options[pos].selected = true;
	}

}


function getFloatValue(newValor){
	if (newValor.indexOf(".")>0) {
		newValor = newValor.replace(".","");	
		newValor = newValor.replace(".","");	
		newValor = newValor.replace(".","");	
		newValor = newValor.replace(".","");	
		newValor = newValor.replace(".","");	
		newValor = newValor.replace(".","");	
		newValor = newValor.replace(".","");	
	}
	if (newValor.indexOf(",")>0) {
		newValor = util.replace(newValor,",",".");
	}
	return parseFloat(newValor);	
}

function formatCurrency( num ) {
        var isNegative = false;
        num = num.toString().replace(/\\$|\\,/g,'');
        if( isNaN( num ) ) {
          num = "0";
        }
        if ( num < 0 ) {
          num = Math.abs( num );
          isNegative = true;
        }
        cents = Math.floor( ( num * 100 + 0.5 ) % 100 );
        num = Math.floor( ( num * 100 + 0.5 ) / 100 ).toString();
        if ( cents < 10 ) {
          cents = "0" + cents;
        }
        for ( i = 0; i < Math.floor( ( num.length - ( 1 + i ) ) / 3 ); i++) {
          num = num.substring( 0 ,num.length - ( 4 * i + 3 ) ) + '.' + num.substring( num.length - ( 4 * i + 3 ) );
        }

//        var result = '$' + num + ',' + cents;
        var result = num + ',' + cents;
        if ( isNegative ) {
          result = "-" + result;
        }
        return result;
      }

