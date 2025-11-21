<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#11" action="VIEW" notification="yes">
<xfweb:method name="items" method="SystemConfiguration.findAll" sort="name" pagesize="10">
	<xfweb:filter name="system.pkSystem" value="<%=Integer.valueOf(request.getParameter(\"OId\")) %>"/>
</xfweb:method>

    <HTML>
    <head>
    	<title>Variáveis de Sistemas</title>
    	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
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
            <td>
                      <xfweb:security module="#11" action="INSERT">
                       		<xfweb:xfaces name="menu.button">
	      		  	<xfweb:attribute name="name" value="btnNew"/>
      				<xfweb:attribute name="caption" value="Nova"/>
      				<xfweb:attribute name="description" value="Nova Variável"/>
      				<xfweb:attribute name="action" value="xFWeb.openWindow(480,220,'ConfigVariablesNew.jsp?SysId='+request.QueryString('OId'));"/>
	      			<xfweb:attribute name="icon" value="icon_new.svg"/>
      				</xfweb:xfaces>
                      </xfweb:security>
    		</td>
            <td>
    		  <xfweb:security module="#11" action="UPDATE">
                       	<xfweb:xfaces name="menu.button">
      		  	<xfweb:attribute name="name" value="btnEdit"/>
      			<xfweb:attribute name="caption" value="Editar"/>
      			<xfweb:attribute name="description" value="Editar Variável"/>
      			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(480,220,'ConfigVariablesEdit.jsp','items')"/>
      			<xfweb:attribute name="icon" value="icon_edit.svg"/>
                        </xfweb:xfaces>
                  </xfweb:security>

    		</td>
            <td>
            	<xfweb:security module="#11" action="DELETE">
                      	<xfweb:xfaces name="menu.button">
      		  	<xfweb:attribute name="name" value="btnDelete"/>
      			<xfweb:attribute name="caption" value="Excluir"/>
      			<xfweb:attribute name="description" value="Excluir Variável"/>
      			<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(380,150,'ConfigVariablesDelete.jsp','items')"/>
      			<xfweb:attribute name="icon" value="icon_disable.svg"/>
      		  	</xfweb:xfaces>
                </xfweb:security>

    		</td>
            <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
            <td>
    		  <xfweb:xfaces name="menu.button">
    		  	<xfweb:attribute name="name" value="btnRefresh"/>
    			<xfweb:attribute name="description" value="Atualizar Página"/>
    			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>
    			<xfweb:attribute name="icon"  value="icon_update.svg"/>
    		  </xfweb:xfaces>
    		</td>
            <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
    					<td>
    					  <xfweb:xfaces name="menu.button">
    					  	<xfweb:attribute name="name" value="btnClose"/>
    						<xfweb:attribute name="caption" value="Fechar"/>
    						<xfweb:attribute name="description" value="Fechar"/>
    						<xfweb:attribute name="action" value="xFWeb.closeWindow()"/>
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
    <!-- / MENU SUB MÓDULO -->
    <!-- TÍTULO SUB MÓDULO -->
    <xfweb:xfaces name="submodule.title">
    	<xfweb:attribute name="title" value="Variáveis de Sistema"/>
    </xfweb:xfaces>
    <!-- /TÍTULO MÓDULO -->
    <!-- CABEÇALHO LISTAGEM -->
    <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
      <tr>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="items"/>
    			<xfweb:attribute name="column" value="name"/>
    			<xfweb:attribute name="caption" value="Nome"/>
    		</xfweb:xfaces>
    	</td>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="items"/>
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
        <tr ondblclick="xFWeb.openWindow(480,220,'ConfigVariablesEdit.jsp?OId=<xfweb:objectAttribute name="pkSystemConfiguration"/>');" class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkSystemConfiguration"/>">
      <td nowrap><nobr><xfweb:objectAttribute name="name"/></nobr></td>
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
<xfweb:method-pagination method="items" caption="registro(s)"/>
<!-- / RODAPÉ -->
    </body>
    </HTML>
</xfweb:security>

</xfweb:template>
