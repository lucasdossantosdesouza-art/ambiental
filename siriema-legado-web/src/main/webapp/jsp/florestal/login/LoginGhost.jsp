<%@ page language="java" import="java.text.*,java.util.*,br.com.nexen.xfweb.model.*,br.com.nexen.xfweb.security.*,br.com.nexen.xfweb.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<xfweb:template authentication="false">
<% session.removeAttribute("XFWEB_LOGIN"); %>
<html>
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
<script language="JavaScript" >
function changeLogin(){
	var tipo = document.getElementById('tipoIdentificacao').value;

	var tableRow = '';
	
	if(tipo == '0'){
	    
	    //MOSTRA
	    document.getElementById('trCpf').style.display = tableRow;
	    document.getElementById('cpf').required = '';
	    
	    //ESCONDE
	    document.getElementById('trPassaporte').style.display = 'none';
	    document.getElementById('passaporte').value = '';
	    document.getElementById('passaporte').required = null;
	
	    //ESCONDE
	    document.getElementById('trCnpj').style.display = 'none';
	    document.getElementById('cnpj').value = '';
	    document.getElementById('cnpj').required = null;
	    
	    //ESCONDE
	    document.getElementById('trTipoIdentificacaoEstrangeira').style.display = 'none';
	    document.getElementById('tipoIdentificacaoEstrangeira').value = '';
	    document.getElementById('tipoIdentificacaoEstrangeira').required = null;
	
	    document.getElementById('trIdentificacaoEstrangeira').style.display = 'none';
	    document.getElementById('identificacaoEstrangeira').value = '';
	    document.getElementById('identificacaoEstrangeira').required = null;
	
	} else if(tipo == '1') {
	
	    //ESCONDE
	    document.getElementById('trCpf').style.display = 'none';
	    document.getElementById('cpf').value = '';
	    document.getElementById('cpf').required = null;
	
	    
	    //MOSTRA
	    document.getElementById('trPassaporte').style.display = tableRow;
	    document.getElementById('passaporte').required = '';
	
	    //ESCONDE
	    document.getElementById('trCnpj').style.display = 'none';
	    document.getElementById('cnpj').value = '';
	    document.getElementById('cnpj').required = null;
	    
	    //ESCONDE
	    document.getElementById('trTipoIdentificacaoEstrangeira').style.display = 'none';
	    document.getElementById('tipoIdentificacaoEstrangeira').value = '';
	    document.getElementById('tipoIdentificacaoEstrangeira').required = null;
	
	    document.getElementById('trIdentificacaoEstrangeira').style.display = 'none';
	    document.getElementById('identificacaoEstrangeira').value = '';
	    document.getElementById('identificacaoEstrangeira').required = null;
	
	} else if(tipo == '2') {
	
	    //ESCONDE
	    document.getElementById('trCpf').style.display = 'none';
	    document.getElementById('cpf').value = '';
	    document.getElementById('cpf').required = null;
	    
	    //ESCONDE
	    document.getElementById('trPassaporte').style.display = 'none';
	    document.getElementById('passaporte').value = '';
	    document.getElementById('passaporte').required = null;
	
	    //MOSTRA
	    document.getElementById('trCnpj').style.display = tableRow;
	    document.getElementById('cnpj').required = '';
	    
	    //ESCONDE
	    document.getElementById('trTipoIdentificacaoEstrangeira').style.display = 'none';
	    document.getElementById('tipoIdentificacaoEstrangeira').value = '';
	    document.getElementById('tipoIdentificacaoEstrangeira').required = null;
	
	    document.getElementById('trIdentificacaoEstrangeira').style.display = 'none';
	    document.getElementById('identificacaoEstrangeira').value = '';
	    document.getElementById('identificacaoEstrangeira').required = null;
	
	} else if(tipo == '3') {
	
	    //ESCONDE
	    document.getElementById('trCpf').style.display = 'none';
	    document.getElementById('cpf').value = '';
	    document.getElementById('cpf').required = null;
	    
	    //ESCONDE
	    document.getElementById('trPassaporte').style.display = 'none';
	    document.getElementById('passaporte').value = '';
	    document.getElementById('passaporte').required = null;
	
	    //ESCONDE
	    document.getElementById('trCnpj').style.display = 'none';
	    document.getElementById('cnpj').value = '';
	    document.getElementById('cnpj').required = null;
	    
	    //MOSTRA
	    document.getElementById('trTipoIdentificacaoEstrangeira').style.display = tableRow;
	    document.getElementById('tipoIdentificacaoEstrangeira').required = '';
	
	    document.getElementById('trIdentificacaoEstrangeira').style.display = tableRow;
	    document.getElementById('identificacaoEstrangeira').required = '';
	
	}
}
function changeLoginGhost(){
	var tipo = document.getElementById('tipoIdentificacaoGhost').value;

	var tableRow = '';
	
	if(tipo == '0'){
	    
	    //MOSTRA
	    document.getElementById('trCpfGhost').style.display = tableRow;
	    document.getElementById('cpfGhost').required = '';
	    
	    //ESCONDE
	    document.getElementById('trPassaporteGhost').style.display = 'none';
	    document.getElementById('passaporteGhost').value = '';
	    document.getElementById('passaporteGhost').required = null;
	
	    //ESCONDE
	    document.getElementById('trCnpjGhost').style.display = 'none';
	    document.getElementById('cnpjGhost').value = '';
	    document.getElementById('cnpjGhost').required = null;
	    
	    //ESCONDE
	    document.getElementById('trTipoIdentificacaoEstrangeiraGhost').style.display = 'none';
	    document.getElementById('tipoIdentificacaoEstrangeiraGhost').value = '';
	    document.getElementById('tipoIdentificacaoEstrangeiraGhost').required = null;
	
	    document.getElementById('trIdentificacaoEstrangeiraGhost').style.display = 'none';
	    document.getElementById('identificacaoEstrangeiraGhost').value = '';
	    document.getElementById('identificacaoEstrangeiraGhost').required = null;
	
	} else if(tipo == '1') {
	
	    //ESCONDE
	    document.getElementById('trCpfGhost').style.display = 'none';
	    document.getElementById('cpfGhost').value = '';
	    document.getElementById('cpfGhost').required = null;
	
	    
	    //MOSTRA
	    document.getElementById('trPassaporteGhost').style.display = tableRow;
	    document.getElementById('passaporteGhost').required = '';
	
	    //ESCONDE
	    document.getElementById('trCnpjGhost').style.display = 'none';
	    document.getElementById('cnpjGhost').value = '';
	    document.getElementById('cnpjGhost').required = null;
	    
	    //ESCONDE
	    document.getElementById('trTipoIdentificacaoEstrangeiraGhost').style.display = 'none';
	    document.getElementById('tipoIdentificacaoEstrangeiraGhost').value = '';
	    document.getElementById('tipoIdentificacaoEstrangeiraGhost').required = null;
	
	    document.getElementById('trIdentificacaoEstrangeiraGhost').style.display = 'none';
	    document.getElementById('identificacaoEstrangeiraGhost').value = '';
	    document.getElementById('identificacaoEstrangeiraGhost').required = null;
	
	} else if(tipo == '2') {
	
	    //ESCONDE
	    document.getElementById('trCpfGhost').style.display = 'none';
	    document.getElementById('cpfGhost').value = '';
	    document.getElementById('cpfGhost').required = null;
	    
	    //ESCONDE
	    document.getElementById('trPassaporteGhost').style.display = 'none';
	    document.getElementById('passaporteGhost').value = '';
	    document.getElementById('passaporteGhost').required = null;
	
	    //MOSTRA
	    document.getElementById('trCnpjGhost').style.display = tableRow;
	    document.getElementById('cnpjGhost').required = '';
	    
	    //ESCONDE
	    document.getElementById('trTipoIdentificacaoEstrangeiraGhost').style.display = 'none';
	    document.getElementById('tipoIdentificacaoEstrangeiraGhost').value = '';
	    document.getElementById('tipoIdentificacaoEstrangeiraGhost').required = null;
	
	    document.getElementById('trIdentificacaoEstrangeiraGhost').style.display = 'none';
	    document.getElementById('identificacaoEstrangeiraGhost').value = '';
	    document.getElementById('identificacaoEstrangeiraGhost').required = null;
	
	} else if(tipo == '3') {
	
	    //ESCONDE
	    document.getElementById('trCpfGhost').style.display = 'none';
	    document.getElementById('cpfGhost').value = '';
	    document.getElementById('cpfGhost').required = null;
	    
	    //ESCONDE
	    document.getElementById('trPassaporteGhost').style.display = 'none';
	    document.getElementById('passaporteGhost').value = '';
	    document.getElementById('passaporteGhost').required = null;
	
	    //ESCONDE
	    document.getElementById('trCnpjGhost').style.display = 'none';
	    document.getElementById('cnpjGhost').value = '';
	    document.getElementById('cnpjGhost').required = null;
	    
	    //MOSTRA
	    document.getElementById('trTipoIdentificacaoEstrangeiraGhost').style.display = tableRow;
	    document.getElementById('tipoIdentificacaoEstrangeiraGhost').required = '';
	
	    document.getElementById('trIdentificacaoEstrangeiraGhost').style.display = tableRow;
	    document.getElementById('identificacaoEstrangeiraGhost').required = '';
	
	}
}
</script>
<BODY background="../../core/theme/Default/body_white.gif" marginheight="0" bottommargin="0" topmargin="0" leftmargin="0" rightmargin="0">
<xfweb:form model="User" controller="cLogin" facade="UserLoginGhost" destiny="florestal/context/Default.jsp">
<table width="100%" height="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
    <td align="center" valign="middle"><table width="400" border="0" cellspacing="0" cellpadding="0">
        <tr>
          <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
          <td><div align="center"><img src="${pageContext.request.contextPath}/jsp/core/imgs/softspacer_left.gif" width="12" height="391" align="right"></div></td>
          <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
          <td><table width="400" border="1" height="198" bgcolor="#EFEFEF" bordercolor="#CCCCCC" cellpadding="10" cellspacing="0" align="left">
              <tr>
                <td height="72" ><table width="100%" border="0" cellspacing="0" cellpadding="0">
                    <tr>
                      <td align="center" style="border-bottom: 2px #CCCCCC solid"><div align="center">
                        <b><font color="#666666" size="2" face="Verdana, Arial, Helvetica, sans-serif"> <img src="../../main/context/imgs/login.png" width="397" height="130" border="1"></font></b></td>
                    </tr>
                  </table>
                  <br>
                  <table width="100%" border="0" cellspacing="0" cellpadding="0">
                    <tr>
                      <td>

				<!--  Acesso Ghost ao Sistema -->
		
                      <table align=center width="95%" border="0" cellspacing="0" cellpadding="5" style="border:1px solid gray">
                          <tr>
                            <td bgcolor="#FFFFFF"><xfweb:application variable="COMPANY"/></td>
                          </tr>
                        </table>
                        <ul>
                          <li><font color="#666666">Emulador de Acesso ao Sistema</a></font><BR></li>
                          <li><font color="#666666">Informe o Usuário que Deseja Emular e Abaixo seu nome de usu&aacute;rio e senha de acesso.</font> </li>
                        </ul>
                        </td>
                    </tr>
                  </table>
                  <table width="100%" border="0" align="left" cellpadding="2" cellspacing="1" bgcolor="#EEEEEE">
                    <tr>
                      <td width="60%" nowrap><div align="right"> <font color="#666666"><strong> Tipo de Identificação a Emular</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="tipoIdentificacaoGhost" type="select-one">
                          <xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="onchange" value="changeLoginGhost();"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="id" value="tipoIdentificacaoGhost"/>
                          <xfweb:attribute name="size" value="20"/>
                          <xfweb:attributes-options>
                            <xfweb:option value="0" text="CPF"/>
                            <xfweb:option value="1" text="PASSAPORTE"/>
                            <xfweb:option value="2" text="CNPJ"/>
                            <xfweb:option value="3" text="EMPRESA ESTRANGEIRA"/>
                          </xfweb:attributes-options>
                        </xfweb:field></td>
                    </tr>
                    <tr id="trCpfGhost">
                     <td nowrap="nowrap" align="right"> <font color="#666666"><strong> CPF:</strong></font>&nbsp;  </td>
                     <td colspan="2"><xfweb:field name="cpfGhost" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
                          <xfweb:attribute name="mask" value="CPF"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="size" value="14"/>
                          <xfweb:attribute name="id" value="cpfGhost"/>
                          <xfweb:attribute name="value" value="REQUEST.cpfGhost" />
                        </xfweb:field></td>
                    </tr>
                    <tr id="trPassaporteGhost" style="display:none">
                      <td nowrap><div align="right"> <font color="#666666"><strong>Passaporte:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="passaporteGhost" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe o número do passaporte da pessoa"/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="size" value="14"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="id" value="passaporteGhost"/>
                          <xfweb:attribute name="value" value="REQUEST.passaporteGhost" />
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field></td>
                    </tr>
                    <tr id="trCnpjGhost" style="display:none">
                      <td nowrap><div align="right"> <font color="#666666"><strong> CNPJ:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="cnpjGhost" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
                          <xfweb:attribute name="mask" value="CNPJ"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="18"/>
                          <xfweb:attribute name="size" value="18"/>
                          <xfweb:attribute name="id" value="cnpjGhost"/>
                          <xfweb:attribute name="value" value="REQUEST.cnpjGhost"/>
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field></td>
                    </tr>
                    <tr id="trTipoIdentificacaoEstrangeiraGhost" style="display:none">
                      <td nowrap><div align="right"> <font color="#666666"><strong>Tipo da Id. Estrangeira:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="tipoIdentificacaoEstrangeiraGhost" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe o tipo da identificação estrangeira da empresa associada ao imóvel"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="30"/>
                          <xfweb:attribute name="size" value="30"/>
                          <xfweb:attribute name="id" value="tipoIdentificacaoEstrangeiraGhost"/>
                          <xfweb:attribute name="value" value="REQUEST.tipoIdentificacaoEstrangeiraGhost" />
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field></td>
                    </tr>
                    <tr id="trIdentificacaoEstrangeiraGhost" style="display:none">
                      <td nowrap><div align="right"> <font color="#666666"><strong> Identifica&ccedil;&atilde;o Estrangeira:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="identificacaoEstrangeiraGhost" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe a identificação estrangeira da empresa associada ao imóvel"/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="20"/>
                          <xfweb:attribute name="id" value="identificacaoEstrangeiraGhost"/>
                          <xfweb:attribute name="value" value="REQUEST.identificacaoEstrangeiraGhost" />
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field></td>
                    </tr>
                    <tr>

					<!--  Fim do Acesso Ghost ao Sistema -->



            <tr>
              <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
            </tr>
 
                    <tr>
                      <td width="60%" nowrap><div align="right"> <font color="#666666"><strong> Tipo de Identificação:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="tipoIdentificacao" type="select-one">
                          <xfweb:attribute name="validationmsg" value="Informe o tipo de identificação."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="onchange" value="changeLogin();"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="id" value="tipoIdentificacao"/>
                          <xfweb:attribute name="size" value="20"/>
                          <xfweb:attributes-options>
                            <xfweb:option value="0" text="CPF"/>
                            <xfweb:option value="1" text="PASSAPORTE"/>
                            <xfweb:option value="2" text="CNPJ"/>
                            <xfweb:option value="3" text="EMPRESA ESTRANGEIRA"/>
                          </xfweb:attributes-options>
                        </xfweb:field></td>
                    </tr>
                    <tr id="trCpf">
                     <td nowrap="nowrap" align="right"> <font color="#666666"><strong> CPF:</strong></font>&nbsp;  </td>
                     <td colspan="2"><xfweb:field name="cpf" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
                          <xfweb:attribute name="mask" value="CPF"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="size" value="14"/>
                          <xfweb:attribute name="id" value="cpf"/>
                          <xfweb:attribute name="value" value="REQUEST.cpf" />
                        </xfweb:field></td>
                    </tr>
                    <tr id="trPassaporte" style="display:none">
                      <td nowrap><div align="right"> <font color="#666666"><strong>Passaporte:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="passaporte" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe o número do passaporte da pessoa"/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="size" value="14"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="id" value="passaporte"/>
                          <xfweb:attribute name="value" value="REQUEST.passaporte" />
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field></td>
                    </tr>
                    <tr id="trCnpj" style="display:none">
                      <td nowrap><div align="right"> <font color="#666666"><strong> CNPJ:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="cnpj" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
                          <xfweb:attribute name="mask" value="CNPJ"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="18"/>
                          <xfweb:attribute name="size" value="18"/>
                          <xfweb:attribute name="id" value="cnpj"/>
                          <xfweb:attribute name="value" value="REQUEST.cnpj"/>
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field></td>
                    </tr>
                    <tr id="trTipoIdentificacaoEstrangeira" style="display:none">
                      <td nowrap><div align="right"> <font color="#666666"><strong>Tipo da Id. Estrangeira:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="tipoIdentificacaoEstrangeira" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe o tipo da identificação estrangeira da empresa associada ao imóvel"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="30"/>
                          <xfweb:attribute name="size" value="30"/>
                          <xfweb:attribute name="id" value="tipoIdentificacaoEstrangeira"/>
                          <xfweb:attribute name="value" value="REQUEST.tipoIdentificacaoEstrangeira" />
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field></td>
                    </tr>
                    <tr id="trIdentificacaoEstrangeira" style="display:none">
                      <td nowrap><div align="right"> <font color="#666666"><strong> Identifica&ccedil;&atilde;o Estrangeira:</strong></font>&nbsp; </div></td>
                      <td colspan="2" nowrap><xfweb:field name="identificacaoEstrangeira" type="text">
                          <xfweb:attribute name="validationmsg" value="Informe a identificação estrangeira da empresa associada ao imóvel"/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="20"/>
                          <xfweb:attribute name="id" value="identificacaoEstrangeira"/>
                          <xfweb:attribute name="value" value="REQUEST.identificacaoEstrangeira" />
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field></td>
                    </tr>
                    <tr>
                    <td><div align="right"><font color="#666666"><strong>Senha:</strong></font>&nbsp;&nbsp;</div></td>
                      <td nowrap="nowrap"><xfweb:field name="Password" type="password">
                          <xfweb:attribute name="validationmsg" value="Informe a senha de acesso."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="20"/>
                          <xfweb:attribute name="size" value="20"/>
                          <xfweb:attribute name="id" value="Password"/>
                        </xfweb:field></td>
                      <td width="38%">
                      <table border="0" cellspacing="0" cellpadding="0" align="left">
                      <tr onselectstart="return false" onClick="xFWeb.formSubmit('UserLoginGhost')" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
                        <td width="12"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                        <td class="cursortext"  width="46" align="center"><span><nobr>Entrar </nobr></span></td>
                        <td width="18"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                      </tr>
                      </table>
<!-- ************* BOTÃO TEMPORÁRIO PARA DESENVOLVIMENTO ************* -->
<% 
	if (request.getRemoteAddr().startsWith("127.0.0.1") || request.getRemoteAddr().startsWith("0:0:0:0:0:0:0:1")) {
%>
<script>
function setUsuarioSenha(){
    if (document.getElementById('tipoIdentificacao').value == 0) {			
        document.getElementById('cpf').value = '878.935.921-68';
        document.getElementById('Password').value = '321654';
    } else if (document.getElementById('tipoIdentificacao').value == 2) {
        document.getElementById('cnpj').value = '36.767.776/0001-89';
        document.getElementById('Password').value = '123456';
    }
    xFWeb.formSubmit('UserLoginGhost');
}
</script>
                      <table border="0" cellspacing="0" cellpadding="0" align="left">
                      <tr onselectstart="return false" onClick="setUsuarioSenha()" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
                        <td width="12"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                        <td class="cursortext"  width="46" align="center">SGI</td>
                        <td width="18"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                      </tr>
                      </table>
<%
	}
%>
<!-- ************* \ BOTÃO TEMPORÁRIO PARA DESENVOLVIMENTO ************* --></td>
                    </tr>
                    <tr>
                      <td colspan="3" style="padding-top: 15px"></td>
                    </tr>
                  </table>
                  </td>
              </tr>
            </table></td>
          <td width="100%" valign="middle" style="padding-right:20px">&nbsp;</td>
          <td><div align="center"><img src="${pageContext.request.contextPath}/jsp/core/imgs/softspacer.gif" width="12" height="391" align="right"></div></td>
          <td width="100%" style="padding-left:20px">&nbsp;</td>
        </tr>
      </table>
      </td>
  </tr>
  <tr>
    <td><div style="padding-bottom: 10px" align="center">
        <div style="padding-bottom: 10px" align="center"> Copyright &copy; 2008 <a href="http://www.imasul.ms.gov.br" target="_blank">IMASUL</a>. Todos os Direitos Reservados.
          <input type="submit" value="" name="tmpSubmitOculto" style="width:0px;height:0px">
        </div>
      </div></td>
  </tr>
</table>

<script>changeLogin();</script>
<script>changeLoginGhost();</script>

</xfweb:form>
</BODY>
</HTML>
</xfweb:template>
