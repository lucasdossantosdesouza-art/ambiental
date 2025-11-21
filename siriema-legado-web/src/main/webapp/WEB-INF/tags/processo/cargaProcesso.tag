<%@ tag pageEncoding="UTF-8" body-content="scriptless"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ tag import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<%@ attribute name="processo" required="yes" type="br.com.nexen.florestal.model.Processo" rtexprvalue="true" %>

<c:set var="pessoa" scope="page" value="${sessionScope['FLORESTAL.PESSOA']}"/>
<c:if test="<%=jspContext.getAttribute("pessoa") instanceof PessoaFisica %>" >
	<c:if test="<%=((PessoaFisica) jspContext.getAttribute("pessoa")).isTecnico() %>" >	
		<c:if test="${pessoa.pkPessoa == processo.caminho.tecnico.pkPessoa}" >
			 <jsp:doBody /> 
		</c:if>
	</c:if>
</c:if>
