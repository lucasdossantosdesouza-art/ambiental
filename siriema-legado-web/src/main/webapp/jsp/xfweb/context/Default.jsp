<%@ page language="java" import="java.text.*,java.util.*,br.com.nexen.xfweb.security.*,br.com.nexen.xfweb.util.*" %>
<%@ page import="br.com.nexen.xfweb.model.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<html>
<head>
<title></title>
	<xfweb:xfaces name="template.head"/>
</head>
	  <%
	  Login login = (Login)session.getAttribute("XFWEB_LOGIN");
	  String user_name = login.getUser().getName();
	  Module administracao = Module.findByCode("#2");
	  Iterator iAdministracao  = administracao.getChildren(login.getUser().getGroup().getPkGroup());	    
      String icone = "../../core/theme/Default/ModIcons/icon_module.svg";
	  XContext context = XContext.getXContext();
	  %>
<%@ include file="DefaultTop.jsp" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td>
<table width="100%" height="80" border="0" cellpadding="0" cellspacing="0">
  <tr valign="top"> 
    <td width="401" align="left" background="imgs/top.gif"><img src="imgs/px.gif" width="1" height="80"></td>
  </tr>
</table>
    </td>
  </tr>
</table>
<!-- MENU SUBMÓDULO -->  
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td height="24">
      <table id=menuback cellspacing=0 cellpadding=0 width="100%" border=0>
          <tbody>
            <tr> 
              <td> <table onselectstart="return false" id=menuBar 
      onMouseOver=doHighlight(event.toElement) onClick=processClick() 
      onMouseOut=doCheckOut() cellspacing=0 cellpadding=0>
                  <tbody>
                    <tr> 
                      <td class=root noWrap>M&oacute;dulos 
                        <table style="LEFT: 508px; TOP: 16px" cellspacing=0 cellpadding=0>
                          <tbody>
                            <tr> 
                              <td noWrap><span class=sideicon><img height=22 
                  src="${pageContext.request.contextPath}/jsp/core/theme/Default/Menu/menu_empty.gif" width=24></span><span 
                  class=menutext><%=administracao.getName()%></span><span class=more><img height=8 
                  src="${pageContext.request.contextPath}/jsp/core/theme/Default/Menu/menu_arrow.gif" width=7></span> 
                                <table style="LEFT: 481px; TOP: -81px" cellspacing=0 
                  cellpadding=0>
                                  <tbody>
									<%
									icone = "../../core/theme/Default/ModIcons/icon_module.svg";
								    for (Iterator iter = iAdministracao; iter.hasNext(); ) {
								      Module moduleAdministrativo = (Module) iter.next();									
							          String path_mod = path_mod = request.getContextPath()+ "/" + context.getEnv("ERROR_MNF");
							          if (moduleAdministrativo.getSystem()!=null) {
										path_mod = request.getContextPath()+ "/" + moduleAdministrativo.getSystem().getPath();
										if (moduleAdministrativo.getSystem().getIcone()!=null){
										  icone = moduleAdministrativo.getSystem().getIcone();
										}
									  }
									%>
                                    <tr> 
                                      <td onClick="document.getElementById('ContentSubModule').src='<%=path_mod%>?ModId=<%=moduleAdministrativo.getPkModule()%>&title=<%=moduleAdministrativo.getName()%>';" noWrap><span class=sideicon><img 
                        height=19 src="<%=icone%>" 
                        width=19 vspace="2" hspace="2"></span><span 
                    class=menutext><%=moduleAdministrativo.getName()%></span></td>
                                    </tr>
									<%}%>
                                  </tbody>
                                </table></td>
                            </tr>
							

						
							
							
                          </tbody>
                        </table></td>
                      <td class=root noWrap>Prefer&ecirc;ncias 
                        <table style="LEFT: 750px; TOP: 22px" cellspacing=0 cellpadding=0>
                          <tbody>
                            <tr> 
                              <td onClick="document.getElementById('ContentSubModule').src='../../xfweb/preference/ChangePassword.jsp'" noWrap><span class=sideicon><img height=22 
                  src="${pageContext.request.contextPath}/jsp/core/theme/Default/Menu/menu_empty.gif" width=24></span><span 
                  class=menutext>Alterar Senha...</span></td>
                            </tr>
                          </tbody>
                        </table></td>
                      <td class=root noWrap>Ajuda 
                        <table style="LEFT: 750px; TOP: 22px" cellspacing=0 cellpadding=0>
                          <tbody>
                            <tr> 
                              <td onClick="document.getElementById('ContentSubModule').src='../help/Manual.jsp'"  noWrap><span class=sideicon><img height=22 
                  src="${pageContext.request.contextPath}/jsp/core/theme/Default/Menu/menu_help.gif" width=24></span><span 
                  class=menutext>Manual do Usuário ...</span></td>
                            </tr>
                            <tr> 
                              <td onClick="document.getElementById('ContentSubModule').src='../../xfweb/help/SendBug.jsp'"  onClick="xFWeb.openWindow(580,460,'New.jsp');" noWrap><span class=sideicon><img height=22 
                  src="${pageContext.request.contextPath}/jsp/core/theme/Default/Menu/menu_feedback.gif" width=24></span><span 
                  class=menutext>Enviar Sugestões/Bugs...</span></td>
                            </tr>
                            <tr> 
                              <td noWrap background=../../core/theme/Default/Menu/menu_horiline.gif 
                height=3><span class=sideicon><img 
                  src="${pageContext.request.contextPath}/jsp/core/theme/Default/Menu/menu_seperator.bmp"></span></td>
                            </tr>
                            <tr> 
                              <td onClick="document.getElementById('ContentSubModule').src='../help/About.jsp'"  noWrap><span class=sideicon><img height=22 
                  src="${pageContext.request.contextPath}/jsp/core/theme/Default/Menu/menu_empty.gif" width=24></span><span 
                  class=menutext>Sobre o xFWeb...</span></td>
                            </tr>
                          </tbody>
                        </table></td>
						          <td class=root onClick="location.href='../../xfweb/login/Login.jsp'"  noWrap>Sair </td>
                    </tr>
                  </tbody>
                </table></td>
              <td align="right"><table width="27%" border="0" cellspacing="1" cellpadding="1">
                  <tr>
                    <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/context_persmanager.gif" align="left"></td>
                    <td nowrap><%=user_name%>&nbsp;</td>
                  </tr>
                </table> </td>
            </tr>
          </tbody>
        </table>
    </td>
  </tr>
</table>
<!-- / MENU SUBMÓDULO -->
</body>
</html>
</xfweb:template>