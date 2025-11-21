<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<script language="JavaScript" type="text/javascript" src="js/Etapa.js"></script>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>

<%
	//** RECUPERA PROCESSO
	Integer pkPessoaProcesso = new Integer(request.getParameter("OId"));
	PessoaProcesso pessoaProcesso = PessoaProcesso
			.findByPrimaryKey(pkPessoaProcesso);
	Processo processo = pessoaProcesso.getProcesso();
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
%>
<xfweb:method name="docs" method="ProcessoDocumento.findAll" sort="pkProcessoDocumento" pagesize="9999999">
	<xfweb:filter name="processo.pkProcesso" value="<%=processo.getPkProcesso()%>" type="Integer"/>
</xfweb:method>

<xfweb:template>
<xfweb:security type="request" action="ENCAMINHARPROCESSO" notification="yes">
<html>
	<head>
    	<title>Encaminhar Processo</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
        <script language="javascript" src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/js/processo.jsp?ModId=${param.ModId}" ></script>
		<script language="javascript" src="${pageContext.request.contextPath}/jsp/core/js/BitmapButtons.js"></script>
    	<link rel=stylesheet href="${pageContext.request.contextPath}/jsp/core/theme/Default/Css/xIntranetStyle.css" type="text/css">
    </head>



	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
		
			      	<!-- Mensagem mudança de nome -->
	      	
	      		<%
	      			if(processo.getCienciaAlteracaoNome() != null){
						if(processo.getCienciaAlteracaoNome()){
							if(processo.getCaminho().getTecnico() != null){
								if(pessoa.getPkPessoa().equals(processo.getCaminho().getTecnico().getPkPessoa())){
				%>
					<xfweb:form model="Processo" facade="ProcessoCienciaUpdate" destiny="EncaminhasProcesso.jsp">
						<xfweb:field name="processoCiencia" load="no" type="hidden">
							<xfweb:attribute name="value" value="<%=processo.getPkProcesso().toString()%>"/>
							<xfweb:attribute name="id" value="processoCiencia" />
						</xfweb:field>
		
						<table width="100%" border="0" cellspacing="0" cellpadding="0">
						 	<tr>
						    	<td width="10">&nbsp;</td>
						    	<td>
									<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
									<tr>
										<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
									</tr>
									</table>
									<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="6" height="40" id="tblMain" >
										<tr>
											<td width="10">&nbsp;</td>
								            <td width="40" height="20%" >
									            <div align=center><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Information.gif" width='32' height='32'></div>
								            </td>
											<td style=" padding-right: 24px; font-weight:bold"  > O Requerente deste processo realizou uma Alteração de Nome / Razão Social. Caso deseje visualizar o Nome / Razão Social anterior, acesse os detalhes da Pessoa! </td>
											<td>
									
												<table border="0" cellspacing="0" cellpadding="0" align="left">
													<tr onselectstart="return false" onClick="atualizaCienciaProcesso()" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
					
			           									<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
														<td class="cursortext"  width="35" align="center"><span><nobr>OK</nobr></span></td>
					
			           									<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
													</tr>
												</table>
									
											</td>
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
						
					</xfweb:form>
				
				<%
								}
							}
						}
					}
				%>
	      	
	      	<!-- /Mensagem mudança de nome -->
		
		
		<xfweb:form model="Caminho" facade="FacadeEncaminharProcesso" destiny="core/CloseWindow.jsp">
	
			<xfweb:field name="pkProcesso" type="hidden" load="no">
				<xfweb:attribute name="value" value="<%=processo.getPkProcesso().toString()%>"/>
			</xfweb:field>
	
			<!-- MENU -->
			<table id="toolbar" cellspacing="0">
				<tr>
					<td>
						<table cellspacing="0">
							<tr>
								<td>
								  <xfweb:xfaces name="menu.submit">
									<xfweb:attribute name="name" value="btnEncaminhar"/>
									<xfweb:attribute name="caption" value="Encaminhar"/>
									<xfweb:attribute name="description" value="Encaminhar"/>
									<xfweb:attribute name="id" value="btnEncaminhar"/>
									<xfweb:attribute name="icon" value="button_forward.gif"/>						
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
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td width="10">&nbsp;</td>
					<td>
					<table class="tabbox" width="100%" border="0" cellspacing="10"
						cellpadding="12" align="center">
						<tr>
							<td>
								<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
									<tr>
										<td width="16%" nowrap>
											<div align="right">N&uacute;mero Processo:&nbsp;</div>
										</td>
										<td>&nbsp; <strong>
										 <%if (processo != null && processo.getNumero() != null) {
	 										out.print(processo.getNumero());
	 										} else {
	 											out.print("--");}%>
									 		</strong>
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Empreendimento:&nbsp;</div>
										</td>
										<td>&nbsp; <strong> <%
	 										if (processo != null
	 											&& processo.getEmpreendimento().getNome() != null) {
	 											out.print(processo.getEmpreendimento().getNome());
	 										} else {
	 											out.print("--");
	 										}%> </strong>
	 									</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Tipo Empreendimento:&nbsp;</div>
										</td>
										<td>&nbsp; <strong> <%
	 										if (processo != null
	 											&& processo.getEmpreendimento().getTipoEmpreendimento().getNome() != null) {
	 											out.print(processo.getEmpreendimento().getTipoEmpreendimento().getNome());
	 										} else {
	 											out.print("--");
											}%> </strong>
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Tipo Processo:&nbsp;</div>
										</td>
										<td>&nbsp; <strong> <%
	 										if (processo != null
	 											&& processo.getTipoProcesso().getNome() != null) {
												out.print(processo.getTipoProcesso().getNome());
											} else {
												out.print("--");
											}%> </strong>
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Etapa Atual:&nbsp;</div>
										</td>
										<td>&nbsp; <strong> <%
	 										if (processo != null
	 											&& processo.getCaminho() != null) {
												out.print(processo.getCaminho().getEtapa().getNome());
											} else {
												out.print("--");
											}%> </strong>
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
								</table>
							</td>
						</tr>
						<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
							<tr>	
								<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
							</tr>
						</table>
						<td width="10">&nbsp;</td>
					</table>		
				</td>
			</tr>		  			
		</table>
		<%@ include file="Encaminhamento.jsp"%>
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


