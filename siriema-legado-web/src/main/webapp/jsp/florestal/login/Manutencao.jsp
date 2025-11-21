<%@ page language="java" import="java.text.*,java.util.*,br.com.nexen.xfweb.model.*,br.com.nexen.xfweb.security.*,br.com.nexen.xfweb.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template authentication="false">
<%
		session.removeAttribute("XFWEB_LOGIN");
%>
  <head>
  <title>
  <xfweb:application variable="INTRANET_TITLE" />
  </title>
  <style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
  <xfweb:xfaces name="template.head" />
  <link rel=stylesheet href="../../core/css/Login.css" type="text/css">
  <style type="text/css">
<!--
.style1 {
	color: #990000;
	font-weight: bold;
}
-->
</style>
  </head>
  <BODY background="../../core/theme/Default/body_white.gif" marginheight="0" bottommargin="0" topmargin="0" leftmargin="0" rightmargin="0">
  <xfweb:form model="User" controller="cLogin" facade="fLogin" destiny="xfweb/context/Default.jsp">
    <table width="100%" height="100%" border="0" cellspacing="0" cellpadding="0">
      <tr>
        <td align="center" valign="middle">
        <table width="400" border="0" cellspacing="0" cellpadding="0">
            <tr>
              <td width="100%" valign="middle" style="padding-right: 20px">&nbsp;</td>
              <td><div align="center"><img src="${pageContext.request.contextPath}/jsp/core/imgs/softspacer_left.gif" width="12" height="391" align="right"></div></td>
              <td width="100%" valign="middle" style="padding-right: 20px">&nbsp;</td>
              <td><table width="400" border="1" height="198" bgcolor="#EFEFEF" bordercolor="#CCCCCC" cellpadding="10" cellspacing="0" align="left">
                  <tr>
                    <td height="72"><table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                          <td align="center" style="border-bottom: 2px #CCCCCC solid"><div align="center">
                            <b><font color="#666666" size="2" face="Verdana, Arial, Helvetica, sans-serif"><img src="../../main/context/imgs/login.png" width="397" height="130" border="1"></font></b></td>
                        </tr>
                      </table>
                      <br>
                      <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                          <td><table align=center width="95%" border="0" cellspacing="0" cellpadding="5" style="border:1px solid gray">
                              <tr>
                                <td align="center" bgcolor="#FFFFFF"><span class="style1"> SISTEMA EM PROCESSO DE ATUALIZAÇÃO </span></td>
                              </tr>
                            </table>
                            <ul>
                              <li><font color="#666666">O sistema estar&aacute; dispon&iacute;vel a partir das 14:00 de 22 de mar&ccedil;o de 2005</font><BR></li>
                            </ul></td>
                        </tr>
                      </table></td>
                  </tr>
                </table></td>
              <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
              <td><div align="center"><img src="${pageContext.request.contextPath}/jsp/core/imgs/softspacer.gif" width="12" height="391" align="right"></div></td>
              <td width="100%" style="padding-left:20px">&nbsp;</td>
            </tr>
        </table>
        <!-- <br><br><a href="http://www.nexen.com.br" target="_blank"><img src="${pageContext.request.contextPath}/jsp/core/imgs/XCONTENT.gif" alt="&copy;2003 NEXEN Tecnologia LTDA. Todos os direitos reservados. " width="107" height="30" border="0"></a> -->
        </td>
      </tr>
      <tr>
        <td><div style="padding-bottom: 10px" align="center">
            <div style="padding-bottom: 10px" align="center"> Copyright &copy; 2003 <a href="http://www.nexen.com.br" target="_blank">NEXEN Tecnologia LTDA</a>. Todos os Direitos Reservados. </div>
          </div></td>
      </tr>
    </table>
  </xfweb:form>
  </BODY>
  </HTML>
  </xfweb:template>