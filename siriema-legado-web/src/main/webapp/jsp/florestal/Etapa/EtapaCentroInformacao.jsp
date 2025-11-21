<xfweb:method name="centros" method="EtapaCentroInformacao.findAll"  pagesize="99999">
	<xfweb:filter name="etapa.pkEtapa" value="<%=OId%>" type="Integer"/>
</xfweb:method>

<script language="JavaScript" type="text/javascript">
    window.addEventListener('load', function () {
        if ((sessionStorage.getItem('dCentroInformacao') != null) && (sessionStorage.getItem('dCentroInformacao') != undefined)) {
            const ci = document.getElementById('centroInformacao');
            ci.innerHTML = sessionStorage.getItem('dCentroInformacao');
            //document.getElementById("tabDados_2").click();
            //xFWeb.Tab(this, 'tabDados', 2);
        }

        if ((sessionStorage.getItem('nome_on') != null) && (sessionStorage.getItem('nome_on') != undefined)) {
            const ci = document.getElementById('nome_on');
            ci.value = sessionStorage.getItem('nome_on');
            document.getElementById('nome_on').value = ci.value;
        }

        if ((sessionStorage.getItem('tipo_on') != null) && (sessionStorage.getItem('tipo_on') != undefined)) {
            const ci = document.getElementById('tipo_on');
            ci.value = sessionStorage.getItem('tipo_on');
            document.getElementById('tipo_on').value = ci.value;
        }

        if ((sessionStorage.getItem('pessoal_on') != null) && (sessionStorage.getItem('pessoal_on') != undefined)) {
            const ci = document.getElementById('pessoal_on');
            ci.value = sessionStorage.getItem('pessoal_on');
            document.getElementById('pessoal_on').value = ci.value;
        }

        if ((sessionStorage.getItem('prazo_on') != null) && (sessionStorage.getItem('prazo_on') != undefined)) {
            const ci = document.getElementById('prazo_on');
            ci.value = sessionStorage.getItem('prazo_on');
            document.getElementById('prazo_on').value = ci.value;
        }

        if ((sessionStorage.getItem('descricao_on') != null) && (sessionStorage.getItem('descricao_on') != undefined)) {
            const ci = document.getElementById('descricao_on');
            ci.value = sessionStorage.getItem('descricao_on');
            document.getElementById('descricao_on').value = ci.value;
        }

        const params = new URLSearchParams(window.location.search);
        if (((sessionStorage.getItem('OId') == null) || (sessionStorage.getItem('OId') == undefined)) &&
            (params.get('OId') != null)) {
              sessionStorage.setItem('OId', params.get('OId'));
        }
        if (((sessionStorage.getItem('fluxoOId') == null) || (sessionStorage.getItem('fluxoOId') == undefined)) &&
            (params.get('fluxoOId') != null)) {
              sessionStorage.setItem('fluxoOId', params.get('fluxoOId'));
        }

    });

</script>

<script language="JavaScript" type="text/javascript" src="js/CentroInformacao.js"></script>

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
                                <xfweb:attribute name="caption" value="Nome do Centro de Informação"/>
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
					    <xfweb:field name="searchCentroInformacao" type="arvore-centroinformacao" active="no" load="no"> 
						  <xfweb:attribute name="size" value="50"/>
						  <xfweb:attribute name="required" value="yes"/>
                        </xfweb:field>
						
						</td>

                      <td width="30%"><table width="100%" border="0" align="center" cellpadding="0" cellspacing="0">
                          <tr> 
                            <td width="51%"> <table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:addCentroInformacao();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
                                  <td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
                                  <%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
                                </tr>
                              </table>
                              
                            </td>
                            <td width="49%"><table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
                                <tr onselectstart="return false" onClick="javascript:removeCentroInformacao();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)"> 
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
                                <xfweb:attribute name="caption" value="Centros de Informação da Etapa"/>
                              </xfweb:xfaces> 							

                                <div id="div_centroInformacao" name="div_name_centroInformacao">
                                    <xfweb:field name="centroInformacao" type="select-multiple" load="no" active="no">
                                        <xfweb:attribute name="size" value="11"/>
                                        <xfweb:attribute name="mask" value="POPULATED"/>
                                        <xfweb:attribute name="style" value="width:472px"/>
                                        <xfweb:attribute name="selectall" value="yes"/>
                                        <%if (request.getParameter("OId") != null && !request.getParameter("OId").equalsIgnoreCase("") && !request.getParameter("OId").equals("null")){%>
                                            <xfweb:attributes-method method="centros" text="centroInformacao.nomeCompleto" value="centroInformacao.pkCentroInformacao"/>
                                        <%}%>
                                    </xfweb:field>
                                </div>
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
