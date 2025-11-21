<%@ page import="br.com.nexen.xfweb.util.*, br.com.nexen.florestal.model.*" %>
<%
	//** RECUPERA PESSOA
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();
%>
<script language="JavaScript">
	var undefined;

if(opener==undefined) {
		<%try {
			String caminho = "";
			if (caf != null){	
				caminho = "/jsp/externo/SituacaoIMASUL/View.jsp?ModId="+request.getParameter("ModId")+"&OId="+caf.getPkCaf();
			}
			if (pessoa.getTipo().intValue() == Pessoa.FISICA){
				out.println("top.location.replace(\"/externo.xhtml?url="+caminho+"\")");
			}else{
				out.println("top.location.replace(\"/externo.xhtml?url="+caminho+"\")");
			}
		}catch(Exception ex){
			ex.printStackTrace();
		}	
		%>
	}else{

		if(opener.location!=undefined){
		  opener.location.href="/jsp/externo/CAF/Default.jsp?ModId="+<%=request.getParameter("ModId")%>;

		}
		window.close();
	}
</script>
