<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
<tr>
	<td colspan="4" nowrap="nowrap"><table><h3>PRADE - Projeto de Recuperação de Área Degradada</h3></table></td>
</tr>
</tr>
<c:choose>
	<c:when test="${!empty detalhe.Prade}">
	
			<tr> 
			  <td height="20" width="16%" nowrap> <div align="right">Área do Projeto (ha):&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatNumber type="number" minFractionDigits="4" maxFractionDigits="4" value="${detalhe.Prade.areaProjeto}"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Previsão de Início:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;<fmt:formatDate value="${detalhe.Prade.previsaoInicio}"  pattern="dd/MM/yyyy"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Previsão de Conclusão:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp<fmt:formatDate value="${detalhe.Prade.previsaoFim}"  pattern="dd/MM/yyyy"/></td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Cronograma da Execução:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.Prade.cronogramaExecucao}</td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Descrição da Degradação/Objetivo do Projeto:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.Prade.objetivoProjeto}</td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Descrição do Projeto:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.Prade.descricaoProjeto}</td>
			</tr>
			<tr> 
			  <td height="20" width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares:&nbsp;</div></td>
			  <td style="font-weight: bold">&nbsp;${detalhe.Prade.descricaoProjeto}</td>
			</tr>
			<tr>
				<td colspan="2">
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
				  <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
				</tr>
				</table>
				</td>
			</tr>
			<tr>
			  <td colspan="2">&nbsp;</td>
			</tr>
	</c:when>
	<c:otherwise>
		<tr> 
		  <td colspan="2">Nenhum registro encontrado!</td>
		</tr>
	</c:otherwise>
</c:choose>
</table>
