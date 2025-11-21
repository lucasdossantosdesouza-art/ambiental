<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="org.apache.commons.lang.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
	<title>  Localizar Unidade de Conserva&ccedil;&atilde;o</title>
	<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<xfweb:method name="items" method="TipoUnidadeConservacao.findAll" sort="nome" pagesize="99999"/>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<form action="Default.jsp" method="get">
<input type="hidden" name="title" value="<%=request.getParameter("title")%>">
<input type="hidden" name="ModId" value="<%=request.getParameter("ModId")%>">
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
<!-- TÍTULO SUB MÓDULO -->

<!-- /TÍTULO MÓDULO -->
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
          <td width="96%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span class="titleSubModule"> Localizar Unidade de Conserva&ccedil;&atilde;o</span><br>
            Informe um dos campos abaixo para localizar a unidade de conserva&ccedil;&atilde;o desejada.<br></td>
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
                      <td width="14%" nowrap> <div align="right">Nome</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="nome" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o nome para pesquisa."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="40"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 
					  </td>
                    </tr>

					<tr> 
                      <td width="14%" nowrap> <div align="right">Categoria</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="tipoUnidadeConservacao.pkTipoUnidadeConservacao" type="select-one" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o campo [Categoria]."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="optiontitle" value=""/>
                           <xfweb:attributes-method method="items" text="nome" value="pkTipoUnidadeConservacao"/>
                        </xfweb:field> 
					  </td>
                    </tr>

					<tr> 
                      <td width="14%" nowrap> <div align="right">&Aacute;mbito</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="ambito" type="select-one" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o campo [Âmbito]."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="optiontitle" value=""/>
                          <xfweb:attributes-options>
							<xfweb:option text="MUNICIPAL" value="0"/>
							<xfweb:option text="ESTADUAL" value="1"/>
							<xfweb:option text="FEDERAL" value="2"/>
                          </xfweb:attributes-options>
                        </xfweb:field> 
					  </td>
                    </tr>

					<tr> 
                      <td width="14%" nowrap> <div align="right">Grupo</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="grupo" type="select-one" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o campo [Grupo]."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="optiontitle" value=""/>
                          <xfweb:attributes-options>
							<xfweb:option text="PROTEÇÃO INTEGRAL" value="0"/>
							<xfweb:option text="USO SUSTENTÁVEL" value="1"/>
                          </xfweb:attributes-options>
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
<input style="width:0px;height:0px;position:absolute; left:-10px; top:-10px;" name="tmpSubmitOculto" value="" align="left" type="submit">
</form>
</body>
</html>

</xfweb:template>