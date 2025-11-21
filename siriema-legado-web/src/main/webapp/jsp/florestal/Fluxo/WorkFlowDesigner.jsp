<%@ page contentType="text/html; charset=iso-8859-1" language="java" import="java.sql.*" errorPage="" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#1077" action="VIEW" notification="yes">
<%
	Integer OId = new Integer(request.getParameter("OId"));
	request.getSession(true).setAttribute("FluxoId",OId);
    Fluxo fluxo = Fluxo.findByPrimaryKey(OId);
	String nome = null;
	String descricao = null;
	if(fluxo != null){
		nome = fluxo.getNome();
		descricao = fluxo.getDescricao();
	}
	if (descricao==null){
		descricao = " - - - SEM DESCRIÇÃO - - - ";
	}
	String valido;
	String mode = request.getParameter("mode");
	if (mode==null){
		mode = "0";
	}	
	if(fluxo.getValido().intValue()==Fluxo.SIM)
		valido="( Ativo )";
	else
		valido="( <font color='red'> Inativo </font>)";			
%>
<HTML>
<head>
	<title> Workflow Designer 1.0: <%=nome%> </title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>
<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>
<script language="JavaScript">
function salvarFluxo(){
		var movieID = document.all["WorkFlowDesinger"];   	
		 movieID.SetVariable("_root.flag", "1");
		 util.WindowInformation("O fluxo será validado. Favor aguarde a atualização da página.");
		 document.all["ligacoes"].value = movieID.getVariable("_root.globalLigacoes");
		 document.all["posicoes"].value = movieID.getVariable("_root.globalPosicoes");
		 xFWeb.formSubmit('WorkFlowUpdate');
}

function editEtapa(){
	var movieID = document.all["WorkFlowDesinger"];   	
	var EtapaId = movieID.getVariable("_root.StatusId");
	if (EtapaId==""){
	    util.WindowExclamation("Selecione um status do fluxo para Editar.");
		return false;
	}
	xFWeb.openWindow(600,350,'../Etapa/Edit.jsp?OId='+EtapaId,'items');
}

function deleteEtapa(){
	var movieID = document.all["WorkFlowDesinger"];   	
	var EtapaId = movieID.getVariable("_root.StatusId");
	if (EtapaId==""){
	    util.WindowExclamation("Selecione uma etapa do fluxo para excluir.");
		return false;
	}
	xFWeb.openWindow(380,150,'../Etapa/Delete.jsp?OId='+EtapaId,'items');
}
</script>
<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Fluxo" facade="WorkFlowUpdate" destiny="florestal/Fluxo/WorkFlowDesigner.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<xfweb:security module="#1077" action="SALVARFLUXO">
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Salvar Fluxo"/>
						<xfweb:attribute name="description" value="Salvar Fluxo"/>			
						<xfweb:attribute name="action" value="salvarFluxo();"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
					  </xfweb:xfaces>
		  			</td>
					<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
					<td>
					  <select class="forminput" name="mode" onChange="location.href='WorkFlowDesigner.jsp?OId=<%=request.getParameter("OId")%>&mode='+this[this.selectedIndex].value">
					  		<option value="0" <%if (mode.equalsIgnoreCase("0")){ out.print(" selected");}%>>Modo Edição</option>
					  		<option value="1" <%if (mode.equalsIgnoreCase("1")){ out.print(" selected");}%>>Modo Impressão</option>
					  </select>
					</td>		
			
					<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>			<xfweb:security module="#1077" action="INSERTETAPA">
					<td>
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnNovaEtapa"/>
						<xfweb:attribute name="caption" value="Nova Etapa"/>
						<xfweb:attribute name="description" value="Nova Etapa"/>			
						<xfweb:attribute name="action" value="xFWeb.openWindow(550,350,'../Etapa/New.jsp?fluxoOId='+request.QueryString('OId'));"/>			
						<xfweb:attribute name="icon" value="icon_new.svg"/>
					  </xfweb:xfaces>
					</td>
					</xfweb:security>
					<xfweb:security module="#1077" action="UPDATEETAPA">
					<td>
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnEditEtapa"/>
						<xfweb:attribute name="caption" value="Editar Etapa"/>
						<xfweb:attribute name="description" value="Editar Etapa do Fluxo"/>			
						<xfweb:attribute name="action" value="editEtapa()"/>			
						<xfweb:attribute name="icon" value="icon_edit.svg"/>
					  </xfweb:xfaces>
					</td>		 
					</xfweb:security>
					<xfweb:security module="#1077" action="DELETEETAPA">
					<td>
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnDelete"/>
						<xfweb:attribute name="caption" value="Excluir"/>
						<xfweb:attribute name="description" value="Excluir Status"/>			
						<xfweb:attribute name="action" value="deleteEtapa()"/>			
						<xfweb:attribute name="icon" value="icon_disable.svg"/>
					  </xfweb:xfaces>
					</td>        
					</xfweb:security>
					<xfweb:security module="#1077" action="INSERTETAPA,UPDATEETAPA,DELETEETAPA" operator="OR">
					<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
					</xfweb:security>
					</xfweb:security>
			        <td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnPrint"/>
						<xfweb:attribute name="description" value="Imprimir Fluxo"/>
						<xfweb:attribute name="caption" value="Imprimir"/>
						<xfweb:attribute name="action" value="window.print();"/>
						<xfweb:attribute name="icon"  value="icon_print.svg"/>
					  </xfweb:xfaces>
					</td>															
					<td>
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnRefresh"/>
						<xfweb:attribute name="caption" value="Atualizar"/>
						<xfweb:attribute name="description" value="Atualizar Página"/>			
						<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
						<xfweb:attribute name="icon"  value="icon_update.svg"/>
					  </xfweb:xfaces>
					</td>					
					<td>
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnHelp"/>
						<xfweb:attribute name="caption" value="Ajuda ... "/>
						<xfweb:attribute name="description" value="Ajudar / Sobre o Workflow Designer ..."/>			
						<xfweb:attribute name="action" value="xFWeb.openWindow(550,350,'Help.jsp','1','1')"/>			
						<xfweb:attribute name="icon" value="button_help.gif"/>						
					  </xfweb:xfaces>
					</td>					
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnClose"/>
						<xfweb:attribute name="caption" value="Fechar"/>
						<xfweb:attribute name="description" value="Fechar Ajuda"/>			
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

<table height="72" cellpadding="0" cellspacing="0" border="0" width="100%" class="tblHeader">
<tr>
<td height="36" background="../../core/theme/Default/bg_title_submodule.gif" valign="middle" width="100%"><span class="titleSubModule">&nbsp;&nbsp;&nbsp;Workflow Designer 1.0:  <%=nome%> <%=valido%></span></td>
</tr>
</table>
<table width="100%"  border="0" cellspacing="5" cellpadding="5">
  <tr>
    <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
      <tr>
        <td align="center" nowrap><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/info.gif" width="15" height="16" align="absmiddle"></td>
        <td nowrap> <strong>&nbsp;Descri&ccedil;&atilde;o / Objetivo do Fluxo</strong></td>
      </tr>
      <tr>
        <td width="2%">&nbsp; </td>
        <td width="98%"><p><%=descricao%></p></td>
      </tr>
      <tr>
        <td colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="10"></td>
      </tr>
    </table>
	<% if (mode.equalsIgnoreCase("1")){
		    Iterator iEtapa = fluxo.getEtapas();
	%>

	
<table height="72" cellpadding="0" cellspacing="0" border="0" class="tblHeader"  width="100%"  style="width:100%" >
<tr>
<td height="36" background="../../core/theme/Default/bg_title_submodule.gif" valign="middle" width="100%"><span class="titleSubModule">&nbsp;&nbsp;&nbsp;Detalhes dos Status</span></td>
</tr>
</table>
<%
		while(iEtapa.hasNext()) {
			Etapa etapa = (Etapa) iEtapa.next();

%>	
  <!-- TABs -->
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
    </tr>
    <tr>
      <td width="10">&nbsp;</td>
      <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr>
            <td height="24" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> <table width="151" border="0" align="left" cellpadding="0" cellspacing="0">
                <tr>
                  <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
                  <td width="91%" height="24" nowrap align="center" ><strong><%=etapa.getNome()%></strong></td>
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
                <tr>
                  <td width="20%" class="labeldetailfield"> <div align="right">Tipo:&nbsp;</div></td>
                  <td  class="detailfield">&nbsp;
                    <B>
					<%
						if (etapa.getTipo().intValue() == Etapa.PRE_PROCESSO) {
							out.println("Pré-Processo");
						} else if (etapa.getTipo().intValue() == Etapa.UNIDADE_CONSERVACAO) {
							out.println("Unidade de Conversão");
						} else if (etapa.getTipo().intValue() == Etapa.VISTORIA) {
							out.println("Vistoria");
						} else if (etapa.getTipo().intValue() == Etapa.CONCLUIDO) {
							out.println("Concluído");
						} else {
							out.println("Arquivamento");
						}
					%>
					
					</B> </td>
                </tr>
                <tr>
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>
                </tr>
                <tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">&nbsp;</div></td>
                  <td class="detailfield"><table width="100%"  border="0" cellpadding="0" cellspacing="0">
                        <tr>
                          <td width="1%">&nbsp;</td>
                          <td width="98%"><strong>Ao encaminhar para esta etapa o usu&aacute;rio respons&aacute;vel deve?</strong></td>
                        </tr>
                        <tr>
                          <td>&nbsp;</td>
                          <td><table class="tabshadow" width="1%" border="0" cellspacing="0" cellpadding="0" align="left">
                            <tr>
                              <td nowrap  class="Texto" style="vertical-align:text-top ">							  <%
							  	if (etapa.getPessoal().intValue()==Etapa.ENCAMINHAMENTO_CENTROINFORMACAO){
									out.println("[ <img src='../../core/theme/Default/Icons/button_no.gif' width='12'> ]");
								}else{
									out.println("[ &nbsp;&nbsp; ]");
								}
							  %>&nbsp;N&atilde;o ser informado (Dispon&iacute;vel para Grupo)&nbsp;&nbsp;
							  <%if (etapa.getPessoal().intValue()==Etapa.ENCAMINHAMENTO_OBRIGATORIO){
									out.println("[ <img src='../../core/theme/Default/Icons/button_no.gif' width='12'> ]");
								}else{
									out.println("[ &nbsp;&nbsp; ]");
								}
							  %>&nbsp;Ser obrigat&oacute;rio&nbsp;&nbsp;
							  	<%if (etapa.getPessoal().intValue()==Etapa.ENCAMINHAMENTO_OBRIGATORIO){
									out.println("[ <img src='../../core/theme/Default/Icons/button_no.gif' width='12'> ]");
								}else{
									out.println("[ &nbsp;&nbsp; ]");
								}
							  %>&nbsp;Ser opcional
							  							  							  
							  
							  </td>
                            </tr>
                          </table></td>
                        </tr>
                      </table>				  
				  
				  </td>
                </tr>				
                <tr>
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>
                </tr>
                <tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Descri&ccedil;&atilde;o:&nbsp;</div></td>
                  <td class="detailfield">&nbsp;<%
				  		if (etapa.getDescricao()==null){
							out.print(" - - - SEM DESCRIÇÃO - - - ");
						}else{
							out.print(etapa.getDescricao());
						}
				  %> </td>
                </tr>
                <tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Centros de Informação:&nbsp;</div></td>
                  <td class="detailfield"> 
				  	<%
						Iterator iEtapasCentroInformacao = etapa.getEtapaCentroInformacao();
						if (!iEtapasCentroInformacao.hasNext()){
							out.print(" - - - SEM CENTROS DE INFORMAÇÃO - - - ");
						}						
						while(iEtapasCentroInformacao.hasNext()){
							EtapaCentroInformacao etapaCentroInformacao = (EtapaCentroInformacao)iEtapasCentroInformacao.next();
							out.print("&nbsp;&nbsp;"+etapaCentroInformacao.getCentroInformacao().getNome());
							if (iEtapasCentroInformacao.hasNext()){
								out.print("<br> ");
							}
						}
					%>
				  
				   </td>
                </tr>
                <tr>
                  <td height="1" colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="1"></td>
                </tr>
                <tr>
                  <td width="20%"  class="labeldetailfield"> <div align="right">Eventos / Ações:&nbsp;</div></td>
                  <td class="detailfield">
				  	<%
						Iterator iEventosEtapa = etapa.getParametroEvento();
						if (!iEventosEtapa.hasNext()){
							out.print(" - - - SEM EVENTOS - - - ");
						}
						int ordem = 0;
						while(iEventosEtapa.hasNext()){
							EtapaEvento etapaEvento = (EtapaEvento)iEventosEtapa.next();
							ordem++;
							out.print("&nbsp;&nbsp;"+ordem+"&deg; - "+etapaEvento.getEvento().getNome());
							if (iEventosEtapa.hasNext()){
								out.print("<br> ");
							}
						}
					%>
				  
				   </td>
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
	
	
	
	
	 
	  <%
	  }
	  }%>
	      </td>
  </tr>
</table>
<% if (mode.equalsIgnoreCase("1")){%>
<table height="72" cellpadding="0" cellspacing="0" border="0"  class="tblHeader"  width="100%"  style="width:100%" >
<tr>
<td height="36" background="../../core/theme/Default/bg_title_submodule.gif" valign="middle" width="100%"><span class="titleSubModule">&nbsp;&nbsp;&nbsp;Visualização Gráfica</span></td>
</tr>
</table>
<%}%>
<object id="WorkFlowDesinger" classid="clsid:D27CDB6E-AE6D-11cf-96B8-444553540000" codebase="http://download.macromedia.com/pub/shockwave/cabs/flash/swflash.cab#version=5,0,0,0" width="100%" height="1536">
          <param name=movie value="WorkFlowDesinger.swf">
          <param name=quality value=high>
          <embed src="WorkFlowDesinger.swf" quality=high pluginspage="http://www.macromedia.com/shockwave/download/index.cgi?P1_Prod_Version=ShockwaveFlash" type="application/x-shockwave-flash" width="100%" height="1536">
          </embed> 
  </object>
  
<input type="hidden" name="ligacoes" size="" id="ligacoes" class="" maxlength="" mask="" validationexpression="" validationmsg="" title="" value="">

<input type="hidden" name="posicoes" size="" id="posicoes" class="" maxlength="" mask="" validationexpression="" validationmsg="" title="" value="">

<xfweb:field name="FluxoId" type="hidden" load="false" active="no">
	<xfweb:attribute name="value" value="REQUEST.OId" />
</xfweb:field>
</xfweb:form>
 </body>
 </HTML>
</xfweb:security>
 
</xfweb:template>
<script>
	setCookie("ckcentros"," ",1);
</script>