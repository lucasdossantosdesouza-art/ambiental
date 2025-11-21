<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext, br.com.nexen.florestal.util.CalendarioUtil"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	
if ((pessoa.getCaf() != null && !pessoa.getStatusRegimeEspecial().equals(Pessoa.RE_APROVADO))
		&& (pessoa.getCaf() != null && !pessoa.getStatusRegimeEspecial().equals(Pessoa.RE_PENDENTE))) { %>
	<xfweb:template>
	<head>
    <title>Solicitação de Desconto TMF</title>
    <style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style>
    <xfweb:xfaces name="template.head"/>
    </head>
	<script language="JavaScript" type="text/javascript" src="js/RegimeEspecialTMF.js"></script>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <xfweb:form model="Pessoa" facade="FacadeSolicitarRegimeEspecial" destiny="externo/RegimeEspecialTMF/ConfirmarSolicitacao.jsp">
         
     <!-- MENU -->
	 <table id=toolbar cellspacing="0">
        <tr>
          <td><table cellspacing="0">
              <tr>
                <td>
					<xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Solicitar Regime Especial de TMF"/>
						<xfweb:attribute name="description" value="Solicitar Regime Especial de TMF"/>
						<xfweb:attribute name="action" value="salvar()"/>
						<xfweb:attribute name="icon" value="button_forward.gif"/>
					</xfweb:xfaces>
                </td>
              </tr>
            </table></td>
        </tr>
      </table>
      <!-- / MENU -->

      <!-- TABs -->
      <table width="100%" border="0" cellspacing="0" cellpadding="0">
        <tr>
          <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
        </tr>
        <tr>
          <td width="10">&nbsp;</td>
          <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
              <tr>
                <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="250" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                    <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                      <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                      <td width="91%" align="center">Solicitação de Regime Especial da TMF</td>
                      <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    </tr>
                  </table></td>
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
						<table style="background:#eeeeee;" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
							<tr>
							  <td colspan="2">&nbsp;&nbsp;<b>Período para pagamento:<b>&nbsp;
									<xfweb:field name="periodoRegimeEspecial" type="text">
										  <xfweb:attribute name="validationmsg" value="Informe o período de pagamento (dias)."/>
										  <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
										  <xfweb:attribute name="id" value="periodoRegimeEspecial"/>
										  <xfweb:attribute name="required" value="yes"/>										  
										  <xfweb:attribute name="maxlength" value="3"/>
										  <xfweb:attribute name="size" value="3"/>
									</xfweb:field>
							  </td>
							</tr>
							
						</table>
			

						<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
							<tr>
								<td width="10">&nbsp;</td>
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
		</div>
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
<%}else if((pessoa.getCaf() != null && pessoa.getStatusRegimeEspecial().equals(Pessoa.RE_APROVADO))
		|| (pessoa.getCaf() != null && pessoa.getStatusRegimeEspecial().equals(Pessoa.RE_PENDENTE))) { %>
	<!-- CASO A PESSOA POSSUA CAF MAS JA TENHA FEITO A SOLICITAÇÃO DE REGIME ESPECIAL-->
	<xfweb:template>
	<html>
	<head>
    	<title>Solicita&ccedil;&atilde;o de Regime Especial de TMF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<body bgcolor="#FFFFFF" text="#000000" background="" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
      	<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0">
        	<tr>
        		<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td height="10" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
                                        <td align="center" style="font-size: 9pt;"><b>Esta pessoa já consta para pagamento da TMF em Regime Especial!</b></td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td height="10" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                    </table>
     			</td>
          		<td width="10">&nbsp;</td>
        	</tr>
      	</table>
	</body>
	</html>
	</xfweb:template>
	<!--/ CASO A PESSOA POSSUA CAF MAS JA TENHA FEITO A SOLICITAÇÃO DE REGIME ESPECIAL-->



<%} else if(pessoa.getCaf() == null) { %>
	<!-- CASO A PESSOA NÃO POSSUA CAF -->
	<xfweb:template>
	<html>
	<head>
    	<title>Solicita&ccedil;&atilde;o de Regime Especial de TMF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<body bgcolor="#FFFFFF" text="#000000" background="" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
      	<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0">
        	<tr>
        		<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td height="10" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
                                        <td align="center" style="font-size: 9pt;"><b>Apenas quem possui um CAF pode solicitar o regime especial!</b></td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td height="10" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                    </table>
     			</td>
          		<td width="10">&nbsp;</td>
        	</tr>
      	</table>
	</body>
	</html>
	</xfweb:template>
	<!-- / CASO A PESSOA NÃO POSSUA CAF -->
<%}%>



