
<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
		</tr>
		<tr>
			<td width="10">&nbsp;</td>
			<td> 
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr  >
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
									<td width="91%" align="center" >Documentos Requisitados</td>
									<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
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


	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="10">
					<td align="right" style="padding:6px;">
						<table cellspacing="0" cellpadding="0" border="1" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px">
							<tr>
								<td title="Receber Todos" height="100%" class="toolBarButton" onClick="xFWeb.openWindow(550,280,'${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/ReceberTodosDocs.jsp?ModId=${ModId}&OId=<%=processo.getPkProcesso()%>')"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_forward.gif" align="absMiddle">&nbsp;<strong>Receber Todos</strong></td>
							</tr>
						</table>
					</td>
						<tr>				
						<td> 
							<!-- REGISTROS -->
							<table id="trRegistros" class="tabshadow" border="0" width="100%" cellspacing="0" cellpadding="2">
								<xfweb:method-result method="docs" variableName="doc">
									<tr >
										<c:if test="${doc.status==null}">
											<td width="5%"><img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imgs/vazio.gif" /></td>
										</c:if>

										<td width="5%"><img src="${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/imgs/<xfweb:objectAttribute name="status"/>.gif"  /></td>
										<td nowrap="nowrap"><strong><xfweb:objectAttribute name="documento.nome" /></strong></td>
										<xfweb:security type="request" action="RECEBERDOCUMENTO" notification="no">
											<td align="right" style="padding:6px;">
												<table cellspacing="0" cellpadding="0" border="0" style="height:18;width:35;border-right-color:#999999;border-right-style:solid;border-right-width:1px" id="toolbar">
													<tr>
														<c:if test="${doc.status==0 }">
															<td title="Receber" height="100%" class="toolBarButton" onClick="xFWeb.openWindow(550,280,'${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/Receber.jsp?ModId=${ModId}&OId=<xfweb:objectAttribute name="pkProcessoDocumento" />')"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_forward.gif" align="absMiddle">&nbsp;Receber</td>
														</c:if>
														<c:if test="${doc.status==1 }">
															<td title="Editar" height="100%" width="100%" class="toolBarButton" onClick="xFWeb.openWindow(550,280,'${pageContext.request.contextPath}/jsp/florestal/ProcessoAmbiental/EditarDocumento.jsp?ModId=${ModId}&OId=<xfweb:objectAttribute name="pkProcessoDocumento" />')"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_edit.gif" align="absMiddle">&nbsp;Editar&nbsp;</td>
														</c:if>
														
													</tr>
												</table>						
											</td>
										</xfweb:security>
									</tr>
									<tr>
                                        <td height="1" width="100%" colspan="3" bgcolor="white"></td>
                                    </tr>									
								</xfweb:method-result>
							</table>  
							<!-- / REGISTROS -->

							<!-- SEM REGISTRO -->
							<table border="0" cellpadding="0" cellspacing="0" width="100%">
								<xfweb:method-no-result method="docs"> 
									<tr>
										<td align="center" height="50" width="100%">
										N&atilde;o existem itens cadastrados.
										</td>
									</tr>
								</xfweb:method-no-result>
							</table>
							<!-- / SEM REGISTRO -->
							<!-- RODAPÉ -->
								<xfweb:method-pagination method="docs" caption="registro(s)"/>
							<!-- / RODAPÉ -->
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
