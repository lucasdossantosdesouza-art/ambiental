<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:security module="#5" action="VIEW" notification="yes">
    <xfweb:template>
	<xfweb:method name="system" method="System.findAll" sort="name" pagesize="10"/>
    <HTML>
    <head>
    	<title>Listagem de Sistemas</title>
    	<xfweb:xfaces name="template.head"/>
    </head>
    <body text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <!-- MENU SUB MÓDULO -->
    <table id=toolbar cellspacing=0>
      <tbody>
      <tr>
        <td>
          <table cellspacing=0>
            <tbody>
            <tr onselectstart="return false">
            <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
	 		<xfweb:security module="#5" action="SYSTEMINSERT">
            <td>
                <xfweb:xfaces name="menu.button">
      		  	<xfweb:attribute name="name" value="btnNew"/>
      			<xfweb:attribute name="caption" value="Novo"/>
      			<xfweb:attribute name="description" value="Novo Sistema"/>
      			<xfweb:attribute name="action" value="xFWeb.openWindow(550,400,'New.jsp');"/>
      			<xfweb:attribute name="icon" value="icon_new.svg"/>
      		  	</xfweb:xfaces>

    		</td>
              </xfweb:security>
                      <xfweb:security module="#5" action="SYSTEMUPDATE">
            <td>
                       	<xfweb:xfaces name="menu.button">
      		  	<xfweb:attribute name="name" value="btnEdit"/>
      			<xfweb:attribute name="caption" value="Editar"/>
      			<xfweb:attribute name="description" value="Editar Sistema"/>
      			<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(550,400,'Edit.jsp','system')"/>
      			<xfweb:attribute name="icon" value="icon_edit.svg"/>
                              </xfweb:xfaces>

    		</td>
                      </xfweb:security>
    		  <xfweb:security module="#5" action="DELETE">
            <td>
                      	 <xfweb:xfaces name="menu.button">
      		  	<xfweb:attribute name="name" value="btnDelete"/>
      			<xfweb:attribute name="description" value="Excluir Sistema"/>
      			<xfweb:attribute name="caption" value="Excluir"/>
      			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'Delete.jsp','system')"/>
      			<xfweb:attribute name="icon" value="icon_disable.svg"/>
      		  	</xfweb:xfaces>

    		</td>
                      </xfweb:security>
            <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
            <td>
    		  <xfweb:xfaces name="menu.button">
    		  	<xfweb:attribute name="name" value="btnConfig"/>
    			<xfweb:attribute name="description" value="Configurações do Sistema"/>
    			<xfweb:attribute name="caption" value="Variáveis"/>
    			<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(640,280,'ConfigVariables.jsp','system')"/>
    			<xfweb:attribute name="icon"  value="icon_config.svg"/>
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
            </tbody>
          </table>
        </td>
      </tr>
      </tbody>
    </table>
    <!-- / MENU SUB MÓDULO -->
    <!-- TÍTULO SUB MÓDULO -->
    <xfweb:xfaces name="submodule.title">
    	<xfweb:attribute name="title" value="Sistemas"/>
    </xfweb:xfaces>
    <!-- /TÍTULO MÓDULO -->
    <!-- CABEÇALHO LISTAGEM -->
    <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
      <tr>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    		</xfweb:xfaces>
    	</td>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="system"/>
    			<xfweb:attribute name="column" value="version"/>
    			<xfweb:attribute name="caption" value="Versão"/>
    		</xfweb:xfaces>
    	</td>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="system"/>
    			<xfweb:attribute name="column" value="code"/>
    			<xfweb:attribute name="caption" value="Código"/>
    		</xfweb:xfaces>
    	</td>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="system"/>
    			<xfweb:attribute name="column" value="name"/>
    			<xfweb:attribute name="caption" value="Nome"/>
    		</xfweb:xfaces>
    	</td>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="system"/>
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
      <xfweb:method-result method="system">
        <tr ondblclick="xFWeb.openWindow(550,400,'Edit.jsp?OId=<xfweb:objectAttribute name="pkSystem"/>');" class="line" height="20" onClick="selectLine(this,'system')" id="LN-<xfweb:objectAttribute name="pkSystem"/>">
          <td nowrap align="center"><nobr><img width="18" height="18" src="<xfweb:objectAttribute name="icone" default="../../core/theme/Default/pix.gif"/>"></nobr></td>
    	  <td nowrap><nobr><xfweb:objectAttribute name="version"/></nobr></td>
    	  <td nowrap><nobr><xfweb:objectAttribute name="code"/></nobr></td>
    	  <td nowrap><nobr><xfweb:objectAttribute name="name"/></nobr></td>
          <td nowrap><nobr><xfweb:objectAttribute name="description"/></nobr></td>
        </tr>
    	<tr>
    		<td colspan="6" height="1" width="100%" class="separatorLine"></td>
    	</tr>
      </xfweb:method-result>
      </table>
    <!-- / REGISTROS -->

    <!-- SEM REGISTRO -->
     <xfweb:method-no-result method="system">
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
    <xfweb:method-pagination method="system" caption="registro(s)"/>
    <!-- / RODAPÉ -->
    </body>
    </HTML>
    </xfweb:template>
</xfweb:security>
