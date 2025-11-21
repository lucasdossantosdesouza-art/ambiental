<html>
<% String daemsURL = (String)session.getAttribute("DAEMSURLCTE");
  // out.print(html);	  
%>
<script>
	window.moveTo(20,20);
	window.resizeTo(800,600);
	function closeWindow(){
		window.close();
	}
</script>
<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0"">
<iframe width="100%" name="iDaems" height="100%" frameborder="0" src="<%=daemsURL%>"></iframe>
<script>
	print();
</script>
</body>
</HTML>