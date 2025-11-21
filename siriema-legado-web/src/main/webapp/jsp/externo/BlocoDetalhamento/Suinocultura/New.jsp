
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../../core/theme/Default/themeINI.jsp"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
	<td width="16%" nowrap>
	<div align="right">
	<h3> Suinocultura</h3>
	</div>
	</td>
	<td></td>
</tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Sistema de Produção&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_sistemaProducao" type="select-one"> 
                          <xfweb:attribute name="validationmsg" value="Informe o tipo de suinocultura"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                          <xfweb:attributes-options>
                          	<xfweb:option value="0" text="UPL"/>
                          	<xfweb:option value="1" text="UT"/>
                          	<xfweb:option value="2" text="UPLT"/>
                          </xfweb:attributes-options>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área de Implantação da Atividade&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_areaImplantacaoAtividade" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área destinada à implantação da atividade (ha)"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="17"/>
                          <xfweb:attribute name="size" value="15"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área de Terra Própria&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_areaTerraPropria" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área das terras próprias (ha)"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="17"/>
                          <xfweb:attribute name="size" value="15"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área Arrendada de Terceiro&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_areaArrendadaTerceiro" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área arrendada de terceiros (ha)"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="17"/>
                          <xfweb:attribute name="size" value="15"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área de Parceria com Terceiros (ha)&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_areaParceriaTerceiro" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área de parcerias com terceiros (ha)"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="17"/>
                          <xfweb:attribute name="size" value="15"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área de Cultura Anual Perm.&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_areaCulturaAnualPermanente" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área de culturas anuais/permanente (milho, feijão, soja, arroz, etc.) (ha)"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="17"/>
                          <xfweb:attribute name="size" value="15"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área de Pastagens (ha)&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_areaPastagem" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área de pastagens (ha)"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="17"/>
                          <xfweb:attribute name="size" value="15"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área de Reserva Nativa (ha)&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_areaReservaNativa" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área de reserva nativa (ha)"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="17"/>
                          <xfweb:attribute name="size" value="15"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área de Reflorestamento (ha)&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_areaReflorestamento" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área de reflorestamento (ha)"/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="17"/>
                          <xfweb:attribute name="size" value="15"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Descrição da Compatibilidade do Entorno&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Suinocultura_descricaoCompatibilidadeEntorno" type="textarea"> 
                          <xfweb:attribute name="validationmsg" value="Descreva a compatibilidade da atividade com outros usos e ocupações em seu entorno"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="cols" value="80"/>
                          <xfweb:attribute name="rows" value="10"/>
                        </xfweb:field> 

					  </td>
                    </tr>
                    

<tr>
	<td colspan="2">
		<table class="tabshadow" width="100%" border="0" cellspacing="0"
			cellpadding="0" align="center">
			<tr>
				<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
					height="4"></td>--%>
			</tr>
		</table>
	</td>
</tr>
</table>
