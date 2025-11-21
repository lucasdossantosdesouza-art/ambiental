<html>
<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<xfweb:template>
<head>
	<title>Novo Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU -->
<table id="toolbar" cellspacing="0">
	<tr>
		<td> 
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnFechar"/>
					  	<xfweb:attribute name="id" value="save"/>
						<xfweb:attribute name="caption" value="Fechar"/>
						<xfweb:attribute name="description" value="Fechar essa visualização"/>			
						<xfweb:attribute name="icon" value="button_close.gif"/>						
						<xfweb:attribute name="action" value="window.close();"/>						
					  </xfweb:xfaces>
		  			</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->

<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> 
	<xfweb:xfaces name="section.header">
		<xfweb:attribute name="title" value="Bateria de Fornos" />
	</xfweb:xfaces>
</td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	


<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/js/carvoaria.jsp?ModId=${ModId}"></script>

<!-- DIV TAB -->	
<div id="tabDados_1" class="tabDataDiv" style="display: block;">
   	<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
  	  <td width="10">&nbsp;</td>
		<td>
		  <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
			 <tr>
			  <td> 
				<table style="background:#eeeeee;border-left:0pt gray solid;border-right:0pt gray solid;border-bottom:0pt gray solid;" width="100%" border="0" cellspacing="0" cellpadding="2" align="center">
				<tr>
					<td width="16%" nowrap>
					<div align="right">Nome da Bateria&nbsp;</div>
					</td>
					<td>&nbsp;<strong>${sessionScope.baterias[param.nome].nome}</strong> 
					</td>
				</tr>
				

				<c:set var="random" value="<%=Math.random() %>" ></c:set>
				<tr>
					<td width="16%" nowrap>
					<div align="right">Área da Bateria (ha)&nbsp;</div>
					</td>
					<td>&nbsp;<strong><fmt:formatNumber maxFractionDigits="4" minFractionDigits="4" value="${sessionScope.baterias[param.nome].areaBateria}" /> </strong> 
					</td>
				</tr>
				
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Distância Mínima de Coleção Hídrica (km)&nbsp;</div>
					</td>
					<td>&nbsp;<strong><fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${sessionScope.baterias[param.nome].distanciaColecaoHidrica}" /></strong>
					</td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Distância Mínima de Rodovias (km)&nbsp;</div>
					</td>
					<td>&nbsp; <strong> <fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${sessionScope.baterias[param.nome].distanciaRodovia}" /></strong>
					</td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Dist.Mínima Per.Urbano ou Concentr.Hab.(km)&nbsp;</div>
					</td>
					<td>&nbsp; <strong><fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${sessionScope.baterias[param.nome].distanciaPerimetroUrbano}" /></strong>
					</td>
				</tr>

				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Destinação do Carvão&nbsp;</div>
					</td>
					<td>&nbsp; <strong>${sessionScope.baterias[param.nome].destinoCarvao}</strong></td>
				</tr>
				<c:if test="${sessionScope.baterias[param.nome].destinoCarvao == 'OUTRO' }" >
					<tr id='trOutrosDestino' style="display: none">
						<td width="16%" nowrap>
						<div align="right">Outros&nbsp;</div>
						</td>
						<td>&nbsp; <strong>${sessionScope.baterias[param.nome].outrosDestino}</strong>
						</td>
					</tr>
				</c:if>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Qtde de Mão de Obra no Adm.&nbsp;</div>
					</td>
					<td>&nbsp; <strong>${sessionScope.baterias[param.nome].maoObraAdm}</strong>
					</td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Qtde de Mão de Obra na Prod.&nbsp;</div>
					</td>
					<td>&nbsp; <strong>${sessionScope.baterias[param.nome].maoObraProducao}</strong>
					</td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Qtde de Mão de Obra em Outros Locais&nbsp;</div>
					</td>
					<td>&nbsp; <strong>${sessionScope.baterias[param.nome].maoObraOutro}</strong></td>
				</tr>
				
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Localização dos Fornos&nbsp;</div>
					</td>
					<td>&nbsp; <strong>${sessionScope.baterias[param.nome].localizacaoForno}</strong></td>
				</tr>

				<tr>
					<td colspan="6">
					<xfweb:xfaces name="section.header">
						<xfweb:attribute name="title" value="Tipos de Forno" />
					</xfweb:xfaces>
					</td>
				
				</tr>
				
					<tr>
					<td colspan="6">
				
				<iframe width="100%" id="iframeTipoForno" frameborder="0" scrolling="no"
					src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/TipoForno.jsp?random=${random}&nome=${sessionScope.baterias[param.nome].nome}"></iframe>
				
					</td>
				
				</tr>
				
				<tr>
					<td colspan="6">
					<xfweb:xfaces name="section.header">
						<xfweb:attribute name="title" value="Fontes de Materia Prima " />
					</xfweb:xfaces>
					</td>
				
				</tr>
				
				
				<tr>
					<td colspan="6">
				
				<iframe width="100%" id="iframeFonteMateriaPrima" frameborder="0" scrolling="no"
					src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/FonteMateriaPrimaCarvoaria.jsp?random=${random}&nome=${sessionScope.baterias[param.nome].nome}"></iframe>
				
					</td>
				
				</tr>

				<tr>
					<td colspan="6">
					<table class="tabshadow" width="100%" border="0" cellspacing="0"
						cellpadding="0" align="center">
						<tr>
							<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
								height="4"></td>--%>
						</tr>
					</table>
					</td>
				</tr>
				</table>
				</td>
				</tr>
	</table>
	</td>
	<td width="10">&nbsp;</td>
	</tr>
<!-- / TABs -->
	</table>

</body>
</xfweb:template>
</html>