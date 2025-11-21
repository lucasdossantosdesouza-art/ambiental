<% String html = (String)session.getAttribute("HTML");
   out.print(html);	  
%>
<script>
	print();
	function closeWindow(){
		opener.location.replace(opener.location.href);
		window.close();
	}
</script>