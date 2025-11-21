<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#6" action="VIEW,UPDATEUSER" notification="yes">
<head>
	<title>Alterar Senha do Usuário</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="User" facade="UpdateUser" destiny="core/CloseWindow.jsp">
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
            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center">Alterar Senha do Usu&aacute;rio</td>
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
                      <td width="16%"> <div align="right">Usuário:&nbsp;</div></td>
                      <td>&nbsp;&nbsp;<b><xfweb:getField name="name"/> </b>
					  </td>
                    </tr>
                    <tr> 
                      <td width="16%"> <div align="right">Nova Senha:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="password" type="password" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a nova senha do usuário."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="25"/>
                          <xfweb:attribute name="size" value="25"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Confirme a senha:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="confirmed" type="password" active="no" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Confirme a senha do usuário."/>
                          <xfweb:attribute name="validationexpression" value="(password==confirmed)"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="25"/>
                          <xfweb:attribute name="size" value="25"/>
                        </xfweb:field> 
					  </td>
                    </tr>
<tr> 
                      <td width="16%"> <div align="right"></div></td>
                  <td>
						<table class="tabshadow" border="0" cellspacing="0" cellpadding="0" align="left">	
						<tr>
							<td nowrap>&nbsp;&nbsp;Alterar senha no pr&oacute;ximo logon: 
							  						  
							</td>
							<td>&nbsp;</td>
							<td><xfweb:field name="changePassword" type="radio"> 
								 <xfweb:attribute name="value" value="1"/>
	                        </xfweb:field> </td>
							<td>Sim</td>
							<td>&nbsp;
							  	<xfweb:field name="changePassword" type="radio"> 
								 <xfweb:attribute name="value" value="0"/>
		                        </xfweb:field> 					  
							</td>
							<td>Não</td>		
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
