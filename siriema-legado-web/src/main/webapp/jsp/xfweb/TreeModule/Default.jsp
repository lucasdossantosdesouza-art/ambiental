<%@ page language="java" %>
<%@ page import="java.text.*" %>
<%@ page import="java.util.*" %>
<%@ page import="br.com.nexen.xfweb.model.*" %>
<%@ page import="br.com.nexen.xfweb.security.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
	<title>Árvore de Módulos</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<STYLE>.Convea-tree-container {
		PADDING-RIGHT: 0px; PADDING-LEFT: 0px; PADDING-BOTTOM: 0px; MARGIN: 0px; PADDING-TOP: 0px
	}
	.Convea-tree-item {
		PADDING-RIGHT: 0px; PADDING-LEFT: 0px; PADDING-BOTTOM: 0px; MARGIN: 0px; COLOR: black; PADDING-TOP: 0px
	}
	.Convea-tree-item-on {
		BORDER-RIGHT: gray 1px solid; BORDER-TOP: gray 1px solid; BACKGROUND: #9cbee7; MARGIN-LEFT: 5px; BORDER-LEFT: gray 1px solid; COLOR: black; BORDER-BOTTOM: gray 1px solid
	}
	.Convea-tree-item A {
		MARGIN-LEFT: 5px; TEXT-DECORATION: none
	}
	.Convea-tree-item A:hover {
		MARGIN-LEFT: 5px; TEXT-DECORATION: underline
	}
	.Convea-tree-item A:active {
		BACKGROUND: #9cbee7; MARGIN-LEFT: 5px; COLOR: white; TEXT-DECORATION: none
	}
	.Convea-tree-item IMG {
		VERTICAL-ALIGN: middle;
	}
	</STYLE>
</head>
<script src="${pageContext.request.contextPath}/jsp/core/js/Tree.js"></script>
<script src="${pageContext.request.contextPath}/jsp/core/js/xIntranetTreeCommon.js"></script>
	<script>
        var defaultAction = 'javascript:selectItem();';
        var highlight = '';
        console.log('url árvore: ', window.location);
        function selectItem() {
            try {
                const moduleId = selectedObj.record;
                const moduleName = selectedObj.text;

                sessionStorage.setItem("selectedModuleId", moduleId);
                sessionStorage.setItem("selectedModuleName", moduleName);

                const urlParams = new URLSearchParams(window.location.search);
                const currentUserId = urlParams.get("OId");
                if (currentUserId) {
                    sessionStorage.setItem("currentUserId", currentUserId);
                }

            } catch (e) {
                alert("Erro ao selecionar o módulo: " + e.message);
            }
        }

        function confirmModuleSelection() {
            const redirectUrl = sessionStorage.getItem("redirectToAfterTreeSelect");
            if (redirectUrl) {
                location.replace(redirectUrl);
            } else {
                alert("Erro: não foi possível retornar ao formulário. Sessão expirou ou chamada incorreta.");
            }
        }
	</script>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU -->
    <table width="100%" cellspacing="0" id=toolbar>
      <tr> 
        <td> 
		 <table cellspacing="0" >
            <tr> 
              <td> 
			    <xfweb:xfaces name="menu.button"> 
                  <xfweb:attribute name="name" value="btnClose"/>
                  <xfweb:attribute name="caption" value="Selecionar"/>
                  <xfweb:attribute name="description" value="Selecione o Módulo"/>
				  <xfweb:attribute name="action" value="confirmModuleSelection()"/>
				  <xfweb:attribute name="icon" value="button_yes.gif"/>
                </xfweb:xfaces> 
			  </td>
            </tr>
          </table></td>
      </tr>
    </table>
<!-- / MENU -->
    <table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
		<tr> 
		
			<td>
				<table width="100%" height="100%" border="0" align="center" cellpadding="12" cellspacing="0" class="tabbox">
					<tr>
						<td valign="top"> 
							
                <table width="100%" height="100%" border="0" align="left" cellpadding="0" cellspacing="0">
                    <tr> 
                      <td valign="top">
					   <xfweb:Tree 
						caption="module" 
						childMethod="children" 
						model="Module" 
						pkField="pkModule" 
						text="name" 
						rootMethod="getRootModule"
						/>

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
		
		</tr>
	</table>
</body>
</html>
</xfweb:template>
