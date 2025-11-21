<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<script language="JavaScript" type="text/javascript" src="js/Etapa.js"></script>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>

<%
	//** RECUPERA PROCESSO
	Integer pkPessoaProcesso = new Integer(request.getParameter("OId"));
	PessoaProcesso pessoaProcesso = PessoaProcesso
			.findByPrimaryKey(pkPessoaProcesso);
	Processo processo = pessoaProcesso.getProcesso();
%>
<xfweb:method name="docs" method="ProcessoDocumento.findAll" sort="pkProcessoDocumento" pagesize="9999999">
	<xfweb:filter name="processo.pkProcesso" value="<%=processo.getPkProcesso()%>" type="Integer"/>
</xfweb:method>

<xfweb:template>
<html>
	<head>
    	<title>Cancelar Encaminhamento Pendente de Aceitação</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>



	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="Caminho" facade="FacadeCancelarEncaminhamento" destiny="core/CloseWindow.jsp">

		<xfweb:field name="pkProcesso" type="hidden" load="no">
			<xfweb:attribute name="value" value="<%=processo.getPkProcesso().toString()%>"/>
		</xfweb:field>

		<!-- MENU -->
		<table id="toolbar" cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.submit">
								<xfweb:attribute name="name" value="btnCancelarEncaminhamento"/>
								<xfweb:attribute name="caption" value="Confirmar"/>
								<xfweb:attribute name="description" value="Confirmar Cancelamento de Encaminhamento"/>
								<xfweb:attribute name="id" value="btnCancelarEncaminhamento"/>
								<xfweb:attribute name="icon" value="button_yes.gif"/>						
							  </xfweb:xfaces>
							</td>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnCancel"/>
								<xfweb:attribute name="caption" value="Cancelar"/>
								<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
								<xfweb:attribute name="action" value="window.close()"/>			
								<xfweb:attribute name="icon"  value="icon_close.svg"/>
							  </xfweb:xfaces>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<!-- / MENU -->
      	
		<!-- TAB -->
      	<table width="100%" border="0" cellspacing="0" cellpadding="0">
           <tr>
               <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
           </tr>
           <tr>
                <td width="10">&nbsp;</td>
                <td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                        <tr>
                            <td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
                                <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                                    <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1" >
                                        <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                        <td width="91%" align="center">Dados do Processo</td>
                                        <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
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
              		</table>
				</td>
    			<td width="10">&nbsp;</td>
  			</tr>
      	</table>

	<div id="tabDados_1" class="tabDataDiv">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td width="10">&nbsp;</td>
				<td>
				<table class="tabbox" width="100%" border="0" cellspacing="10"
					cellpadding="12" align="center">
					<tr>
						<td>
							<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
								<tr>
									<td width="16%" nowrap>
										<div align="right">N&uacute;mero Processo:&nbsp;</div>
									</td>
									<td>&nbsp; <strong>
									 <%if (processo != null && processo.getNumero() != null) {
 										out.print(processo.getNumero());
 										} else {
 											out.print("--");}%>
								 		</strong>
									</td>
								</tr>
								<tr></tr><tr></tr><tr></tr>
								<tr>
									<td width="16%" nowrap>
										<div align="right">Empreendimento:&nbsp;</div>
									</td>
									<td>&nbsp; <strong> <%
 										if (processo != null
 											&& processo.getEmpreendimento().getNome() != null) {
 											out.print(processo.getEmpreendimento().getNome());
 										} else {
 											out.print("--");
 										}%> </strong>
 									</td>
								</tr>
								<tr></tr><tr></tr><tr></tr>
								<tr>
									<td width="16%" nowrap>
										<div align="right">Tipo Empreendimento:&nbsp;</div>
									</td>
									<td>&nbsp; <strong> <%
 										if (processo != null
 											&& processo.getEmpreendimento().getTipoEmpreendimento().getNome() != null) {
 											out.print(processo.getEmpreendimento().getTipoEmpreendimento().getNome());
 										} else {
 											out.print("--");
										}%> </strong>
									</td>
								</tr>
								<tr></tr><tr></tr><tr></tr>
								<tr>
									<td width="16%" nowrap>
										<div align="right">Tipo Processo:&nbsp;</div>
									</td>
									<td>&nbsp; <strong> <%
 										if (processo != null
 											&& processo.getTipoProcesso().getNome() != null) {
											out.print(processo.getTipoProcesso().getNome());
										} else {
											out.print("--");
										}%> </strong>
									</td>
								</tr>
								<tr></tr><tr></tr><tr></tr>
								<tr>
									<td width="16%" nowrap>
										<div align="right">Etapa Atual:&nbsp;</div>
									</td>
									<td>&nbsp; <strong> <%
 										if (processo != null
 											&& processo.getCaminho() != null) {
											out.print(processo.getCaminho().getEtapa().getNome());
										} else {
											out.print("--");
										}%> </strong>
									</td>
								</tr>
								<tr></tr><tr></tr><tr></tr>
								<tr>
									<td width="16%" nowrap>
										<div align="right">Data Encaminhamento:&nbsp;</div>
									</td>
									<td>&nbsp; <strong> <%
 										if (processo != null
 											&& processo.getCaminho() != null &&  processo.getCaminho().getDataSaida()!=null) {
 											%>
 											<fmt:formatDate value="<%=processo.getCaminho().getDataSaida() %>" pattern="dd/MM/yyyy" />  
											<%
										} else {
											out.print("--");
										}%> </strong>
									</td>
								</tr>
								<tr></tr><tr></tr><tr></tr>
							</table>
						</td>
					</tr>
					<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>	
							<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
						</tr>
					</table>
					<td width="10">&nbsp;</td>
				</table>		
			</td>
		</tr>		  			
	</table>
	</div>
	<!-- / DIV TAB --> 
	</xfweb:form>
	</body>

	<!-- SELECIONA O PRIMEIRO TAB -->
	<script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
	</script>
	<!-- / SELECIONA O PRIMEIRO TAB -->

</html>
</xfweb:template>


