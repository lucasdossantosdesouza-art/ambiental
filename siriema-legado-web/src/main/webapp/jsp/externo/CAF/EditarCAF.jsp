<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	XContext.logger.debug("Pessoa: "+pessoa.getPkPessoa().toString());
	String teste = "";
	String detalhe = null;
	String editar = null;
	Integer pk = null;
	if(request.getParameter("detalhe") != null){
		detalhe = request.getParameter("detalhe");
	}
	if(request.getParameter("editar") != null){
		editar = request.getParameter("editar");
	}
	String OId = request.getParameter("OId");
	if(OId != null && !OId.equals("null")){
		pk = new Integer(OId.toString());
	}
	
	List atividades = pessoa.getAtividades();
	List listaComum = (List) request.getSession(true).getAttribute("atividades");
	if (listaComum == null){
		listaComum = new ArrayList();
		for (ListIterator iter = atividades.listIterator(); iter.hasNext();) {
			PessoaAtividade pessoaAtividade = (PessoaAtividade) iter.next();
			listaComum.add(pessoaAtividade);
		}
		request.getSession(true).setAttribute("atividades",listaComum);
	}
%>

<xfweb:template>
<xfweb:security type="request" action="SOLICITARCAF"  notification="yes">
	<html>
  	<xfweb:method name="itensAtividade" method="Atividade.findAll" sort="codigo" pagesize="99999">
		<xfweb:filter name="pkPessoa" value="${param.OId}" type="Integer"/>
	</xfweb:method> 
	<head>
    	<title>Edi&ccedil;&atilde;o do CAF</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<xfweb:form model="CAF" facade="FacadeUpdateCAF" destiny="core/CloseWindow.jsp">

	<xfweb:field name="fkPessoa" type="hidden" load="no">
            <xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/> 
        </xfweb:field>
	</xfweb:form>

	<script language="JavaScript" type="text/javascript" src="js/CAF.js"></script>

	<script>
	function adicionar(){
		if (document.getElementById('fkAtividade').value != ''){
			xFWeb.formSubmit('FacadeUpdateAtividadeCAF');
		}
	}
	</script>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    
	<xfweb:form model="Atividade" facade="FacadeUpdateAtividadeCAF" destiny="<%="jsp/externo/CAF/EditarCAF.jsp?ModId="+request.getParameter("ModId")%>">
        
		<xfweb:field name="fkPessoa" type="hidden" load="no">
            <xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/> 
        </xfweb:field>

		<!-- MENU SUB MÓDULO -->
		<table id=toolbar cellspacing=0>
		  <tbody> 
		  <tr> 
			<td> 
			  <table cellspacing=0>
				<tbody> 
				<tr onselectstart="return false"> 
				<td><img src="${pageContext.request.contextPath}core/theme/Default/pix.gif" width="3" height="1"></td>
				<td>
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnEdit"/>
						<xfweb:attribute name="caption" value="Sair"/>
						<xfweb:attribute name="description" value="Sair"/>			
						<xfweb:attribute name="action" value="location.href='${pageContext.request.contextPath}/jsp/core/CloseWindow.jsp'"/>			
						<xfweb:attribute name="icon"  value="icon_close.svg"/>
					  </xfweb:xfaces>
				</td>
				</tr>
				</tbody>
			  </table>
			</td>
			<td width="10">&nbsp;</td>
		  </tr>
		  </tbody>
		</table>
		<!-- / MENU SUB MÓDULO -->
      	
	  	<!-- TÍTULO SUB MÓDULO -->
		<xfweb:xfaces name="submodule.title">
			<xfweb:attribute name="title" value="Edi&ccedil;&atilde;o do CAF"/>
		</xfweb:xfaces>
		<!-- /TÍTULO MÓDULO -->

      	<!-- TABs -->
      	<table width="100%" border="0" cellspacing="0" cellpadding="0">
        	<tr>
        		<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
                                        <td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
                                            <table width="180" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                                                <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
                                                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                                                    <td width="91%" align="center">Atividades Florestais</td>
                                                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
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
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
        	<tr>
            	<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table bgcolor="#eeeeee" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
                                    <tr>
                                        <td>
                                            <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                                    									
									<tr>
										<td colspan="2">&nbsp;Selecione as atividades florestais que voc&ecirc; pratica.</td>
									</tr>	
									<tr><td colspan="2">&nbsp;</td></tr>


									<tr>
										<td colspan="2" background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"  height="4"></td>
									</tr>
									<tr><td colspan="2">&nbsp;</td></tr>

									
									<tr >
                                        <td width="10%" nowrap> <div align="right">Atividade&nbsp;</div></td>
                                        <td>&nbsp; 
                                            <xfweb:field name="atividade.pkAtividade" type="arvore-atividade" load="no"> 
                                              <xfweb:attribute name="validationmsg" value="Informe o campo Atividade."/>
                                              <xfweb:attribute name="mask" value="TEXT"/>
                                              <xfweb:attribute name="required" value="yes"/>
                                              <xfweb:attribute name="size" value="100"/>
                                              <xfweb:attribute name="id" value="fkAtividade"/>
                                            </xfweb:field>
                                        </td>
                                    </tr>	

                                </table>
                            </td>
                        </tr>
                    </table>
				</td>
            	<td width="10">&nbsp;</td>
			</tr>
		</table>
		
		<!-- LISTAGEM ATIVIDADES DO CAF -->
		<table width="99%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td width="10">&nbsp;</td>
				<td>
				<table bgcolor="#eeeeee"width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>				  
						<td><!-- CABEÇALHO LISTAGEM -->
							<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
								<tr>
									<td width="63%" nowrap>
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="search" value="items"/>
											<xfweb:attribute name="caption" value="Classe"/>
										</xfweb:xfaces>
									</td>
									<td width="30%" nowrap>							
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="search" value="items"/>
											<xfweb:attribute name="caption" value="Sub-classe"/>
										</xfweb:xfaces>
									</td>
									<td width="7%" nowrap>							
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="search" value="items"/>
											<xfweb:attribute name="caption" value="Excluir"/>
										</xfweb:xfaces>
									</td>
								</tr>
							</table>
							<!-- / CABEÇALHO LISTAGEM -->
							<!-- REGISTROS -->
							<div style="overflow-y:auto"> 
							<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
							<INPUT type="Hidden" id="XFWEB_SEARCH_LISTACOMUM_SELECTED" name="XFWEB_SEARCH_LISTACOMUM_SELECTED" value="">
							<INPUT type="Hidden" id="XFWEB_SEARCH_LISTACLASS_SELECTED" name="XFWEB_SEARCH_LISTACLASS_SELECTED" value="">
							<% 
								String bgLine = "listagem_tipo_1";
															   
							   if( listaComum != null && !listaComum.isEmpty() ){
								 for (ListIterator iter = listaComum.listIterator(); iter.hasNext();) {
								   PessoaAtividade pessoaAtividade = (PessoaAtividade) iter.next();
								%>
									<tr class="line" onClick="selectLineClass(this,'listaComum','listaClass')" id="LN-<%=pessoaAtividade.getPkPessoaAtividade()%>,PessoaAtividade" height="20">
										<td width="63%" nowrap>&nbsp;<%=pessoaAtividade.getAtividade().getAtividade().getNomeCompleto()%></td>
										<td width="30%" nowrap>&nbsp;<%=pessoaAtividade.getAtividade().getNomeCompleto()%></td>
										<td align="center" width="7%"><nobr></nobr><a href="javascript:abrePagina(380,150,'DeleteAtividade.jsp?ModId='+request.getQueryString('ModId'),'listaComum','listaClass');void(0)"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete.gif" alt="Excluir Atividade" border="0" align="absmiddle"/></a></td>
									</tr>
									<tr>
										<td colspan="3" height="1" width="100%" class="separatorLine"></td>
									</tr>

								<%}}else{%>	
									<!-- SEM REGISTRO -->
									<tr>
										<td align="center" height="50" width="100%"> N&atilde;o existem atividades associadas. </td>
									</tr>
									<!-- / SEM REGISTRO -->
								<%}%>
								</table>
								<!-- / REGISTROS -->					
								</div>
							</td>
						</tr>
					</table>
		
					<table bgcolor="#eeeeee" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr><td>&nbsp;</td></tr>
						<tr>
						    <td width="10">&nbsp;</td>
							<td>
								<table bgcolor="#eeeeee"width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
									<tr>				  

									</tr>
								</table>
							</td>
							<td width="10">&nbsp;</td>
						<tr>
						<tr><td>&nbsp;</td></tr>
                    </table>

 				</td>
			</tr>
		</table>	
		<!-- FIM LISTAGEM DAS ATIVIDADES DO CAF -->

      </div>
      <!-- / FIM ABA ATIVIDADES DO CAF -->

	</xfweb:form>
    </body>
    </html>
</xfweb:security>
</xfweb:template>


<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
