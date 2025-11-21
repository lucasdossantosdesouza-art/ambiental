<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>

<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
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
	
	
%>
<xfweb:template>
<xfweb:security type="request" action="SOLICITARCAF"  notification="yes">
	<html>
	<head>
    	<title>Solicita&ccedil;&atilde;o do CAF</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<script language="JavaScript" type="text/javascript" src="js/CAF.js"></script>

	<xfweb:form model="PessoaAtividade" facade="FacadeVerificaAtividadeCAF" destiny="externo/CAF/DetalhesCAF.jsp?ModId=${param.ModId}">
		<xfweb:field name="pessoa.pkPessoa" type="hidden" load="no">
			<xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/> 
		</xfweb:field>
	</xfweb:form>
	
	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    	
		<xfweb:form model="PessoaAtividade" facade="FacadeInsertPessoaAtividade" destiny="externo/CAF/Default.jsp?ModId=${param.ModId}">
        
		<xfweb:field name="pessoa.pkPessoa" type="hidden" load="no">
            <xfweb:attribute name="value" value="<%=pessoa.getPkPessoa().toString()%>"/> 
        </xfweb:field>
      	
	  	<!-- TÍTULO SUB MÓDULO -->
		<xfweb:xfaces name="submodule.title">
			<xfweb:attribute name="title" value="Solicita&ccedil;&atilde;o do CAF"/>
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
                                        <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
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
                            <%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
                        </tr>
                    </table>
                    <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                        <tr>
                            <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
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
										<td colspan="2" background="../../core/theme/Default/dg_bottom_shadow.gif"  height="4"></td>
									</tr>
									<tr><td colspan="2">&nbsp;</td></tr>

									
									<tr >
                                        <td width="10%" nowrap> <div align="right">Atividade&nbsp;</div></td>
                                        <td>&nbsp; 
                                            <xfweb:field name="atividade.pkAtividade" type="arvore-atividade"> 
                                              <xfweb:attribute name="validationmsg" value="Informe o campo [Atividade]."/>
                                              <xfweb:attribute name="mask" value="TEXT"/>
                                              <xfweb:attribute name="required" value="yes"/>
                                              <xfweb:attribute name="size" value="90"/>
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
									<td width="65%" nowrap>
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
									<td width="5%" nowrap>							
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
								List listaComum = pessoa.getAtividades();
							   	if( listaComum != null && !listaComum.isEmpty() ){
								 for (ListIterator iter = listaComum.listIterator(); iter.hasNext();) {
								   PessoaAtividade pessoaAtividade = (PessoaAtividade) iter.next();
								%>
									<tr class="line" onClick="selectLineClass(this,'listaComum','listaClass')" id="LN-<%=pessoaAtividade.getPkPessoaAtividade()%>,PessoaAtividade" height="20">
										<td width="65%" nowrap>&nbsp;<%=pessoaAtividade.getAtividade().getAtividade().getNomeCompleto()%></td>
										<td width="30%" nowrap>&nbsp;<%=pessoaAtividade.getAtividade().getNomeCompleto()%></td>
										<td align="center" width="5%"><nobr></nobr><a href="javascript:abrePagina(380,150,'Delete.jsp?ModId='+request.getQueryString('ModId'),'listaComum','listaClass');void(0)"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_delete.gif" alt="Excluir Atividade" border="0" align="absmiddle"/></a></td>
									</tr>
									<tr>
										<td colspan="4" height="1" width="100%" class="separatorLine"></td>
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

                    <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                        <tr>
							<td bgcolor="#eeeeee" style="border" align="center">
									<table border="0" cellspacing="0" cellpadding="0" align="center">
										<tr onselectstart="return false" onClick="javascript:xFWeb.formSubmit('FacadeVerificaAtividadeCAF');" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
											<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
											<td class="cursortext"  width="35" align="center"><span><nobr><b>Confirmar CAF</b></nobr></span></td>

											<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
										</tr>
									</table>	
							</td>
						</tr>
						<tr><td bgcolor="#eeeeee">&nbsp;</td></tr>
						<tr>
                            <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
                        </tr>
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
