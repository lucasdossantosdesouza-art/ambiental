<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/externo/Processo/js/Participantes.js" charset="utf-8"></script>

<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
	 		<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                      <td colspan="3">
                        <!-- CABEÇALHO LISTAGEM -->
                        <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
                          <tr>
                            <td width="48%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Participantes do Processo"/>
                              </xfweb:xfaces> </td>
                            <td width="36%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Papel do Participante"/>
                              </xfweb:xfaces> </td>
                            <td width="8%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Adicionar"/>
                              </xfweb:xfaces> </td>
                            <td width="8%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Remover"/>
                              </xfweb:xfaces> </td>
                          </tr>
                        </table>
                        <!-- / CABEÇALHO LISTAGEM -->
                      </td>
                    </tr>
                    <tr> 
                      <td width="40%">&nbsp;
					    <xfweb:field name="searchParticipante" type="search-object" active="no" load="no"> 
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attribute name="validationmsg" value="Favor informar a Pessoa."/>
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="size" value="50"/>
							<xfweb:attribute name="width" value="700"/>
							<xfweb:attribute name="height" value="240"/>
							<xfweb:attribute name="page" value="${pageContext.request.contextPath}/jsp/externo/Processo/SearchObject.jsp"/>
							<xfweb:attribute name="title" value="Localizar Pessoa"/>
                        </xfweb:field>
                      </td>
                      <td width="30%">&nbsp;
						<xfweb:field name="participantes.papel.pkPapel" type="select-one" load="no"> 
							<xfweb:attribute name="validationmsg" value="Informe o campo [Papel]."/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="style" value="width: 260px; margin-left: 10px"/>
							<xfweb:attribute name="id" value="papel"/>
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attributes-model value="pkPapel" text="nome" method="Papel.findAllLicenciamentoAmbiental"/>
						</xfweb:field>
                      </td>
                      <td width="14%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="40%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addParticipante();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table>
                              
                            </td>
                            <td width="20%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:removeParticipante(${not empty processo.dataFormacao}, ${pessoasProcessosPKExistentesJaFormadas});" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_up.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table></td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr> 
                      <td colspan="3"><table  class="tblHeader" width="100%" border="0" cellspacing="1" cellpadding="2">
                          <tr>
                            <td>
								<xfweb:field name="participantes" type="select-multiple" load="false" active="no">
									<xfweb:attribute name="size" value="11"/>
									<xfweb:attribute name="mask" value="POPULATED"/>
									<xfweb:attribute name="style" value="width:630px"/>
									<xfweb:attribute name="id" value="participantes"/>
									<xfweb:attribute name="selectall" value="yes"/>
									<c:if test="${not empty  participes}">
										<xfweb:attributes-options>
											<c:forEach items="${participes}" var="participe">
												<c:if test="${participe.papel.pkPapel != papelRequerente.pkPapel}">
													<xfweb:option value="${participe.pessoa.pkPessoa}\#${participe.papel.pkPapel}" text="${participe.pessoa.nomePessoa} - ${participe.papel.nome}" />
												</c:if>
											</c:forEach>
										</xfweb:attributes-options>
									</c:if>
								</xfweb:field>	
							</td> 
                          </tr>
                        </table>  	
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

<script>
<c:set var="pessoas" scope="session" value="<%=null %>" />
<c:set var="participes" scope="session" value="<%=null %>" />

</script>
