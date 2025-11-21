<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

				<tr> 
				  <td width="16%" nowrap> <div align="right"> Propriet&aacute;rio&nbsp;</div></td>
   						  <td>&nbsp;<strong> <%if (pessoa != null) {
						out.print(pessoa.getNumeroIdentificacao()+" - "+pessoa.getNomePessoa());}%><strong>
				  </td>
				</tr>
				<tr></tr>
			<%if (StringUtils.isEmpty(request.getParameter("OId"))){%>
				<tr> 
			<%}else{%>
				<tr style="display:none;">
			<%}%> 
				  <td width="16%" nowrap> <div align="right">Tipo de Imposto&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="tipo" type="select-one"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Tipo do Imposto do Imóvel."/>
						  <xfweb:attribute name="mask" value="SELECTED"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="80"/>
						  <xfweb:attribute name="id" value="tipo"/>
						  <xfweb:attribute name="size" value="20"/>
						  <xfweb:attribute name="onchange" value="changeTipo()"/>
						  <xfweb:attributes-options>
							<xfweb:option text="ITR" value="0"/>
							<xfweb:option text="IPTU" value="1"/>
						  </xfweb:attributes-options>
						</xfweb:field> 
				  </td>
				</tr>

				<tr id="displayITR" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">ITR / Receita Federal&nbsp;</div></td>
				  <td>&nbsp; 
						<xfweb:field name="itr" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o ITR/Receita Federal do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="25"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="id" value="itr"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr> 

				<tr id="displayCCIR" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">CCIR/INCRA&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="ccirIncra" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o CCIR/INCRA"/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="25"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="id" value="ccirIncra"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr>

				<tr id="displayIPTU" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">IPTU&nbsp;</div></td>
				  <td>&nbsp; 
						<xfweb:field name="iptu" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o IPTU do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="25"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="id" value="iptu"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr>

				<tr id="displayCertIncra" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">Nº Certificação INCRA&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="certificacaoIncra" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Número de Certificação do INCRA"/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="15"/>
						  <xfweb:attribute name="size" value="15"/>
						  <xfweb:attribute name="id" value="certificacaoIncra"/>
 						  <xfweb:attribute name="onkeyup" value="maskCertificacaoIncra(this)" />
						</xfweb:field> 
				  </td>
				</tr>
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">Nome do Imóvel&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="nome" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Nome do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="50"/>
						  <xfweb:attribute name="size" value="50"/>
						  <xfweb:attribute name="id" value="nome"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr>

				<tr> 
					<td width="16%" nowrap> <div align="right"> Relação de Posse&nbsp;</div></td>
					<td>&nbsp;		
						<xfweb:field name="fkRelacaoPosse" type="select-one" active="no"> 
						<xfweb:attribute name="optiontitle" value=""/>
						<xfweb:attribute name="validationmsg" value="Informe a Relação de Posse."/>
						<xfweb:attribute name="mask" value="SELECTED"/>
						<xfweb:attribute name="required" value="yes"/>
						<xfweb:attribute name="id" value="fkRelacaoPosse"/>
						<xfweb:attributes-model method="RelacaoPosse.findAll" text="nome" value="pkRelacaoPosse"/>
						</xfweb:field> 
					</td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">&Aacute;rea Total Real (ha)&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="areaTotal" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Área Total Real do Imóvel (ha)."/>
						  <xfweb:attribute name="mask" value="FOURDECIMAL"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="16"/>
						  <xfweb:attribute name="size" value="14"/>
   						  <xfweb:attribute name="id" value="areaTotal"/>
						</xfweb:field> 
				  </td>
				</tr>     
				
				<tr id="displayRLegal" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">&Aacute;rea de Reserva Legal (ha)&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="areaReservaLegal" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Área de Reserva Legal do Imóvel (ha)."/>
						  <xfweb:attribute name="mask" value="FOURDECIMAL"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="16"/>
						  <xfweb:attribute name="size" value="14"/>
						</xfweb:field> 
				  </td>
				</tr>         

				<tr id="displayPPerm" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">&Aacute;rea de Preservação Permanente (ha)&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="areaPreservacaoPermanente" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Área de Preservação Permanente do Imóvel (ha)."/>
						  <xfweb:attribute name="mask" value="FOURDECIMAL"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="16"/>
						  <xfweb:attribute name="size" value="14"/>
						</xfweb:field> 
				  </td>
				</tr>         
				<tr id="displayAsinds" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">&Aacute;rea Sujeita a Inundação Sazonal (ha)&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="asinds" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Área Sujeita a Inundação Sazonal no Imóvel (ha)."/>
						  <xfweb:attribute name="mask" value="FOURDECIMAL"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="16"/>
						  <xfweb:attribute name="size" value="14"/>
						</xfweb:field> 
				  </td>
				</tr>         
				<tr> 
					<td width="16%" nowrap> <div align="right"> Ramo de Atividade Principal&nbsp;</div></td>
					<td>&nbsp;		
					    <xfweb:field name="searchRamoAtividade" type="arvore-ramoatividade" active="no" load="no"> 
							<xfweb:attribute name="validationmsg" value="Informe a principal atividade economica desenvolvida no imóvel."/>
							<xfweb:attribute name="id" value="searchRamoAtividade"/>
							<xfweb:attribute name="size" value="70"/>
							<xfweb:attribute name="required" value="yes"/>
							<c:if test="${sessionScope['XFWEB_MESSAGE'] == null}">
								<xfweb:attribute name="text" value="${modelForm.ramoAtividade.nomeCompleto}"/>
								<xfweb:attribute name="value" value="${modelForm.ramoAtividade.pkRamoAtividade}"/>
							</c:if>
							<c:if test="${sessionScope['XFWEB_MESSAGE'] != null}">
								<xfweb:attribute name="text" value="${ramoAtividade.nomeCompleto}"/>
								<xfweb:attribute name="value" value="${ramoAtividade.pkRamoAtividade}"/>
							</c:if>
                        </xfweb:field>
					</td>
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