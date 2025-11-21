

	var ignoreEndSession=false;	
	var alertpath="../API/Dialogs/SystemDialog.asp"; 
	var popupArray=new Array;
	var haltCloseArray=new Array;
	var deletedrag=0;
	
	function BB_getElement(el){temp = el;while((temp!=null)&&(temp.tagName!="TABLE")){if(temp.tagName=="TD")el=temp;temp=temp.parentElement;}return el;}
	
	var LeftApp=""; var RightApp="";
	
	function launchApp(side, app_path, popup, width, height, resizeable, pshell)
	{ 
		try
		{
			if(pshell==1)
			{
				app_path="../shell/shell.asp?loc="+app_path;
			}
	
			var leftframe=null, rightframe=null;
			
			for (x=0;x<=parent.frames.length-1;x++)
			{
				if (parent.frames[x].name=="convea_leftframe") leftframe=parent.frames[x].name;
				if (parent.frames[x].name=="convea_rightframe") rightframe=parent.frames[x].name;				
			}
	
			if((leftframe!=null || rightframe!=null) && (popup==0))
			{
							
				var framesLen=parent.frames.length
				var openInRight=false;
				var openInLeft=false;
				app_path=app_path.toLowerCase();
	
				if ((leftframe) && (popup==0))
				{
					LeftAppName=getAppName(parent.frames[leftframe].frames["iframe"].document.location.href,true);
	
					if (LeftAppName==getAppName(app_path, true)) openInLeft=true;
					else if (LeftAppName.indexOf((getAppName(app_path, true)+"?frame=").toString())!=-1) openInLeft=true;
					else openInLeft=false;
				}
				
				if ((rightframe) && (popup==0))
				{
					RightAppName=getAppName(parent.frames[rightframe].frames["iframe"].document.location.href,true);
					
					if (RightAppName==getAppName(app_path, true)) openInRight=true;
					else if (RightAppName.indexOf((getAppName(app_path, true)+"?frame=").toString())!=-1) openInRight=true;
					else openInRight=false;
				}
	
				if((side==0) && (popup==0))
				{			
					if (leftframe=="convea_leftframe")
					{
						if (openInLeft || openInRight)
						{
							if ((openInLeft) && (parent.document.getElementById("convea_leftframe").style.visibility=="hidden")) parent.hideFrame("convea_rightframe");
							else if ((openInRight) && (parent.document.getElementById("convea_rightframe").style.visibility=="hidden")) parent.hideFrame("convea_leftframe");
							else if (ConveaAlert(alertpath,'dvuQuestion',"This application is already running.<BR>Would you like to re-load it?",300,180,'dvuYesNo',"", true)=="yes")
							{
								if (openInRight) parent.frames[rightframe].frames["iframe"].location.replace(app_path);
								else if (openInLeft) parent.frames[leftframe].frames["iframe"].location.replace(app_path);
							}
						}
						else 
						{
							if ((!openInLeft) && (parent.document.getElementById("convea_leftframe").style.visibility=="hidden")) parent.hideFrame("convea_rightframe");						
							parent.frames[leftframe].frames["iframe"].location.replace(app_path);
						}
					}		
				}
				else if (popup==0)
				{
					if (rightframe=="convea_rightframe")
					{
						if (openInRight || openInLeft)
						{
							if ((openInRight) && (parent.document.getElementById("convea_rightframe").style.visibility=="hidden")) parent.hideFrame("convea_leftframe");
							else if ((openInLeft) && (parent.document.getElementById("convea_leftframe").style.visibility=="hidden")) parent.hideFrame("convea_rightframe");
							else if (ConveaAlert(alertpath,'dvuQuestion',"This application is already running.<BR>Would you like to re-load it?",300,180,'dvuYesNo',"", true)=="yes")
							{
								if (openInRight) parent.frames[rightframe].frames["iframe"].location.replace(app_path);
								else if (openInLeft) parent.frames[leftframe].frames["iframe"].location.replace(app_path);
							}
						}
						else 
						{
							if ((!openInRight) && (parent.document.getElementById("convea_rightframe").style.visibility=="hidden")) parent.hideFrame("convea_leftframe");
							parent.frames[rightframe].frames["iframe"].location.replace(app_path);
						}
					}						
				}
			}
			else 
			{			
				if(popup==1)
				{
					LeftPosition = (screen.width) ? (screen.width-width)/2 : 0;
					TopPosition = (screen.height) ? (screen.height-height)/2 : 0;
					
					tmpLen=popupArray.length
					if (!isPopUpOpen(app_path))
					{					
						popupArray[tmpLen+1]=window.open(app_path, "", "width="+width+", height="+height+", left="+LeftPosition+", top="+TopPosition+", toolbar=0, location=0, directories=0, status=0, menuBar=0, resizable="+resizeable+"");
						popupArray[tmpLen+1].opener=this.window;							
					}
					else popupIssueReload(app_path); 
				} 
				else if(popup==2)
				{
					LeftPosition = (screen.width) ? (screen.width-width)/2 : 0;
					TopPosition = (screen.height) ? (screen.height-height)/2 : 0;
					tmpLen=popupArray.length
			
					if (!isPopUpOpen(app_path))
					{
						popupArray[tmpLen+1]=window.showModelessDialog(app_path, window, "dialogLeft:"+LeftPosition+";dialogTop:"+TopPosition+"; dialogHeight: "+height+"px; dialogWidth: "+width+"px; edge: Raised; center: Yes; help: no; resizable: "+resizeable+"; status: no;");
					}
					else popupIssueReload(app_path);
				}
			}
		} catch(er){};
	}
		
	function URLDecode( encoded )
	{
	   var plaintext = "";
	   var i = 0;
	   while (i < (encoded.length-2)) {
		   var ch = encoded.charAt(i);
		   if (ch == "+") {
			   plaintext += " ";
			   i++;
		   } else if (ch == "%" && encoded.charAt(i+1) != "%") {
			   plaintext += unescape( encoded.substr(i,3) );
			   i += 3;
			} else {
			   plaintext += ch;
			   i++;
			}
		} 
		if (i < encoded.length) {
			plaintext += encoded.substr(i,encoded.length-i);
		}
	   return unescape(plaintext);
	}		
	
	function getAppName(file, incQuery)
	{
		if (file!="") 
		{
			var tmpfile=file.toString(); endPos=tmpfile.indexOf(".asp");
			var startPos=tmpfile.lastIndexOf("/",endPos); pageName="";
		}
		
		if (endPos && startPos) 
		{
			if (!incQuery) pageName=tmpfile.substring(startPos+1, endPos+4);
			else pageName=tmpfile.substring(startPos+1, tmpfile.length);
		}
		
		return URLDecode(pageName.toLowerCase());
	}
	
	function isPopUpOpen(url)
	{
		if (url.length>0) url=url.toString();
		else return false;
		
		var foundEl=null;
		if ((popupArray) && (popupArray.length>0))
		{		
			for (x=0;x<=popupArray.length;x++)
			{
				if (popupArray[x]!=null)
				{
					if (!popupArray[x].closed)
					{
						if (getAppName(popupArray[x].document.URL)==getAppName(url)) 
						{foundEL=x; popupArray[foundEL].focus(); return true;}
					}
				}
			}
			if (!foundEl) return false;
		}		
	}
	
	function popupIssueReload(url)
	{
		if (url.length>0) url=url.toString();
		else return false;
		
		var foundEl=null;
		if ((popupArray) && (popupArray.length>0))
		{		
			for (x=0;x<=popupArray.length;x++)
			{
				if (popupArray[x]!=null)
				{
					if (!popupArray[x].closed)
					{
						if (getAppName(popupArray[x].document.URL)==getAppName(url)) 
						{foundEL=x; try { popupArray[foundEL].externalReload(url);} catch(er){} return true;}
					}
				}
			}
			if (!foundEl) return false;
		}		
	}
	
	function erase(pos)
	{
		if (pos>=0) this.splice(pos,1)
		else this.splice(0,this.length)
		return this;
	}

	Array.prototype.erase = erase;
	var IMTimer=null;  
	var init=true;
	var notLoadingChat=true;
	var objAsp;
	
	function About()
	{
		document.body.focus();
		width=456; height=340;
		win = window.showModalDialog("about.asp", window, "dialogHeight: "+height+"px; dialogWidth: "+width+"px; status: no; scroll: no; help: no;");
	}
	
	function getChat()
	{
		if (notLoadingChat && document.getElementById("txtUser").value!=null)
		{
			notLoadingChat=false;
			objAsp=new ActiveXObject("MICROSOFT.XMLHTTP"); 
			objAsp.onreadystatechange=checkIfLoaded;
			objAsp.open("POST", "retrieveMessage.asp?user="+ document.getElementById("txtUser").value, true);			
			objAsp.send();
		}
	}
	
	function checkIfLoaded()
	{
		width=250; height=218;
		IMLeftPosition = (screen.width) ? (screen.width-width)/2: 0;
		IMTopPosition = (screen.height) ? (screen.height-height)/2: 0;
	
		if (objAsp.readystate == 4)
		{			
			notLoadingChat=true;
			if (objAsp.responseXML.xml != "")
			{
				var newChatXML=objAsp.responseXML;
				var lineXML=newChatXML.documentElement.selectNodes("line");
				for (var i=0;i<lineXML.length;i++)
				{
					lineNodes=lineXML(i);
					chatText=lineNodes.selectSingleNode("text");
					chatFrom=lineNodes.selectSingleNode("from");
					//chatuserid=lineNodes.selectSingleNode("userid");

					var DlgParam = new Array
						DlgParam[0]=chatText.text
						DlgParam[1]=window;
						DlgParam[2]=IMTopPosition;

					switch (chatFrom.text)
					{
						default:
						{
							aPos=popupArray.length
							popupArray[aPos]=window.open("../IM/DisplayIM.asp?userid="+ chatFrom.text,"", " width=250px, height=246px, left="+IMLeftPosition+", top="+IMTopPosition+", toolbar=0, location=0, directories=0, status=0, menuBar=0, resizable=0");
							popupArray[aPos].opener=DlgParam;
							popupArray[aPos].focus();
						}break;
					}
				}
			}
		}
	}
	
	function dispIMsend(LoginName, UserRef, DisplayName)
	{
		width=275; height=198;
		LeftPosition = (screen.width) ? (screen.width-width)/2: 0;
		TopPosition = (screen.height) ? (screen.height-height)/2: 0;
		popupArray[popupArray.length]=window.showModelessDialog('../IM/sendmessage.asp?login='+ LoginName +'&userref='+ UserRef +'&dispname='+ DisplayName, window, 'dialogLeft:'+ LeftPosition +';dialogTop:'+ TopPosition +'; dialogHeight: '+ height +'px; dialogWidth:'+ width +'px; edge: Raised; center: Yes; help: no; resizable: no; status: no;');
	}
	
	function scanForIM(bStatus)
	{
		var messageinterval = 10000 
		if (!bStatus|| bStatus==null) 
		{
			window.clearInterval(IMTimer);
		}
		else 
		{
			IMTimer=window.setInterval(getChat, messageinterval); 
			getChat();
		}
	}
	
	var aReminders=new Array();
	var remTimer=null;
	var remCount=0;	

	function checkReminders()
	{
		var csvEvents=""; remCount++;
		for (i=0;i<aReminders.length;i++)
		{
			if (aReminders[i].intMins==remCount) csvEvents+=aReminders[i].intEvent+",";
		}
		if (csvEvents.length>1)  launchReminder(csvEvents.substring(0,csvEvents.length-1));
		if (remCount==240) updateRems();
	}	

	function updateRems() {if (document.frames["reminderframe"]) document.frames["reminderframe"].location.replace("../Calendar/Reminders/ActionLoadReminders.asp"); return true;}

	var remWin=null;
	function launchReminder(id)
	{
		window.clearInterval(remTimer);
		w=465; h=325;
		lPos=(screen.width) ? (screen.width-w)/2 : 0;
		tPos=(screen.height) ? (screen.height-h)/2 : 0;			
		remWin=window.showModelessDialog("../Calendar/Reminders/Reminder.asp?id="+id,window,"dialogLeft:"+lPos+";dialogTop:"+tPos+"; dialogHeight: "+h+"px; dialogWidth: "+w+"px; edge: Raised; center: Yes; help: no; resizable: no; status: no;");
	}

	function startDrag(ModuleID)
	{
		var dragData = window.event.dataTransfer;
		dragData.setData('Text', ModuleID);
		dragData.effectAllowed = 'linkMove';
		dragData.dropEffect = 'move';
		deletedrag=1; 
	}
	
	function endDrag() 
	{		
		if(deletedrag==1)
		{
			msg="Are you sure you want to delete this shortcut?<br>This will not remove the application from Convea"
			if (ConveaAlert(alertpath, 'dvuQuestion', msg,380,180,'dvuYesNo',"",true)=="yes")
			{
				var el=document.getElementById("shortcuts");		
				while(el.childNodes.length!=0)
				{
					var child=el.childNodes(0);	el.removeChild(child);
				}
				document.getElementById("code_frame").src="shortcuts/deleteshortcut.asp?txtID="+window.event.dataTransfer.getData('Text');
				window.event.dataTransfer.clearData();
			}
		}
	}
	
	function enterDrag()
	{
		var ev=BB_getElement(event.srcElement);
		child=ev.getElementsByTagName("IMG")
		if(child(1).src!="../Images/shortcutcaret.gif") child(1).src="../Images/shortcutcaret.gif";
		window.event.returnValue = false;	
	}
	
	function exitDrag()
	{
		var ev=BB_getElement(event.srcElement);
		child=ev.getElementsByTagName("IMG");
		if(child(1).src!="../Images/shortcutcaretoff.gif") child(1).src="../Images/shortcutcaretoff.gif";
		
		var ev=document.getElementById("shortcutheader");
		child=ev.getElementsByTagName("IMG");
		if(child(1).src!="../Images/shortcutcaretoff.gif") child(1).src="../Images/shortcutcaretoff.gif";
		
		window.event.returnValue = false;	
	}
	
	function doDrop(order) 
	{ 		
		var el=document.getElementById("shortcuts");		
		while(el.childNodes.length!=0) { var child=el.childNodes(0);	el.removeChild(child); }		
		document.getElementById("code_frame").src="shortcuts/createshortcut.asp?order="+(order+1)+"&txtID="+window.event.dataTransfer.getData('Text');
		deletedrag=0;	
	}
	
	function addShortcut(app_id, display_order, app_icon, app_path, app_title, popup, width, height, resizeable, pshell)
	{
		var el=document.getElementById("shortcuts");
		var newTD = document.createElement("td");
		var nobr = document.createElement("nobr");
		var IMG1 = document.createElement("img");
		var IMG2 = document.createElement("img");		
		newTD.setAttribute("align","center");
		newTD.setAttribute("ondrop", new Function("doDrop("+display_order+")"));
		newTD.setAttribute("ondragover", new Function("enterDrag()"));
		newTD.setAttribute("ondragleave", new Function("exitDrag()"));
		newTD.setAttribute("ondragstart", new Function("startDrag('"+app_id+"')"));
		newTD.setAttribute("ondragend", new Function("endDrag('"+app_id+"')"));
		newTD.setAttribute("onclick", new Function("launchApp(0, '"+app_path+"', "+popup+", "+width+", "+height+", "+resizeable+", "+pshell+")"));
		newTD.setAttribute("oncontextmenu", new Function("launchApp(1, '"+app_path+"', "+popup+", "+width+", "+height+", "+resizeable+", "+pshell+")"));
		newTD.setAttribute("width","23");		
		IMG1.setAttribute("className","shortcut");
		IMG1.setAttribute("src",tp+"ModIcons/"+app_icon);		
		IMG1.setAttribute("width","16");
		IMG1.setAttribute("height","16");		
		IMG1.setAttribute("border","0");		
		IMG1.setAttribute("dragOp","true");		
		IMG1.setAttribute("title", app_title);		
		IMG2.setAttribute("src","../Images/shortcutcaretoff.gif");
		IMG2.setAttribute("width","6");
		IMG2.setAttribute("height","20");		
		IMG2.setAttribute("border","0");		
		newTD.appendChild(nobr);
		newTD.appendChild(IMG1);
		newTD.appendChild(IMG2);
		el.appendChild(newTD);
	}

	function Refresh()	
	{
		ignoreEndSession=true;
		if ((remWin) && (!remWin.closed)) remWin.close();
		if ((window.popupArray) && (popupArray.length>0)) for (x=0;x<popupArray.length;x++) { if ((popupArray[x]) && (!popupArray[x].closed)) popupArray[x].close();}
		closeWins();
		window.onunload="";
		top.document.location.href = top.document.location.href;
	}

	function EndSession(signout)	
	{
		window.location.replace("../EndSession.asp");
	}

	function newmail(recipient)
	{
		document.body.focus();
		launchWin(609,460,"../email/EditMessage.asp?mode=new&recipient="+recipient,1,window);
	}

	function newtask()
	{
		document.body.focus();
		launchWin(600,382,"../calendar/createnewevent.asp?type=1",0,window);
	}

	function newevent()
	{
		document.body.focus();
		launchWin(600,404,"../calendar/createnewevent.asp?type=2",0,window);
	}

	function newcontact()
	{
		document.body.focus();
		launchWin(550,415,"../contacts/createpersonalcontact.asp",0,window);
	}