<%@ page import="br.com.nexen.florestal.model.*,java.util.*,java.util.regex.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template authentication="false">
  <head>
  <title>Centro de Informa&ccedil;&atilde;o</title>
  <style>
BODY { border: 0; margin: 0; cursor: default; }
</style>
<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xtreepath.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xmlextras.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xloadtree.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/florestal/Etapa/js/CentroInformacao.js"></script>
<link type="text/css" rel="stylesheet" href="../../core/js/xLoadTree/xtree.css" />

<style type="text/css">

    body {
	background:	white;
	color:		black;
}

</style>
  <xfweb:xfaces name="template.head"/>
  </head>
  <script>
var defaultAction  = 'javascript:selectItem();';
var highlight = '';
function selectItem(sElementId,sText){
	//opener.document.getElementById('Tree<%=request.getParameter("fieldText")%>').value = sText;
    //opener.document.getElementById('<%=request.getParameter("field")%>').value = sElementId;
    putCentroInformacao(sElementId, sText);
}
/*
function setFocus(){
	window.focus();
}
window.onblur = setFocus;
*/


</script>
  <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU --> 
<table id=toolbar cellspacing=0>
  <tbody> 
  <tr> 
    <td> 
      <table cellspacing=0>
        <tbody> 
        <tr onselectstart="return false"> 
        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
            <td> 
			<xfweb:xfaces name="menu.button"> 
                <xfweb:attribute name="name" value="btnClose"/> 
                <xfweb:attribute name="caption" value="Selecionar"/> 
                <xfweb:attribute name="description" value="Selecione o Centro de Informação"/> 
                <!--xfweb:attribute name="action" value="window.close()"/-->
                <xfweb:attribute name="action" value="addCentroInformacao();"/>
                <xfweb:attribute name="icon" value="button_yes.gif"/> 
              </xfweb:xfaces> 
			  </td> 
        </tr>
        </tbody>
      </table>
    </td>
  </tr>
  </tbody>
</table> 
<!-- / MENU --> 
<div style="overflow:auto; width:529px; height:420px; position:absolute;">


			
  <table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0"> 
    <tr> 
      <td> <table width="100%" height="100%" border="0" align="center" cellpadding="12" cellspacing="0" class="tabbox"> 
          <tr> 
            <td valign="top"> <table width="100%" height="100%" border="0" align="left" cellpadding="0" cellspacing="0"> 
                <tr> 
                  <td valign="top">
				  
<script type="text/javascript">

/// XP Look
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
	CentroInformacao root = CentroInformacao.getRoot();

if (root != null && !root.getNome().equals("")) {
%>
	var tree = new WebFXTree("<%=root.getNome()%>","","<%=root.getPkCentroInformacao()%>");
<%
	Iterator iSub = root.getSub();
	while (iSub.hasNext()){
		CentroInformacao centroInformacao = (CentroInformacao)iSub.next();
		String nome = replace(centroInformacao.getNomeCompleto(),"\"","&quot;");
		nome = replace(nome,"'","&#8217;");
		Iterator iExistSub = root.getSub();
			String icone = "";
			String iconeOpen = "";
		%>
		<%if (iExistSub.hasNext()) {
	
			%>	
			tree.add(tree<%=centroInformacao.getPkCentroInformacao()%> = new WebFXLoadTreeItem("<%=nome%>", "CarregaArvore.jsp?OId=<%=centroInformacao.getPkCentroInformacao()%>","","","<%=icone%>","<%=iconeOpen%>","<%=centroInformacao.getPkCentroInformacao()%>"));
		<%}%>
	<%}%>
	document.write(tree);
<%} else {%>
	util.WindowExclamation("Consulta ao centro de informação não retornou resultados!");
	self.close();
<%}%>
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
        <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center"> 
          <tr> 
            <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
          </tr> 
        </table></td> 
    </tr> 
  </table>
</div>
</body>
</html>
</xfweb:template>