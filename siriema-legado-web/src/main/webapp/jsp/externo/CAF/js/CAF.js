// VALIDA SE OS CAMPOS OBRIGATÓRIOS FORAM PREENCHIDOS E CHAMA O FACADE
function adicionar(){
	if (document.getElementById("fkAtividade").value != ''){
		xFWeb.formSubmit('FacadeInsertPessoaAtividade');
	}
}


//var undefined;
var styleLineActive = "lineActive"; var styleLine = "line"; 
var lineSelected = false;
var lineOld = "";

function selectLineClass(objLine,searchName,searchClass){
	try {		
		nameLine = objLine.id;
	
		if (lineOld != "") {
			document.all[lineOld].className = styleLine;
		}
		if ((lineOld == objLine) && lineSelected==false) {
			document.all[nameLine].className = styleLine;
			lineSelected = true
		} else {
			lineSelected = false
			document.all[nameLine].className = styleLineActive;
				
			if (arguments.length>=2) {
				if (searchName!=undefined && searchName!=null && document.all["XFWEB_SEARCH_"+searchName.toUpperCase()+"_SELECTED"]!=undefined) {
					var value = nameLine.substr(nameLine.indexOf("-")+1,nameLine.indexOf(",")-3);
					var classe = nameLine.substr(nameLine.indexOf(",")+1,nameLine.length);
					document.all["XFWEB_SEARCH_"+searchName.toUpperCase()+"_SELECTED"].value = value;
					document.all["XFWEB_SEARCH_"+searchClass.toUpperCase()+"_SELECTED"].value = classe;
				}
	
				lineOld = nameLine;
			}
		}
	}catch(ex){
		util.logxFWebException(ex,"Erro na função de seleção de linha");
	}
}

function abrePagina(w,h,srcURL,search, model, sizable, obj, scrollbar){
		var OId = xFWebSearch.getRecordId(search);
		var classe = xFWebSearch.getRecordId(model);
		if (OId!="") {
			if (srcURL.indexOf("?")!=-1) {
				xFWeb.openWindow(w,h,srcURL+'&OId='+OId+'&classe='+classe,sizable, obj, scrollbar);		
			}else{
				xFWeb.openWindow(w,h,srcURL+'?OId='+OId+'&classe='+classe,sizable, obj, scrollbar);						
			}
			
		}else{
			util.WindowExclamation("Selecione um Item para essa operação");
		}
	}
	
function abreDetalhes(srcURL,search){
		var OId = xFWebSearch.getRecordId(search);
		
		if (OId!="") {
			if (srcURL.indexOf("?")!=-1) {
				location.href=srcURL+'&OId='+OId;		
			}else{
				location.href=srcURL+'?OId='+OId;						
			}
			
		}else{
			util.WindowExclamation("Selecione um Item para essa operação");
		}
	}
	
	function voltar(){
		location.href="Default.jsp";		
	}
	
	function abreEditar(srcURL,search){
		var OId = xFWebSearch.getRecordId(search);
		
		if (OId!="") {
			if (srcURL.indexOf("?")!=-1) {
				location.href=srcURL+'&OId='+OId;		
			}else{
				location.href=srcURL+'?OId='+OId;						
			}
			
		}else{
			util.WindowExclamation("Selecione um Item para essa operação");
		}
	}
	