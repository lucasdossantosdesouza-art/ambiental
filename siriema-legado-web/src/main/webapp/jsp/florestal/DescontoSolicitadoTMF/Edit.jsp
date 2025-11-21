<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	//** RECUPERA O DESCONTO
	DescontoSolicitadoTMF desconto = DescontoSolicitadoTMF.findByPrimaryKey(new Integer(request.getParameter("OId")));
%>	

<xfweb:template>

<head>
	<title> Editar  Desconto Solicitado TMF</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<%if(desconto.getStatus().equals(new Integer(DescontoSolicitadoTMF.APROVADO))){ %>

    <body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="window.resizeTo(380,220);">
		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
			<tr>
				<td colspan="2" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="2" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td width=100 ><div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Exclamation.svg" width='64' height='64'></div></td>
		        <td style=" padding-right: 12px;"><b>Desconto Solicitado j&aacute; aprovado, n&atilde;o &eacute; poss&iacute;vel edit&aacute;-lo.<br></b></td>
			</tr>
			<tr valign="middle">
				<td style="border-top:1px gray solid" colspan="2" height="45" >
					<table border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td>
								<table border="0" cellspacing="0" cellpadding="0" align="left">
									<tr onselectstart="return false" onClick="javascript:window.close();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
										<td width="35" align="center" nowrap  class="cursortext"><span><nobr>Ok</nobr></span></td>
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
    </body>
    <%}else{%>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="DescontoSolicitadoTMF" facade="FacadeUpdate" destiny="core/CloseWindow.jsp">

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
			<td> 
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr> 
						<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
							<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
								<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
									<td width="91%" align="center"> Editar Desconto Solicitado TMF</td>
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
				</table>
			</td>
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
										<td width="16%" nowrap> <div align="right">Nome&nbsp;</div></td>
										<td>&nbsp;<b> <%=desconto.getTipoDescontoTMF().getNome()%></b></td>
									</tr>

									<tr> 
										<td width="16%" nowrap> <div align="right">Valor&nbsp;</div></td>
										<td>&nbsp; 		
											<xfweb:field name="valor" type="text"> 
												<xfweb:attribute name="validationmsg" value="Informe o valor do desconto"/>
												<xfweb:attribute name="mask" value="REAL"/>
												<xfweb:attribute name="required" value="yes"/>
												<xfweb:attribute name="maxlength" value="15"/>
												<xfweb:attribute name="size" value="20"/>
											</xfweb:field> 
										</td>
									</tr>

									<tr>
										<td width="16%"> <div align="right">Observa&ccedil;&atilde;o:&nbsp;</div></td>
										<td>&nbsp;
											<xfweb:field name="justificativa" type="textarea">
												<xfweb:attribute name="validationmsg" value="Informe a justificativa da alteração do valor."/>
												<xfweb:attribute name="mask" value="TEXT"/>
												<xfweb:attribute name="required" value="yes"/> 
												<xfweb:attribute name="rows" value="5"/>
												<xfweb:attribute name="cols" value="50"/>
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
	</body>
	 <%}%>

</html>
</xfweb:template>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
