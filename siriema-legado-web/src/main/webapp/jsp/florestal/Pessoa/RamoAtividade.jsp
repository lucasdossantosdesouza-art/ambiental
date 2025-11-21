<%
	Integer oid = null;
	if(StringUtils.isNotEmpty(request.getParameter("OId")) && !request.getParameter("OId").equals("null")){
		oid = Integer.valueOf(request.getParameter("OId")); 
%>

<xfweb:method name="items" method="PessoaRamoAtividade.findAll"  pagesize="99999">
	<xfweb:filter name="pessoa.pkPessoa" value="<%=oid %>"/>
</xfweb:method>
<% } %>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left" >
                    <tr> 
                      <td colspan="3">
                        <!-- CABEÇALHO LISTAGEM -->
                        <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
                          <tr>
                            <td width="84%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Nome do Ramo de Atividade"/>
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
                      <td width="85%">&nbsp;
					    <xfweb:field name="searchRamoAtividade" type="arvore-ramoatividade" active="no" load="no"> 
						  <xfweb:attribute name="size" value="110"/>
						  <xfweb:attribute name="required" value="yes"/>
                        </xfweb:field>
						
						</td>

                      <td width="30%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="51%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addRamoAtividade();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table>
                              
                            </td>
                            <td width="49%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:removeRamoAtividade();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_up.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table></td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr> 
                      <td colspan="2"><table  class="tblHeader" width="100%" border="0" cellspacing="1" cellpadding="2">
                          <tr>
                            <td>
							  <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Ramos de Atividade da Pessoa"/>
                              </xfweb:xfaces> 							

							<xfweb:field name="ramoAtividade"  type="select-multiple" load="no" active="no">
								<xfweb:attribute name="size" value="11"/>
								<xfweb:attribute name="mask" value="POPULATED"/>
								<xfweb:attribute name="style" value="width:722"/>
								<xfweb:attribute name="selectall" value="yes"/>
								<%if (request.getParameter("OId") != null && !request.getParameter("OId").equalsIgnoreCase("") && !request.getParameter("OId").equals("null")){%>
									<xfweb:attributes-method method="items" text="ramoAtividade.nomeCompleto" value="ramoAtividade.pkRamoAtividade"/>
								<%}%>			
							</xfweb:field>	
                            </select></td>
                          </tr>
                        </table>  	
						</td>
					</tr>	
					<tr>
						<td></td>
					</tr>
				</table>

						
						</td>
					</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
				<table border="1">
					<tr>
						<td>
						C&Oacute;DIGO PENAL BRASILEIRO - "Crime de Falsidade Ideol&oacute;gica: Art. 299 - Omitir, em documento p&uacute;blico ou particular, declara&ccedil;&atilde;o que dele devia constar, ou nele inserir ou fazer inserir declara&ccedil;&atilde;o falsa ou diversa da que devia ser escrita, com o fim de prejudicar direito, criar obriga&ccedil;&atilde;o ou alterar a verdade sobre fato juridicamente relevante."
						</td>
					</tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>


