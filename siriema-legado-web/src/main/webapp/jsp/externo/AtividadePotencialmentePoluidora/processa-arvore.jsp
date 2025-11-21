<%@ page import="br.com.nexen.florestal.model.*,java.util.*,java.util.regex.*"%>
<%
	String sElementId = request.getParameter("sElementId");
	String sText = request.getParameter("sText");
	AtividadePotencialmentePoluidora atividadePotencialmentePoluidora = AtividadePotencialmentePoluidora.findByPrimaryKey(new Integer(sElementId));
	Iterator iSub =	atividadePotencialmentePoluidora.getSub();
	if (iSub != null && iSub.hasNext()){
%>
		<script>parent.selecionaItem('','')</script>
<%} else {%>
		<script>parent.selecionaItem('<%=sElementId%>','<%=sText%>')</script>
<%}%>
	<script>window.close();</script>

