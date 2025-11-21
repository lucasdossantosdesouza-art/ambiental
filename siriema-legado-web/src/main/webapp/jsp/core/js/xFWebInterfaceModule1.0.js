	var folderBarVisible=true;
	var bPreviewPaneVisible;

	function openNavigation(){
		setupdragbar();
		btnOpenNavigation.style.visibility="hidden";	
	}

	var Hdragbar = document.getElementById("Hdragbar");
	
	var reservetop = 94+10-0;
	var reservebottom = 0;
	var reservecenter = 00;

	function setupdragbar(rePOS)
	{
		var w = document.body.clientWidth; 
		var h = document.body.clientHeight;
		var Hdragbar = document.getElementById("Hdragbar");
		
		if (rePOS == null)
		{
			if (Hdragbar.style.visibility=="visible")
			{
				
				if ((getCookie('Hdragbar') != '') && getCookie('Hdragbar') !=null) {
					Hdragbar.style.left = getCookie('Hdragbar');
				}else{
					setCookie('Hdragbar','143')
					Hdragbar.style.left = 140+3;
				}
				
				Hdragbar.style.width = 5;
				Hdragbar.style.top = reservetop;
				Hdragbar.style.height = Math.max(h-reservetop-1,0);
			}
		}
		else
		{
			if (rePOS=="h")	
			{
				if (Hdragbar.style.visibility=="visible")
				{
					Hdragbar.style.left = 140+3;
					Hdragbar.style.width = Math.max(5,0);
					Hdragbar.style.top = reservetop;
					Hdragbar.style.height = Math.max(h-reservetop-1,0);
				}
			}
		}
		
		splithandler();
	}
	function splithandler()
	{

		var w = document.body.clientWidth; 
		var h = document.body.clientHeight;
		var Hdragbar = document.getElementById("Hdragbar");
		var docheight = document.body.clientHeight-reservetop;
	
		if (folderBarVisible && Hdragbar.style.visibility=="visible") 
		{
			reserveleft=parseInt(Hdragbar.style.left)+5;
			Hdragbar.style.height=Math.max(h-reservetop-1,0);
		} else reserveleft=0;
	
		if (bPreviewPaneVisible)
		{
			var botframeheight=Math.max(docheight-(top+9),0);
	
			var frame1=document.getElementById("ContentSubModule");
				frame1.style.top = reservetop;
				frame1.style.height = Math.max((top-reservetop),0);
				frame1.style.left= reserveleft;
				frame1.style.width = Math.max(w-reserveleft,0);
		}
		else
		{
			var frame1=document.getElementById("ContentSubModule");
				
				frame1.style.top=reservetop;
				frame1.style.left=reserveleft;
				frame1.style.width=Math.max(w-reserveleft,0);
				frame1.style.height=Math.max(h-reservetop,0);
		}
		if (folderBarVisible)
		{
			var frame=document.getElementById("MenuSubModule");
				frame.style.top=reservetop;
				frame.style.width = Math.max(reserveleft-7,0);
				frame.style.height = Math.max(docheight,0);			
		}
		setCookie('Hdragbar',reserveleft);
	}

// name - name of the cookie
// value - value of the cookie
// [expires] - expiration date of the cookie (defaults to end of current session)
// [path] - path for which the cookie is valid (defaults to path of calling document)
// [domain] - domain for which the cookie is valid (defaults to domain of calling document)
// [secure] - Boolean value indicating if the cookie transmission requires a secure transmission
// * an argument defaults when it is assigned null as a placeholder
// * a null placeholder is not required for trailing omitted arguments
function setCookie(name, value, expires, path, domain, secure) {
  var curCookie = name + "=" + escape(value) +
      ((expires) ? "; expires=" + expires.toGMTString() : "") +
      ((path) ? "; path=" + path : "") +
      ((domain) ? "; domain=" + domain : "") +
      ((secure) ? "; secure" : "");
  document.cookie = curCookie;
}

// name - name of the desired cookie
// * return string containing value of specified cookie or null if cookie does not exist
function getCookie(name) {
  var dc = document.cookie;
  var prefix = name + "=";
  var begin = dc.indexOf("; " + prefix);
  if (begin == -1) {
    begin = dc.indexOf(prefix);
    if (begin != 0) return null;
  } else
    begin += 2;
  var end = document.cookie.indexOf(";", begin);
  if (end == -1)
    end = dc.length;
  return unescape(dc.substring(begin + prefix.length, end));
}

// name - name of the cookie
// [path] - path of the cookie (must be same as path used to create cookie)
// [domain] - domain of the cookie (must be same as domain used to create cookie)
// * path and domain default if assigned null or omitted if no explicit argument proceeds
function deleteCookie(name, path, domain) {
  if (getCookie(name)) {
    document.cookie = name + "=" + 
    ((path) ? "; path=" + path : "") +
    ((domain) ? "; domain=" + domain : "") +
    "; expires=Thu, 01-Jan-70 00:00:01 GMT";
  }
}

// date - any instance of the Date object
// * hand all instances of the Date object to this function for "repairs"
function fixDate(date) {
  var base = new Date(0);
  var skew = base.getTime();
  if (skew > 0)
    date.setTime(date.getTime() - skew);
}

/**
 * Esta função pesquisa pelo nome do objeto e retorna o próprio objeto.
 * @author Daniel Pires Martins
 * @since 11/06/2010
 * 
 * @param obj
 * @return Object
 */
function getObj(obj) {
	if(document.getElementById(obj)) {
		return document.getElementById(obj);
	} else if(document.getElementsByName(obj).length > 0) {
		return document.getElementsByName(obj)[0];
	} else {
		alert('Objeto [' + obj + '] não encontrado!');
	}
}