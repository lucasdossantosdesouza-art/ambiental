<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<%
	//** RECUPERA PROCESSO
	Integer pkPessoaProcesso = new Integer(request.getParameter("OId"));
	PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(pkPessoaProcesso);
	Processo processo = pessoaProcesso.getProcesso();
	Integer pkProcesso = processo.getPkProcesso();
%>
<xfweb:method name="docs" method="ProcessoDocumento.findAll" sort="pkProcessoDocumento" pagesize="9999999">
	<xfweb:filter name="processo.pkProcesso" value="<%=processo.getPkProcesso()%>" type="Integer"/>
</xfweb:method>

<xfweb:template>
<xfweb:security type="request" action="FORMARPROCESSO" notification="yes">

<html>
	<head>
    	<title>Formar Processo</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    	<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
    	<script language="JavaScript" type="text/javascript" src="../../js/prototype.maskedinput.js"></script>
<script>

function validaDocumentos(){
	
	var documentos = document.getElementById("trRegistros").getElementsByTagName("tr");
	var aceitos = true;
	
	for(i=0;i<documentos.length;i++) {
		var e = documentos[i];
		if(i % 3 == 0){
			if(e.getElementsByTagName('td')[0].getElementsByTagName('img')[0]!=null){	
				aceitos = aceitos && (e.getElementsByTagName('td')[0].getElementsByTagName('img')[0].src.indexOf("imgs/1.gif")!=-1);
				if(!aceitos){			
					   document.getElementById("btnFormarProcesso").setEnabled(false);
					   document.getElementById("btnFormarProcesso").onclick = '';
				}				
			}
		}
	}
}

function bloqueia(){
	document.getElementById("btnFormarProcesso").setEnabled(false);
	document.getElementById("btnFormarProcesso").onclick = '';
}

</script>
    </head>


	<body onload "mascararCampo()" bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="Caminho" facade="FacadeFormarProcesso" destiny="core/CloseWindow.jsp">

		<xfweb:field name="pkProcesso" type="hidden" load = "no">
			<xfweb:attribute name="value" value="<%=processo.getPkProcesso().toString() %>"/>
		</xfweb:field>

		<!-- MENU -->
		<table id="toolbar" cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.submit">
								<xfweb:attribute name="name" value="btnFormarProcesso"/>
								<xfweb:attribute name="caption" value="Formar Processo"/>
								<xfweb:attribute name="description" value="Formar Processo"/>
								<xfweb:attribute name="id" value="btnFormarProcesso"/>
								<xfweb:attribute name="icon" value="button_yes.gif"/>						
							  </xfweb:xfaces>
							</td>
							<td>
							  <xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnCancel"/>
								<xfweb:attribute name="caption" value="Cancelar"/>
								<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
								<xfweb:attribute name="action" value="window.close()"/>			
								<xfweb:attribute name="icon"  value="icon_close.svg"/>
							  </xfweb:xfaces>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<!-- / MENU -->
      	
		<!-- TAB -->
      	<table width="100%" border="0" cellspacing="0" cellpadding="0">
           <tr>
               <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
           </tr>
            <tr>
                <td width="10">&nbsp;</td>
                <td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                        <tr>
                            <td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
                                <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                                    <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1" >
                                        <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                        <td width="91%" align="center">Dados do Processo</td>
                                        <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                                    </tr>
                                </table>
             				</td>
            			</tr>
        			</table>
              <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                  <tr>
                      <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
                  </tr>
              </table>
              <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                  <tr>
                      <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
                  </tr>
              </table>
		</td>
    		<td width="10">&nbsp;</td>
  		</tr>
      	</table>

	<div id="tabDados_1" class="tabDataDiv">
		<%@ include file="Processo.jsp"%>	
		<%@ include file="Documentos.jsp" %>
					
	</div>
	 <!-- / DIV TAB -->
	
	</xfweb:form>
	</body>

	<!-- SELECIONA O PRIMEIRO TAB -->
	<script language="JavaScript">
		xFWeb.Tab('tabAba','tabDados',1);
		validaDocumentos();
	</script>
	<!-- / SELECIONA O PRIMEIRO TAB -->

</html>
</xfweb:security>
</xfweb:template>


