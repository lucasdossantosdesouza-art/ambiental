<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	//** RECUPERA PESSOA
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = new Caf(pessoa);
	request.getSession().setAttribute("caf", caf);
%>	

<xfweb:template>
	<html>
	<head>
    	<title>Confirma&ccedil;&atilde;o de Solicita&ccedil;&atilde;o do CAF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
		<xfweb:form model="Pessoa" facade="FacadeSolicitaCAF" destiny="<%="externo/CAF/Close.jsp?ModId="+request.getParameter("ModId")%>">

		<xfweb:field name="pessoa.pkPessoa" type="hidden" load="no">
			<xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/>
		</xfweb:field>
	  	
		<!-- TÍTULO SUB MÓDULO -->
		<xfweb:xfaces name="submodule.title">
			<xfweb:attribute name="title" value="Confirma&ccedil;&atilde;o de Solicita&ccedil;&atilde;o do CAF"/>
		</xfweb:xfaces>
		<!-- /TÍTULO MÓDULO -->

		<!-- PERGUNTA DE CONFIRMACAO -->
	<table width="99%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td width="10">&nbsp;</td>
		<td>
			<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
				<tr>	
					<td style="padding-left: 15px;padding-top: 12px;"><b>Confira as informa&ccedil;&otilde;es abaixo e confirme a solicita&ccedil;&atilde;o do CAF.</b></td>
				</tr>
			</table>
			<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><td height="4">&nbsp;</td></tr>
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
			</table>
		</td>
	</tr>
	</table>
	<!-- /PERGUNTA DE CONFIRMACAO -->
      	
		<!-- TABs -->
      	<table width="100%" border="0" cellspacing="0" cellpadding="0">
        	<tr>
        		<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
                                        <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
                                            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                                                <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                                                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                                    <td width="91%" align="center">Dados do CAF</td>
                                                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                                </tr>
                                            </table>
                            </td>
                        </tr>
                    </table>
                    <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                        <tr>
                            <%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
                        </tr>
                    </table>
                    <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                        <tr>
                            <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
                        </tr>
                    </table>
     			</td>
          		<td width="10">&nbsp;</td>
        	</tr>
      	</table>
      <!-- / DIV TAB -->

	<div id="tabDados_1" class="tabDataDiv">
		<%@ include file="View.jsp"%>				
	</div>

	<!-- PERGUNTA DE CONFIRMACAO -->
	<table width="99%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td width="10">&nbsp;</td>
		<td>
			<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
				<tr>	
					<td style="padding-left: 15px;padding-top: 12px;"><b>Voc&ecirc; confirma a solicita&ccedil;&atilde;o do CAF?</b></td>
				</tr>
				<tr valign="middle">
					<td style="border-bottom:1px gray solid" colspan="2" height="45" >
						<table border="0" cellspacing="0" cellpadding="0" align="center">
							<tr>
								<td>
									<table border="0" cellspacing="0" cellpadding="0" align="left">
										<tr onselectstart="return false" onClick="javascript:xFWeb.formSubmit('FacadeSolicitaCAF');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

							<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
											<td class="cursortext"  width="35" align="center"><span><nobr>Sim </nobr></span></td>

							<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
										</tr>
									</table>
									<table border="0" cellspacing="0" cellpadding="0" align="left">
										<tr onselectstart="return false" onClick="javascript:location.href='Default.jsp?ModId='+request.getQueryString('ModId');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">

							<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
											<td class="cursortext"  width="35" align="center"><span><nobr>N&atilde;o </nobr></span></td>

							<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
										</tr>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
			</table>
		</td>
	</tr>
	</table>
	<!-- /PERGUNTA DE CONFIRMACAO -->	

	</xfweb:form>
	</body>
</html>
</xfweb:template>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
