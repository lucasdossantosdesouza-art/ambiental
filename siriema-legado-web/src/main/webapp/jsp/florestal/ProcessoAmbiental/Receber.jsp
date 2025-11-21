<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="br.com.nexen.florestal.model.Documento, br.com.nexen.florestal.model.ProcessoDocumento" %>
<%@ page import="org.apache.commons.lang.StringUtils" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="request" action="RECEBERDOCUMENTO" notification="yes">
<html>
<head>
	<title>Receber Documento</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<script language="javascript" src="${pageContext.request.contextPath}/jsp/commons/download/download.js"></script>
</head>

<%
	Integer OId = new Integer(request.getParameter("OId"));
	ProcessoDocumento processoDocumento = ProcessoDocumento.findByPrimaryKey(OId);
	Documento documento = Documento.findByPrimaryKey(processoDocumento.getDocumento().getPkDocumento());
	request.setAttribute("processoDocumento", processoDocumento);
%>

<script>
	function excluir(OId){
		xFWeb.openWindow(380,150,'DeleteFile.jsp?OId=' + OId);
	}

	function upperCase(obj){
		obj.value = obj.value.toUpperCase();
	}
</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="ProcessoDocumento" facade="FacadeReceberProcessoDocumento" controller="cUPLOAD" type="MULTIPART" destiny="core/CloseWindow.jsp">


<!-- MENU -->
<table id="toolbar" cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Receber"/>
						<xfweb:attribute name="description" value="Receber Documento"/>			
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
                    <td width="91%" align="center"> Dados do Recebimento </td>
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
						<td align="right" height="25">Documento&nbsp;</td>
						<td>&nbsp; <%out.print(documento.getNome());%></td>
					</tr>

					<c:if test="${processoDocumento.dataRecebimento != null}">
						<tr>
							<td align="right" height="25">Data&nbsp;</td>
							<td>&nbsp;
								<%
									SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
									String date = sdf.format(processoDocumento.getDataRecebimento());
									out.print(date);
								%>
							</td>
						</tr>
					</c:if>
				<%
					String url = processoDocumento.getArquivo();
					if (!StringUtils.isEmpty(url)){
				%>
					<input type="hidden" name="arquivo_on" value="<%=url%>">					
					<tr> 
						<td width="16%" nowrap="nowrap"> <div align="right">Arquivo&nbsp;</div></td>
						<td width="5%" style="padding:6px;">
							<table cellspacing="0" cellpadding="0" border="0" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" id="toolbar">
								<tr>
									<td title="Visualizar" height="100%" class="toolBarButton"
										onclick="openWindowValid('<%=url%>');void(0)"
										id="btnVisualizarImagem"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_search.gif" align="absMiddle"> Visualizar</td>
								</tr>
							</table>						
						</td>
						<td width="79%" valign="middle">
							<table cellspacing="1" cellpadding="0" border="0" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" id="toolbar">
								<tr>
									<td title="Excluir" height="100%" class="toolBarButton" onClick="excluir('<%=OId%>');void(0)" id="btnExcluirImagem"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete.gif" align="absMiddle"> Excluir</td>
								</tr>
							</table>
						</td>
					</tr>
				<%}else{%>    
					<tr> 
                      <td width="16%" nowrap="nowrap"> <div align="right">Arquivo&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="arquivo" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o documento digitalizado"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>

					  </td>
                    </tr>
				<%}%>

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
