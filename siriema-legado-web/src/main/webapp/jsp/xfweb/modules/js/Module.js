///////////////////////////////////// FUNÇÕES //////////////////////////////////////

function selectGroups(){
	var OIds = xFWebSearch.getRecordId('group');
	document.getElementsByName('pkGroup_on')[0].value=OIds;
	xFWeb.formSubmit('GroupModuleInsert');

}

function checkFullControl(objFC){
	try {
		var objP = document.getElementsByName('permission');
		parent.clearPermission();
		if (objP.length!=undefined){
			for (var o=0;o<objP.length;o++) {
				var obj = objP[o];
				obj.checked=objFC.checked;
				if (objFC.checked) {
					if (util.containsArray(parent.arrayMultipleCheck,obj.value)==-1){
						parent.arrayMultipleCheck.push(obj.value);
					}
				}
			}
		}else{
				objP.checked=objFC.checked;
				if (objFC.checked) {
					if (util.containsArray(parent.arrayMultipleCheck,objP.value)==-1){
						parent.arrayMultipleCheck.push(objP.value);
					}
				}
		}
		parent.btnAplicar.setEnabled(true);
	} catch (ex) {}
}

var arrayMultipleCheck = new Array();
var sMultipleCheck = "";

function setStringCheck(){
	sMultipleCheck = "";
	for (i=0; i < arrayMultipleCheck.length; i++) {   
		sMultipleCheck += arrayMultipleCheck[i]+",";
	}
	sMultipleCheck = sMultipleCheck.substring(0,sMultipleCheck.length-1);
}
function addPermission(value){
	arrayMultipleCheck.push(value);
}

function clearPermission(){
	arrayMultipleCheck = new Array();
}

function checkPermission(obj){
	try {
		var value = obj.value;
		var index = util.containsArray(arrayMultipleCheck,value);
		var removed = false;
		if (obj.checked){
			if (index==-1){
				arrayMultipleCheck.push(value);
			}
		}else{
			removed = arrayMultipleCheck.splice(index, 1);
		}
		btnAplicar.setEnabled(true);
	} catch (ex) {}
}

function checkPropagar(obj){
	var objRad = document.getElementsByName('radPropagar_on');
	for (var x=0;x<objRad.length;x++) {
		objRad[x].disabled = !obj.checked;
	}
	btnAplicar.setEnabled(true);	
}

function aplicar(){
	var optPro = document.getElementById('optPropagar_on');		
		if (optPro.checked){
			var oChecked = false;
			var objRad = document.getElementsByName('radPropagar_on');
			for (var x=0;x<objRad.length;x++) {
				if (objRad[x].checked){
					oChecked = true;
					break;
				}
			}
			if (!oChecked) {
				util.WindowInformation("Selecione uma opção de propagar as permissões: filhos, pais ou ambos.");
				return false;
			}

		}


		setStringCheck();
	//	alert(sMultipleCheck);
		document.getElementsByName("fkGroup_on")[0].value = GroupId;
		document.getElementsByName("permission_on")[0].value = sMultipleCheck;
		document.getElementById('btnAplicar').innerHTML="<img align=\"absMiddle\" src=\"../../core/theme/Default/Icons/button_save.gif\">&nbsp;Aguarde ... ";
		btnAplicar.setEnabled(false);
		xFWeb.formSubmit('GroupModuleUpdate');
}


function Synchronize(oSource,oDestiny){
	if (oSource.length == 0) {
		return false;
	}
	pos = oSource.selectedIndex;
	obj = document.getElementById(oDestiny);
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

