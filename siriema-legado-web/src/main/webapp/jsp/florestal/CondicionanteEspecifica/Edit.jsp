<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<xfweb:template>
<html>
<head>
	<title> Editar Condicionante Espec&iacute;fica</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
<script>
function reload() {
	var numeroAba = '4';
	var pos = window.opener.location.href.indexOf('&numeroAba='); 
	if(pos != -1) {
		window.opener.location.href = window.opener.location.href.substring(0, pos) + "&numeroAba=" + numeroAba;
	} else {
		window.opener.location.href += "&numeroAba=" + numeroAba;
	}
}

<c:if test="${param.saved == 'ok'}">
	reload();	
</c:if>
</script>
<%
	//** RECUPERA PROCESSO
	Integer pkCondicionanteEspecifica = new Integer(request.getParameter("OId"));
	CondicionanteEspecifica condicionanteEspecifica = CondicionanteEspecifica.findByPrimaryKey(pkCondicionanteEspecifica);
%>

</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="CondicionanteEspecifica" facade="FacadeUpdateCondicionanteEspecifica" destiny="">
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
						<xfweb:attribute name="action" value="window.close()"/>			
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
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Editar Condicionante Espec&iacute;fica </td>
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
                      <td width="5%" nowrap> <div align="right">N&uacute;mero&nbsp;</div></td>
                      <td style="padding-left: 5px; padding-right: 5px;"> 
				  	    <xfweb:field name="numero" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o número da condicionante"/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="5"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    
                    <tr> 
                      <td width="5%" nowrap> <div align="right">Título&nbsp;</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="titulo" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o título da condicionante"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="135"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    <tr></tr><tr></tr><tr></tr><tr></tr>
					<tr>
						<td width="5%" nowrap>
							<div align="right">Autor&nbsp;</div>
							</td>
							<td>&nbsp; <strong> <%
								if (condicionanteEspecifica != null && condicionanteEspecifica.getTecnico() != null) {
									out.print(condicionanteEspecifica.getTecnico().getNomePessoa());}
								else{
									out.print("--");
								}%> </strong></td>
						</tr>
                    <tr></tr><tr></tr><tr></tr><tr></tr>
                    <tr> 
                      <td width="5%" nowrap valign="center" > <div align="right">Texto&nbsp;</div></td> 
                       <td>&nbsp; <xfweb:field name="texto" type="textarea"> 
                          <xfweb:attribute name="validationmsg" value="Favor informar o Texto da Condicionante."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="rows" value="32"/>
                          <xfweb:attribute name="cols" value="137"/>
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
</xfweb:template>
