<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.Produto" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%
	String fkDestinatario = null;
	String fkRemetente = null;
	if(request.getSession(true).getAttribute("fkDestinatario") != null && !request.getSession(true).getAttribute("fkDestinatario").equals("")){
		fkDestinatario = (String)request.getSession(true).getAttribute("fkDestinatario");
	}
	if(request.getSession(true).getAttribute("fkRemetente") != null && !request.getSession(true).getAttribute("fkRemetente").equals("")){
		fkRemetente = (String)request.getSession(true).getAttribute("fkRemetente");
	}
%>
<xfweb:template>

<head>
	<title></title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript" type="text/javascript" src="js/Tmf.js"></script>
<xfweb:method name="itemsProduto" method="Produto.findAllPlus" sort="nome" pagesize="9999">
	<xfweb:filter name="status" value="<%=Produto.Status.Habilitado %>" />
</xfweb:method>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="ProdutoTmf" facade="FacadeAdicionaProdutoTmf" destiny="core/CloseWindow.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnAdcionar"/>
						<xfweb:attribute name="caption" value="Adicionar"/>
						<xfweb:attribute name="description" value="Adicionar Produto"/>
						<xfweb:attribute name="action" value="adicionar();"/>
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
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Produto da TMF </td>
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
			  <table width="100%" border="0" cellspacing="0" cellpadding="0" bgcolor="#EEEEEE" style="color:#026e02">
                	<tr height="20px">
                        <td style="font-weight:bold;">
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Atenção! Os tipos de origem mudaram. <a href="imgs/TIPOS DE ORIGEM.pdf" target="_blank">Clique aqui</a> para mais informações.
                        </td>
                    </tr>
					<tr>
						<td colspan="2" background="../../core/theme/Default/dg_bottom_shadow.gif"  height="4"></td>
					</tr>
                </table>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							<input type="hidden" name="fkDestinatario_on" value="<%=fkDestinatario!=null?fkDestinatario:""%>"/> 
							<input type="hidden" name="fkRemetente_on" value="<%=fkRemetente!=null?fkRemetente:""%>"/> 
							<xfweb:field name="produto" type="hidden">
								<xfweb:attribute name="value" value=""/>
								<xfweb:attribute name="id" value="produto"/>
							</xfweb:field>
							<xfweb:field name="unidade" type="hidden">
								<xfweb:attribute name="value" value=""/>
								<xfweb:attribute name="id" value="unidade"/>
							</xfweb:field>
							<xfweb:field name="origem" type="hidden">
								<xfweb:attribute name="value" value=""/>
								<xfweb:attribute name="id" value="origem"/>
							</xfweb:field>
							<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
								<tr>
								  <td width="16%" nowrap> <div align="right">Produto&nbsp;</div></td>
								  <td>&nbsp; 
														
									<xfweb:field name="fkProduto" type="select-one"> 
									  <xfweb:attribute name="validationmsg" value="Informe o campo Produto"/>
									  <xfweb:attribute name="mask" value="SELECTED"/>
									  <xfweb:attribute name="required" value="yes"/>
									  <xfweb:attribute name="optiontitle" value=""/>
									  <xfweb:attribute name="id" value="fkProduto"/>
									  <xfweb:attribute name="onchange" value="carregaUnidade(this.value);"/>
									  <xfweb:attribute name="value" value="REQUEST.fkProduto"/>	
									  <xfweb:attributes-method method="itemsProduto" text="nome" value="pkProduto"/>
									</xfweb:field> 

								  </td>
								</tr>
								<iframe src="combo-unidade.jsp" frameborder="0" width="100%" height="20" style="display:none;" id="iframeUnidade"></iframe>

								<iframe src="combo-origem.jsp" frameborder="0" width="100%" height="20" style="display:none;" id="iframeOrigem"></iframe>

								<tr> 
								  <td width="16%" nowrap> <div align="right">Unidade&nbsp;</div></td>
								  <td>
									 <div id="divUnidade" style="padding:2px 5px 1px 6px;"></div>
								  </td>
								</tr>

								<tr> 
								  <td width="16%" nowrap> <div align="right">Tipo Origem&nbsp;</div></td>
								  <td>
									 <div id="divOrigem" style="padding:2px 5px 1px 6px;"></div>
								  </td>
								</tr>
								<tr> 
								  <td width="16%" nowrap> <div align="right">Volume&nbsp;</div></td>
								  <td>&nbsp; 				  	                 		
									<xfweb:field name="volume" type="text"> 
									  <xfweb:attribute name="validationmsg" value="Informe o campo Volume"/>
									  <xfweb:attribute name="optiontitle" value=""/>
									  <xfweb:attribute name="mask" value="REAL"/>
									  <xfweb:attribute name="required" value="yes"/>
									  <xfweb:attribute name="id" value="volume"/>
									  <xfweb:attribute name="size" value="15"/>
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
	</xfweb:form>
<!-- / DIV TAB -->
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
	<%	if(session.getAttribute("XFWEB_MESSAGE") != null){%>
		exception();
	<%}%>
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
