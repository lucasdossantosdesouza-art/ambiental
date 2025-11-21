<%@ page import="br.com.nexen.florestal.model.*,java.util.*,java.util.regex.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
  <head>
  <title>Atividade Potencialmente Poluidora</title>
  <style>
BODY { border: 0; margin: 0; cursor: default; }
</style>
<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xtree.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xmlextras.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/xLoadTree/xloadtree.js"></script>
<script type="text/javascript" src="js/AtividadePotencialmentePoluidora.js"></script>
<link type="text/css" rel="stylesheet" href="../../core/js/xLoadTree/xtree.css" />

<style type="text/css">

body {
	background:	white;
	color:		black;
}

</style>
  <xfweb:xfaces name="template.head"/>
  </head>

  <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onUnload="fechar();">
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
                <xfweb:attribute name="caption" value="Fechar"/> 
                <xfweb:attribute name="description" value="Fechar"/> 
                <xfweb:attribute name="action" value="window.close()"/> 
                <xfweb:attribute name="icon"  value="icon_close.svg"/>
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
	AtividadePotencialmentePoluidora root = AtividadePotencialmentePoluidora.getRoot();
%>
var tree = new WebFXTree("<%=root.getNomeCompleto()%>","","<%=root.getPkAtividadePotencialmentePoluidora()%>");
<%
Iterator iSub = root.getSub();
while (iSub.hasNext()){
	AtividadePotencialmentePoluidora atividadePotencialmentePoluidora = (AtividadePotencialmentePoluidora)iSub.next();
	String nome = replace(atividadePotencialmentePoluidora.getNomeCompleto(),"\"","&quot;");
	nome = replace(nome,"'","&#8217;");
	nome = replace(nome,"&","&amp;");
	nome = replace(nome,"-","&#8211;");
	nome = replace(nome,"<","&#60;");
	nome = replace(nome,">","&#62;");

	Iterator iExistSub = root.getSub();
		String icone = "";
		String iconeOpen = "";
	%>
	<%if (iExistSub.hasNext()) {

		%>	
		tree.add(tree<%=atividadePotencialmentePoluidora.getPkAtividadePotencialmentePoluidora()%> = new WebFXLoadTreeItem("<%=nome%>", "CarregaArvore.jsp?OId=<%=atividadePotencialmentePoluidora.getPkAtividadePotencialmentePoluidora()%>","","","<%=icone%>","<%=iconeOpen%>","<%=atividadePotencialmentePoluidora.getPkAtividadePotencialmentePoluidora()%>"));

	<%}else{%>
		tree.add(new WebFXTreeItem("<%=nome%>","","","<%=icone%>","","<%=atividadePotencialmentePoluidora.getPkAtividadePotencialmentePoluidora()%>"));
	<%}%>

<%}%> 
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
					<iframe src="processa-arvore.jsp" width="100%" frameborder="0" scrolling="no" height="100" id="iframe" style="display:none"></iframe>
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