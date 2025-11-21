<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="request" action="VIEW">
<head>
	<title>Localizar Evento ...</title>
	<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">


<form action="Default.jsp" method="get">
<input type="hidden" name="title" value="<%=request.getParameter("title")%>">
<input type="hidden" name="ModId" value="<%=request.getParameter("ModId")%>">
<input type="hidden" name="search" value="1">

<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Localizar"/>
						<xfweb:attribute name="description" value="Localizar"/>			
						<xfweb:attribute name="icon"  value="icon_search.svg"/>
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
          <td width="4%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/ModIcons/icon_so_search.svg" width="32" height="32" hspace="5"> </td>
          <td width="96%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span class="titleSubModule">Localizar Evento </span><br>
            Informe um dos campos abaixo para filtrar a listagem dos eventos da auditoria.<br>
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
<div id="tabDados"> 
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">					
                    <tr> 
                      <td width="14%" nowrap> <div align="right">Usu&aacute;rio:</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="fkUser" type="select-one" active="no"> 
                          <xfweb:attribute name="optiontitle" value=""/>
                          <xfweb:attribute name="validationmsg" value="Informe o usuário que realizou o evento."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attributes-model method="User.getUsers" text="name" value="pkUser"/>
						</xfweb:field> 
					  </td>
                    </tr>										
                    <tr> 
                      <td width="14%" nowrap> <div align="right">Computador (ID):</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="clientHost" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o texto de busca para computador."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="15"/>
                          <xfweb:attribute name="size" value="20"/>
                        </xfweb:field> 
					  </td>
                    </tr>		
                    <tr> 
                      <td width="14%" nowrap> <div align="right">ID do Objeto:</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="objectId" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a id do objeto."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="15"/>
                          <xfweb:attribute name="size" value="20"/>
                        </xfweb:field> 
					  </td>
                    </tr>	
                    <tr> 
                      <td width="14%" nowrap> <div align="right">Data/Hora Inicial :</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="dateStart" type="date-time" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a data/hora de início do período do evento."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="40"/>
                          <xfweb:attribute name="size" value="25"/>
                        </xfweb:field>  
					  </td>
                    </tr>				
                    <tr> 
                      <td width="14%" nowrap> <div align="right">Data/Hora T&eacute;rmino :</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="dateStop" type="date-time" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a data/hora de término do período do evento."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="40"/>
                          <xfweb:attribute name="size" value="25"/>
                        </xfweb:field>  
					  </td>
                    </tr>				


                    <tr> 
                      <td width="14%" nowrap> <div align="right">A&ccedil;&atilde;o:</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="facade" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o texto de busca para a ação"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="50"/>
                          <xfweb:attribute name="size" value="50"/>
                        </xfweb:field> 
					  </td>
                    </tr>			
					
                    <tr> 
                      <td width="14%" nowrap> <div align="right">Objeto:</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="model" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o texto de busca para o objeto."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="50"/>
                          <xfweb:attribute name="size" value="50"/>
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
</form>
</body>
</html>
</xfweb:security>
</xfweb:template>
