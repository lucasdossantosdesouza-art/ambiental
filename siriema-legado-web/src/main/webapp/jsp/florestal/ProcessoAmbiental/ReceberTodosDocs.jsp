<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*, org.apache.commons.lang.StringUtils" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="request" action="RECEBERDOCUMENTO" notification="yes">

<html>
<head>
	<title>Receber Todos Documentos</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<%
	Integer OId = new Integer(request.getParameter("OId"));
	Processo processo = Processo.findByPrimaryKey(OId);
	//ProcessoDocumento processoDocumento = ProcessoDocumento.findByPrimaryKey(OId);
%>

<script>
	function upperCase(obj){
		obj.value = obj.value.toUpperCase();
	}
</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="ProcessoDocumento" facade="FacadeReceberProcessoDocumentoTodos" controller="cUPLOAD" type="MULTIPART" destiny="core/CloseWindow.jsp">


<!-- MENU -->
<table id="toolbar" cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Atribuir Data de Recebimento"/>
						<xfweb:attribute name="description" value="Atribui a Data de Recebimento em Todos os Documentos"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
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

<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Data do Recebimento </td>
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
          <td background=".${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
   </tr>
</table>
<table>
    
                <tr><td width="100%" align="center">&nbsp;
            	  <Strong>Esta Opção Atribui uma Data de Recebimento a todos os Documentos que ainda não foram Recebidos. Não esqueça de Anexar os Arquivos Digitais!!!</Strong>
			  </td></tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB -->
<div id="tabDados_1" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 

                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

                    <tr> 
                      <td width="16%" nowrap="nowrap"> <div align="right">Data de Recebimento&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
							<xfweb:field name="dataRecebimento" type="date"> 
								<xfweb:attribute name="validationmsg" value="Informe a data de recebimento para todos os documentos."/>
								<xfweb:attribute name="mask" value="DATE"/>
								<xfweb:attribute name="required" value="yes"/>
								<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
							</xfweb:field> 

					  </td>
                    </tr>

                  </table>
				</td>
 			</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	</div>
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:security>
</xfweb:template>
