<%
	tp="../../"+request.cookies("Convea")("ThemePath")
    
	Response.Expires = 60
	Response.Expiresabsolute = Now() - 1
	Response.AddHeader "pragma","no-cache"
	Response.AddHeader "cache-control","private"
	Response.CacheControl = "no-cache"

spaces="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" 
%>
<head>
	<title>Choose Icon<%=spaces%> </title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link rel=stylesheet href="<%=tp%>CSS/ConveaStyle.css" type="text/css">
<style> 
body  
{
	background : buttonface; margin: 5; margin-top: 5;
 	border-top: 1 solid buttonhighlight;
	border-left: 1 solid buttonhighlight;
	border-right: 1 solid buttonshadow;
	border-bottom: 1 solid buttonshadow;}
TD
{
	cursor: hand;
	border-top: 1px white solid;
	border-left: 1px white solid;
	border-right: 1px black solid;
	border-bottom: 1px black solid;
	font-size: 0pt;
	width: 16px;
	height: 16px;
}

IMG
{
	margin-left: 3px;
	margin-right: 3px;
	margin-top: 3px;
	margin-bottom: 3px;
}
</style>

<script language="javascript"><% response.write("tp='../"+tp+"'")%></script>
<script language="javascript">
	var ie5 = document.getElementById != null;
	var lastel=null;
	
	function doOver() 
	{
		var el = window.event.srcElement;
		if(el.tagName=="TD")
		{
			
			if(lastel!=null)
			if(lastel.tagName=="TD")
			{
				lastel.style.borderTopColor = "white";
				lastel.style.borderLeftColor = "white";
				lastel.style.borderRightColor = "black";
				lastel.style.borderBottomColor = "black";	
			}
			lastel=el;		
			
			el.style.borderTopColor = "black";
			el.style.borderLeftColor = "black";
			el.style.borderRightColor = "white";
			el.style.borderBottomColor = "white";	
		}
	}
	function doClick() {
		image = window.event.srcElement.id;
		window.returnValue=image;
		window.close();	
//		window.external.raiseEvent("imagechange", image);
	}
	window.onload = init;
	
	function init() {
	//	document.all.container.style.pixelWidth = 172;
	//	document.all.container.style.pixelHeight = 186;
		if (parent && parent.document && parent.document.title)
			fixTitle();
	}
	
	function fixTitle() {
		document.title = parent.document.title;
		document.getElementsByTagName("TITLE").item(0).setExpression("innerText", "'" + parent.document.title + "'");
	}

	function processform()
	{
		var parsed = true;
  		var invalidchars = '\\/:*?<>|"';
  		var txt = document.getElementById("text").value;
  
  		for (var i=0; i < txt.length; i++) 
		{
			var letter = txt.charAt(i).toLowerCase();
    		if (invalidchars.indexOf(letter) != -1) 			
			{
				parsed = false;
				alert('File/Folder names cannot contain any of the following characters: \\ / : * ? < > | "');
				break;
			}
  		}
 		if (txt=="__My Shared Files")
		{
			parsed=false;
			alert("The folder name you entered is reserved for use by the Convea.");
		} 
 		if (parsed)
		{
			window.returnValue=document.getElementById("text").value;
			window.close();
		}
		else
		{
			
		}
	}
	
</script>
</head>

<body bgcolor="#F7F3E7" text="#000000" leftmargin="16" topmargin="8">
<table cellspacing="0" cellpadding="0" onmouseover="doOver()" onclick="doClick()" style="width: 160;">
<tr>
<%
	
	Set fs = Server.CreateObject("Scripting.FileSystemObject")
	Set fileobject = fs.GetFolder(server.mappath("/Convea/Images/TreeIcons"))
	Set filecollection = fileobject.Files
	count=0
	For Each file in filecollection
	count=count+1
%>            <td id='<% =file.name %>' width="16" align="center"> 
                <% response.write("<img width=16 height=16 id='"& file.name &"' src='" & file.name &"'>") %>
              </td>
              <%
			  if count=6 then
			  response.write("</tr><tr>")
			  count=0
			  end if
	'response.write(file.name+"<br>")
	
  	Next
%>
</tr>
</table>
		

</body>
</html>
