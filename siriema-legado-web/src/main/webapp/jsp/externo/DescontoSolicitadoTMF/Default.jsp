<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext, br.com.nexen.florestal.util.CalendarioUtil"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Integer anoAtual = null;
	String ano = null;
	String anoRef = null;
	String anoRef1 = null;
	String anoRef2 = null;
	if(request.getParameter("anoReferencia") != null){
		anoAtual = new Integer(request.getParameter("anoReferencia").toString());
		ano = anoAtual.toString();
		anoAtual = CalendarioUtil.getAnoAtual();
		anoRef = anoAtual.toString();
		anoAtual++;
		anoRef1 = anoAtual.toString();
		anoAtual++;
		anoRef2 = anoAtual.toString();
	}else{
		anoAtual = CalendarioUtil.getAnoAtual();
		ano = anoAtual.toString();
		anoRef = anoAtual.toString();
		anoAtual++;
		anoRef1 = anoAtual.toString();
		anoAtual++;
		anoRef2 = anoAtual.toString();
	}
	Caf caf = pessoa.getCaf();
	if (caf != null){
%>

<xfweb:template>

<xfweb:method name="items" method="TipoDescontoTMF.findAllHabilitados" sort="nome" pagesize="9999">
	<xfweb:filter name="fkCaf" value="<%=caf.getPkCaf()%>"/>
	<xfweb:filter name="anoReferencia" value="<%=Integer.valueOf(ano)%>"/>
</xfweb:method>
	<head>
    <title>Solicitação de Desconto TMF</title>
    
<script>
function apenasNumeros(e)
{
  navegador = /msie|MSIE/i.test(navigator.userAgent);
  if (navegador)
   var tecla = e.keyCode;
  else
   var tecla = e.which;

  if(tecla > 47 && tecla < 58) // numeros de 0 a 9
    return true;
  else
    {
      if (tecla != 8) // backspace
        return false;
      else
        return true;
    }
}
</script>
    
    
    <style>
BODY { border: 0; margin: 0; cursor: default; }
	</style>
    <xfweb:xfaces name="template.head"/>
    </head>
	<script language="JavaScript" type="text/javascript" src="js/DescontoSolicitadoTMF.js"></script>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <xfweb:form model="DescontoSolicitadoTMF" facade="FacadeSolicitaDescontoTMF" destiny="externo/DescontoSolicitadoTMF/Default.jsp">

     <!-- MENU -->
	 <table id=toolbar cellspacing="0">
        <tr>
          <td><table cellspacing="0">
              <tr>
                <td>
					<xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Concluir Solicitação de Desconto TMF"/>
						<xfweb:attribute name="description" value="Concluir Solicitação de Desconto TMF"/>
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
                <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                    <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                      <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                      <td width="91%" align="center">Solicita&ccedil;&atilde;o de Desconto TMF</td>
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
							  <td colspan="2">&nbsp;&nbsp;<b>Descontos válidos para o ano refer&ecirc;ncia de:<b>&nbsp;
									<xfweb:field name="anoReferencia" type="select-one">
										  <xfweb:attribute name="validationmsg" value="Informe o ano de referência."/>
										  <xfweb:attribute name="mask" value="SELECTED"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="id" value="anoReferencia"/>
										  <xfweb:attributes-options>
											  <xfweb:option text="<%=anoRef%>" value="<%=anoRef%>"/>          
											  <xfweb:option text="<%=anoRef1%>" value="<%=anoRef1%>"/>               
											  <xfweb:option text="<%=anoRef2%>" value="<%=anoRef2%>"/>
										  </xfweb:attributes-options>
										  <xfweb:attribute name="value" value="<%=ano%>"/>
										  <xfweb:attribute name="onchange" value="reload(this)"/>
									</xfweb:field>
							  </td>
							</tr>
							
							<tr>
								<td width="2%">&nbsp;&nbsp;&nbsp;&nbsp;<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_yes.gif" height="24" width="16"></td>
								<td colspan="5" align="left">&nbsp;&nbsp;Marque os descontos que deseja solicitar, informando o seu valor.</td>
							</tr>
						</table>
			
						<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
							<tr>
								<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
							</tr>
						</table>


						<table style="background:#eeeeee;" width="100%" border="0" cellspacing="0" cellpadding="2" align="center">
	
								<xfweb:field name="fkCaf" type="hidden">
									<xfweb:attribute name="value" value="<%=caf.getPkCaf().toString()%>"/>
								</xfweb:field>

								<xfweb:field name="total" type="hidden"> 
								  <xfweb:attribute name="id" value="total"/>
								  <xfweb:attribute name="value" value=""/>
								</xfweb:field> 

								<xfweb:method-result method="items">
									<tr>
										<td id="check" width="1%">&nbsp;
											<nobr><input mask="" type="checkbox" name="desconto_<xfweb:objectAttribute name="pkTipoDescontoTMF" />_on" 
											id="desconto_<xfweb:objectAttribute name="pkTipoDescontoTMF" />" value="<xfweb:objectAttribute name="pkTipoDescontoTMF" />" onclick="mostraDetalhes(this);" required=""></nobr>
										</td>
										<td id="nomeDesconto" width="60%">
											<input type="hidden" name="nome_<xfweb:objectAttribute name="pkTipoDescontoTMF" />_on" active="no"	id="nome_<xfweb:objectAttribute name="pkTipoDescontoTMF" />" value="<xfweb:objectAttribute name="nome" />">
											<xfweb:objectAttribute name="nome" />&nbsp(at&eacute;&nbsp;<xfweb:objectAttribute name="percentual"/>%) 
										</td>
										</td>
										<td id="nomeValor_<xfweb:objectAttribute name="pkTipoDescontoTMF"/>" width="20%" style="display:none">
											<div align="right">Valor (R$)&nbsp;</div>
										</td>
										<td id="tdValor_<xfweb:objectAttribute name="pkTipoDescontoTMF"/>" width="30%" style="display:none">
											<input type="text" onkeypress="return apenasNumeros(event)" name="valor_<xfweb:objectAttribute name="pkTipoDescontoTMF"/>_on" active="no"	id="valor_<xfweb:objectAttribute name="pkTipoDescontoTMF"/>" size="18" maxlength="18" mask="REAL" value="" onkeyup="recuperaDesconto(this.name)" ><img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio. Informe o valor do desconto.">
										</td>
										<td width="1%">&nbsp;</td>
									</tr>
								</xfweb:method-result> 

						</table>

						<!-- SEM REGISTRO -->
							<xfweb:method-no-result method="items">
							  <TABLE style="background:#eeeeee;" border=0 cellpadding=0 cellspacing=0 width=100%>
								<TR>
									<TD align="center" height="30" width="100%">
										Todos os descontos dispon&iacute;veis para este ano j&aacute; foram solicitados.
									</TD>
								</TR>
							  </table>
							</xfweb:method-no-result>			
						<!-- / SEM REGISTRO -->	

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
<%} else {%>
	<!-- CASO A PESSOA NÃO POSSUA CAF -->
	<xfweb:template>
	<html>
	<head>
    	<title>Solicita&ccedil;&atilde;o de Desconto TMF</title>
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
                                        <td align="center" style="font-size: 9pt;"><b>Apenas quem possui um CAF pode solicitar desconto!</b></td>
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



