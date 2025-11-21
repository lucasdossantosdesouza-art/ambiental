<xfweb:method name="items" method="PessoaRamoAtividade.findAll"  pagesize="10">
	<xfweb:filter name="fkPessoa" value="REQUEST.OId"/>
</xfweb:method>


<script>

function addRamoAtividade(){
	inputRamoAtividade = document.all['TreesearchRamoAtividade'];
	oRamoAtividade = document.all['searchRamoAtividade'];
	dRamoAtividade = document.all['ramoAtividade'];	
	for (var o=0;o<dRamoAtividade.options.length;o++) {
		itemValue = dRamoAtividade.options.item(o).value;
		if (oRamoAtividade.value==itemValue) {
			util.WindowExclamation("O Ramo de Atividade já foi inserido.");
			return false;
		}
	}

	util.addOptionItem(dRamoAtividade,inputRamoAtividade.value,oRamoAtividade.value,false); 
}

function removeRamoAtividade(){
	dFonte = document.all['ramoAtividade'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'../pessoa/DeleteRamoAtividade.jsp');
		}else{
			util.WindowExclamation("Selecione uma ramo de atividade para remover.");
		}
	}else{
		util.WindowExclamation("Não existem ramos de atividade associados para remover.");
	}
}
function delRamoAtividade(){
	dActions = document.all['ramoAtividade'];	
	while(dActions.selectedIndex!=-1){
		dActions[dActions.selectedIndex]=null;
	}
	return true;
}
</script>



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
                            <td width="50%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Nome do Ramo de Atividade"/>
                              </xfweb:xfaces> </td>
                            <td width="12%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Adicionar"/>
                              </xfweb:xfaces> </td>
                            <td width="12%" nowrap> <xfweb:xfaces name="grid.header"> 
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
					    <xfweb:field name="searchRamoAtividade" type="arvore-ramoatividade" active="no" load="no"> 
						  <xfweb:attribute name="size" value="40"/>
						  <xfweb:attribute name="required" value="no"/>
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
                                <xfweb:attribute name="caption" value="Ramos de Atividade da Pessoa Jur&iacute;dica"/>
                              </xfweb:xfaces> 							

							<xfweb:field name="ramoAtividade" type="select-multiple" load="false" active="no">
								<xfweb:attribute name="size" value="11"/>
								<xfweb:attribute name="mask" value="POPULATED"/>
								<xfweb:attribute name="style" value="width:472px"/>
								<xfweb:attribute name="selectall" value="yes"/>
								<%if (request.getParameter("OId") != null && !request.getParameter("OId").equalsIgnoreCase("") && !request.getParameter("OId").equals("null")){%>
									<xfweb:attributes-method method="items" text="ramoAtividade.nome" value="ramoAtividade.pkRamoAtividade"/>
								<%}%>			
							</xfweb:field>	</td>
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

				  <p align="center"> 
					<input type="button" value="Anterior" class="botao" onClick="endereco()"/>
					<input type="button" value="Enviar" class="botao" onClick="salvar()"/><br />
				  </p>