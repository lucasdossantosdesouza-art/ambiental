<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
%>

<xfweb:template>

	<head>
    <title>Solicitação do CTE</title>
    <style>
BODY { border: 0; margin: 0; cursor: default; }
	</style>
    <xfweb:xfaces name="template.head"/>
    </head>
	<script language="JavaScript" type="text/javascript" src="js/CTE.js"></script>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <xfweb:form model="PessoaJuridica" facade="FacadeSolicitaCTE" destiny="externo/CTE/DefaultPessoaJuridica.jsp">

	<xfweb:field name="pessoa.pkPessoa" type="hidden">
		<xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/> 
	</xfweb:field>
      <!-- MENU -->
	 <table id=toolbar cellspacing="0">
        <tr>
          <td><table cellspacing="0">
              <tr>
                <td>				
					<xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Concluir Solicitação do CTE"/>
						<xfweb:attribute name="description" value="Concluir Solicitação do CTE"/>
						<xfweb:attribute name="action" value="validaReceita()"/>			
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
          <td height="6" colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
        </tr>
        <tr>
          <td width="10">&nbsp;</td>
          <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
              <tr>
                <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                    <tr onClick="xFWeb.Tab(tabAba,tabDados,1)" id="tabAba">
                      <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
                      <td width="91%" align="center">Solicitação do CTE</td>
                      <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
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
      <div id="tabDados" class="tabDataDiv">
        <table width="99%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="10">&nbsp;</td>
            <td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
                <tr>
                  <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                       	<tr> 
						  <td width="16%" nowrap> <div align="right">Receita Bruta Anual&nbsp;</div></td>
						  <td>&nbsp; 
							<xfweb:field name="receitaAnual" type="text"> 
							  <xfweb:attribute name="validationmsg" value="Informe o campo [Receita Bruta Anual]."/>
							  <xfweb:attribute name="mask" value="REAL"/>
							  <xfweb:attribute name="required" value="yes"/>
							  <xfweb:attribute name="maxlength" value="50"/>
							  <xfweb:attribute name="size" value="30"/>
							</xfweb:field>
						  </td>
						</tr>

						<tr> 
						  <td width="16%" nowrap> <div align="right">A empresa é optante do Simples Nacional?&nbsp;</div></td>
						  <td>&nbsp; 
							<xfweb:field name="simplesNacional" type="select-one"> 
							  <xfweb:attribute name="validationmsg" value="Informe o campo [Simples Nacional?]."/>
							  <xfweb:attribute name="mask" value="SELECTED"/>
							  <xfweb:attribute name="required" value="yes"/>
							  <xfweb:attributes-options>	
								<xfweb:option value="0" text="NÃO"/>
								<xfweb:option value="1" text="SIM"/>
							  </xfweb:attributes-options>
							</xfweb:field>
						  </td>
						</tr>
				
				</table>

                    </table>


					</td>
                </tr>
              </table></td>
            <td width="10">&nbsp;</td>
          </tr>
        </table>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
	<td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr>
	<td width="10">&nbsp;</td>
	<td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
		  <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
			<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
			  <tr  >
				<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td>
				<td width="91%" align="center" >Atividades</td>
				<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
			  </tr>
			</table>            </td>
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
        <table width="99%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
			<td width="10">&nbsp;</td>
			<td><table class="tabbox" width="101%" border="0" cellspacing="0" cellpadding="12" align="center">
				  <tr> 
                    <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr>
                      <td colspan="3">
                        <!-- CABEÇALHO LISTAGEM -->
                        <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
                          <tr>
                            <td width="50%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Nome da Atividade Potencialmente Poluidora"/>
                              </xfweb:xfaces> </td>
                            <td width="12%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Adicionar"/>
                              </xfweb:xfaces> </td>
                            <td width="12%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Remover"/>
                              </xfweb:xfaces> </td>
                          </tr>
                        </table>
                        <!-- / CABEÇALHO LISTAGEM -->
                      </td>
                    </tr>
                    <tr> 
                      <td width="70%">&nbsp;
					    <xfweb:field name="searchAtividadePotencialmentePoluidora" type="arvore-atividadepotencialmentepoluidora" active="no" load="no"> 
						  <xfweb:attribute name="size" value="50"/>
						  <xfweb:attribute name="required" value="no"/>
                        </xfweb:field>
						
						</td>

                      <td width="30%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="51%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addAtividadePotencialmentePoluidora();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <td><img src="../../core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                                  <td class="cursortext"  width="10" align="center"><img src="../../core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <td><img src="../../core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                                </tr>
                              </table>
                              
                            </td>
                            <td width="49%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:removeAtividadePotencialmentePoluidora();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <td><img src="../../core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                                  <td class="cursortext"  width="10" align="center"><img src="../../core/theme/Default/Icons/arrow_up.gif" width="12" height="12" style="cursor:hand"></td>
                                  <td><img src="../../core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                                </tr>
                              </table></td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr> 
                      <td colspan="2"><table  class="tblHeader" width="100%" border="0" cellspacing="1" cellpadding="2">
                          <tr>
                            <td>
								<xfweb:xfaces name="grid.header"> 
									<xfweb:attribute name="caption" value="Atividades Potencialmente Poluidoras"/>
								</xfweb:xfaces> 							

								<xfweb:field name="atividadePotencialmentePoluidora" type="select-multiple" load="no" active="no">
									<xfweb:attribute name="size" value="8"/>
									<xfweb:attribute name="mask" value="POPULATED"/>
									<xfweb:attribute name="style" value="width:770px"/>
									<xfweb:attribute name="selectall" value="yes"/>
								</xfweb:field>
							</td>
                          </tr>
                        </table>  	
						</td>
					</tr>	
					<tr>
						<td></td>
					</tr>
				</table>


		    </table>
			</td>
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
	xFWeb.Tab(tabAba,tabDados,1);
	
</script>
    <!-- / SELECIONA O PRIMEIRO TAB -->
    </body>
    </html>
</xfweb:template>
