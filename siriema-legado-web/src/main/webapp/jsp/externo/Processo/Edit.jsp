<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<xfweb:template>

<head>
	<title>Editar Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }
		 .divTipoEmpreendimento{
		 border-style: groove; 
		 border-width:thin; 
		 width: 100%; 
		 background-color:#E0ECF8; 
		 margin-right:2px;
		 margin-left:5px;
		 margin-top:5px;
		 margin-bottom:5px;  
		 padding-left:5px; 
		 padding-right:5px;
	 }
	 </style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Processo" facade="UpdateProcessoEtapa2" destiny="externo/Processo/EditEtapa2.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Próximo"/>
						<xfweb:attribute name="description" value="Próxima Etapa"/>			
						<xfweb:attribute name="icon" value="button_forward.gif"/>						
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
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr> 
				<td align="left" nowrap > 
					<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
						<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
							<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
							<td width="91%" align="center"> Dados do Processo </td>
							<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
						</tr>
					</table>
				</td>
			</tr> 
		</table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB -->
<div id="tabDados_1" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
							<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
								
								<xfweb:field name="pessoa.pkPessoa" type="hidden" load="no">
									<xfweb:attribute name="id" value="pessoa.pkPessoa"/>
									<xfweb:attribute name="value" value="${pessoa.pkPessoa}"/>
								</xfweb:field>
								<xfweb:field name="tipoEmpreendimento.pkTipoEmpreendimento" type="hidden" load="no">
									<xfweb:attribute name="value" value="${tipoEmpreendimento.pkTipoEmpreendimento}"/>
								</xfweb:field>
								<xfweb:field name="tipoProcesso.pkTipoProcesso" type="hidden" load="no">
									<xfweb:attribute name="value" value="${tipoProcesso.pkTipoProcesso}"/>
								</xfweb:field>
								<xfweb:field name="empreendimento.pkEmpreendimento" type="hidden" load="no">
									<xfweb:attribute name="value" value="${empreendimento.pkEmpreendimento}"/>
								</xfweb:field>
								
								<tr id="trRequerente" > 
	                          		<td width="16%" nowrap> <div align="right">Requerente:&nbsp;</div></td>
		                          	<td>&nbsp;<strong>${pessoa.nomeCompleto }</strong></td>
	                        	</tr>
                        	
								<tr> 
									<td width="16%" nowrap> <div align="right">Tipo de Empreendimento:&nbsp;</div></td>
									<td>&nbsp;<strong>${tipoEmpreendimento.nome }</strong>
									</td>
								</tr>
								
								<tr> 
									<td width="16%" nowrap> <div align="right"> Tipo Processo:&nbsp;</div></td>
									<td width="70%">&nbsp;<strong>${tipoProcesso.nome }</strong>
									</td>
								</tr>
								
								<tr nowrap>
									<td width="16%" nowrap> <div align="right"> Empreendimento:&nbsp;</div></td>
									<td>&nbsp;<strong>${empreendimento.nome }</strong>
									</td>
								</tr>

							</table>
						</td>
					</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
				
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<%@ include file="participantes.jsp"%>
</div>
	<!-- DIV TAB -->
	
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
