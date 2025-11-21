<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="org.apache.commons.lang.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
	<title>  Localizar Im&oacute;vel</title>
	<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript" type="text/javascript" src="../Pais/js/Pais.js"></script>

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
						<xfweb:attribute name="description" value="Localizar Imóvel"/>			
						<xfweb:attribute name="icon"  value="icon_search.svg"/>
					  </xfweb:xfaces>
		  			</td>
		  			<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnCancel"/>
						<xfweb:attribute name="caption" value="Cancelar"/>
						<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
						<xfweb:attribute name="action" value="history.back()"/>			
						<xfweb:attribute name="icon"  value="icon_close.svg"/>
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
          <td width="96%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span class="titleSubModule">Localizar Im&oacute;vel</span><br>
            Informe um dos campos abaixo para localizar o Im&oacute;vel desejado.<br></td>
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
									<td width="14%" nowrap> <div align="right">Nome do Imóvel</div></td>
									<td>&nbsp; 
										<xfweb:field name="nome" type="text" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe o nome para pesquisa."/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="maxlength" value="80"/>
											<xfweb:attribute name="size" value="40"/>
										</xfweb:field> 
									</td>
								</tr>

								<iframe src="../Pais/combo-estado-pesquisa.jsp" frameborder="0" width="500" height="100" id="iframeEstado" style="display:none"></iframe>
								<iframe src="../Pais/combo-municipio-pesquisa.jsp" frameborder="0" width="500" height="100" id="iframeMunicipio" style="display:none"></iframe>

								<tr> 
									<td width="16%" nowrap> <div align="right">Pa&iacute;s&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="fkPais" type="select-one" active="no"> 
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="validationmsg" value="Informe o País."/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="id" value="pais"/>
											<xfweb:attribute name="onchange" value="changePaisPesquisa(this.value)"/>
											<xfweb:attributes-model method="Pais.findAll" text="nome" value="pkPais"/>
										</xfweb:field>
									</td>
								</tr>
								
								<tr id="displayComboEstado" style="display:block;">
									<td width="16%" nowrap ><div align="right">Estado/Prov&iacute;ncia&nbsp;</div></td>
									<td>
										<div id="divEstado" style="padding:2px 5px 1px 6px;"></div>	
									</td>
								</tr>
								
								<tr id="displayProvincia" style="display:none;"> 
									<td width="16%" nowrap> <div align="right">Estado/Prov&iacute;ncia&nbsp;</div></td>
									<td>&nbsp;      		 
										<xfweb:field name="provincia" type="text" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe a Província."/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="maxlength" value="50"/>
											<xfweb:attribute name="id" value="provincia"/>
											<xfweb:attribute name="size" value="30"/>
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 					
									</td>
								</tr>

								<tr id="displayComboMun" style="display:block;"> 
									<td width="16%" nowrap> 
										<div align="right">Munic&iacute;pio/Cidade&nbsp;</div>
									</td>
									<td>
										<div id="divMunicipio" style="padding:1px 5px 1px 6px;"></div>				
									</td>
								</tr>

								<tr id="displayCidade" style="display:none;"> 
									<td width="16%" nowrap> <div align="right">Munic&iacute;pio/Cidade&nbsp;</div></td>
									<td>&nbsp; 
										<xfweb:field name="cidade" type="text" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe a Cidade."/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="maxlength" value="50"/>
											<xfweb:attribute name="id" value="cidade"/>
											<xfweb:attribute name="size" value="30"/>
											<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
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