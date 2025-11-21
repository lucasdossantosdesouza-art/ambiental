<%if (request.getParameter("OId") != null && !request.getParameter("OId").equals("null")){%>
	<xfweb:method name="items" method="PessoaImovel.findAll" pagesize="99999">
		<xfweb:filter name="imovel.pkImovel" value="${param.OId}" type="Integer"/>
	</xfweb:method>
<%}%>
<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/florestal/Imovel/js/Proprietarios.js"></script>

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
                            <td width="36%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Proprietarios do imovel"/>
                              </xfweb:xfaces> </td>
                            <td width="50%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Rela&ccedil&atildeo de Propriedade/Posse"/>
                              </xfweb:xfaces> </td>
                            <td width="7%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Adicionar"/>
                              </xfweb:xfaces> </td>
                            <td width="7%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Remover"/>
                              </xfweb:xfaces> </td>
                          </tr>
                        </table>
                        <!-- / CABEÇALHO LISTAGEM -->
                      </td>
                    </tr>
                    <tr> 
                      <td width="80%">&nbsp;
                      
					    <xfweb:field name="searchParticipante" type="search-object" active="no" load="no"> 
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attribute name="validationmsg" value="Favor informar o proprietario."/>
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="size" value="43"/>
							<xfweb:attribute name="width" value="600"/>
							<xfweb:attribute name="height" value="240"/>
							<xfweb:attribute name="page" value="${pageContext.request.contextPath}/jsp/externo/Processo/SearchObject.jsp"/>
							<xfweb:attribute name="title" value="Localizar Pessoa"/>
                        </xfweb:field>
						<xfweb:field name="relacaoPosse.pkRelacaoPosse" type="select-one" active="no" load="no"> 
							<xfweb:attribute name="validationmsg" value="Informe o campo relação de posse."/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="style" value="width: 383px"/>
							<xfweb:attribute name="id" value="relacaoPosse"/>
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attributes-model value="pkRelacaoPosse" text="nome" method="RelacaoPosse.findAll"/>
						</xfweb:field>
                        
						</td>

                      <td width="12%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="40%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addParticipante();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <td><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                                  <td class="cursortext" background="<%=request.getContextPath()%>/jsp/core/theme/Default/Buttons/button_middle.gif" width="10" align="center"><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <td><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                                </tr>
                              </table>
                              
                            </td>
                            <td width="20%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:removeParticipante();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <td><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>
                                  <td class="cursortext" background="<%=request.getContextPath()%>/jsp/core/theme/Default/Buttons/button_middle.gif" width="10" align="center"><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/Icons/arrow_up.gif" width="12" height="12" style="cursor:hand"></td>
                                  <td><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>
                                </tr>
                              </table></td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr> 
                      <td colspan="3"><table  class="tblHeader" width="100%" border="0" cellspacing="1" cellpadding="2">
                          <tr>
                            <td>
								<xfweb:field name="proprietarios" type="select-multiple" load="false" active="no">
									<xfweb:attribute name="size" value="11"/>
									<xfweb:attribute name="mask" value="POPULATED"/>
									<xfweb:attribute name="style" value="width:660px"/>
									<xfweb:attribute name="id" value="proprietarios"/>
									<xfweb:attribute name="selectall" value="yes"/>
									<c:if test="${not empty  methodResults.items.page.items}"> 
									<xfweb:attributes-options>
										<c:forEach items="${methodResults.items.page.items}" var="proprietario">
												<xfweb:option value="${proprietario.pessoaRelacaoPosse}" text="${proprietario.nomePessoaRelacaoPosse}"/>
										</c:forEach>
									</xfweb:attributes-options>
									</c:if>
								</xfweb:field>
									
							</td> 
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
					<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
 <c:if test="${sessionScope['XFWEB_MESSAGE'] == null}" >
 <script>
	setCookie("ckProprietarios",null,1);
 </script>
 </c:if> 
 <c:if test="${sessionScope['XFWEB_MESSAGE'] != null}" >
 <script>
	recuperaCookie();
 </script>
 </c:if> 
