<%@ page language="java" import="java.text.*,java.util.*,br.com.nexen.xfweb.security.*,br.com.nexen.xfweb.util.*" %>
<%@ page import="br.com.nexen.xfweb.model.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%
	if(!session.isNew() && session.getAttribute("XFWEB_MESSAGE")==null){
		session.invalidate();
		response.sendRedirect("Login.jsp");
	}
%>
<xfweb:template authentication="false">
  <head>
  <title>
  <xfweb:application variable="INTRANET_TITLE"/>
  </title>
  <style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
  <xfweb:xfaces name="template.head"/>
  <link rel=stylesheet href="../../core/css/Login.css" type="text/css">
  </head>
  <BODY background="../../core/theme/Default/body_white.gif" marginheight="0" bottommargin="0" topmargin="0" leftmargin="0" rightmargin="0">
  <xfweb:form model="User" controller="cLogin" facade="fLogin" destiny="xfweb/context/Default.jsp">
    <table width="100%" height="100%" border="0" cellspacing="0" cellpadding="0">
      <tr>
        <td align="center" valign="middle"><table width="400" border="0" cellspacing="0" cellpadding="0">
            <tr>
              <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
              <td><div align="center"><img src="${pageContext.request.contextPath}/jsp/core/imgs/softspacer_left.gif" width="12" height="391" align="right"></div></td>
              <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
              <td><table width="400" border="1" height="198" bgcolor="#EFEFEF" bordercolor="#CCCCCC" cellpadding="10" cellspacing="0" align="left">
                  <tr>
                    <td height="72"><table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                          <td style="border-bottom:2px #CCCCCC solid" align="center"><img src="../../main/context/imgs/login.png" width="397" height="130" border="1"></td>
                        </tr>
                      </table>
                      <br>
                      <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                          <td><table align=center width="95%" border="0" cellspacing="0" cellpadding="5" style="border:1px solid gray">
                              <tr>
                                <td bgcolor="#FFFFFF"><xfweb:application variable="COMPANY"/></td>
                              </tr>
                            </table>
                            <ul>
                              <li><font color="#666666">Acesso externo ao sistema, <a href="../../florestal/login/Login.jsp">clique aqui</a>.</font></li>
                              <li><font color="#666666">Suporte / Ajuda, <a href="Suporte.jsp">clique aqui</a>.</font></li>
                              <li><font color="#666666">Informe seu nome de usu&aacute;rio e senha de acesso.</font></li>
                            </ul></td>
                        </tr>
                      </table>
                      <table width="100%" border="0" align="left" cellpadding="2" cellspacing="1" bgcolor="#EEEEEE">
                        <tr>
                          <td width="60%" nowrap><div align="right"> <font color="#666666"><strong>Nome Usu&aacute;rio:</strong></font>&nbsp; </div></td>
                          <td colspan="2" nowrap><xfweb:field name="User" type="text">
                              <xfweb:attribute name="validationmsg" value="Informe o nome de usuário."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="yes"/>
                              <xfweb:attribute name="maxlength" value="20"/>
                              <xfweb:attribute name="id" value="User"/>
                              <xfweb:attribute name="size" value="20"/>
                            </xfweb:field></td>
                        </tr>
                        <tr>
                          <td><div align="right"><font color="#666666"><strong>Senha:</strong></font>&nbsp;</div></td>
                          <td nowrap><xfweb:field name="Password" type="password">
                              <xfweb:attribute name="validationmsg" value="Informe a senha de acesso."/>
                              <xfweb:attribute name="mask" value="TEXT"/>
                              <xfweb:attribute name="required" value="yes"/>
                              <xfweb:attribute name="maxlength" value="20"/>
                              <xfweb:attribute name="id" value="Password"/>
                              <xfweb:attribute name="size" value="20"/>
                            </xfweb:field></td>
                          <td width="38%"><table border="0" cellspacing="0" cellpadding="0" align="left">
                              <tr onselectstart="return false" onClick="xFWeb.formSubmit('fLogin')" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
                                <td width="12"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                                <td class="cursortext"  width="46" align="center"><span><nobr>Entrar </nobr></span></td>
                                <td width="18"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                              </tr>
                            </table>
                            <!-- ************* BOTÃO TEMPORÁRIO PARA DESENVOLVIMENTO ************* -->
                            <%if (request.getRemoteAddr().startsWith("127.0.0.1") || request.getRemoteAddr().startsWith("0:0:0:0:0:0:0:1")) {%>
                            <table id="tabelaNexen" border="0" cellspacing="0" cellpadding="0" align="left" style="display:none">
                              <tr onselectstart="return false" onClick="document.forms[0].User_on.value='dpmartins';document.forms[0].Password_on.value='321654';xFWeb.formSubmit('fLogin')" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
                                <td width="12"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                                <td class="cursortext"  width="46" align="center">SGI</td>
                                <td width="18"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                              </tr>
                            </table>
                            <script>document.getElementById('tabelaNexen').style.display = ""</script>
                            <%}%>
                            <!-- ************* \ BOTÃO TEMPORÁRIO PARA DESENVOLVIMENTO ************* --></td>
                        </tr>
                        <tr>
                          <td colspan="3" style="padding-top: 15px"><div align="center"></div></td>
                        </tr>
                      </table></td>
                  </tr>
                </table></td>
              <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
              <td><div align="center"><img src="${pageContext.request.contextPath}/jsp/core/imgs/softspacer.gif" width="12" height="391" align="right"></div></td>
              <td width="100%" style="padding-left:20px">&nbsp;</td>
            </tr>
          </table></td>
      </tr>
      <tr>
        <td><div style="padding-bottom: 10px" align="center">
            <div style="padding-bottom: 10px" align="center"> Copyright &copy; 2008 <a href="http://www.imasul.ms.gov.br" target="_blank">ÓRGÃO AMBIENTAL</a>. Todos os Direitos Reservados.
              <input type="submit" value="" name="tmpSubmitOculto" style="width:0px;height:0px">
            </div>
          </div></td>
      </tr>
    </table>
  </xfweb:form >
  </BODY>
  </HTML></xfweb:template>