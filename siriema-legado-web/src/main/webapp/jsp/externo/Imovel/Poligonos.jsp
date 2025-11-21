
<%PoligonoImovel poligono = PoligonoImovel.findByImovel(imovel.getPkImovel());%>


<xfweb:method name="items" method="TipoPoligono.findAll"  pagesize="10">
	<xfweb:filter name="sort" value="nome"/>
</xfweb:method>

<% if (poligono != null){%>
<xfweb:method name="coords" method="Coordenada.findAll"  pagesize="10">
	<xfweb:filter name="fkPoligonoImovel" value="<%=poligono.getPkPoligonoImovel()%>"/>
</xfweb:method>
<%}%>

<script>
// ******************IMOVEL ******************** //

function addCoodenada(){
	oCoordenadaX = document.all['coordenadaX'];
	oCoordenadaY = document.all['coordenadaY'];
	if ((oCoordenadaX.value == "") || (oCoordenadaY.value == "")){
			util.WindowExclamation("Informe as coordenadas.");	
	}else{
		var coordenadaText = "("+oCoordenadaX.value+","+oCoordenadaY.value+")";
		var coordenadaValue = oCoordenadaX.value+"|"+oCoordenadaY.value;
		dCoordenadas = document.all['coordenadas'];	
		for (var o=0;o<dCoordenadas.options.length;o++) {
			itemValue = dCoordenadas.options.item(o).value;
			if (coordenadaValue==itemValue) {
				util.WindowExclamation("A coordenada já foi inserida.");
				return false;
			}
		}
		util.addOptionItem(dCoordenadas,coordenadaText,coordenadaValue,false);
	}
}

function removeCoodenada(){
	dFonte = document.all['coordenadas'];	
	if (dFonte.length>0) {
		if (dFonte.selectedIndex>=0) {
			xFWeb.openWindow(380,150,'DeleteCoordenada.jsp');
		}else{
			util.WindowExclamation("Selecione uma coordenada para remover.");
		}
	}else{
		util.WindowExclamation("Não existe coordenadas associadas para remover.");
	}
}


function delCoordenada(){
	dActions = document.all['coordenadas'];	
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
				  <td width="16%" nowrap> <div align="right">Tipo Polígono&nbsp;</div></td>
				  <td>&nbsp; 
					<xfweb:field name="tipoPoligono.pkTipoPoligono" type="select-one" active="no" load="no"> 
						  <xfweb:attribute name="optiontitle" value=""/>
						  <xfweb:attribute name="validationmsg" value="Informe o Tipo do Polígono"/>
						  <xfweb:attribute name="mask" value="SELECTED"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <%if (poligono != null){%>
						  <xfweb:attribute name="modelvalue" value="<%=poligono.getTipoPoligono().getPkTipoPoligono() %>"/>
						  <%}%>
						  <xfweb:attributes-method method="items" text="nome" value="pkTipoPoligono"/>
						</xfweb:field>
				  </td>
				</tr>
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">Descrição&nbsp;</div></td>
				  <td>&nbsp; 
					<xfweb:field name="descricao" type="textarea" active="no" load="no"> 
						  <xfweb:attribute name="validationmsg" value="Informe a descrição"/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="rows" value="6"/>
                          <xfweb:attribute name="cols" value="50"/>	
						  <%if (poligono != null){%>
						  <xfweb:attribute name="value" value="<%=poligono.getDescricao()%>"/>
						  <%}%>
						</xfweb:field>
				  </td>
				</tr>

			<tr>
				<td colspan="2"> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left" >
                    <tr> 
                      <td colspan="4">
                        <!-- CABEÇALHO LISTAGEM -->
                        <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
                          <tr>
                            <td width="35%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Coodenada x"/>
                              </xfweb:xfaces> </td>
                            <td width="35%" nowrap><xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Coodenada y"/>
                              </xfweb:xfaces> </td>
                            <td width="15%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Adicionar"/>
                              </xfweb:xfaces> </td>
                            <td width="15%" nowrap> <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="column" value="none"/>
                                <xfweb:attribute name="caption" value="Remover"/>
                              </xfweb:xfaces> </td>
                          </tr>
                        </table>
                        <!-- / CABEÇALHO LISTAGEM -->
                      </td>
                    </tr>

                    <tr> 

                      <td width="35%">&nbsp; 				  	                 		
				  	    <xfweb:field name="coordenadaX" type="text" active="no" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a Coordenada X"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="12"/>
                          <xfweb:attribute name="size" value="12"/>
                        </xfweb:field> 
					  </td>

					  <td width="35%">&nbsp; 				  	                 		
				  	    <xfweb:field name="coordenadaY" type="text" active="no" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a Coordenada X"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="12"/>
                          <xfweb:attribute name="size" value="12"/>
                        </xfweb:field> 
					  </td>

                      <td width="15%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="51%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addCoodenada();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table>
                            </td>
                          </tr>
                        </table></td>
                      <td width="15%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="49%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:removeCoodenada();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_up.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table>
							</td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr> 
                      <td colspan="4"><table  class="tblHeader" width="100%" border="0" cellspacing="1" cellpadding="2">
                          <tr>
                            <td>
							  <xfweb:xfaces name="grid.header"> 
                                <xfweb:attribute name="caption" value="Coordenadas do Polígono"/>
                              </xfweb:xfaces> 							
							<xfweb:field name="coordenadas" type="select-multiple" load="false" active="no">
								<xfweb:attribute name="size" value="11"/>
								<xfweb:attribute name="mask" value="POPULATED"/>
								<xfweb:attribute name="style" value="width:471px"/>
								<xfweb:attribute name="selectall" value="yes"/>
								<% if (poligono != null){%>
								<xfweb:attributes-method method="coords" text="coordenadaText" value="coordenadaValue"/>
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
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>

