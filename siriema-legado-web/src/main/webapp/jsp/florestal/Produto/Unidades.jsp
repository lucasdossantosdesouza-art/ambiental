<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
	<xfweb:method name="items" method="ProdutoUnidade.findAll" pagesize="10" sort="unidade.nome" >
		<xfweb:filter name="produto.pkProduto" value="${param.OId}" type="Integer"/>
	</xfweb:method>

<HTML>
<head>
	<title> Produto</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>

<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<div id="tamanho">

        <table width="100%" border="0" cellspacing="0" cellpadding="0" style="margin-top: 30px">
          <tr>
            <%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
          </tr>
          <tr>
            <%--<td width="10">&nbsp;</td>--%>
            <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center" style="position: relative; margin-top: 20px">
                <tr>
                  <td width="16%" align="left" valign="baseline" nowrap><table style="height: 100%; position: relative; left: 10px" width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
                      <tr>
                        <%--<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                        <td width="91%" align="center">Unidades</td>
                        <%--<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
                      </tr>
                    </table></td>
                  <td width="84%" align="left" nowrap><!-- MENU SUB MÓDULO -->
                    <table id=toolbar cellspacing=0 style="height:auto; position: absolute; top: -35px;">
                      <tbody>
                        <tr>
                          <td><table cellspacing=0 style="height:auto;">
                              <tbody>
                                <tr onselectstart="return false">
								<td>
								  <xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnNew"/>
									<xfweb:attribute name="caption" value="Novo"/>
									<xfweb:attribute name="description" value="Novo Produto"/>			
									<xfweb:attribute name="action" value="xFWeb.openWindow(500,176,'NewProdutoUnidade.jsp?OId='+request.getQueryString('OId'))"/>			
									<xfweb:attribute name="icon" value="icon_new.svg"/>
								  </xfweb:xfaces>
								</td>
								<td>
								  <xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnDelete"/>
									<xfweb:attribute name="caption" value="Excluir"/>
									<xfweb:attribute name="description" value="Excluir Produto"/>			
									<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'DeleteProdutoUnidade.jsp','items')"/>			
									<xfweb:attribute name="icon" value="icon_disable.svg"/>
								  </xfweb:xfaces>
								</td>
                                </tr>
                              </tbody>
                            </table></td>
                        </tr>
                      </tbody>
                    </table>
                    <!-- / MENU SUB MÓDULO -->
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
        <table width="98%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="10">&nbsp;</td>
            <td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
                <tr>
                  <td><!-- CABEÇALHO LISTAGEM -->
                    <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
                      <tr>
                        <td nowrap>
						  <xfweb:xfaces name="grid.header">
                            <xfweb:attribute name="search" value="items"/>
                            <xfweb:attribute name="column" value="simbolo"/>
                            <xfweb:attribute name="caption" value="Simbolo"/>
                          </xfweb:xfaces>
                        </td>
                        <td nowrap>
						  <xfweb:xfaces name="grid.header">
                            <xfweb:attribute name="search" value="items"/>
                            <xfweb:attribute name="column" value="nome"/>
                            <xfweb:attribute name="caption" value="Nome"/>
                          </xfweb:xfaces>
                        </td>
                      </tr>
                    </table>
                    <!-- / CABEÇALHO LISTAGEM -->
					<!-- REGISTROS -->	
					<div style="height:180;overflow-y:auto"> 
					  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
					   <xfweb:method-result method="items"> 
						<tr ondblclick="xFWeb.openWindow(480,232,'DeleteProdutoUnidade.jsp?OId=<xfweb:objectAttribute name="pkProdutoUnidade"/>');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkProdutoUnidade"/>"> 
						  <td width="10%" nowrap><nobr><xfweb:objectAttribute name="unidade.simbolo"/></nobr></td>
						  <td width="80%" nowrap><nobr><xfweb:objectAttribute name="unidade.nome"/></nobr></td>
						</tr>
						<tr>
							<td height="1" colspan="2" width="100%" class="separatorLine"></td>
						</tr>
					  </xfweb:method-result> 
					  </table>  
					<!-- / REGISTROS -->
					<!-- SEM REGISTRO -->
					<xfweb:method-no-result method="items"> 
						<TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
							<TR>
								<TD align="center" height="50" width="100%">
									Não existem itens cadastrados.
								</TD>
							</TR>
						  </table>
					</xfweb:method-no-result> 			
					<!-- / SEM REGISTRO -->			
                    <!-- RODAPÉ -->
                    <xfweb:method-pagination method="items" caption="registro(s)"/>
                    <!-- / RODAPÉ -->
					</div>
                  </td>
                </tr>
              </table></td>
          </tr>
		  
        </table>
		
 </div>
	<script language="JavaScript" type="text/javascript">
		parent.document.getElementById("iUnidade").height = document.getElementById("tamanho").scrollHeight;
	</script>
  </body>
</html>
</xfweb:template>

