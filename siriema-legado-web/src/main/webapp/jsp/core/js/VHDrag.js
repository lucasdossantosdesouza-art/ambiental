	var objMover;
	var bolInAction;
	var intDifferenceX;
	var intDifferenceY;
	var objID;
	
	bolInAction = false;
	
    if (window.document.addEventListener) {      // Firefox, Opera and Safari
    	window.document.addEventListener ("onmousedown", 	function() {doDragDropAction("MouseDown");}, false);          // Firefox, Safari
    	window.document.addEventListener ("onmousemove", 	function() {doDragDropAction("MouseMove");}, false);       // Firefox, Safari
    	window.document.addEventListener ("onmouseup", 		function() {doDragDropAction("MouseUp");}, false);       // Firefox, Safari
    	window.document.addEventListener ("ondragstart", 	function() {if (bolInAction) return false;}, false);     // Safari, Firefox from version 3.5
    	window.document.addEventListener ("ondraggesture", 	function() {if (bolInAction) return false;}, false);   // Firefox earlier than version 3.5
    }
    else {
    	window.document.attachEvent ("onmousedown", function() {doDragDropAction("MouseDown");});
    	window.document.attachEvent ("onmousemove", function() {doDragDropAction("MouseMove");});
    	window.document.attachEvent ("onmouseup", 	function() {doDragDropAction("MouseUp");});
    	window.document.attachEvent ("ondragstart", 	function() {if (bolInAction) return false;});
    	window.document.attachEvent ("ondraggesture", function() {if (bolInAction) return false;});
    }
	
	function doDragDropAction(strAction) {
		isIE = (navigator.appName.toLowerCase() == "microsoft internet explorer");
		if (navigator.appVersion.substring(0, 1) < 4) return;
		
		switch (strAction) {
		   case "MouseDown":
				var bolCancel;
				var objElement;
				if (!(typeof window.event.srcElement == 'object')) {
					return;
				}
				
				objElement = window.event.srcElement;
				objID =  window.event.srcElement.id.toLowerCase();
				
				bolCancel = ( objElement.getAttribute("DragDropEnabled") == "" || objElement.getAttribute("DragDropEnabled") == null ); 
				
				if (bolCancel == false) {
					objElement.style.zIndex = 1;
				}
				
				while (bolCancel == false || objElement.tagName == "BODY") {
					objElement = objElement.parentElement;
					if (!(typeof objElement == 'object')) {
						return;
					}
					bolCancel = ( objElement.getAttribute("DragDropEnabled") == "" || objElement.getAttribute("DragDropEnabled") == null );
				}
				
				if (bolCancel) {
					objMover = objElement;
					bolInAction = true;
					if (objID == "hdragbar") {
						if (window.event.x > 10) {
							if (window.event.x < (document.body.clientWidth - 10)) {
								intDifferenceX = window.event.x - objMover.style.pixelLeft;
							} else { 
								intDifferenceX = (document.body.clientWidth - 10) - objMover.style.pixelLeft;				
							}
						}
					}
		
					if (objID == "vdragbar") {
						if (window.event.y > (reservetop + 10)) { 
							if (window.event.y < (document.body.clientHeight - 10)) {
								intDifferenceY = window.event.y - objMover.style.pixelTop;
							} else { 
								intDifferenceY = (document.body.clientHeight-10) - objMover.style.pixelTop;
							}
						}
					}				
				} 
				break;
		   case "MouseMove":
				if (!bolInAction) {
					return;
				}
				if (objID == "hdragbar") {
					if (window.event.x > 10) { 
						if (window.event.x < (document.body.clientWidth - 10)) {
							objMover.style.left = window.event.x - intDifferenceX;
						} else { 
							objMover.style.left = (document.body.clientWidth - 10) - intDifferenceX;
						}
					} else {
						objMover.style.left = 10;
					}
				}
	
				if (objID == "vdragbar") {	
					if (window.event.y > (reservetop + 10)) { 
						if (window.event.y < (document.body.clientHeight - 10)) {
							objMover.style.top = window.event.y - intDifferenceY;
						} else { 
							objMover.style.top = (document.body.clientHeight - 10) - intDifferenceY;
						}
					} else {
						objMover.style.top = reservetop + 10;
					}
				}					
				break;
			case "MouseUp":
				window.event.srcElement.style.zIndex = 0;
				bolInAction = false;
				objMover = null;	
		}
	}