<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
    <xfweb:security module="#10" action="VIEW" notification="yes">
		<xfweb:method name="items" method="Action.findAll" sort="name" pagesize="10"/>
        <HTML>
        <head>
        	<title>Listagem de Regras</title>
	    	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
        	<xfweb:xfaces name="template.head"/>
        </head>
        <body   style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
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
        		  <xfweb:security module="#10" action="ACTIONINSERT">
        			<xfweb:xfaces name="menu.button">
        				<xfweb:attribute name="name" value="btnNew"/>
        				<xfweb:attribute name="caption" value="Nova"/>
        				<xfweb:attribute name="description" value="Nova Regra de Segurança"/>
        				<xfweb:attribute name="action" value="xFWeb.openWindow(670,250,'New.jsp');"/>
        				<xfweb:attribute name="icon" value="icon_new.svg"/>
        			</xfweb:xfaces>
                   </xfweb:security>

        		</td>
                <td>
        		  <xfweb:security module="#10" action="ACTIONUPDATE">
                           	<xfweb:xfaces name="menu.button">
          		  	<xfweb:attribute name="name" value="btnEdit"/>
          			<xfweb:attribute name="caption" value="Editar"/>
          			<xfweb:attribute name="description" value="Editar Regra de Segurança"/>
          			<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(670,250,'Edit.jsp','items')"/>
          			<xfweb:attribute name="icon" value="icon_edit.svg"/>
          		  </xfweb:xfaces>
                          </xfweb:security>

        		</td>
                <td>
        		  <xfweb:security module="#10" action="DELETE">
                          	 <xfweb:xfaces name="menu.button">
          		  	<xfweb:attribute name="name" value="btnDelete"/>
          			<xfweb:attribute name="description" value="Excluir Regra de Segurança"/>
          			<xfweb:attribute name="caption" value="Excluir"/>
          			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp','items')"/>
          			<xfweb:attribute name="icon" value="icon_disable.svg"/>
          		  	</xfweb:xfaces>
                          </xfweb:security>

        		</td>
                <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
                <td>
				 <xfweb:xfaces name="menu.button">
          		  	<xfweb:attribute name="name" value="btnImport"/>
          			<xfweb:attribute name="description" value="Importar Regras de Segurança"/>
          			<xfweb:attribute name="caption" value="Importar"/>
          			<xfweb:attribute name="action" value="xFWeb.openModalWindow(380,150,'Import.jsp','items')"/>
          			<xfweb:attribute name="icon"  value="icon_export.svg"/>
				</xfweb:xfaces>

        		</td>
                <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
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
        	<xfweb:attribute name="title" value="Regras de Segurança"/>
        </xfweb:xfaces>
        <!-- /TÍTULO MÓDULO -->
        <!-- CABEÇALHO LISTAGEM -->
        <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
          <tr>
        	<td nowrap>
        		<xfweb:xfaces name="grid.header">
        			<xfweb:attribute name="search" value="action"/>
        			<xfweb:attribute name="column" value="name"/>
        			<xfweb:attribute name="caption" value="Nome"/>
        		</xfweb:xfaces>
        	</td>
        	<td nowrap>
        		<xfweb:xfaces name="grid.header">
        			<xfweb:attribute name="search" value="action"/>
        			<xfweb:attribute name="column" value="facade"/>
        			<xfweb:attribute name="caption" value="Facade"/>
        		</xfweb:xfaces>
        	</td>
        	<td nowrap>
        		<xfweb:xfaces name="grid.header">
        			<xfweb:attribute name="search" value="action"/>
        			<xfweb:attribute name="column" value="description"/>
        			<xfweb:attribute name="caption" value="Descrição"/>
        		</xfweb:xfaces>
        	</td>
          </tr>
        </table>
        <!-- / CABEÇALHO LISTAGEM -->

        <div id="divList">
        <!-- REGISTROS -->
          <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
          <xfweb:method-result method="items">
            <tr ondblclick="xFWeb.openWindow(670,250,'Edit.jsp?OId=<xfweb:objectAttribute name="pkAction"/>');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkAction"/>">
        	  <td nowrap><nobr><xfweb:objectAttribute name="name"/></nobr></td>
              <td nowrap><nobr><xfweb:objectAttribute name="facade"/></nobr></td>
              <td nowrap><nobr><xfweb:objectAttribute name="description"/></nobr></td>
            </tr>
        	<tr>
        		<td colspan="4" height="1" width="100%" class="separatorLine"></td>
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
</div>
<!-- RODAPÉ -->
<xfweb:method-pagination method="items" caption="Regra(s) de Segurança"/>
        <!-- / RODAPÉ -->
        </body>
        </HTML>
    </xfweb:security>
    </xfweb:template>
