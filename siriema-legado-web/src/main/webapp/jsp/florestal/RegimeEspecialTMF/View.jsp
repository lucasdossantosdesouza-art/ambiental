<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
    	<title>Detalhes do Regime Especial</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
    	<xfweb:xfaces name="template.head"/>
</head>
<%
	//** RECUPERA CAF E PESSOA
	Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(new Integer(request.getParameter("OId")));
%>
<%if(pessoa.getStatusRegimeEspecial().equals(Pessoa.RE_NAO_SOLICITADO)){ %>

    <body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="window.resizeTo(380,220);">
		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
			<tr>
				<td colspan="2" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="2" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div></td>
		        <td style=" padding-right: 12px;"><b>Esta pessoa não consta com Regime Especial para pagamento da TMF<br></b></td>
			</tr>
			<tr valign="middle">
				<td style="border-top:1px gray solid" colspan="2" height="45" >
					<table border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td>
								<table border="0" cellspacing="0" cellpadding="0" align="left">
									<tr onselectstart="return false" onClick="javascript:window.close();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
										<td width="35" align="center" nowrap  class="cursortext"><span><nobr>Ok</nobr></span></td>
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
    </body>
    <%}else {%>
	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

		<!-- MENU -->
		<table id=toolbar cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnCancel"/>
								<xfweb:attribute name="caption" value="Fechar"/>
								<xfweb:attribute name="description" value="Fechar"/>			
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
                <!-- TABs -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr>
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr>
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Detalhes do Regime Especial </td>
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
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->
<div id="tabDados_1" class="tabDataDiv">

	<!-- DADOS PESSOAIS -->
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr> 
				<td width="10">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
						<tr>
							<td> 
								<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
									<tr> 
										<td width="16%" nowrap> <div align="right">Nome:&nbsp;</div></td>
										<td colspan="4">&nbsp;<strong> <%if (pessoa.getNomePessoa() != null) {
											out.print(pessoa.getNomePessoa());}%><strong>

										</td>
									</tr>
									
									<tr> 
										<td width="16%" nowrap> <div align="right"><%=pessoa.getNomeTipoIdentificacao()%>:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getNumeroIdentificacao() != null) {
											out.print(pessoa.getNumeroIdentificacao());}%><strong>
						 
										</td>
									</tr>
									
											
									
									<tr> 
										<td width="16%" nowrap> <div align="right">Cidade:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getNomeCidade() != null) {
															out.print(pessoa.getNomeCidade());}%></strong>
														 
										</td>
									</tr>
                                                                        <tr>
										<td width="16%" nowrap> <div align="right">Data Inicio Regime Especial:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getDataRegimeEspecial() != null) {
															out.print(pessoa.getDataRegimeEspecial().toLocaleString());}%></strong>

										</td>
									</tr>
                                                                        <tr>
										<td width="16%" nowrap> <div align="right">Periodo Regime Especial:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getPeriodoRegimeEspecial() != null) {
															out.print(pessoa.getPeriodoRegimeEspecial());}%></strong>

										</td>
									</tr>
                                                                        <tr>
										<td width="16%" nowrap> <div align="right">Periodo de Pagamento do Regime Especial:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getPeriodoPagamentoRegimeEspecial() != null) {
															out.print(pessoa.getPeriodoPagamentoRegimeEspecial());}%></strong>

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
				<td width="10">&nbsp;</td>
			</tr>
		</table> 
	<!-- FIM DADOS PESSOAIS-->
</div>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
	</body>
        <% } %>
        </html>
</xfweb:template>


