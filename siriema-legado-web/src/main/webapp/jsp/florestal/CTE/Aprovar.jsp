<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>

<%
	//** RECUPERA CAF E PESSOA
	Cte cte = Cte.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Pessoa pessoa = cte.getPessoa();

%>	

<%if (cte != null) {%>
<xfweb:method name="items" method="CteAtividadePotencialmentePoluidora.findAll" sort="pkCteAtividadePotencialmentePoluidora" pagesize="9999999">
	<xfweb:filter name="fkCte" value="<%=cte.getPkCte() %>"/>
	<xfweb:filter name="data" value="<%=new Date() %>"/>
</xfweb:method>
<%}%>

<xfweb:method name="docs" method="CTEDocumento.findAll" sort="pkCTEDocumento" pagesize="9999999">
	<xfweb:filter name="cte.pkCte" value="<%=cte.getPkCte()%>"/>
</xfweb:method>

<xfweb:template>
<xfweb:security type="request" action="APROVARCTE" notification="yes">
<html>
	<head>
    	<title>Aprovar CTE</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<%if(!cte.getStatus().equals(Cte.PENDENTE)){ %>

    <body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="window.resizeTo(380,220);">
		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >
			<tr>
				<td colspan="2" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="2" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td width="20%" ><div align="center"><img src="../../core/theme/Default/sysDialogImages/Exclamation.svg" width="64" height="64"></div></td>
		        <td style=" padding-right: 12px;"><b>O Cadastro T&eacute;cnico Estadual j&aacute; est&aacute; Ativo.<br></b></td>
			</tr>
			<tr valign="middle">
				<td style="border-top:1px gray solid" colspan="2" height="45" >
					<table border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td>
								<table border="0" cellspacing="0" cellpadding="0" align="left">
									<tr onselectstart="return false" onClick="javascript:window.close();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
										<td><img src="../../core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
										<td width="35" align="center" nowrap="nowrap"  class="cursortext"><span><nobr>Ok</nobr></span></td>
										<td><img src="../../core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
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
	<xfweb:form model="Cte" facade="FacadeAprovarCte" destiny="core/CloseWindow.jsp">

		<xfweb:field name="pkCte" type="hidden">
			<xfweb:attribute name="value" value="<%=request.getParameter("OId")%>"/>
		</xfweb:field>

		<xfweb:field name="pessoa.pkPessoa" type="hidden">
			<xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/>
		</xfweb:field>

		<!-- MENU -->
		<table id="toolbar" cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.submit">
								<xfweb:attribute name="name" value="btnAprovar"/>
								<xfweb:attribute name="caption" value="Aprovar CTE"/>
								<xfweb:attribute name="description" value="Aprovar CTE"/>
								<xfweb:attribute name="id" value="btnAprovar"/>
								<xfweb:attribute name="icon" value="button_yes.gif"/>						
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
        		<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td height="6" colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
                                        <td align="left" nowrap="nowrap" background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
                                            <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                                                <tr onClick="xFWeb.Tab(tabAba,tabDados,1)" id="tabAba">
                                                    <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
                                                    <td width="91%" align="center">Dados do CTE</td>
                                                    <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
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
      <!-- / DIV TAB -->

	<div id="tabDados" class="tabDataDiv">
		<%@ include file="CTE.jsp"%>				
	</div>

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
		</tr>
		<tr>
			<td width="10">&nbsp;</td>
			<td> 
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td align="left" nowrap="nowrap" background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr  >
									<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td>
									<td width="91%" align="center" >Documentos Requisitados</td>
									<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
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


	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="10">
					<tr>
						<td> 
							<!-- REGISTROS -->
							<table class="tabshadow" border="0" width="100%" cellspacing="0" cellpadding="2">
								<xfweb:method-result method="docs">
									<tr>
										<td width="5%">&nbsp;&nbsp;&nbsp;&nbsp;<xfweb:objectAttribute name="aprovado" /></td>
										<td nowrap="nowrap"><strong><xfweb:objectAttribute name="documento.nome" /></strong></td>
										<xfweb:security type="request" action="RECEBERDOCUMENTO" notification="no">
										<td align="right" style="padding:6px;">
											<table cellspacing="0" cellpadding="0" border="0" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" id="toolbar">
												<tr>
													<td title="Receber" height="100%" class="toolBarButton" onClick="xFWeb.openWindow(550,280,'Receber.jsp?ModId='+request.QueryString('ModId')+'&OId=<xfweb:objectAttribute name="pkCTEDocumento" />')"><img src="../../core/theme/Default/Icons/button_forward.gif" align="absMiddle">&nbsp;Receber</td>
												</tr>
											</table>						
										</td>
										</xfweb:security>
									</tr>
									<tr>
                                        <td height="1" width="100%" colspan="3" bgcolor="white"></td>
                                    </tr>
									<xfweb:objectAttribute name="cte.todosAprovados" />
								</xfweb:method-result>
							</table>  
							<!-- / REGISTROS -->

							<!-- SEM REGISTRO -->
							<table border="0" cellpadding="0" cellspacing="0" width="100%">
								<xfweb:method-no-result method="docs"> 
									<tr>
										<td align="center" height="50" width="100%">
										N&atilde;o existem itens cadastrados.
										</td>
									</tr>
								</xfweb:method-no-result>
							</table>
							<!-- / SEM REGISTRO -->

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
	
	</xfweb:form>
	</body>

	<!-- SELECIONA O PRIMEIRO TAB -->
	<script language="JavaScript">
		xFWeb.Tab(tabAba,tabDados,1);
	</script>
	<!-- / SELECIONA O PRIMEIRO TAB -->

	<%}%>
</html>
</xfweb:security>
</xfweb:template>


