<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false"> 
<head>
<title>Localizar Pessoa</title>
<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style>
<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<form name="frmSearch" action="SearchObjectListRepresentante2.jsp" method="get" onSubmit="return Validation.isValid(this);"> 
  <input type="hidden" name="title" value="<%=request.getParameter("title")%>"> 
<!-- MENU SUB MÓDULO -->
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>
		  <xfweb:xfaces name="menu.submit">
		  	<xfweb:attribute name="name" value="btnSearch"/>
			<xfweb:attribute name="caption" value="Localizar"/>
			<xfweb:attribute name="description" value="Pesquisar pessoa..."/>			
			<xfweb:attribute name="icon"  value="icon_search.svg"/>
		  </xfweb:xfaces>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
            <xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
			<xfweb:attribute name="icon"  value="icon_update.svg"/>
		  </xfweb:xfaces>
		</td>
        </tr>
        </tbody>
      </table>
    </td>
  </tr>
  </tbody>
</table>
<!-- / MENU SUB MÓDULO -->



  <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
    <tr> 
      <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td> 
    </tr> 
    <tr> 
      <td width="10">&nbsp;</td> 
      <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td width="4%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/ModIcons/icon_so_search.svg" width="32" height="32" hspace="5"> </td>
          <td width="96%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span class="titleSubModule">Localizar Pessoa </span><br>
            Informe um dos campos abaixo para localizar uma pessoa.<br></td>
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

    <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
      <tr> 
        <td width="10">&nbsp;</td> 
        <td> <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center"> 
            <tr> 
              <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left"> 
                  <tr> 
                    <td width="125" nowrap> <div align="right">Nome:</div></td> 
                    <td>&nbsp;
					
				  	                 		
				  	    <xfweb:field name="nome" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Favor informar o nome da pessoa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="40"/>
                          <xfweb:attribute name="size" value="40"/>
                        </xfweb:field> 
											
					</td> 
                  </tr> 
                  <tr>
                    <td align="right" nowrap>&nbsp;CPF:</td>
                    <td nowrap>&nbsp;
				  	    <xfweb:field name="cpf" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Favor digitar o CPF da pessoa. Informe no padrão: 999.999.999-99"/>
                          <xfweb:attribute name="mask" value="CPF"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="size" value="14"/>
                    </xfweb:field>	&nbsp;<strong><font color="#CC0000">*</font></strong> Informe o campo no padr&atilde;o: <strong>999.999.999-99</strong> </td>
                  </tr>
                  <tr>
                    <td align="right" nowrap>&nbsp;Número do Passaporte:</td>
                    <td nowrap>&nbsp;
				  	    <xfweb:field name="passaporte" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Favor digitar o Número do Passaporte da pessoa."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="size" value="14"/>
						</xfweb:field>	
					</td>
                  </tr>
                </table></td> 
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

  </form> 
</body>
</html>
</xfweb:template>