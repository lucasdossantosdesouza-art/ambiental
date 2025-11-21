<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#7" action="VIEW,UPDATE" notification="yes">
    <head>
    	<title>Editar Relatório
    	</title>
    	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
    	<xfweb:xfaces name="template.head"/>
    </head>
    <body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <xfweb:form model="Report" facade="facadeUpdate" destiny="core/CloseWindow.jsp">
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
        <td width="10">&nbsp;</td>
        <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
            <tr>
              <td align="left" nowrap>
                <table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                  <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                        <td width="91%" align="center">Dados do Relat&oacute;rio </td>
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
                              <xfweb:attribute name="validationmsg" value="Informe o nome do relatório."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="yes"/>
                              <xfweb:attribute name="maxlength" value="80"/>
                              <xfweb:attribute name="size" value="50"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%" nowrap> <div align="right">Arquivo (JASPER):&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="fileName" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe o arquivo do relatório."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="yes"/>
                              <xfweb:attribute name="maxlength" value="250"/>
                              <xfweb:attribute name="size" value="50"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%" nowrap> <div align="right">Template de Parametros:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="fileParameter" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe o arquivo de parametros do relatório."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="no"/>
                              <xfweb:attribute name="maxlength" value="250"/>
                              <xfweb:attribute name="size" value="50"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%" nowrap> <div align="right">Procedimento Armazenado:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="storedProcedure" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe o procedimento armazenado do relatório."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="no"/>
                              <xfweb:attribute name="maxlength" value="80"/>
                              <xfweb:attribute name="size" value="50"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%"> <div align="right">M&oacute;dulo:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="module.pkModule" type="tree-module">
                              <xfweb:attribute name="validationmsg" value="Informe o módulo padrão do relatório."/>
                              <xfweb:attribute name="size" value="40"/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="yes"/>
    						  <xfweb:attribute name="text" value="FORM.module.name"/>
                            </xfweb:field>
    					  </td>
                        </tr>
                        <tr>
                          <td width="16%"> <div align="right">Descri&ccedil;&atilde;o:&nbsp;</div></td>
                          <td>&nbsp;
    					  	<xfweb:field name="description" type="textarea">
                              <xfweb:attribute name="validationmsg" value="Informe a descrição do relatório."/>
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
