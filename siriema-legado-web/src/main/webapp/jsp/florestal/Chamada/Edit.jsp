<%@ page import="java.util.*, br.com.nexen.florestal.model.*, org.apache.commons.lang.StringUtils"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#1034" action="UPDATE" notification="yes">
<head>
	<title> Editar Chamada</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<script>
function excluir(OId){
	parametros = 	'?fieldName=imagem_on';
	parametros = parametros + '&OId=' + OId;
	parametros = parametros + '&titulo=' + document.all['titulo_on'].value;
	parametros = parametros + '&texto=' + document.all['texto_on'].value;
	parametros = parametros +'&link=' + document.all['link_on'].value;
    for (i=0; i<document.all['publicada_on'].length; i++){
       if (document.all['publicada_on'][i].checked)
		parametros = parametros +'&publicada=' + document.all['publicada_on'][i].value;
	    break;
    }
	xFWeb.openWindow(300,150,'DeleteImage.jsp'+parametros);
}
	</script>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Chamada" facade="FacadeUpdateChamada" controller="cUPLOAD" type="MULTIPART" destiny="core/CloseWindow.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Salvar"/>
						<xfweb:attribute name="description" value="Salvar e Fechar"/>			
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
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Editar  Chamada </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
            
          </td>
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
<!-- / TABs -->	
<%
	Integer OId = new Integer(request.getParameter("OId"));
	Chamada chamada = Chamada.findByPrimaryKey(OId);
%>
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
                      <td width="16%" nowrap> <div align="right">T&iacute;tulo&nbsp;&nbsp;</div></td>
                      <td colspan="2">
				  	     <input type="text" name="titulo_on" size="50" maxlength="60" required="yes" mask="TEXT" validationmsg="Informe o t&iacute;tulo da chamada" title="Informe o t&iacute;tulo da chamada" 
						  <%
							if (request.getParameter("titulo") != null) {
								out.print("value=\""+request.getParameter("titulo")+"\">");
							} else{ 
								out.print("value=\""+chamada.getTitulo()+"\">");
						    } 
						  %>
						 <img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio. Informe o t&iacute;tulo da chamada">
				  	    
                    </tr>
					
					<tr> 
                      <td width="16%" nowrap> <div align="right">Texto&nbsp;&nbsp;</div></td>
                      <td colspan="2">
						
						<textarea name="texto_on" rows="5" cols="50" maxlength="150" mask="TEXT" validationmsg="Informe o texto da chamada" title="Informe o texto da chamada"><%if (request.getParameter("texto") != null) {
								out.print(request.getParameter("texto"));
							} else{ 
								if(chamada.getTexto() != null) {
									out.print(chamada.getTexto());
								}
						    } 
						  %></textarea>
						 </td>
                    </tr>
				  <%
					String url = chamada.getImagem();
					if (!StringUtils.isEmpty(url)){
				  %>
				  	<input type="hidden" name="imagem_on" value="<%=chamada.getImagem()%>">
					<tr> 
                      <td width="16%" nowrap > <div align="right">Imagem&nbsp;&nbsp;</div></td>
                      <td width="7%" align="center" valign="middle"><table cellspacing="0" cellpadding="0" border="0" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" id="toolbar">
							 <tr>
							   <td title="Visualizar" height="100%" class="toolBarButton" onClick="javascript:xFWeb.openWindow(250,250,'${pageContext.request.contextPath}/jsp/xfweb/FileViewer/File.jsp?url=<%=url%>');void(0)" id="btnVisualizarImagem"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_search.gif" align="absMiddle"> Visualizar</td>
							 </tr>
				        </table>						</td>
						<td width="71%" valign="middle"><table cellspacing="0" cellpadding="0" border="0" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" id="toolbar">
                          <tr>
                            <td title="Excluir" height="100%" class="toolBarButton" onClick="excluir('<%=OId%>');void(0)" id="btnExcluirImagem"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete.gif" align="absMiddle"> Excluir</td>
                          </tr>
                        </table></td>
						
					</tr>
				   <%
					}else{
				   %>     
				 
					<tr> 
                      <td width="16%" nowrap> <div align="right">Imagem&nbsp;&nbsp;</div></td>
                      <td colspan="2">		
				  	    <xfweb:field name="imagem" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe a imagem da chamada"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>					  </td>
                    </tr>
				<%}%>
					<tr> 
                      <td width="16%" nowrap> <div align="right">Link&nbsp;&nbsp;</div></td>
                      <td colspan="2">
				  	    <input type="text" name="link_on" size="50" maxlength="100" required="yes" mask="TEXT" validationmsg="Informe o link da chamada" title="Informe o link da chamada" 
				  	      <%
							if (request.getParameter("link") != null) {
								out.print("value=\""+request.getParameter("link")+"\">");
							} else if (chamada.getLink() != null){ 
								out.print("value=\""+chamada.getLink()+"\">");
						    } 
						  %>
					  </td>
                    </tr>

					<tr> 
                      <td width="16%" nowrap> <div align="right">Publicada&nbsp;&nbsp;</div></td>
                      <td colspan="2">
				  	       <%
							if (request.getParameter("publicada") != null) {
								if ("1".equals(request.getParameter("publicada").toString())){
									out.print("<input type=\"radio\" name=\"publicada_on\" checked value=\"1\"> Sim <input type=\"radio\" name=\"publicada_on\" value=\"0\"> Não");
								} else {
									out.print("<input type=\"radio\" name=\"publicada_on\" value=\"1\"> Sim <input type=\"radio\" name=\"publicada_on\" checked value=\"0\"> Não");
								}
   							} else {  
						  %>  
						  
				  	    <xfweb:field name="publicada" type="radio"> 
					      <xfweb:attribute name="value" value="1"/>
						  <xfweb:attribute name="checked" value="yes"/>
					    </xfweb:field>
						Sim
					    <xfweb:field name="publicada" type="radio"> 
					      <xfweb:attribute name="value" value="0"/>
					    </xfweb:field>
						Não					  
						  <%}%>
						</td>
                    </tr>
                  </table>
				</td>
 			</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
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
