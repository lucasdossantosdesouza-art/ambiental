<%@ page import="br.com.nexen.xfweb.util.*,java.util.*"%>
<%@ page import="br.com.nexen.xfweb.model.Action" %>
<%@ page import="br.com.nexen.xfweb.model.ActionSystem" %>
<%@ page import="br.com.nexen.xfweb.model.Audit" %>
<%@ page import="br.com.nexen.xfweb.model.Controller" %>
<%@ page import="br.com.nexen.xfweb.model.Facade" %>
<%@ page import="br.com.nexen.xfweb.model.Group" %>
<%@ page import="br.com.nexen.xfweb.model.GroupModule" %>
<%@ page import="br.com.nexen.xfweb.model.GroupModuleAction" %>
<%@ page import="br.com.nexen.xfweb.model.Model" %>
<%@ page import="br.com.nexen.xfweb.model.ModelAssociation" %>
<%@ page import="br.com.nexen.xfweb.model.ModelFactory" %>
<%@ page import="br.com.nexen.xfweb.model.Module" %>
<%@ page import="br.com.nexen.xfweb.model.ModuleConfiguration" %>
<%@ page import="br.com.nexen.xfweb.model.Notification" %>
<%@ page import="br.com.nexen.xfweb.model.Report" %>
<%@ page import="br.com.nexen.xfweb.model.Sequence" %>
<%//@ page import="br.com.nexen.xfweb.model.System" %>
<%@ page import="br.com.nexen.xfweb.model.SystemConfiguration" %>
<%@ page import="br.com.nexen.xfweb.model.User" %>

<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="org.quartz.*"%>
<%@ page import="org.quartz.utils.*"%>
<xfweb:template>

    <%
	
		SchedulerFactory schedFact = new org.quartz.impl.StdSchedulerFactory();
		Scheduler sched = schedFact.getScheduler();
    %>
  <HTML>
  <head>
  <title>Detalhes da Tarefa</title>
  <style>
BODY { border: 0; margin: 0; cursor: default; }
</style>
  <xfweb:xfaces name="template.head"/>
  </head>
  <script language="JavaScript" src="js/Pericia.js"></script>
  <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
  <!-- MENU -->
  <table width="100%" cellspacing="0" id=toolbar>
    <tr>
      <td><table cellspacing="0" >
          <tr>
            <td> <xfweb:xfaces name="menu.button">
                <xfweb:attribute name="name" value="btnPrint"/>
                <xfweb:attribute name="caption" value="Imprimir"/>
                <xfweb:attribute name="description" value="Imprimir Detalhes do Grupo"/>
                <xfweb:attribute name="action" value="print()"/>
                <xfweb:attribute name="icon"  value="icon_print.svg"/>
              </xfweb:xfaces> </td>
            <td> <xfweb:xfaces name="menu.button">
                <xfweb:attribute name="name" value="btnClose"/>
                <xfweb:attribute name="caption" value="Fechar"/>
                <xfweb:attribute name="description" value="Fechar"/>
                <xfweb:attribute name="action" value="window.close()"/>
                <xfweb:attribute name="icon"  value="icon_close.svg"/>
              </xfweb:xfaces> </td>
          </tr>
        </table></td>
    </tr>
  </table>
  <!-- / MENU -->
  <!-- TABs -->
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
    </tr>
    <tr>
      <td width="10">&nbsp;</td>
      <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr>
            <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> <table width="151" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
                <tr>
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                  <td width="91%" align="center" >Detalhess da Tarefa </td>
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
                </tr>
              </table></td>
          </tr>
        </table>
        <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr>
            <%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
          </tr>
        </table>
        <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr>
            <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
          </tr>
        </table></td>
      <td width="10">&nbsp;</td>
    </tr>
  </table>
  <!-- DIV TAB -->
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td width="10">&nbsp;</td>
      <td> <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
          <tr>
            <td> <table width="100%" border="0" align="left" cellpadding="0" cellspacing="0">
                <tr>
                  <td height="1" colspan="2"  class="linedetailfield"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>
                </tr>
				<%
			    Trigger trigger = sched.getTrigger(request.getParameter("nomeTrigger").toString(),
				request.getParameter("grupoTrigger").toString());
				
				JobDetail job = sched.getTrigger(trigger.getJobName(),
				request.getParameter("grupoJob").toString());
				
				TriggerStatus status = new TriggerStatus(trigger.getName(),);
				
				%>
                <tr>
                  <td width="20%" class="labeldetailfield"> <div align="right">Nome:&nbsp;</div></td>
                  <td  class="detailfield">&nbsp;<%=trigger.getFullName()%></td>
                </tr>
                <tr>
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>
                </tr>
                <tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Descri&ccedil;&atilde;o:&nbsp;</div></td>
                  <td class="detailfield">&nbsp;<%=job.getDescription()%></td>
                </tr>
                <tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Status:&nbsp;</div></td>
                  <td class="detailfield">&nbsp; <B><span id=""></span></B> </td>
                </tr>
				
				<tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Data Inicial:&nbsp;</div></td>
                  <td class="detailfield">&nbsp; <B><span><%=trigger.getStartTime()%></span></B> </td>
                </tr>
				
				<tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Data Final:&nbsp;</div></td>
                  <td class="detailfield">&nbsp; <B><span><%=trigger.getEndTime()%></span></B> </td>
                </tr>
				
				<tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Pr&oacute;ximo Disparo:&nbsp;</div></td>
                  <td class="detailfield">&nbsp; <B><span><%=trigger.getNextFireTime()%></span></B> </td>
                </tr>				
                <tr>
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>
                </tr>
              </table></td>
          </tr>
        </table>
        <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr>
            <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
          </tr>
        </table></td>
      <td width="10">&nbsp;</td>
    </tr>
  </table>
  </body>
  </html>
  </xfweb:template>