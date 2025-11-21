<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.xfweb.model.*"%>
<xfweb:template>
<xfweb:security module="#6" action="UPDATEUSER" notification="yes">

<xfweb:method name="alternativeGroups" method="AlternativeGroup.findAll"  pagesize="99999">
		<xfweb:filter name="user" value="<%=User.findByPrimaryKey(Integer.valueOf(request.getParameter(\"OId\"))) %>" type="Integer"/>
</xfweb:method> 
<html>    
<head>
	<title>Editar Usuário</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<script language="JavaScript" src="js/user.js" charset="UTF-8"></script>
</head>
<script>
    window.addEventListener("DOMContentLoaded", function () {
        var currentUserId = new URLSearchParams(window.location.search).get("OId");
        if (currentUserId) {
            sessionStorage.setItem("redirectToAfterTreeSelect", '/jsp/xfweb/user/Edit.jsp?OId=' + currentUserId);
        }

        var moduleId = sessionStorage.getItem("selectedModuleId");
        var moduleName = sessionStorage.getItem("selectedModuleName");

        var hiddenInput = document.querySelector('input[name="module.pkModule_on"][type="hidden"]');

        var visibleInput = document.querySelector('input[name="TreeModulemodule.pkModule"]');

        if (moduleId && moduleName) {
            if (hiddenInput) {
                hiddenInput.value = moduleId;
                hiddenInput.setAttribute("value", moduleId);
            }

            if (visibleInput) {
                visibleInput.value = moduleName;
            }

            sessionStorage.removeItem("selectedModuleId");
            sessionStorage.removeItem("selectedModuleName");
        } else {
            console.warn("? Dados de módulo não encontrados no sessionStorage");
        }
    });
</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="User" facade="UpdateUser" destiny="core/CloseWindow.jsp?returnUrl=/jsp/xfweb/user/Default.jsp">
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
						<xfweb:attribute name="action" value="window.location.href='/jsp/xfweb/user/Default.jsp'"/>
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
<table !important;" width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table style="margin-left: 10px !important;" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr>
          <td align="left" nowrap>
            <table width="120" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center">Dados do Usuario</td>
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
              <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
                <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                  <td width="91%" align="center"> Dados Complementares </td> 
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                </tr> 
              </table>
              <table width="170" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
                <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3"> 
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                  <td width="91%" align="center"> Grupos Alternativos </td> 
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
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
                      <td width="20%"> <div align="right">Nome:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="name" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o nome do usuário."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
						  <xfweb:attribute name="id" value="idNome"/>
                          <xfweb:attribute name="size" value="50"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td width="20%"> <div align="right">Login:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="login" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o login do usuário."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="25"/>
						  <xfweb:attribute name="id" value="idLogin"/>
                          <xfweb:attribute name="size" value="25"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    				
                    <tr> 
                      <td width="20%"> <div align="right">E-mail:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="email" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o e-mail do usuário."/>
                          <xfweb:attribute name="mask" value="EMAIL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="50"/>
						  <xfweb:attribute name="id" value="idEmail"/>
                          <xfweb:attribute name="size" value="50"/>
                        </xfweb:field> 
					  </td>
                    </tr>

                    <tr id="trTree"> 
                      <td width="20%"> <div align="right">Módulo:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="module.pkModule" type="tree-module">
                          <xfweb:attribute name="validationmsg" value="Informe o módulo padrão do usuário."/>
                          <xfweb:attribute name="text" value="FORM.module.name"/>						  
                          <xfweb:attribute name="size" value="40"/>						  
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                        </xfweb:field> 					  
					  </td>
                    </tr>

					<tr id="trText" style="display:none"> 
                      <td width="20%"> <div align="right">Módulo:&nbsp;</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="module" type="text" active="no">
                          <xfweb:attribute name="text" value="FORM.module.name"/>
                          <xfweb:attribute name="size" value="40"/>						  
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="id" value="idModule"/>
                        </xfweb:field> 					  
					  </td>
                    </tr>
					
                    <tr> 
                      <td width="20%"> <div align="right">Grupo:&nbsp;</div></td>
                      <td>&nbsp;
					  	<xfweb:field name="group.pkGroup" type="select-one"> 
                          <xfweb:attribute name="validationmsg" value="Informe o grupo do usuário."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
	 					  <xfweb:attributes-model method="Group.findAll" text="Name" value="PkGroup"/>
                        </xfweb:field> 					  
					  </td>
                    </tr>

                    <tr> 
                      <td width="20%"> <div align="right">Descrição:&nbsp;</div></td>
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
<!-- / DIV TAB -->
<!-- DIV TAB -->
<div id="tabDados_2" class="tabDataDiv"> 
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                      <td width="35%"> <div align="right">Administrador:</div></td>
                      <td>
                          <table class="tabshadow" border="0" cellspacing="0" cellpadding="0" align="left">

                            <tr>
							<td>
							  	<xfweb:field name="administrator" type="radio"> 
								 <xfweb:attribute name="value" value="1"/>
		                        </xfweb:field> 					  
							</td>
							<td>Sim</td>
							<td>&nbsp;
							  	<xfweb:field name="administrator" type="radio"> 
								 <xfweb:attribute name="value" value="0"/>
								
		                        </xfweb:field> 					  
							</td>
							<td>Não</td>															
						</tr>				  
						</table>
					  </td>
                    </tr>		
<tr> 
                      <td width="35%"> <div align="right">Alterar senha no pr&oacute;ximo logon:</div></td>
                  <td>
						<table class="tabshadow" border="0" cellspacing="0" cellpadding="0" align="left">	
						<tr>
							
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
                    <tr> 
                      <td width="35%"> <div align="right">Bloquear Usu&aacute;rio:&nbsp;</div></td>
                      <td>
                          <table class="tabshadow" border="0" cellspacing="0" cellpadding="0" align="left">

                              <tr>
							<td>
							  	<xfweb:field name="bloqueado" type="radio"> 
								 <xfweb:attribute name="value" value="1"/>
		                        </xfweb:field> 					  
							</td>
							<td>Sim</td>
							<td>&nbsp;
							  	<xfweb:field name="bloqueado" type="radio"> 
								 <xfweb:attribute name="value" value="0"/>
								
		                        </xfweb:field> 					  
							</td>
							<td>Não</td>															
						</tr>				  
						</table>					  
					  </td>
                    </tr>
                    <tr>
                        <td width="35%"> <div align="right">Administrador Aplicativo Fiscalização:</div></td>
                        <td>
                            <table class="tabshadow" border="0" cellspacing="0" cellpadding="0" align="left">

                                <tr>
                                    <td>
                                        <xfweb:field name="administradorAplicativoFiscalizacao" type="radio">
                                            <xfweb:attribute name="value" value="1"/>
                                        </xfweb:field>
                                    </td>
                                    <td>Sim</td>
                                    <td>&nbsp;
                                        <xfweb:field name="administradorAplicativoFiscalizacao" type="radio">
                                            <xfweb:attribute name="value" value="0"/>
                                            <xfweb:attribute name="checked" value="yes"/>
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

<!-- DIV TAB -->
<div id="tabDados_3" class="tabDataDiv">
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
                            <td width="65%" nowrap> <xfweb:xfaces name="grid.header">
                                <xfweb:attribute name="caption" value="Grupos"/>
                              </xfweb:xfaces> </td>
                            <td width="15%" nowrap> <xfweb:xfaces name="grid.header">
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Adicionar"/>
                              </xfweb:xfaces> </td>
                            <td width="15%" nowrap> <xfweb:xfaces name="grid.header">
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
					    <xfweb:field name="group" type="select-one" active="no" load="false"> 
                          <xfweb:attribute name="mask" value="SELECTED"/>
						  <xfweb:attribute name="size" value="10"/>
						  <xfweb:attribute name="style" value="width:420px"/>
                          <xfweb:attributes-model method="Group.findAll" text="name" value="pkGroup"/>
                        </xfweb:field> 
						</td>

                      <td width="30%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="51%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addGroup();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table>
                              
                            </td>
                            <td width="49%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:delGroups();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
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
						<xfweb:field name="groupsAlternatives" type="select-multiple" load="false" active="no">
							<xfweb:attribute name="size" value="5"/>
							<xfweb:attribute name="mask" value="POPULATED"/>
							<xfweb:attribute name="style" value="width:100%"/>
							<xfweb:attribute name="selectall" value="yes"/>
							<xfweb:attributes-method method="alternativeGroups" text="group.name" value="group.pkGroup"/>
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
