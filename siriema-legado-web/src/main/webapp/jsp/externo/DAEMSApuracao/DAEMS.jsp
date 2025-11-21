<html>
<% String daemsURL = (String)session.getAttribute("DAEMSURL");
  // out.print(html);	  
%>
<script>
	function closeWindow(){
		opener.location.replace(opener.location.href);
		window.close();
	}
</script>
<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onUnload="closeWindow()">
<iframe width="100%" name="iDaems" height="100%" frameborder="0" src="<%=daemsURL%>"></iframe>
<script>
	print();
</script>
</body>
</HTML>