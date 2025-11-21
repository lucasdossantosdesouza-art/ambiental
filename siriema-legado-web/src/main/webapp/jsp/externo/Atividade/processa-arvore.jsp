<%@ page import="br.com.nexen.florestal.model.*,java.util.*,java.util.regex.*, org.apache.commons.lang.*"%>
<%
	String sElementId = request.getParameter("sElementId");
	String sText = request.getParameter("sText");
	Atividade atividade = null;
	if(StringUtils.isNotEmpty(sElementId)){
		atividade = Atividade.findByPrimaryKey(new Integer(sElementId));
	}
	if (atividade!=null && atividade.getAtividade() != null){ //Estava aqui atividade.getFkAtividade
		Iterator iAtividade =	atividade.getSub();
		if (iAtividade != null && iAtividade.hasNext()){
%>
		<script>parent.selecionaItem('','')</script>
<%	} else {%>
		<script>parent.selecionaItem('<%=sElementId%>','<%=sText%>')</script>
<%	}}%>
	<script>window.close();</script>