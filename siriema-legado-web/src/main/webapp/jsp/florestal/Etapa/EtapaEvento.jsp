<xfweb:method name="eventos" method="ValorParametro.findAll"  pagesize="99999">
  <xfweb:filter name="etapa.pkEtapa" value="<%=OId%>" type="Integer"/>
</xfweb:method>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
    <td width="10">&nbsp;</td>
    <td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="left">
        <tr>
          <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
              <tr>
                <td width="67"><div align="left">&nbsp;&nbsp;Evento:</div></td>
                <td><xfweb:field name="eventos" type="select-one" active="no" load="false">
                    <xfweb:attribute name="mask" value="SELECTED"/>
                    <xfweb:attribute name="required" value="no"/>
                    <xfweb:attribute name="optiontitle" value="" />
                    <xfweb:attribute name="size" value="33"/>
                    <xfweb:attributes-model method="Evento.findAll" text="nome" value="pkEvento"/>
                    <xfweb:attribute name="onchange" value="changeParametro(this);"/>
                  </xfweb:field>
                </td>
              </tr>
            </table>
            <table width="100%" border="0" cellspacing="0" cellpadding="0">
              <iframe src="EventoParametro.jsp" frameborder="0" width="500" height="100" id="iframeParametro" style="display:none"></iframe>
              <tr>
                <td width="20%"><div id="divParametro" style="padding:2px 5px 1px 6px;"></div></td>
                <td width="34%" align="left">
					<table width="10%" border="0" align="left" cellpadding="0" cellspacing="0">
						<tr>
							<td width="50%">
								<table border="0" cellspacing="0" cellpadding="0" align="center" style="cursor:hand">
									<tr onselectstart="return false" onClick="javascript:addEvento();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
										<td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" width="12" height="12" style="cursor:hand"></td>
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
									</tr>
								</table>
							</td>
							<td width="50%">
								<table border="0" align="center" cellpadding="0" cellspacing="0" style="cursor:hand">
									<tr onselectstart="return false" onClick="javascript:removeEvento();" onMouseDown="switchpress(event.toElement)" onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)" onMouseUp="switchoff(event.toElement)">
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif" width="12" height="26"></td>--%>
										<td class="cursortext"  width="10" align="center"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_up.gif" width="12" height="12" style="cursor:hand"></td>
										<%--<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif" width="18" height="26"></td>--%>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
              </tr>
              <tr>
                <td colspan="3"><table width="100%" border="0" cellspacing="2" cellpadding="2">
                    <tr>
                      <td width="85%">
					    <xfweb:xfaces name="grid.header">
                          <xfweb:attribute name="caption" value="Evento | Parametro | Valor:"/>
                        </xfweb:xfaces>
                        <xfweb:field name="fkParametroEventoEtapa" type="select-multiple" active="no" load="false">
                          <xfweb:attribute name="size" value="7"/>
                          <xfweb:attribute name="mask" value="POPULATED"/>
                          <xfweb:attribute name="style" value="width:440px"/>
                          <xfweb:attribute name="selectall" value="yes"/>
                          <%if (request.getParameter("OId") != null && !request.getParameter("OId").equalsIgnoreCase("") && !request.getParameter("OId").equals("null")){%>
                          <xfweb:attributes-method method="eventos" text="nomeCompleto" value="chaveSelectMutiple"/>
                          <%}%>
                        </xfweb:field>
                      </td>
                    </tr>
                  </table></td>
              </tr>
            </table></td>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr>
          <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
</table>
</td>
</tr>
</table>
