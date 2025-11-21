<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
%>
<xfweb:template>
    <head>
    <title>Adicionar Atividade</title>
	<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xtree.js"></script>
	<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xmlextras.js"></script>
	<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xloadtree.js"></script>
	<link type="text/css" rel="stylesheet" href="../../core/js/xLoadTree/xtree.css" />
    <style>
BODY { border: 0; margin: 0; cursor: default; }
</style>
    <xfweb:xfaces name="template.head"/>
    </head>
	 <script>
	var defaultAction  = 'javascript:selectItem();';
	function newItem(){
		document.all['fkAtividade_on'].value = document.all['XFWEB_SELECTED_TREE_ITEM'].value;
		if (document.all['fkAtividade_on'].value!="") {
			xFWeb.formSubmit('FacadeInsertPessoaAtividade');

		}else{
			util.WindowExclamation("Selecione um item.");
		}
	}
	</script>
    <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

	
	
	<xfweb:form model="PessoaAtividade" facade="FacadeInsertPessoaAtividade" destiny="core/CloseWindow.jsp">
	
		<input type="Hidden" name="XFWEB_SELECTED_TREE_ITEM" id="XFWEB_SELECTED_TREE_ITEM" value=""> 
		
		<xfweb:field name="fkPessoa" type="hidden">
			<xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/>
		</xfweb:field>
		
		<xfweb:field name="fkAtividade" type="hidden">
			<xfweb:attribute name="value" value=""/>
		</xfweb:field>
      
	  <!-- MENU -->
      <table id=toolbar cellspacing="0">
        <tr>
          <td><table cellspacing="0">
              <tr>
                <td><xfweb:xfaces name="menu.button">
                    <xfweb:attribute name="name" value="btnSave"/>
                    <xfweb:attribute name="caption" value="Adicionar"/>
                    <xfweb:attribute name="description" value="Adicionar e Fechar"/>
					<xfweb:attribute name="action" value="newItem()"/>
                    <xfweb:attribute name="icon" value="plus.svg"/>
                  </xfweb:xfaces>
                </td>
                <td><xfweb:xfaces name="menu.button">
                    <xfweb:attribute name="name" value="btnCancel"/>
                    <xfweb:attribute name="caption" value="Cancelar"/>
                    <xfweb:attribute name="description" value="Cancelar e Fechar"/>
                    <xfweb:attribute name="action" value="window.close()"/>
                    <xfweb:attribute name="icon"  value="icon_close.svg"/>
                  </xfweb:xfaces>
                </td>
              </tr>
            </table></td>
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
          <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
              <tr>
                <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                    <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                      <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                      <td width="91%" align="center"> Adicionar Atividade </td>
                      <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    </tr>
                  </table></td>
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
      <table width="98%" border="0" cellspacing="0" cellpadding="0">
      <tr>
      <td width="10">&nbsp;</td>
      <td>
      <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
      <tr>

     <div id="divList" style=""> 
    <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0" height="100%"> 
      <tr> 
        <td align="left" valign="top"> <table width="93%" height="100%" border="0" align="center" cellpadding="0" cellspacing="0"> 
            <tr> 
              <td width="10" background="../../core/theme/Default/Menu/menu_empty.gif"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="2" height="1"></td> 
              <td width="1">&nbsp;</td> 
              <td width="100%" valign="top"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="1" height="5"> 

					<script type="text/javascript">

						webFXTreeConfig.rootIcon		= "../../core/imgs/xLoadTree/xp/folder.png";
						webFXTreeConfig.openRootIcon	= "../../core/imgs/xLoadTree/xp/openfolder.png";
						webFXTreeConfig.folderIcon		= "../../core/imgs/xLoadTree/xp/folder.png";
						webFXTreeConfig.openFolderIcon	= "../../core/imgs/xLoadTree/xp/openfolder.png";
						webFXTreeConfig.fileIcon		= "../../core/imgs/xLoadTree/xp/file.png";
						webFXTreeConfig.lMinusIcon		= "../../core/imgs/xLoadTree/xp/Lminus.png";
						webFXTreeConfig.lPlusIcon		= "../../core/imgs/xLoadTree/xp/Lplus.png";
						webFXTreeConfig.tMinusIcon		= "../../core/imgs/xLoadTree/xp/Tminus.png";
						webFXTreeConfig.tPlusIcon		= "../../core/imgs/xLoadTree/xp/Tplus.png";
						webFXTreeConfig.iIcon			= "../../core/imgs/xLoadTree/xp/I.png";
						webFXTreeConfig.lIcon			= "../../core/imgs/xLoadTree/xp/L.png";
						webFXTreeConfig.tIcon			= "../../core/imgs/xLoadTree/xp/T.png";

					<%
						session.setAttribute("XFWEB_METHOD_RESULT",null);
						Atividade root = Atividade.getRoot();
					%>

						var tree = new WebFXTree("<%=root.getNome()%>","","<%=root.getPkAtividade()%>");

					<%

					Iterator iAtividade = root.getSub();

					while (iAtividade.hasNext()){
						Atividade atividade = (Atividade) iAtividade.next();
						String nome = replace(atividade.getNome(),"\"","&quot;");
						nome = replace(nome,"'","&#8217;");
						String codigo = replace(atividade.getCodigo().toString(),"\"","&quot;");
						Iterator iExistSub = root.getSub();
							String icone = "";
							String iconeOpen = "";
						%>
						<%if (iExistSub.hasNext()) {%>
							tree.add(tree<%=atividade.getPkAtividade()%> = new WebFXLoadTreeItem("<%=codigo+" - "+nome%>", "CarregaArvore.jsp?OId=<%=atividade.getPkAtividade()%>","","","<%=icone%>","<%=iconeOpen%>","<%=atividade.getPkAtividade()%>"));
						<%}else{%>
							tree.add(new WebFXTreeItem("<%=codigo+" - "+nome%>","","","<%=icone%>","","<%=atividade.getPkAtividade()%>"));
					<%}}%> 

						document.write(tree);
					</script>				

					<%!
					String replace( String s, String f, String r )
					{
					   if (s == null)  return s;
					   if (f == null)  return s;
					   if (r == null)  r = "";

					   int index01 = s.indexOf( f );
					   while (index01 != -1)
					   {
						  s = s.substring(0,index01) + r + s.substring(index01+f.length());
						  index01 += r.length();
						  index01 = s.indexOf( f, index01 );
					   }
					   return s;
					}
					%>
				
				</td> 
            </tr> 
          </table></td> 
      </tr> 
    </table> 
</div> 

      </tr>
	  </table>
	  </td>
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
