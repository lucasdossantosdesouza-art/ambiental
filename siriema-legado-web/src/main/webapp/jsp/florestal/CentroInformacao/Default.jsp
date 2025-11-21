<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="request" action="VIEW" notification="no">
<HTML>
<head>
	<title> Centro de Informa&ccedil;&atilde;o</title>
	<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xtree.js"></script>
	<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xmlextras.js"></script>
	<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xloadtree.js"></script>
	<link type="text/css" rel="stylesheet" href="../../core/js/xLoadTree/xtree.css" />
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>
<script>
var defaultAction  = 'javascript:selectItem();';

function editItem(){
	OId = document.all['XFWEB_SELECTED_TREE_ITEM'].value;
	if (OId!="") {
		xFWeb.openWindow(480,160,'Edit.jsp?OId='+OId+'&ModId='+request.getQueryString('ModId'));
	}else{
		util.WindowExclamation("Selecione um item para edição.");
	}
}
function newItem(){
	OId = document.all['XFWEB_SELECTED_TREE_ITEM'].value;
	if (OId!="") {
		xFWeb.openWindow(480,160,'New.jsp?ItemId='+OId+'&ModId='+request.getQueryString('ModId'));
	}else{
		util.WindowExclamation("Selecione um item principal.");
	}
}
function deleteItem(){
	OId = document.all['XFWEB_SELECTED_TREE_ITEM'].value;
	if (OId!="") {
		xFWeb.openWindow(380,150,'Delete.jsp?OId='+OId+'&ModId='+request.getQueryString('ModId'));
	}else{
		util.WindowExclamation("Selecione um item para exclusão.");
	}
}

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

</script>
<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<input type="Hidden" name="XFWEB_SELECTED_TREE_ITEM" id="XFWEB_SELECTED_TREE_ITEM" value=""> 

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
		<xfweb:security type="request" action="INSERTUNIQUENAME" notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Novo"/>
			<xfweb:attribute name="description" value="Novo Centro de Informação"/>			
			<xfweb:attribute name="action" value="newItem()"/>			
			<xfweb:attribute name="icon" value="icon_new.svg"/>
		  </xfweb:xfaces>
		</xfweb:security> 
		</td>
        <td>
		<xfweb:security type="request" action="UPDATEUNIQUENAME" notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnEdit"/>
			<xfweb:attribute name="caption" value="Editar"/>
			<xfweb:attribute name="description" value="Editar Centro de Informação"/>			
			<xfweb:attribute name="action" value="editItem()"/>			
			<xfweb:attribute name="icon" value="icon_edit.svg"/>
		  </xfweb:xfaces>
		</xfweb:security> 
		</td>
        <td>
		<xfweb:security type="request" action="DELETE" notification="no">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnDelete"/>
            <xfweb:attribute name="caption" value="Excluir"/>
			<xfweb:attribute name="description" value="Excluir Centro de Informação"/>			
			<xfweb:attribute name="action" value="deleteItem()"/>			
			<xfweb:attribute name="icon" value="icon_disable.svg"/>
		  </xfweb:xfaces>
		</xfweb:security> 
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

<!-- TÍTULO SUB MÓDULO -->
<xfweb:xfaces name="submodule.title">
	<xfweb:attribute name="title" value="REQUEST.title"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->

<!-- CABEÇALHO LISTAGEM --> 
  <table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">  
      <td width="100%" nowrap> 
	    <xfweb:xfaces name="grid.header"> 
          <xfweb:attribute name="caption" value="Centro de Informação"/> 
        </xfweb:xfaces> </td> 
    </tr> </table> 
<!-- / CABEÇALHO LISTAGEM --> 

<div id="divList" style=""> 
    <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0" height="100%"> 
      <tr> 
        <td align="left" valign="top"> <table width="93%" height="100%" border="0" align="center" cellpadding="0" cellspacing="0"> 
            <tr> 
              <td width="10" background="../../core/theme/Default/Menu/menu_empty.gif"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="2" height="1"></td> 
              <td width="1">&nbsp;</td> 
              <td width="100%" valign="top"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="1" height="5"> 
<%
session.setAttribute("XFWEB_METHOD_RESULT", null);
CentroInformacao root = CentroInformacao.getRoot();
XContext.logger.debug(root);
if (root != null) {
%>
	<script type="text/javascript">
	var tree = new WebFXTree("<%=root.getNome()%>", "", "<%=root.getPkCentroInformacao()%>");
<%
	Iterator<CentroInformacao> iCentroInformacao = root.getSub();

	while (iCentroInformacao.hasNext()) {
		CentroInformacao centroInformacao = (CentroInformacao) iCentroInformacao.next();
		String nome = replace(centroInformacao.getNomeCompleto(), "\"", "&quot;");
		XContext.logger.debug("NOME :" + nome);
		nome = replace(nome, "'", "&#8217;");
		Iterator<CentroInformacao> iExistSub = root.getSub();
		String icone = "";
		String iconeOpen = "";
		if (iExistSub.hasNext()) {
%>
			tree.add(tree<%=centroInformacao.getPkCentroInformacao()%> = new WebFXLoadTreeItem("<%=nome%>", "CarregaArvore.jsp?OId=<%=centroInformacao.getPkCentroInformacao()%>", "", "", "<%=icone%>", "<%=iconeOpen%>", "<%=centroInformacao.getPkCentroInformacao()%>"));
<%
		} else {
%>
			tree.add(new WebFXTreeItem('<%=nome%>', "", "", '<%=icone%>', '', '<%=centroInformacao.getPkCentroInformacao()%>'));
<%
		}
	}
%>
	document.write(tree);
	</script>	
<%
} else {
%>
	<br><br><center>N&atilde;o existem itens cadastrados.</center>
<%
}
%>		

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

<!-- RODAPÉ --> 
<table width="100%" height="1" border="0" cellspacing="0" cellpadding="0" style="border-top:1px gray solid"> 
<tr> 
  <td> <table id=toolbar cellspacing="0" width="100%" border="0"> 
	  <tr> 
		<td align="center"> <table cellspacing="0" width="100%"> 
			<tr> 
			  <td width="100%" height="20"><div id="divSelected"></div></td> 
			</tr> 
		  </table></td> 
	  </tr> 
	</table></td> 
</tr> 
</table> 
<!-- / RODAPÉ --> 
	
</body>
</HTML>
</xfweb:security>
</xfweb:template>