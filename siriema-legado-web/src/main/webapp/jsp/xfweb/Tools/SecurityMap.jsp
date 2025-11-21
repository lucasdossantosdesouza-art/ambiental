<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@page import="br.com.nexen.xfweb.model.*, java.util.*"%>
<%!
public void treeTraversal(Module mod, Integer level, javax.servlet.jsp.JspWriter out) throws java.io.IOException {
	if (!(mod.getChildrenList().isEmpty())) {
		for (Module module : mod.getChildrenList()) {
			out.print("<tr>");
			out.print("<td style='width:20%;white-space:nowrap;text-indent:"+level*12+"px'>"+module.getName()+"</td>");

			Iterator ig = Group.findAll();
			while (ig.hasNext()) {
				Group group = (Group) ig.next();
				Iterator<GroupModule> igm = GroupModule.findGroupModulesByGroupAndModule(group.getPkGroup(),module.getPkModule());
				out.print("<td>");
				if (igm.hasNext()) {
					Iterator ia = ((GroupModule)igm.next()).getGroupModuleActions();
					out.print("<ul>");
					while(ia.hasNext()){
						GroupModuleAction permission = (GroupModuleAction) ia.next();
						out.print("<li>"+permission.getAction().getName()+"</li>");
					}
					out.print("</ul>");
				}else{
					out.print("&nbsp;");
				}
				out.print("</td>");
			}

			out.print("</tr>");
			treeTraversal(module, level+1, out);
		}
	}
}
%>
<xfweb:template>
<html>
<head>
	<style type="text/css">
		#tabela {
			border-collapse:collapse;
			text-transform:uppercase;
			font-family:Arial;
		}
		#tabela td {
			font-size:0.7em;
			border:1px solid grey;
			padding:4px;
			text-overflow:ellipsis;
		}
		#tabela ul {
			list-style:none;
			margin:0;
			padding:0;
		}
	</style>
</head>
<body>
<table id="tabela">
	<thead>
		<tr>
			<td></td>
<%
	Iterator ig = Group.findAll(); 

	while (ig.hasNext()) {
%>
	<%="<td align='center'>"+((Group)ig.next()).getName()+"</td>"%>
<%
	}
%>
		</tr>
	</thead>
	<tbody>
<%
	Module root = Module.getRootModule();
	treeTraversal(root, 0, out);
%>
	</tbody>
</table>
</body>
</html>
</xfweb:template>