function voltar(){
	if(document.getElementById('XFWEB_MESSAGE')!=null && document.getElementById('XFWEB_MESSAGE').value!=null &&
			document.getElementById('XFWEB_MESSAGE')!=''){
		history.go(-2);
	} else {
		history.back();
	}
}

