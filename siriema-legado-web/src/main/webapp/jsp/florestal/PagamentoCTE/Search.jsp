<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="org.apache.commons.lang.*,br.com.nexen.florestal.model.*,br.com.nexen.florestal.util.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
	<title>  Localizar </title>
	<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<form action="Default.jsp" method="get">
<input type="hidden" name="title" value="<%=request.getParameter("title")%>">
<input type="hidden" name="ModId" value="<%=request.getParameter("ModId")%>">
<input type="hidden" name="OId" value="<%=request.getParameter("OId")%>">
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
          <td width="96%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span class="titleSubModule">Localizar Pagamento CTE</span><br>
            Informe um dos campos abaixo para localizar o pagamento desejado.<br></td>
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
							<table width="100%" border="0" cellspacing="2" cellpadding="0" align="left">
							
								<tr> 
									<td width="14%" nowrap> <div align="right">Trimestre</div></td>
									<td>&nbsp; 
										<xfweb:field name="trimestre" type="select-one" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe o status do pagamento"/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="id" value="trimestre"/>
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attributes-options>	
												<xfweb:option value="1" text="PRIMEIRO"/>
												<xfweb:option value="2" text="SEGUNDO"/>
												<xfweb:option value="3" text="TERCEIRO"/>
												<xfweb:option value="4" text="QUARTO"/>
											</xfweb:attributes-options>
										</xfweb:field> 
									</td>
								</tr>

								<tr> 
									<td width="14%" nowrap> <div align="right">Ano</div></td>
									<td>&nbsp; 
										<xfweb:field name="ano" type="select-one" active="no" load="no">
											<xfweb:attribute name="id" value="ano"/>
											<xfweb:attribute name="validationmsg" value="Informe o ano de referencia"/>
											<xfweb:attribute name="optiontitle" value=""/>
											<%
												Iterator anos = CalendarioUtil.getAnosPossiveisCTE();
											%>
											<xfweb:attributes-options>
												<% 
													while(anos.hasNext()){
														Integer anoAtual = (Integer) anos.next();
												%>
												<xfweb:option text="<%=anoAtual.toString()%>" value="<%=anoAtual.toString()%>"/>
												<%
													}
												%>
											</xfweb:attributes-options>
											<xfweb:attribute name="mask" value="SELECTED"/>
										</xfweb:field>
									</td>
								</tr>

								<tr>
									<td width="16%" nowrap><div align="right">Situação</div></td>
									<td>&nbsp;          
										<xfweb:field name="status" type="select-one" active="no"> 
											<xfweb:attribute name="validationmsg" value="Informe o status do pagamento"/>
											<xfweb:attribute name="mask" value="SELECTED"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="id" value="status"/>
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attributes-options>	
												<xfweb:option value="0" text="PENDENTE"/>
												<xfweb:option value="1" text="PAGO"/>
												<xfweb:option value="2" text="ATRASADO"/>
											</xfweb:attributes-options>
										</xfweb:field>  
									</td>
								</tr>

								<tr>
									<td width="16%" nowrap><div align="right">Data do Pagamento</div></td>
									<td>&nbsp;          
										<xfweb:field name="dataPagamento" type="date" active="no"> 
										<xfweb:attribute name="validationmsg" value="Informe a Data do Pagamento."/>
										<xfweb:attribute name="mask" value="DATE"/>
										<xfweb:attribute name="required" value="no"/>
										<xfweb:attribute name="id" value="dataPagamento"/>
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