<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="org.quartz.*"%>
<xfweb:template>
        <HTML>
        <head>
		
    <%
	
		SchedulerFactory schedFact = new org.quartz.impl.StdSchedulerFactory();
		Scheduler sched = schedFact.getScheduler();

    	String type = request.getParameter("type");
    	String msg = request.getParameter("msg");
    %>
        	<title>Listagem de Tarefas Agendadas</title>
	    	<style>BODY { border: 0; margin: 0; cursor: default; }</style>
        	<xfweb:xfaces name="template.head"/>
        </head>
        <body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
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
          		  	<xfweb:attribute name="name" value="btnResumeJob"/>
          			<xfweb:attribute name="description" value="Iniciar Tarefa específica"/>
          			<xfweb:attribute name="caption" value="Iniciar Tarefa"/>
          			<xfweb:attribute name="action" value=""/>
          			<xfweb:attribute name="icon" value="button_new.gif"/>
          		</xfweb:xfaces>
                
        		</td>
                <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
                <td>

				<xfweb:xfaces name="menu.button">
          		  	<xfweb:attribute name="name" value="btnPauseJob"/>
          			<xfweb:attribute name="description" value="Parar Tarefa específica"/>
          			<xfweb:attribute name="caption" value="Parar Tarefa"/>
          			<xfweb:attribute name="action" value=""/>
          			<xfweb:attribute name="icon" value="button_new.gif"/>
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
                <td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>				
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
        	<xfweb:attribute name="title" value="Tarefas agendadas"/>
        </xfweb:xfaces>
        <!-- /TÍTULO MÓDULO -->
 <!-- CABEÇALHO LISTAGEM -->
        <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
          <tr>
        	<td width="25%" nowrap>
        		<xfweb:xfaces name="grid.header">
        			<xfweb:attribute name="caption" value="Nome"/>
        		</xfweb:xfaces>
        	</td>
        	<td width="50%" nowrap>
        		<xfweb:xfaces name="grid.header">
        			<xfweb:attribute name="caption" value="Descrição"/>
        		</xfweb:xfaces>
        	</td>			
        	<td width="25%" nowrap>
        		<xfweb:xfaces name="grid.header">			
        			<xfweb:attribute name="caption" value="Status"/>
        		</xfweb:xfaces>
        	</td>
          </tr>
        </table>
        <!-- / CABEÇALHO LISTAGEM -->

        <div id="divList">
        <!-- REGISTROS -->
		  <%
          String sTriggerNames[] = sched.getTriggerNames(sched.DEFAULT_GROUP);
		  
		  if(sTriggerNames.length>0){
		  for(int i=0;i<sTriggerNames.length;i++){
		  %>
		  
          <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
            <tr ondblclick="" class="line" height="20" onClick="selectLine(this,'action')" id='LN-0'>
        	  <td width="25%" nowrap><nobr><%=sTriggerNames[i]%></nobr></td>		
			  <%
			  sched.getJobDetail(sTriggerNames[i], sched.DEFAULT_GROUP);
			  %>	  
              <td width="51%" nowrap><nobr>Tarefa relativa a conclusão do convênio 01</nobr></td>
			  <td width="24%" nowrap><nobr>Em execução</nobr></td>
            </tr>
        	<tr>
        		<td colspan="3" height="1" width="100%" class="separatorLine"></td>
        	</tr>
          </table>
        <!-- / REGISTROS -->

        <!-- SEM REGISTRO -->
 			<%}}else{%>
        	  <TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
        		<TR>
        			<TD align="center" height="50" width="100%">
        				Não existem tarefas agendadas .
        			</TD>
        		</TR>
        	  </table>
        <%}%>
        <!-- / SEM REGISTRO -->
        </div>
        <!-- RODAPÉ -->
        <table width="100%" height="1" border="0" cellspacing="0" cellpadding="0" style="border-top:1px gray solid">
            <tr>
              <td>
              <table id=toolbar cellspacing="0" width="100%" border="0">
                <tr>
                    <td align="center">
                    <table cellspacing="0" width="100%">
                      <tr>
                        <td width="100%">
                          <table width="10%" border="0" cellspacing="0" cellpadding="0" align="center">
                            <tr>
                              <td width="14%" nowrap>Total de &nbsp;</td>
                              <td width="0%" nowrap class="textBold">
        					  	200
                               </td>
                                <td width="55%" nowrap>&nbsp; Tarefa(s) Agendadas. Exibindo p&aacute;gina
                                  &nbsp;</td>
                                <td width="2%" nowrap> <b> 0
                                </b></td>
                              <td width="1%" nowrap> &nbsp;de&nbsp; </td>
                              <td width="%" nowrap><b> 50
                                </b></td>
                              <td width="21%" nowrap>. </td>
                            </tr>
                          </table>
                        <td width="76" height="1">
        					<!-- NAVEGAÇÃO DA LISTAGEM -->
        					<!--xfweb:xfaces name="grid.navigation">
        						<!--xfweb:attribute name="search" value="action"/-->
        					<!--/xfweb:xfaces>
        					<!-- / NAVEGAÇÃO DA LISTAGEM -->
                        </td>
                      </tr>
                    </table>
                    </td>
                  </tr>
                </table>
        	</td>
        </tr>
        </table>
        <!-- / RODAPÉ -->
        </body>
        </HTML>
    <!--/xfweb:security-->
    </xfweb:template>
        