<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	//** RECUPERA CAF E PESSOA
	Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(new Integer(request.getParameter("OId")));
%>	

<xfweb:template>
<xfweb:security type="request" action="REGIMEESPECIALTMF" notification="yes">
	<html>
	<head>
            <script language="javascript">
                function alterarPeriodo(){
                   
                    var chk = document.getElementById('chkperiodoRegimeEspecial');
                    var periodo = document.getElementById('periodoRegimeEspecial');
                    if(chk.checked){
                        periodo.disabled = false;
                        periodo.required = 'yes';
                    } else {
                        periodo.disabled = true;
                        periodo.required = 'no';
                    }
                }
            </script>
    	<title>Aprovar Regime Especial TMF</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<%if(pessoa.getStatusRegimeEspecial() != null && pessoa.getStatusRegimeEspecial().equals(Pessoa.RE_APROVADO)){ %>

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
		        <td style="padding-right: 12px;"><b>Esta pessoa já consta aprovada para pagamento da TMF em Regime Especial<br></b></td>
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
    <%}else if(pessoa.getStatusRegimeEspecial() != null && pessoa.getStatusRegimeEspecial().equals(Pessoa.RE_PENDENTE)){ %>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="Pessoa" facade="FacadeAprovarRegimeEspecial" destiny="core/CloseWindow.jsp">
		<!-- MENU -->
		<table id=toolbar cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.submit">
								<xfweb:attribute name="name" value="btnAprovar"/>
								<xfweb:attribute name="caption" value="Aprovar Regime Especial"/>
								<xfweb:attribute name="description" value="Aprovar Regime Especial"/>
								<xfweb:attribute name="icon" value="button_yes.gif"/>						
							  </xfweb:xfaces>
							</td>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnCancel"/>
								<xfweb:attribute name="caption" value="Cancelar"/>
								<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
								<xfweb:attribute name="action" value="xFWeb.closeWindow()"/>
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
                    <td width="91%" align="center"> Dados do Regime Especial </td>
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
									<tr></tr><tr></tr><tr></tr>
									<tr> 
										<td width="16%" nowrap> <div align="right"><%=pessoa.getNomeTipoIdentificacao()%>:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getNumeroIdentificacao() != null) {
											out.print(pessoa.getNumeroIdentificacao());}%><strong>
						 
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>


                                                                        <tr>
										<td width="16%" nowrap> <div align="right">Periodo de apuração:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getPeriodoRegimeEspecial() != null) {%>
                                            <xfweb:field name="periodoRegimeEspecial" type="text">
												<xfweb:attribute name="validationmsg" value="Informe o periodo de apuração da TMF em dias."/>
												<xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
												<xfweb:attribute name="required" value="no"/>
												<xfweb:attribute name="maxlength" value="3"/>
												<xfweb:attribute name="size" value="3"/>
												<xfweb:attribute name="disabled" value="yes"/>
	                                            <xfweb:attribute name="id" value="periodoRegimeEspecial"/>
                                            </xfweb:field>&nbsp;
                                            <input type="checkbox" name="chkperiodoRegimeEspecial" onclick="alterarPeriodo()">&nbsp;Alterar
                                            <%}%>
                                            <strong>

										</td>

									</tr>
                                                                                                                                                <tr>
									<td width="16%" nowrap> <div align="right">Periodo para pagamento:&nbsp;</div></td>
										<td>&nbsp;<strong> <%if (pessoa.getPeriodoRegimeEspecial() != null) {%>
                                            <xfweb:field name="periodoPagamentoRegimeEspecial" type="text">
												<xfweb:attribute name="validationmsg" value="Informe o periodo de pagamento da TMF em dias."/>
												<xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
												<xfweb:attribute name="required" value="no"/>
												<xfweb:attribute name="maxlength" value="3"/>
												<xfweb:attribute name="size" value="3"/>
												<xfweb:attribute name="disabled" value="no"/>
	                                            <xfweb:attribute name="id" value="periodoPagamentoRegimeEspecial"/>
                                            </xfweb:field>&nbsp;
                                            <%}%>
                                            </strong>
										</td>

									</tr>

									<tr></tr><tr></tr><tr></tr>
                                                                        <tr>
										<td width="16%" nowrap> <div align="right">Data de Início:&nbsp;</div></td>
										<td>&nbsp;<strong> 
                                            <xfweb:field name="dataRegimeEspecial" type="date">
											<xfweb:attribute name="validationmsg" value="Informe a data de inicio para o periodo de pagamento da TMF."/>
											<xfweb:attribute name="mask" value="DATE"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="maxlength" value="3"/>
											<xfweb:attribute name="size" value="3"/>
											<xfweb:attribute name="id" value="dataRegimeEspecial"/>
                                            </xfweb:field>
                                            </strong>
										</td>

									</tr>
									<tr></tr><tr></tr><tr></tr>
									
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
	</div>
	</xfweb:form>
	</body>

	<!-- SELECIONA O PRIMEIRO TAB -->
	<script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
	</script>
	<!-- / SELECIONA O PRIMEIRO TAB -->

	<%} else {%>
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
		        <td style=" padding-right: 12px;"><b>Esta pessoa não realizou a requisição para pagamento da TMF em Regime Especial<br></b></td>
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
        <%}%>
</html>
</xfweb:security>
</xfweb:template>


