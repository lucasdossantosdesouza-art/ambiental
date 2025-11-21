<%@ page language="java" import="java.text.*,java.util.*,br.com.nexen.xfweb.security.*,br.com.nexen.xfweb.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template authentication="false">
<HTML>
<%
session.removeAttribute("XFWEB_LOGIN");
%>
<head>
	<title><xfweb:application variable="INTRANET_TITLE"/></title>
	<xfweb:xfaces name="template.head"/>
	<link rel=stylesheet href="../../core/css/Login.css" type="text/css">
</head>
<BODY background="../../core/theme/Default/body_white.gif" marginheight="0" bottommargin="0" topmargin="0" leftmargin="0" rightmargin="0">
	<script>
		function alloff()
		{
			document.getElementById("block1").style.visibility="hidden";
			document.getElementById("block1").style.display="none";
			document.getElementById("textblock1").style.color="";
			document.getElementById("tdblock1").style.borderBottom="0px solid black";
			
			document.getElementById("block2").style.visibility="hidden";
			document.getElementById("block2").style.display="none";
			document.getElementById("textblock2").style.color="";
			document.getElementById("tdblock2").style.borderBottom="0px solid black";

		}
		function clicked(id)
		{
			alloff();
			document.getElementById(id).style.visibility="visible";
			document.getElementById(id).style.display="block";
			document.getElementById("text"+id).style.color="black";
			document.getElementById("td"+id).style.borderBottom="1px solid #C1CFC1";
		}
	</script>
<table width="100%" height="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td align="center" valign="middle">
			<table width="400" border="0" cellspacing="0" cellpadding="0">
            <tr> 
              <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
              <td> <div align="center"><img src="${pageContext.request.contextPath}/jsp/core/imgs/softspacer_left.gif" width="12" height="391" align="right"></div></td>
              <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
              <td><table width="400" border="1" height="198" bgcolor="#EFEFEF" bordercolor="#CCCCCC" cellpadding="10" cellspacing="0" align="left">
                  <tr> 
                    <td height="72" > <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr> 
                          <td align="center" style="border-bottom: 2px #CCCCCC solid">
					                          <div align="center"> <b><font color="#666666" size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
                            <img src="../../main/context/imgs/login.png" width="397" height="130" border="1"></font></b> </div>
                          </td>
                        </tr>
                      </table>
                      <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr> 
                          <td><div align="left"><em><font color="#999999" size="4" face="Verdana, Arial, Helvetica, sans-serif"><strong>Suporte 
                              T&eacute;cnico </strong></font></em></div></td>
                        </tr>
                        <tr> 
                          <td style="padding-top: 8px"><div align="justify"><font color="#666666">Se 
                              voc&ecirc; est&aacute; tento dificuldade para acessar 
                              o sitema, escolha uma das op&ccedil;&otilde;es de 
                              suporte autom&aacute;tico abaixo. Caso seu problema 
                              n&atilde;o seja resolvido procure o administrador 
                              do sistema.</font></div></td>
                        </tr>

						<%if ("1".equals(request.getParameter("confirmMail"))){ %>
						
                        <tr> 
                          <td style="padding-top: 6px">
						  <table align=center width="95%" border="0" cellspacing="0" cellpadding="5" style="border:1px solid gray">
                              <tr> 
                                <td bgcolor="#FFFFFF"><strong> Sua senha foi enviada para o e-mail configurado em seu cadastro.
                                </strong></td>
                              </tr>
                            </table>
						 </td>
                        </tr>
						<%}%>						
                      </table>
                      <br> <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr> 
                          <td> <table align=center width="95%" border="0" cellspacing="0" cellpadding="5" style="border:1px solid gray">
                              <tr> 
                                <td bgcolor="#FFFFFF"> <xfweb:application variable="COMPANY"/> 
                                </td>
                              </tr>
                            </table></td>
                        </tr>
                      </table>
                      <br> 
					  
					  <table width="400" border="0" cellspacing="6" cellpadding="0">
                        <tr> 
                          <td width="2%"><img src="${pageContext.request.contextPath}/jsp/core/imgs/online.gif" width="8" height="8"></td>
                          <td id="tdblock1" colspan="3"><strong><font color="#999999" size="3"><a id="textblock1" href="javascript:clicked('block1')">Alterar Senha</a></font></strong></td>
                        </tr>
                      </table>
					  <div id="block1" style="display: none; visibility: hidden;"> 
					  
					<xfweb:form model="User" controller="cLogin" facade="PreferencePasswordUpdate" destiny="#">					  
                        <table width="400" border="0" cellspacing="6" cellpadding="0">
						  <%if(request.getParameter("msgSenha")!=null){%>
						  <tr> 
                            <td width="1%">&nbsp;</td>
                            <td colspan="3"><strong>Sua nova senha foi gerada! Verifique o seu e-mail.</strong><br> 
                            <br></td>
                          </tr>
						  <%}%>                          
						  <tr> 
                            <td width="1%">&nbsp;</td>
                            <td colspan="3">Altere a senha de acesso por motivos de seguran&ccedil;a.<br> <br></td>
                          </tr>
                          
                          <tr>
							<td>&nbsp;</td>
                            <td width="26%" nowrap><strong>Login Usu&aacute;rio:</strong></td>
                            <td width="34%">
							<%if(request.getParameter("login")!=null){%>
								<%=request.getParameter("login")%>
								<xfweb:field name="User" type="hidden"> 
								  <xfweb:attribute name="value" value="REQUEST.login"/>
								</xfweb:field>	
							<%}else{%>
								<xfweb:field name="User" type="text"> 
								  <xfweb:attribute name="validationmsg" value="Informe o nome de usuário."/>
								  <xfweb:attribute name="mask" value="TEXT"/>
								  <xfweb:attribute name="required" value="yes"/>
								  <xfweb:attribute name="maxlength" value="20"/>
								  <xfweb:attribute name="size" value="20"/>
								</xfweb:field>
							<%}%>
							</td>
						  </tr>
                            <tr>
							<td>&nbsp;</td>
                            <td width="26%" nowrap><strong>Senha Atual:</strong></td>
                            <td width="34%">
								<xfweb:field name="oldPassword" type="password"> 
								  <xfweb:attribute name="validationmsg" value="Informe a senha de acesso."/>
								  <xfweb:attribute name="mask" value="TEXT"/>
								  <xfweb:attribute name="required" value="yes"/>
								  <xfweb:attribute name="maxlength" value="20"/>
								  <xfweb:attribute name="size" value="20"/>
								</xfweb:field>							
							</td>
							</tr>							
                            <tr>
							<td>&nbsp;</td>
                            <td width="26%" nowrap><strong>Nova Senha:</strong></td>
                            <td width="34%">
								<xfweb:field name="password" type="password"> 
								  <xfweb:attribute name="validationmsg" value="Informe a senha de acesso."/>
								  <xfweb:attribute name="mask" value="TEXT"/>
								  <xfweb:attribute name="required" value="yes"/>
								  <xfweb:attribute name="maxlength" value="20"/>
								  <xfweb:attribute name="size" value="20"/>
								</xfweb:field>							
							</td>
							</tr>							
							<tr>
							<td>&nbsp;</td>
                            <td width="26%" nowrap><strong>Confirme a Senha:</strong></td>
                            <td width="34%">
								<xfweb:field name="confirmedPassword" type="password"> 
								  <xfweb:attribute name="validationmsg" value="Informe a senha de acesso."/>
								  <xfweb:attribute name="mask" value="TEXT"/>
								  <xfweb:attribute name="required" value="yes"/>
								  <xfweb:attribute name="maxlength" value="20"/>
								  <xfweb:attribute name="size" value="20"/>
								</xfweb:field>							
							</td>
                            <td width="39%">
							<table border="0" cellspacing="0" cellpadding="0" align="left">
                              <tr onselectstart="return false" onClick="xFWeb.formSubmit('PreferencePasswordUpdate')" 
							  	onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" 
								onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                <td width="12"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                                <td class="cursortext"  width="46" align="center"><span><nobr>OK
                                  </nobr></span></td>
                                <td width="18"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                              </tr>
                            </table></td>
                          </tr>
                          <tr> 
                            <td>&nbsp;</td>
                            <td colspan="3">&nbsp;</td>
                          </tr>
                        </table>
						</xfweb:form>
                      </div>
                      
					  <table width="400" border="0" cellspacing="6" cellpadding="0">
                        <tr> 
                          <td width="2%"><img src="${pageContext.request.contextPath}/jsp/core/imgs/online.gif" width="8" height="8"></td>
                          <td id="tdblock2" colspan="3"><strong><font color="#999999" size="3"><a id="textblock2" href="javascript:clicked('block2')">Esqueceu a Senha</a></font></strong></td>
                        </tr>
                      </table>
                      <div id="block2" style="display: none"> 
					  
<xfweb:form model="User" controller="cPublic" facade="UserRememberPassword" destiny="xfweb/login/Suporte.jsp?confirmMail=1">						  
                        <table width="400" border="0" cellspacing="6" cellpadding="0">
                          <tr> 
                            <td>&nbsp;</td>
                            <td colspan="3">Se voc&ecirc; esqueceu sua senha, 
							  informe seu login na caixa abaixo e seus detalhes 
							  de acesso ser&atilde;o enviados para o e-mail cadastrado.
							  <br> <br></td>
                          </tr>
                          <tr> 
                            <td>&nbsp;</td>
                            <td width="19%"><nobr><strong>Login:&nbsp;</strong></nobr></td>
                            <td width="39%">
								<xfweb:field name="User" type="text"> 
								  <xfweb:attribute name="validationmsg" value="Informe o nome de usuário."/>
								  <xfweb:attribute name="mask" value="TEXT"/>
								  <xfweb:attribute name="required" value="yes"/>
								  <xfweb:attribute name="maxlength" value="20"/>
								  <xfweb:attribute name="size" value="20"/>
								</xfweb:field>
							</td>
                            <td width="40%"><table border="0" cellspacing="0" cellpadding="0" align="left">
                                <tr onselectstart="return false" onClick="xFWeb.formSubmit('UserRememberPassword')" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <td width="12"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                                  <td class="cursortext"  width="46" align="center"><span><nobr>OK</nobr></span></td>
                                  <td width="18"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                                </tr>
                              </table></td>
                          </tr>
                          <tr> 
                            <td>&nbsp;</td>
                            <td colspan="3">&nbsp;</td>
                          </tr>
                        </table>
</xfweb:form>						
                      </div>
                    </td>
                  </tr>
                </table>
                <div align="center"></div></td>
              <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
              <td> <div align="center"><img src="${pageContext.request.contextPath}/jsp/core/imgs/softspacer.gif" width="12" height="391" align="right"></div></td>
              <td width="100%" style="padding-left:20px">&nbsp; </td>
            </tr>
            <tr>
              <td valign="middle" style="padding-right:20px">&nbsp;</td>
              <td>&nbsp;</td>
              <td valign="middle" style="padding-right:20px">&nbsp;</td>
              <td><br> <table width="100%" border="0" cellspacing="0" cellpadding="0">
                  <tr> 
                    <td width="2%"><a href="javascript:history.back();"><img src="${pageContext.request.contextPath}/jsp/core/imgs/back.gif" width="16" height="16" border="0"></a></td>
                    <td width="98%"> <a href="javascript:history.back();">&nbsp;&nbsp;Voltar &agrave; 
                      P&aacute;gina de Acesso</a></td>
                  </tr>
                </table></td>
              <td valign="middle" style="padding-right:20px">&nbsp;</td>
              <td>&nbsp;</td>
              <td style="padding-left:20px">&nbsp;</td>
            </tr>
          </table>	    
			<br>
			<br>
			<div style="padding-bottom: 10px" align="center">
				Copyright &copy; 2008 <a href="http://www.imasul.ms.gov.br" target="_blank">ÓRGÃO AMBIENTAL</a>. Todos os Direitos Reservados.
				<input type="submit" value="" name="tmpSubmitOculto" style="width:0px;height:0px">
			</div>
	  </td>
	</tr>
	<tr>
		<td>
      </td>
	</tr>
</table>
<% if (request.getParameter("login")!=null) {%>
<script>
	clicked('block1');
</script>
<%}%>
</BODY>
</HTML>
</xfweb:template>