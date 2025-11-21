<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template authentication="false">
<%@ taglib uri="/xContent.tld" prefix="xcontent" %>

<style type="text/css">
<!--
.textDefault {
	font-family: Verdana, Arial, Helvetica, sans-serif;
	font-size: 12px;
}
-->
</style>
<BODY marginheight="0" bottommargin="0" topmargin="0" leftmargin="0" rightmargin="0"> 
<table width="400" border="1" align="center" cellpadding="10" cellspacing="0" bordercolor="#CCCCCC" bgcolor="#EFEFEF"> 
              <tr> 
                <td height="72" ><table width="100%" border="0" cellspacing="0" cellpadding="0"> 
                    <tr> 
                      <td align="center" style="border-bottom: 2px #CCCCCC solid>
					                          <div align="center"> <b><font color="#666666" size="2" face="Verdana, Arial, Helvetica, sans-serif"> <img src="<xcontent:getPropertyMail name="SERVER.HOST"/>/main/context/imgs/login.jpg" width="397" height="105" border="1"></font></b></td> 
                    </tr> 
                  </table> 
                  <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
                    <tr>
                      <td>&nbsp;</td>
                    </tr>
                    <tr> 
                      <td><div align="left"><font color="#999999" size="4" face="Verdana, Arial, Helvetica, sans-serif"><strong>Lembrete de Senha do Sistema</strong></font></div></td> 
                    </tr> 
                    <tr> 
                      <td class="textDefault" style="padding-top: 6px"><div align="justify"><font color="#666666">Sr(a):<strong> <xcontent:getPropertyMail name="USER.NAME"/></strong></font></div></td> 
                    </tr>
					<tr> 
                      <td style="padding-top: 6px"><div align="justify" class="textDefault"><font color="#666666">Foi registrada uma solicitação de recuperação da sua senha de acesso ao sistema. Este procedimento irá gerar uma nova senha de acesso.<br>
                      <br>
					  Para confirmar o procedimento e receber a sua nova senha de acesso, acesse o link abaixo:</font></div></td> 
                    </tr> 
                    <tr>
                      <td style="padding-top: 6px">&nbsp;</td>
                    </tr>
                    <tr> 
                      <td bgcolor="#FFFFFF" style="padding: 2px 2px 2px 2px"><div align="justify"><font color="#666666"><a style="color:black
					   " href="<xcontent:getPropertyMail name="SERVER.HOST"/><xcontent:getPropertyMail name="URL.VIEW"/>"><xcontent:getPropertyMail name="SERVER.HOST"/><xcontent:getPropertyMail name="URL.VIEW"/></a></font></div></td> 
                    </tr>
					<tr>
					  <td style="padding-top: 6px">&nbsp;</td>
				    </tr>
					<tr> 
                      <td style="padding-top: 6px"><div align="justify"><font color="#666666"><span class="textDefault">Caso não deseje alterar sua senha ou não tenha feito essa solicitação. Por favor desconsidere este e-mail.</span><br>
                      </font></div></td> 
                    </tr> 
                  </table></td> 
              </tr> 
  </table>
</BODY></HTML></xfweb:template>