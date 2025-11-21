<%@ page language="java" import="br.com.nexen.xfweb.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%	
	XContext xcontext = XContext.getXContext();
	String reportController = request.getContextPath() + "/" + xcontext.getController("xreportcontroller");
%>
<xfweb:template>

<xfweb:method name="report" method="Report.findAll" sort="name" pagesize="10">
	<xfweb:filter name="module.pkModule" value="${param.ModId}" type="Integer"/> 
</xfweb:method>

<HTML>
<head>
	<title>Listagem de Sistemas</title>
	<xfweb:xfaces name="template.head"/>
</head>
<script language="javascript">
var reportId;
var fileParameter;
var undefined;
function runReport(){
	if (reportId==undefined || reportId=="" || reportId=="undefined") {
		return false;
	}
	if (fileParameter!="") {
		//xFWeb.openWindowWithRecord(480,260,'<%=request.getContextPath() + "/"%>'+fileParameter,'report');
		util.openMaxWindow('<%=request.getContextPath() + "/"%>'+fileParameter+"?OId="+reportId,'winReport');
//		location.href='<%=request.getContextPath() + "/"%>'+fileParameter+"?OId="+reportId
	}else{
		util.openMaxWindow('<%=reportController%>?ReportId='+reportId,'winReport');
//	 location.href="<%=reportController%>?ReportId="+reportId;
	}
}
</script>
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
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Gerar Relatório"/>
			<xfweb:attribute name="description" value="Gerar Relatório"/>			
			<xfweb:attribute name="action" value="runReport()"/>			
			<xfweb:attribute name="icon" value="icon_generator.svg"/>
		  </xfweb:xfaces>
		</td>
        <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
			<xfweb:attribute name="icon" value="icon_update.svg"/>
		  </xfweb:xfaces>
		</td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnPrint"/>
			<xfweb:attribute name="description" value="Imprimir Listagem"/>			
			<xfweb:attribute name="action" value="print()"/>			
			<xfweb:attribute name="icon" value="icon_print.svg"/>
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
	<xfweb:attribute name="title" value="request.title"/>
</xfweb:xfaces>
<!-- /TÍTULO MÓDULO -->
<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
  <tr> 
	<td width="50%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="report"/>				
			<xfweb:attribute name="column" value="name"/>
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>
	<td width="50%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="report"/>				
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
  <xfweb:method-result method="report"> 
    <tr class="line" height="20" onClick="selectLine(this,'report');reportId=<xfweb:objectAttribute name="pkReport"/>;fileParameter='<xfweb:objectAttribute name="fileParameter"/>'" id="LN-<xfweb:objectAttribute name="pkReport"/>"> 
      <td width="51%" nowrap><a onMouseOver="status='Gerar <xfweb:objectAttribute name="name"/> ...';return true;" onMouseOut="status='';return true;" href="javascript:;void(0);"><strong><nobr><xfweb:objectAttribute name="name"/></nobr></strong></a></td>
      <td width="49%" nowrap><nobr><xfweb:objectAttribute name="description"/></nobr></td>
    </tr>
	<tr>
		<td colspan="4" height="1" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
  <xfweb:method-no-result method="report">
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
<xfweb:method-pagination method="report" caption="registro(s)"/>
<!-- / RODAPÉ -->	
</body>
</HTML>
</xfweb:template>