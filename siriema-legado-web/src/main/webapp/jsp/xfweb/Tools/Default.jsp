<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#9" action="VIEW" notification="yes">
    <%
    	String type = request.getParameter("type");
    	String msg = request.getParameter("msg");
    %>
    <head>
    	<title></title>
    	<style>
    	BODY { border: 0; margin: 0; cursor: default; }
    	</style>
    	<xfweb:xfaces name="template.head"/>
    </head>
    <body text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <!-- MENU -->
    <table id=toolbar cellspacing="0">
    	<tr>
    		<td>
    			<table cellspacing="0">
    				<tr>
    					<%--<td height="25">--%>
    		  			</td>
            <td>
    		  <xfweb:xfaces name="menu.button">
    		  	<xfweb:attribute name="name" value="btnRefresh"/>
                <xfweb:attribute name="caption" value="Atualizar"/>
    			<xfweb:attribute name="description" value="Atualizar Página"/>
    			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>
    			<xfweb:attribute name="icon"  value="icon_update.svg"/>
    		  </xfweb:xfaces>
    		</td>
    				</tr>
    			</table>
    		</td>
    	</tr>
    </table>
    <!-- / MENU -->
    <!-- TÍTULO SUB MÓDULO -->
    <xfweb:xfaces name="submodule.title">
    	<xfweb:attribute name="title" value="Ferramentas de Manutenção da Aplicação"/>
    </xfweb:xfaces>
    <!-- /TÍTULO MÓDULO -->
    <!-- TABs -->
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
      <tr>
        <%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
      </tr>
      <tr>
        <%--<td width="10">&nbsp;</td>--%>
        <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            <tr>
              <%--<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">&nbsp;</td>--%>
            </tr>
    		  <%if (type!=null && msg !=null) {%>
            <tr>
              <%--<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">--%>
    				<table width="100%" border="0" cellpadding="0" cellspacing="0" bgcolor="#FFFFEC">
    					<%
    						if (type.equalsIgnoreCase("1")){
    					%>
                      <tr>
                        <td width="1%">&nbsp;</td>
                        <td width="1%"><img hspace="4" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/alert.gif"></img></td>
                        <td width="98%"> <b>Atenção: </b><font color="red"><%=msg%></font> </td>

    				  </tr>
                    	<%}else{%>
                      <tr>
                        <td width="1%">&nbsp;</td>
                        <td width="1%"><img hspace="4" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/alert_green.gif"></img></td>
                        <td width="98%"> <b>Sucesso: </b><font color="black"><%=msg%></font> </td>
    				  </tr>
    					<%}%>
                    </table>
    		  </td>
            </tr>
            <tr>
              <%--<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">&nbsp;</td>--%>
            </tr>
    				<%}%>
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
        <table style="background: white; padding-top: 10px" width="100%" border="0" cellspacing="0" cellpadding="0">
    		<tr>
    			<td width="10">&nbsp;</td>
    			<td>
    				<table class="tabbox" width="100%" border="0" align="center">
    					<tr>
    						<td>

                    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                        <tr>
                          <td align="center" nowrap><table width="100%"  border="0" cellspacing="2" cellpadding="2">
						   <xfweb:security module="#9" action="XFACESRECARREGAR">
							<tr>
                              <td onClick="location.href='ReloadxFaces.jsp'" colspan="4" class="toolBarButton" id="btnXFaces"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_modules.gif" width="20" hspace="1" vspace="1" border="0" align="absmiddle"><span class="titleSubModule">&nbsp;Recarregar xFaces</span></td>
                              <td width="77%">Esta a&ccedil;&atilde;o atualiza os componentes de interface do Framework xFWeb. </td>
                            </tr>
                            <tr>
                              <td colspan="5">
    				            <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		    					  <tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
    	  		                </table>
								    <script language="JavaScript">
					    				var btnXFaces = document.getElementById("btnXFaces"); 
										createButton(btnXFaces); 
										btnXFaces.setEnabled(true);
									</script>
								</td>
                            </tr>
							</xfweb:security>
       						<xfweb:security module="#9" action="XCONTEXTRECARREGAR">
                            <tr>
                              <td onClick="location.href='ReloadxContext.jsp'"  colspan="4" class="toolBarButton" id="btnXContext"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/SiteModule.gif" width="16" hspace="2" vspace="2" border="0" align="absmiddle"><span class="titleSubModule">&nbsp;Recarregar xContext</span></td>
                              <td>Esta a&ccedil;&atilde;o atualiza as configura&ccedil;&otilde;es de contexto do Framework xFWeb. </td>
                            </tr>
                            <tr>
                              <td colspan="5">
                                <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
    					  <tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
    				              </table>
								    <script language="JavaScript">
					    				var btnXContext = document.getElementById("btnXContext"); 
										createButton(btnXContext); 
										btnXContext.setEnabled(true);
									</script>								  
								  </td>
                            </tr>
							</xfweb:security>							
      						<xfweb:security module="#9" action="LOGVISUALIZAR">
                            <tr>
                              <td onClick="location.href='ViewLog.jsp'" colspan="4" class="toolBarButton" id="btnLog"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_newtemplate.gif" width="16" hspace="1" vspace="1" border="0" align="absmiddle"><span class="titleSubModule">&nbsp;Visualizar Log  </span></td>
    						                            <td >Esta a&ccedil;&atilde;o permite visualizar o log de atividades da aplica&ccedil;&atilde;o, que est&atilde;o identificados por DEBUG, INFO, ERROR e WARN.</td>
                            </tr>

                            <tr>
                              <td colspan="5">
                                <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
    					  <tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
    				              </table>
								    <script language="JavaScript">
					    				var btnLog = document.getElementById("btnLog"); 
										createButton(btnLog); 
										btnLog.setEnabled(true);
									</script>									  
								  </td>
                            </tr>
							</xfweb:security>
                          </table></td>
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
    <!-- / DIV TAB -->
    </body>
    </html>
</xfweb:security>
</xfweb:template>
