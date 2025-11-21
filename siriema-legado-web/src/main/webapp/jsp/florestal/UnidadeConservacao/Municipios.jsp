
<%if (request.getParameter("OId") != null && !request.getParameter("OId").equals("null")){%>
	<xfweb:method name="municipiosUnidade" method="UnidadeConservacaoMunicipio.findAll"  pagesize="10">
		<xfweb:filter name="unidadeConservacao.pkUnidadeConservacao" value="${param.OId}" type="Integer"/>
	</xfweb:method>
<%}%>

<script language="JavaScript" type="text/javascript" src="js/Municipios.js"></script>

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
                            <td width="80%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Nome do Município"/>
                              </xfweb:xfaces> </td>
                            <td width="10%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Adicionar"/>
                              </xfweb:xfaces> </td>
                            <td width="10%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Remover"/>
                              </xfweb:xfaces> </td>
                          </tr>
                        </table>
                        <!-- / CABEÇALHO LISTAGEM -->
                      </td>
                    </tr>
                    <tr> 
                      <td width="70%">&nbsp;
					    <xfweb:field name="searchMunicipio" type="search-object" active="no" load="no"> 
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attribute name="validationmsg" value="Favor informar o município."/>
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="size" value="70"/>
							<xfweb:attribute name="width" value="600"/>
							<xfweb:attribute name="height" value="340"/>
							<xfweb:attribute name="page" value="../Municipio/SearchObject.jsp"/>
							<xfweb:attribute name="title" value="Localizar Município"/>
                        </xfweb:field>
						
						</td>

                      <td width="20%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="40%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addMunicipio();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table>
                              
                            </td>
                            <td width="20%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:removeMunicipio();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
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
								<xfweb:xfaces name="grid.header"> 
									<xfweb:attribute name="caption" value="Municípios da Unidade de Conservação"/>
								</xfweb:xfaces> 							
								<xfweb:field name="municipios" type="select-multiple" load="false" active="no">
									<xfweb:attribute name="size" value="11"/>
									<xfweb:attribute name="mask" value="POPULATED"/>
									<xfweb:attribute name="style" value="width:572px"/>
									<xfweb:attribute name="selectall" value="yes"/>
									<%if (request.getParameter("OId") != null && !request.getParameter("OId").equals("null")){%>
										<xfweb:attributes-method method="municipiosUnidade" text="municipio.nomeCompleto" value="municipio.pkMunicipio"/>
									<%}%>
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
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>

<script>
	recuperaCookie();
</script>