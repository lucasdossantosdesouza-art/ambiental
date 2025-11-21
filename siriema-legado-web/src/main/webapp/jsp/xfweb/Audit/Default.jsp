<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ page import="br.com.nexen.xfweb.util.*"%>
<%@ page import="br.com.nexen.xfweb.model.*"%>
<%@ page import="java.util.*"%>
<%@ page import="java.text.*"%>
<%@ page import="org.apache.commons.lang.StringUtils"%>

<%@ include file="../../core/theme/Default/themeINI.jsp"%>

<% 
Date dataStart = null;
SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");

if(StringUtils.isEmpty(request.getParameter("dateStart")) && 
	!StringUtils.isEmpty(request.getParameter("CalendarTmpdateStart_tmp")))
{
	dataStart = format.parse(request.getParameter("CalendarTmpdateStart_tmp") + " 00:00");
}else if(!StringUtils.isEmpty(request.getParameter("dateStart"))){
	dataStart = format.parse(request.getParameter("dateStart"));
} else {
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	cal.set(Calendar.HOUR,0);
	cal.set(Calendar.MINUTE,0);
	dataStart = cal.getTime();
}

Date dataStop = null;
if(StringUtils.isEmpty(request.getParameter("dateStop")) && 
	!StringUtils.isEmpty(request.getParameter("CalendarTmpdateStop_tmp")))
{
	dataStart = format.parse(request.getParameter("CalendarTmpdateStop_tmp") + " 00:00");
}else if(!StringUtils.isEmpty(request.getParameter("dateStop"))){
	dataStart = format.parse(request.getParameter("dateStop"));
}

Integer fkUser = null;
if(!StringUtils.isEmpty(request.getParameter("fkUser"))){
	fkUser = Integer.valueOf(request.getParameter("fkUser"));
}

Integer oid = null;
if(!StringUtils.isEmpty(request.getParameter("objectId"))){
	try{
		oid = Integer.valueOf(request.getParameter("objectId"));
	}catch(NumberFormatException e){
		oid = null;
	}
}



%>


<xfweb:template>
	<xfweb:security type="request" action="VIEW">
		<xfweb:method name="items" method="Audit.findAll" sort="dateTime"
			pagesize="10">
			<xfweb:filter name="fkUser" value="<%=fkUser %>" />
			<xfweb:filter name="clientHost" value="<%=request.getParameter(\"clientHost\") %>" />		
			<xfweb:filter name="objectId" value="<%=oid %>" />
			<xfweb:filter name="dateStart" value="<%=dataStart%>" />
			<xfweb:filter name="dateStop" value="<%=dataStop%>" />
			<xfweb:filter name="facade" value="<%=request.getParameter(\"facade\") %>" />
			<xfweb:filter name="model" value="<%=request.getParameter(\"model\") %>" />
		</xfweb:method>

		<HTML>
		<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<title>Auditoria</title>
		<style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
		<xfweb:xfaces name="template.head" />
		</head>

		<body
			text="#000000" style="cursor: default; margin: 0px;" scroll=no
			leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

		<!-- MENU SUB MÓDULO -->
		<table id=toolbar cellspacing=0>
			<tbody>
				<tr>
					<td>
					<table cellspacing=0>
						<tbody>
							<tr onselectstart="return false">
								<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3"
									height="1"></td>
								<td><xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnSearch" />
									<xfweb:attribute name="caption" value="Localizar" />
									<xfweb:attribute name="description" value="Localizar" />
									<xfweb:attribute name="icon" value="icon_search.svg" />
									<xfweb:attribute name="action"
										value="location.href='Search.jsp?ModId='+request.QueryString('ModId');" />
								</xfweb:xfaces></td>
								<td><img height=20
									src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif"
									width=12 align=absMiddle></td>
								<td><xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnView" />
									<xfweb:attribute name="caption" value="Visualizar" />
									<xfweb:attribute name="description"
										value="Visualizar Detalhes do Evento" />
									<xfweb:attribute name="action"
										value="xFWeb.openWindowDefaultWithRecord(550,400,'View.jsp?ModId='+request.QueryString('ModId'),'items','1',window,'1');" />
									<xfweb:attribute name="icon" value="icon_details.svg" />
								</xfweb:xfaces></td>
								<td><img height=20
									src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif"
									width=12 align=absMiddle></td>
								<td>
								<td><xfweb:xfaces name="menu.button">
									<xfweb:attribute name="name" value="btnRefresh" />
									<xfweb:attribute name="caption" value="Atualizar" />
									<xfweb:attribute name="description" value="Atualizar Página" />
									<xfweb:attribute name="action" value="xFWeb.refreshPage()" />
									<xfweb:attribute name="icon" value="icon_update.svg" />
								</xfweb:xfaces></td>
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
			<xfweb:attribute name="title" value="Auditoria do Sistema" />
		</xfweb:xfaces>
		<!-- /TÍTULO MÓDULO -->
		<!-- CABEÇALHO LISTAGEM -->
		<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
			<tr>
				<td nowrap><xfweb:xfaces name="grid.header">
					<xfweb:attribute name="caption" value="" />
				</xfweb:xfaces></td>
				<td nowrap><xfweb:xfaces name="grid.header">
					<xfweb:attribute name="search" value="items" />
					<xfweb:attribute name="column" value="pk_x_adt" />
					<xfweb:attribute name="caption" value="ID" />
				</xfweb:xfaces></td>
				<td nowrap><xfweb:xfaces name="grid.header">
					<xfweb:attribute name="search" value="items" />
					<xfweb:attribute name="column" value="dateTime" />
					<xfweb:attribute name="caption" value="Data/Hora" />
				</xfweb:xfaces></td>
				<td nowrap><xfweb:xfaces name="grid.header">
					<xfweb:attribute name="search" value="items" />
					<xfweb:attribute name="column" value="clientHost" />
					<xfweb:attribute name="caption" value="Computador" />
				</xfweb:xfaces></td>
				<td nowrap><xfweb:xfaces name="grid.header">
					<xfweb:attribute name="search" value="items" />
					<xfweb:attribute name="column" value="user_name" />
					<xfweb:attribute name="caption" value="Usuário" />
				</xfweb:xfaces></td>
				<td nowrap><xfweb:xfaces name="grid.header">
					<xfweb:attribute name="search" value="items" />
					<xfweb:attribute name="column" value="facade" />
					<xfweb:attribute name="caption" value="Ação" />
				</xfweb:xfaces></td>
				<td nowrap><xfweb:xfaces name="grid.header">
					<xfweb:attribute name="search" value="items" />
					<xfweb:attribute name="column" value="model" />
					<xfweb:attribute name="caption" value="Objeto" />
				</xfweb:xfaces></td>
				<td nowrap><xfweb:xfaces name="grid.header">
					<xfweb:attribute name="search" value="items" />
					<xfweb:attribute name="column" value="objectId" />
					<xfweb:attribute name="caption" value="ID Objeto" />
				</xfweb:xfaces></td>
			</tr>
		</table>
		<!-- / CABEÇALHO LISTAGEM -->

		<div id="divList"><!-- REGISTROS -->
		<table class="List" border="0" width="100%" cellspacing="0"
			cellpadding="0">
			<xfweb:method-result method="items">
				<tr
					ondblclick="xFWeb.openWindow(550,400,'View.jsp?ModId='+request.QueryString('ModId')+'&OId=<xfweb:objectAttribute name="pkAudit"/>','1',window,'1');"
					class="line" height="20" onClick="selectLine(this,'items')"
					id="LN-<xfweb:objectAttribute name="pkAudit"/>">
					<td nowrap><nobr><img
						src="imgs/<xfweb:objectAttribute name="type"/>.gif"
						alt="<xfweb:objectAttribute name="type"/>" border="0"></nobr></td>
					<td nowrap><nobr>#<xfweb:objectAttribute
						name="pkAudit" /></nobr></td>
					<td nowrap><nobr><xfweb:objectAttribute
						name="dateTime" /></nobr></td>
					<td nowrap><nobr><xfweb:objectAttribute
						name="clientHost" /></nobr></td>
					<td nowrap><nobr><xfweb:objectAttribute
						name="userName" /></nobr></td>
					<td nowrap><nobr><xfweb:objectAttribute
						name="facade" /></nobr></td>
					<td nowrap><nobr><xfweb:objectAttribute
						name="model" /></nobr></td>
					<td nowrap><nobr><xfweb:objectAttribute
						name="OId" /></nobr></td>
				</tr>
				<tr>
					<td colspan="8" height="1" width="100%" class="separatorLine"></td>
				</tr>
			</xfweb:method-result>
		</table>
		<!-- / REGISTROS --> 
		<!-- SEM REGISTRO --> <xfweb:method-no-result
			method="items">
			<TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
				<TR>
					<TD align="center" height="50" width="100%">Não existem itens
					cadastrados.</TD>
				</TR>
			</table>
		</xfweb:method-no-result> <!-- / SEM REGISTRO --></div>
		<!-- RODAPÉ -->
		<xfweb:method-pagination method="items" caption="registro(s)" />
		<!-- / RODAPÉ -->
		</body>
		</HTML>
	</xfweb:security>
</xfweb:template>
