<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="org.apache.commons.lang.StringUtils" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#6" action="VIEW" notification="yes">
	<xfweb:method name="itens" method="User.findAll" sort="name" pagesize="10">
		<xfweb:filter name="bloqueado" value="<%=StringUtils.isEmpty(request.getParameter(\"bloqueado\"))?null:Integer.valueOf(request.getParameter(\"bloqueado\")) %>" />
		<xfweb:filter name="name" value="<%=request.getParameter(\"name\") %>" criteria="likeplus" />
		<xfweb:filter name="login" value="<%=request.getParameter(\"login\") %>" criteria="likeplus"/>
		<xfweb:filter name="email" value="<%=request.getParameter(\"email\") %>" criteria="likeplus"/>
		<xfweb:filter name="active" value="<%=Short.valueOf(\"1\") %>"/>
	</xfweb:method> 

    <HTML>
    <head>
    	<title>Listagem de Usuários</title>
    	<xfweb:xfaces name="template.head"/>
        <link href="../../core/theme/Default/Css/UsuarioBloqueado.css" rel="stylesheet" type="text/css">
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
    			<xfweb:security module="#6" action="INSERTUSER">
                     <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnNew"/>
						<xfweb:attribute name="caption" value="Novo"/>
						<xfweb:attribute name="description" value="Novo Usuário"/>
						<xfweb:attribute name="action" value="xFWeb.openWindow(500,350,'New.jsp');"/>
						<xfweb:attribute name="icon" value="icon_new.svg"/>
	      			</xfweb:xfaces>
				</xfweb:security>
    		</td>
            <td>
				<xfweb:security module="#6" action="UPDATEUSER">
					<xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnEdit"/>
						<xfweb:attribute name="caption" value="Editar"/>
						<xfweb:attribute name="description" value="Editar Usuário"/>
						<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(500,330,'Edit.jsp','itens')"/>
						<xfweb:attribute name="icon" value="icon_edit.svg"/>
					</xfweb:xfaces>
				</xfweb:security>
    		</td>
            <td>
				<xfweb:security module="#6" action="DELETE">
					<xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnDelete"/>
						<xfweb:attribute name="description" value="Excluir"/>
						<xfweb:attribute name="caption" value="Excluir"/>
						<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(450,200,'Delete.jsp','itens')"/>
						<xfweb:attribute name="icon" value="icon_disable.svg"/>
					</xfweb:xfaces>
				</xfweb:security>
    		</td>
	   	    <xfweb:security module="#6" action="UPDATEUSER">
				<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
				<td>
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnChangePassword"/>
						<xfweb:attribute name="caption" value="Alterar Senha"/>
						<xfweb:attribute name="description" value="Alterar Senha"/>
						<xfweb:attribute name="action" value="xFWeb.openWindowDefaultWithRecord(450,200,'ChangePassword.jsp','itens')"/>
						<xfweb:attribute name="icon" value="icon_password.svg"/>
					  </xfweb:xfaces>
				</td>
            </xfweb:security>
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
			<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
			<td>
		  		<xfweb:xfaces name="menu.button">
		  			<xfweb:attribute name="name" value="btnSearch"/>
            		<xfweb:attribute name="caption" value="Localizar"/>
					<xfweb:attribute name="description" value="Pesquisar Usuário.."/>			
					<xfweb:attribute name="action" value="location.href='Search.jsp?ModId='+request.getQueryString('ModId')+'&title='+request.getQueryString('title')"/>			
					<xfweb:attribute name="icon"  value="icon_search.svg"/>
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
			<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
			<td height="18" width="15%" class="tit_listagem">
				<select name="bloqueado" class="comboHeader" onChange="location.href='<%=request.getRequestURI()%>?bloqueado='+this[this.selectedIndex].value">
							<option value="" <%if (("2".equals(request.getParameter("bloqueado"))) || (request.getParameter("bloqueado") == null)){out.print(" selected ");}%>>Todos</option>											
							<option value="0" <%if ("0".equals(request.getParameter("bloqueado"))){out.print(" selected ");}%>>Ativos</option>				
							<option value="1" <%if ("1".equals(request.getParameter("bloqueado"))){out.print(" selected ");}%>>Bloqueados</option>				
				</select>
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
    	<xfweb:attribute name="title" value="Usuários"/>
    </xfweb:xfaces>
    <!-- /TÍTULO MÓDULO -->
    <!-- CABEÇALHO LISTAGEM -->
    <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
      <tr>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="itens"/>
    			<xfweb:attribute name="column" value="name"/>
    			<xfweb:attribute name="caption" value="Nome"/>
    		</xfweb:xfaces>
    	</td>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="itens"/>
    			<xfweb:attribute name="column" value="description"/>
    			<xfweb:attribute name="caption" value="Descrição"/>
    		</xfweb:xfaces>
    	</td>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="itens"/>
    			<xfweb:attribute name="column" value="login"/>
    			<xfweb:attribute name="caption" value="Login"/>
    		</xfweb:xfaces>
    	</td>
    	<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="itens"/>
    			<xfweb:attribute name="column" value="email"/>
    			<xfweb:attribute name="caption" value="E-Mail"/>
    		</xfweb:xfaces>
    	</td>
		<td nowrap>
    		<xfweb:xfaces name="grid.header">
    			<xfweb:attribute name="search" value="itens"/>
    			<xfweb:attribute name="column" value="bloqueado"/>
    			<xfweb:attribute name="caption" value="Status"/>
    		</xfweb:xfaces>
    	</td>
      </tr>
    </table>
    <!-- / CABEÇALHO LISTAGEM -->

    <div id="divList">
    <!-- REGISTROS -->
      <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
      <xfweb:method-result method="itens"> 
        <tr onDblClick="xFWeb.openWindow(480,330,'Edit.jsp?OId=<xfweb:objectAttribute name="pkUser"/>');" class="line" height="20" onClick="selectLine(this,'itens')" id="LN-<xfweb:objectAttribute name="pkUser"/>">
          <td nowrap><nobr><xfweb:objectAttribute name="name"/></nobr></td>
          <td nowrap><nobr><xfweb:objectAttribute name="description"/></nobr></td>
          <td nowrap><nobr><xfweb:objectAttribute name="login"/></nobr></td>
          <td nowrap><nobr><xfweb:objectAttribute name="email"/></nobr></td>
		  <td nowrap><nobr><xfweb:objectAttribute name="bloqueadoTexto"/></nobr></td>
        </tr>
    	<tr>
    		<td colspan="5" height="1" width="100%" class="separatorLine"></td>
    	</tr>
  </xfweb:method-result> 
      </table>
    <!-- / REGISTROS -->

    <!-- SEM REGISTRO -->
     <xfweb:method-no-result method="itens"> 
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
	<xfweb:method-pagination method="itens" caption="registro(s)"/>
	<!-- / RODAPÉ -->
    </body>
    </HTML>
</xfweb:security>

</xfweb:template>
