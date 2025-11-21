<%@ page import="br.com.nexen.xfweb.util.*,java.util.*,org.apache.log4j.*"%>
<%@ page import="br.com.nexen.xfweb.model.*" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
	<title>Permissões do Módulo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript" src="js/Module.js"></script>
<%
	 boolean fullControl = true;		
	Module ModuleRef = Module.findByPrimaryKey(new Integer(request.getParameter("RefModId")));

	Iterator<GroupModule> iModules = GroupModule.findGroupModulesByGroupAndModule(Integer.valueOf(request.getParameter("GroupId")),Integer.valueOf(request.getParameter("RefModId")));
	
	String selectGroup = null;
	boolean bSelectGroup = false;
	if (!iModules.hasNext()){

		iModules = GroupModule.findGroupModuleByModule(Integer.valueOf(request.getParameter("RefModId")));
		bSelectGroup = true;
	}
	if (iModules.hasNext()) {
  GroupModule groupModule = iModules.next();
  if (bSelectGroup){
	  selectGroup = groupModule.getGroup().getPkGroup().toString();
  }

  Iterator iActionSystem = ActionSystem.findAllByActiveSystems(ModuleRef.getSystem().getPkSystem());
  Module module = groupModule.getModule();
  Iterator iGroupModuleActions = groupModule.getGroupModuleActions();
  Collection mPermission = new ArrayList(4);
  while(iGroupModuleActions.hasNext()){
	  GroupModuleAction groupModuleAction = (GroupModuleAction)iGroupModuleActions.next();
	  mPermission.add(groupModuleAction.getAction().getPkAction());
  }
  String MultipleCheck = "";
%>
<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<script>
	parent.clearPermission();
</script>
      <!-- REGISTROS -->
        <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
			<%
			if (iActionSystem.hasNext()){%>
			  <tr class="line" style="cursor:default" height="20">
				<td nowrap bgcolor="#F0F0F0"><nobr><B>CONTROLE COMPLETO</B></nobr></td>
				<td nowrap align="center" bgcolor="#F0F0F0">
					<nobr>
					  <input type="checkbox" name="checkFullControl" value="" onClick="checkFullControl(this)" style="border:2px inset #C0C0C0">
					</nobr>
				</td>
			  </tr>
			  <tr>
				<td colspan="2" height="1" width="100%" class="separatorLine"></td>
			  </tr>
			<%
			 while(iActionSystem.hasNext()){
			  ActionSystem ActionSystem = (ActionSystem)iActionSystem.next();
			  Action action = ActionSystem.getAction();
			  boolean bPermission = mPermission.contains(action.getPkAction());
			  fullControl = fullControl && bPermission;
			%>
		  <tr class="line" style="cursor:default" height="20">
			<td nowrap><nobr><%
			if (action.getDescription()!=null){
				out.println("<b>"+action.getDescription()+"</b> (<span style='FONT-SIZE:10px;color:#464646'>"+action.getName()+"</span>)");
			}else{
				out.println(action.getName());
			}%></nobr></td>
			<td nowrap align="center">
				<nobr>
				  <input type="checkbox" name="permission" value="<%=action.getPkAction()%>" <% if (bPermission){out.println(" checked ");}%> style="border:2px inset #C0C0C0" onClick="parent.checkPermission(this)">
				</nobr>
				<script>
					<%
						if (bPermission){
							out.println("parent.addPermission('"+action.getPkAction()+"');");	  
						}
					%>
				</script>
			</td>
		  </tr>
		  <tr>
			<td colspan="4" height="1" width="100%" class="separatorLine"></td>
		  </tr>
         <%}%>
		  <tr>
			<td colspan="2" height="2" width="100%"></td>
		  </tr>
        </table>
        <!-- / REGISTROS -->
        <%}else{%>
		<!-- SEM REGISTRO -->
          <TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
            <TR>
              <TD align="center" height="25" width="100%"> N&atilde;o existem permissões para o grupo</TD>
            </TR>
          </table>
        <%}%>
      <!-- / SEM REGISTRO -->
	  <script>
	  <%if (fullControl) {%>
		document.all['checkFullControl'].checked = true;
	  <%}
	  if (selectGroup!=null){
	  %>
	  	selectLine(document.all['LN-<%=selectGroup%>'],'itens');
		parent.selectGroup('<%=selectGroup%>');
	  <%}%>
	  </script>
	  <%}%>
</body>
</html>
</xfweb:template>
