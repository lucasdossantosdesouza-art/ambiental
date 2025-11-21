var folderImg = "../../core/theme/Default/Tree/";
var iIcon          = folderImg+'I.png';
var lIcon          = folderImg+'L.png';
var lMinusIcon     = folderImg+'Lminus.png';
var lPlusIcon      = folderImg+'Lplus.png';
var tIcon          = folderImg+'T.png';
var tMinusIcon     = folderImg+'Tminus.png';
var tPlusIcon      = folderImg+'Tplus.png';
var blankIcon      = folderImg+'Blank.png';

var defaultText    = 'Tree Item';
var defaultAction  = "javascript:processClick();";

var selectedObj = null;

function processClick()
{
//	frame=parent.frames["context"].document;
	switch(selectedObj.type)
	{
//		case -1: frame.location.replace("NoContext.asp");  break;										
//		case 9:  frame.location.replace("viewmodulegroup.asp?id=" + selectedObj.record); break;					
//		case 10:  frame.location.replace("viewmodule.asp?id=" + selectedObj.record); break;							
//		case 10:  parent.document.getElementById("ContentSubModule").src=selectedObj.record; break;	
		
		case 10:  
			if (selectedObj.pathURL.indexOf('?') == -1){
				parent.document.getElementById('ContentSubModule').src = selectedObj.pathURL+"?ModId="+selectedObj.record+"&title="+selectedObj.text; break;	
			}else{
				parent.document.getElementById('ContentSubModule').src = selectedObj.pathURL+"&ModId="+selectedObj.record+"&title="+selectedObj.text; break;	
			}
	}		
	document.body.focus();
}
var ConveaTreeHandler = {
	idCounter : 0,
	idPrefix  : "----MODULETREE----",
	all       : {},
	behavior  : 'classic',
	getId     : function () { return this.idPrefix + this.idCounter++; },
	toggle    : function (oItem) { this.all[oItem.id.replace('-plus','')].toggle(); },
	select    : function (oItem) { this.all[oItem.id.replace('-icon','')].select(); },
	focus     : function (oItem) { this.all[oItem.id.replace('-anchor','')].focus(); },
	blur      : function (oItem) { this.all[oItem.id.replace('-anchor','')].blur(); }
};



function setCookie(key, value) 
{
	document.cookie = key + "=" + escape(value);
}

function getCookie(key) 
{	
	if (document.cookie.length) {
		var cookies = ' ' + document.cookie;
		var start = cookies.indexOf(' ' + key + '=');
		if (start == -1) { return null; }
		var end = cookies.indexOf(";", start);
		if (end == -1) { end = cookies.length; }
		end -= start;
		var cookie = cookies.substr(start,end);
		return unescape(cookie.substr(cookie.indexOf('=') + 1, cookie.length - cookie.indexOf('=') + 1));
	}
	else { return null; }
}
