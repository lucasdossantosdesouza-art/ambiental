<%@ page import="java.util.*,br.com.nexen.xfweb.util.*, org.apache.commons.lang.*" %>
<%@ page import="br.com.nexen.xfweb.model.*" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>

<%
	Integer pkModule = null;
	if(!StringUtils.isEmpty(request.getParameter("RefModId"))){
		pkModule = Integer.valueOf(request.getParameter("RefModId"));		
	}
%>


<xfweb:method name="itens" method="GroupModule.findAll" sort="name" pagesize="1000">
	<xfweb:filter name="pkModule" value="<%=pkModule %>"/>
	<xfweb:filter name="active" value="<%=1 %>"/>
</xfweb:method>

<head>
	<title>Permissões do Módulo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript" src="js/Module.js"></script>
<script>
var pkGroup;
</script>
<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
      <!-- REGISTROS -->
        <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
			<%int count = 0;%>
          <xfweb:method-result method="itens">
            <tr class="line" height="20" onClick="selectLine(this,'itens');parent.selectGroup('<xfweb:objectAttribute name="pkGroup"/>')" id="LN-<xfweb:objectAttribute name="pkGroup"/>">
      <td nowrap><nobr>
          <xfweb:objectAttribute name="name"/>
			<%count = count+1;
			if (count==1){%>
			<script>
			pkGroup = "<xfweb:objectAttribute name="pkGroup"/>";	
			</script>
			<% } %>
        </nobr></td>
          <td nowrap><nobr>
            <xfweb:objectAttribute name="description"/>
          </nobr></td>
      </tr>
      <tr>
        <td colspan="2" height="1" width="100%" class="separatorLine"></td>
      </tr>
          </xfweb:method-result>
      <tr>
        <td colspan="2" height="2" width="100%"></td>
      </tr>

		</table>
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
	  <script>
			if (parent.GroupId!=undefined){
				selectLine(document.all['LN-'+parent.GroupId],'itens');
				parent.selectGroup(parent.GroupId);
			}else{
				if (pkGroup!=undefined){
					selectLine(document.all['LN-'+pkGroup],'itens');
					parent.selectGroup(pkGroup);
				}
			}
	  </script>
</body>
</html>
</xfweb:template>
