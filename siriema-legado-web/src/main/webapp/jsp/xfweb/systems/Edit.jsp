<%@ page import="java.sql.*,br.com.nexen.xfweb.model.*,java.util.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#5" action="VIEW,SYSTEMUPDATE" notification="yes">

<xfweb:method name="action" method="ActionSystem.findAll" sort="action.name" pagesize="999999">
	<xfweb:filter name="system.pkSystem" value="${param.OId}" type="Integer" criteria="=="/>
</xfweb:method>

    <head>
    	<title>Editar Sistema</title>
    	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
    	<xfweb:xfaces name="template.head"/>
    </head>
		<script language="JavaScript" src="js/System.js"></script>
    <body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <xfweb:form model="System" facade="SystemUpdate" destiny="core/CloseWindow.jsp">
    <!-- MENU -->
    <table id=toolbar cellspacing="0">
    	<tr>
    		<td>
    			<table cellspacing="0">
    				<tr>
    					<td>
    					  <xfweb:xfaces name="menu.submit">
    					  	<xfweb:attribute name="name" value="btnSave"/>
    						<xfweb:attribute name="caption" value="Salvar"/>
    						<xfweb:attribute name="description" value="Salvar e Fechar"/>
    						<xfweb:attribute name="icon"  value="icon_save.svg"/>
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
        <%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
      </tr>
      <tr>
        <%--<td width="10">&nbsp;</td>--%>
        <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            <tr>
              <%--<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">--%>
                <table style="margin-left: 10px" width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                  <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                        <td width="91%" align="center">Dados do Sistema</td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                  </tr>
                </table>

                <table width="160" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                  <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2">
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center">Regras de Seguran&ccedil;a</td>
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
        <%--<td width="10">&nbsp;</td>--%>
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
                        <tr>
                          <td width="16%"> <div align="right">Nome:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="name" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe o nome do sistema."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="yes"/>
                              <xfweb:attribute name="maxlength" value="80"/>
                              <xfweb:attribute name="size" value="50"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%"> <div align="right">Código (ID):&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="code" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe o código do Sistema."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="yes"/>
                              <xfweb:attribute name="maxlength" value="50"/>
                              <xfweb:attribute name="size" value="20"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%"> <div align="right">Caminho:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="path" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe a página inicial do sistema."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="no"/>
                              <xfweb:attribute name="maxlength" value="80"/>
                              <xfweb:attribute name="size" value="50"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%"> <div align="right">Icone:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="icone" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe o icone do Sistema."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="no"/>
                              <xfweb:attribute name="maxlength" value="80"/>
                              <xfweb:attribute name="size" value="50"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%"> <div align="right">Versão:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="version" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe a versão do Sistema."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="yes"/>
                              <xfweb:attribute name="maxlength" value="5"/>
                              <xfweb:attribute name="size" value="5"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%"> <div align="right">Descri&ccedil;&atilde;o:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="description" type="textarea">
                              <xfweb:attribute name="validationmsg" value="Informe a descrição do sistema."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="no"/>
                              <xfweb:attribute name="rows" value="5"/>
                              <xfweb:attribute name="cols" value="50"/>
                            </xfweb:field>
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
    	</div>
<div id="tabDados_2" class="tabDataDiv"> 
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td> 
						
<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td> 
							
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left" >
                    <tr> 
                      <td colspan="3"> 
                        <!-- CABEÇALHO LISTAGEM -->
                        <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
                          <tr> 
                            <td width="79%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Regras de Segurança"/>
                              </xfweb:xfaces> </td>
                            <td width="11%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Adicionar"/>
                              </xfweb:xfaces> </td>
                            <td width="11%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Remover"/>
                              </xfweb:xfaces> </td>
                          </tr>
                        </table>
                        <!-- / CABEÇALHO LISTAGEM -->
                      </td>
                    </tr>
                    <tr> 
                      <td width="67%">&nbsp;
					    <xfweb:field name="actionModule" type="select-one" active="no" load="false"> 
                          <xfweb:attribute name="mask" value="SELECTED"/>
						  <xfweb:attribute name="size" value="10"/>
						  <xfweb:attribute name="style" value="width:420px"/>
                          <xfweb:attributes-model method="Action.findAll" text="nameDescription" value="pkAction"/>
                        </xfweb:field> 
						</td>

                      <td width="30%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="51%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addAction();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table>
                              
                            </td>
                            <td width="49%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:removeAction();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_up.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table></td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr> 
                      <td colspan="3"><table  class="tblHeader" width="100%" border="0" cellspacing="2" cellpadding="2">
                          <tr>
                            <td>
							  <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Regras do Módulo"/>
                              </xfweb:xfaces> 
						<xfweb:field name="actions" type="select-multiple" load="false" active="no">
							<xfweb:attribute name="size" value="5"/>
							<xfweb:attribute name="mask" value="POPULATED"/>
							<xfweb:attribute name="style" value="width:518px"/>
							<xfweb:attribute name="selectall" value="yes"/>
							<xfweb:attributes-method method="action" text="action.nameDescription" value="action.pkAction"/>
						</xfweb:field>									  							
							</td>
                          </tr>
                        </table>  </td>
                    </tr>
                  </table>		
						</td>
					</tr>	
					<tr>
						<td></td>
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
</xfweb:security>

</xfweb:template>
