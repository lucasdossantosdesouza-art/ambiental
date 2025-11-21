<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#4" action="VIEW" notification="yes">
<HTML>
<head>
	<title>Listagem de Sistemas</title>
 	<SCRIPT language=javascript>tp='../../core/theme/Default/';highlight='rgba(143, 188, 143, 0.2)';</SCRIPT>
	<SCRIPT src="${pageContext.request.contextPath}/jsp/core/js/ModuleTree.js"></SCRIPT>
	<SCRIPT src="${pageContext.request.contextPath}/jsp/core/js/xIntranetModuleTreeCommon.js"></SCRIPT>
	<STYLE>.Convea-tree-container {
		PADDING-RIGHT: 0px; PADDING-LEFT: 0px; PADDING-BOTTOM: 0px; MARGIN: 0px; PADDING-TOP: 0px
	}
	.Convea-tree-item {
		PADDING-RIGHT: 0px; PADDING-LEFT: 0px; PADDING-BOTTOM: 0px; MARGIN: 0px; COLOR: black; PADDING-TOP: 0px
	}
	.Convea-tree-item-on {
		 BACKGROUND: rgba(143, 188, 143, 0.2); MARGIN-LEFT: 5px;  COLOR: black;
	}
	.Convea-tree-item A {
		MARGIN-LEFT: 5px; TEXT-DECORATION: none
	}
	.Convea-tree-item A:hover {
		MARGIN-LEFT: 5px; TEXT-DECORATION: underline
	}
	.Convea-tree-item A:active {
		BACKGROUND: rgba(143, 188, 143, 0.2); MARGIN-LEFT: 5px; COLOR: white; TEXT-DECORATION: none
	}
	.Convea-tree-item IMG {
		VERTICAL-ALIGN: middle
	}
	</STYLE>
	<xfweb:xfaces name="template.head"/>
</head>
<script>
var defaultAction  = 'javascript:selectModule();';
function selectModule(){
	document.getElementById('divModuleSelected').innerHTML = "&nbsp;<img src='../../core/theme/Default/Icons/forward.gif' width='11' height='11'> <b>"+selectedObj.text+"</b>";
	document.getElementById('XFWEB_MODULE_SELECTED').value = selectedObj.record;
}

function editModule(){
	OId = document.getElementById('XFWEB_MODULE_SELECTED').value;
	if (OId!="") {
		xFWeb.openWindow(550,320,'Edit.jsp?OId='+OId);
	}else{
		util.WindowExclamation("Selecione um módulo para edição.");
	}
}
function newModule(){
	OId = document.getElementById('XFWEB_MODULE_SELECTED').value;
	if (OId!="") {
		xFWeb.openWindow(550,300,'New.jsp?RefModId='+OId);
	}else{
		util.WindowExclamation("Selecione um módulo pai para adicionar o módulo.");
	}
}
function importModule(){
	OId = document.getElementById('XFWEB_MODULE_SELECTED').value;
	if (OId!="") {
		xFWeb.openWindow(480,400,'Import.jsp?ModId='+OId,'1',window,'1');
	}else{
		util.WindowExclamation("Selecione um módulo pai para adicionar o módulo.");
	}
}
function deleteModule(){
	OId = document.getElementById('XFWEB_MODULE_SELECTED').value;
	if (OId!="") {
		xFWeb.openModalWindow(380,150,'Delete.jsp?OId='+OId);
	}else{
		util.WindowExclamation("Selecione um módulo para exclusão.");
	}
}

function permissionModule(){
	OId = document.getElementById('XFWEB_MODULE_SELECTED').value;
	if (OId!="") {
		xFWeb.openWindow(580,500,'Permission.jsp?RefModId='+OId);
	}else{
		util.WindowExclamation("Selecione um módulo para definir as permissões.");
	}
}

function configModule(){
	OId = document.getElementById('XFWEB_MODULE_SELECTED').value;
	if (OId!="") {
//		w,h,srcURL,sizable, obj, scrollbar
		xFWeb.openWindow(600,300,'ConfigVariables.jsp?RefModId='+OId);
	}else{
		util.WindowExclamation("Selecione um módulo para configurar o sistema.");
	}
}
</script>
<body style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<input type="Hidden" name="XFWEB_MODULE_SELECTED" id="XFWEB_MODULE_SELECTED" value="">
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
		  <xfweb:security module="#4" action="MODULEINSERT">
                   	<xfweb:xfaces name="menu.button">
  		  	<xfweb:attribute name="name" value="btnNew"/>
  			<xfweb:attribute name="caption" value="Novo"/>
  			<xfweb:attribute name="description" value="Novo Sistema"/>
  			<xfweb:attribute name="action" value="newModule()"/>
  			<xfweb:attribute name="icon" value="icon_new.svg"/>
                        </xfweb:xfaces>
                  </xfweb:security>

		</td>
        <td>
		  <xfweb:security module="#4" action="MODULEUPDATE">
                   	<xfweb:xfaces name="menu.button">
  		  	<xfweb:attribute name="name" value="btnEdit"/>
  			<xfweb:attribute name="caption" value="Editar"/>
  			<xfweb:attribute name="description" value="Editar Módulo"/>
  			<xfweb:attribute name="action" value="editModule()"/>
  			<xfweb:attribute name="icon" value="icon_edit.svg"/>
                        </xfweb:xfaces>
                  </xfweb:security>

		</td>
        <td>
		  <xfweb:security module="#4" action="MODULEDELETE">
                  	 <xfweb:xfaces name="menu.button">
  		  	<xfweb:attribute name="name" value="btnDelete"/>
  			<xfweb:attribute name="description" value="Excluir"/>
  			<xfweb:attribute name="caption" value="Excluir"/>
  			<xfweb:attribute name="action" value="deleteModule()"/>
  			<xfweb:attribute name="icon" value="icon_disable.svg"/>
  		  	</xfweb:xfaces>
                  </xfweb:security>

		</td>
        <td>
          <xfweb:security module="#4" action="MODULEIMPORTXML">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnImport"/>
			<xfweb:attribute name="caption" value="Importar..."/>
			<xfweb:attribute name="description" value="Importar módulos do documento XML"/>
			<xfweb:attribute name="action" value="importModule()"/>
			<xfweb:attribute name="icon"  value="icon_export.svg"/>
		  </xfweb:xfaces>
		</xfweb:security>
		</td>
       <xfweb:security module="#4" action="MODULEINSERT,MODULEDELETE,MODULEUPDATE,MODULEIMPORTXML" operator = "OR">
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		</xfweb:security>
        <td>
          <xfweb:security module="#4" action="VIEWPERMISSION">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnPermission"/>
			<xfweb:attribute name="caption" value="Permissões"/>
			<xfweb:attribute name="description" value="Permissões de grupos no módulo"/>
			<xfweb:attribute name="action" value="permissionModule()"/>
			<xfweb:attribute name="icon" value="icon_permission.svg"/>
		  </xfweb:xfaces>
		</xfweb:security>
		</td>
        <td>
			<xfweb:security module="#4" action="CONFIGURARVARIAVEL">
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnConfigSystem"/>
			<xfweb:attribute name="caption" value="Configurações"/>
			<xfweb:attribute name="description" value="Configurações do Sistema"/>
			<xfweb:attribute name="action" value="configModule()"/>
			<xfweb:attribute name="icon" value="icon_config.svg"/>
		  </xfweb:xfaces>
		  </xfweb:security>
		</td>
        <xfweb:security module="#4" action="VIEWPERMISSION,CONFIGURARVARIAVEL" operator = "OR">
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
		</xfweb:security>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>
			<xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>
			<xfweb:attribute name="icon"  value="icon_update.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnPrint"/>
			<xfweb:attribute name="description" value="Imprimir Listagem"/>
			<xfweb:attribute name="caption" value="Imprimir"/>
			<xfweb:attribute name="action" value="print()"/>
			<xfweb:attribute name="icon"  value="icon_print.svg"/>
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
	<xfweb:attribute name="title" value="Módulos"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->

<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
	<td width="100%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="caption" value="Hierarquia de módulos"/>
		</xfweb:xfaces>
	</td>
  </tr>
</table>
<!-- / CABEÇALHO LISTAGEM -->

<div id="divList" class="treeTable" style="">
    <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0" height="100%">
      <tr>
        <td align="left" valign="top"><table width="93%" height="100%" border="0" align="center" cellpadding="0" cellspacing="0">
            <tr>
              <td width="10" background="../../core/theme/Default/Menu/menu_empty.gif"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="2" height="1"></td>
              <td width="1">&nbsp;</td>
              <td width="100%" valign="top"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="1" height="5"><xfweb:treeModule permission="no"/>
			  <BR><BR>
			  </td>
            </tr>
          </table></td>
      </tr>
    </table>
</div>
<!-- RODAPÉ -->
<table width="100%" height="1" border="0" cellspacing="0" cellpadding="0" style="border-top:1px gray solid">
    <tr>
      <td>
      <table id=toolbar cellspacing="0" width="100%" border="0">
        <tr>
            <td align="center">
            <table cellspacing="0" width="100%">
              <tr>
                <td width="100%" height="20"><div id="divModuleSelected"></div>
                </td>
              </tr>
            </table>
            </td>
          </tr>
        </table>
	</td>
</tr>
</table>
<!-- / RODAPÉ -->
</body>
</HTML>
</xfweb:security>
</xfweb:template>
