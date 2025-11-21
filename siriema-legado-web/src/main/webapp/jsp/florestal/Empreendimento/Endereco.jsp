
<xfweb:method name="itemsEstado" method="Estado.findAll" sort="nome" pagesize="9999"/>

<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 

						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

				<tr> 
				  <td width="16%" nowrap> <div align="right">Tipo Logradouro&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="tipoLogradouro" type="select-one"> 
					  <xfweb:attribute name="optiontitle" value=""/>
					  <xfweb:attribute name="validationmsg" value="Informe o Tipo do Logradouro do Endereço."/>
					  <xfweb:attribute name="mask" value="SELECTED"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="tipoLogradouro" />
					  <xfweb:attribute name="size" value="10"/>
					  <xfweb:attribute name="value" value="${param.tipoLogradouro}" />
					  <xfweb:attributes-options>
						<xfweb:option text="ACESSO"	value="ACESSO" />
						<xfweb:option text="AEROPORTO" value="AEROPORTO" />
						<xfweb:option text="ALAMEDA" value="ALAMEDA" />            
						<xfweb:option text="ASSENTAMENTO" value="ASSENTAMENTO" />       
						<xfweb:option text="AVENIDA" value="AVENIDA" />            
						<xfweb:option text="BALNEARIO" value="BALNEARIO" />          
						<xfweb:option text="BECO" value="BECO" />               
						<xfweb:option text="CAIS" value="CAIS" />               
						<xfweb:option text="CAMINHO" value="CAMINHO" />            
						<xfweb:option text="COLONIA" value="COLONIA" />            
						<xfweb:option text="COMUNIDADE" value="COMUNIDADE" />         
						<xfweb:option text="CORREDOR" value="CORREDOR" />           
						<xfweb:option text="DESVIO" value="DESVIO" />             
						<xfweb:option text="ESCADA" value="ESCADA" />             
						<xfweb:option text="ESQUINA" value="ESQUINA" />            
						<xfweb:option text="ESTRADA" value="ESTRADA" />            
						<xfweb:option text="ESTACAO" value="ESTACAO" />            
						<xfweb:option text="ESTANCIA" value="ESTANCIA" />           
						<xfweb:option text="FAZENDA" value="FAZENDA" />            
						<xfweb:option text="GALERIA" value="GALERIA" />            
						<xfweb:option text="GRANJA" value="GRANJA" />             
						<xfweb:option text="HIPODROMO" value="HIPODROMO" />          
						<xfweb:option text="ILHA" value="ILHA" />               
						<xfweb:option text="JARDIM" value="JARDIM" />             
						<xfweb:option text="LARGO" value="LARGO" />              
						<xfweb:option text="LAGOA" value="LAGOA" />              
						<xfweb:option text="LINHA" value="LINHA" />              
						<xfweb:option text="LOTEAMENTO"	value="LOTEAMENTO" />
						<xfweb:option text="MERCADO"  value="MERCADO" />
						<xfweb:option text="PASSEIO" value="PASSEIO" />
						<xfweb:option text="PRAÇA" value="PRAÇA" />
						<xfweb:option text="PICADA" value="PICADA" />             
						<xfweb:option text="PORTO" value="PORTO" />              
						<xfweb:option text="PRAIA" value="PRAIA" />              
						<xfweb:option text="PARQUE" value="PARQUE" />             
						<xfweb:option text="QUADRA" value="QUADRA" />             
						<xfweb:option text="QUARTEL" value="QUARTEL" />            
						<xfweb:option text="RODOVIARIA"	value="RODOVIARIA" />
						<xfweb:option text="RODOVIA" value="RODOVIA" />            
						<xfweb:option text="RUA" value="RUA" />                
						<xfweb:option text="SUPER QUADRA" value="SUPER QUADRA" />
						<xfweb:option text="TRAVESSÃO" value="TRAVESSÃO" />          
						<xfweb:option text="TRAVESSA" value="TRAVESSA" />           
						<xfweb:option text="VIADUTO" value="VIADUTO" />            
						<xfweb:option text="VIA" value="VIA" />                
						<xfweb:option text="VILA" value="VILA" />               
					  </xfweb:attributes-options>
					</xfweb:field> 


				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Nome Logradouro&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="nomeLogradouro" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Nome do Logradouro do Endereço."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="nomeLogradouro" />
					  <xfweb:attribute name="maxlength" value="50"/>
					  <xfweb:attribute name="size" value="30"/>
					  <xfweb:attribute name="value" value="${param.nomeLogradouro}" />
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Número&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="numero" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Número do Endereço."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="numero" />
					  <xfweb:attribute name="maxlength" value="7"/>
					  <xfweb:attribute name="size" value="5"/>
					  <xfweb:attribute name="value" value="${param.numero}" />
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Complemento&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="complemento" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Complemento do Endereço."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="complemento" />
					  <xfweb:attribute name="maxlength" value="80"/>
					  <xfweb:attribute name="size" value="30"/>
					  <xfweb:attribute name="value" value="${param.complemento}" />
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Bairro&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="bairro" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Bairro do Endereço."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="bairro" />
					  <xfweb:attribute name="maxlength" value="30"/>
					  <xfweb:attribute name="size" value="20"/>
					  <xfweb:attribute name="value" value="${param.bairro}" />
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>

				
				<iframe frameborder="0" src="${pageContext.request.contextPath}/jsp/florestal/Pais/combo-municipio.jsp" width="500" height="100" id="iframeMunicipio" style="display:none"></iframe>
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">Estado&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="estado.pkEstado" type="select-one" active="no" load="no"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Estado do Endereço."/>
					  <xfweb:attribute name="mask" value="SELECTED"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="fkEstado" />
					  <xfweb:attribute name="maxlength" value="30"/>
					  <xfweb:attribute name="size" value="20"/>
					  <xfweb:attribute name="id" value="estado"/>
					  <c:if test="${not empty param.OId}">
					  	<xfweb:attribute name="value" value="${modelForm.municipio.estado.pkEstado}" />
					  </c:if>
					  <xfweb:attribute name="optiontitle" value="" />
					  <xfweb:attribute name="onchange" value="changeEstado(this.value);"/>
					  <xfweb:attributes-method method="itemsEstado" text="nome" value="pkEstado"/>
					</xfweb:field> 

				  </td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Munic&iacute;pio&nbsp;</div></td>
				  <td>
							<div id="divMunicipio" style="padding:1px 5px 1px 6px;"></div>
				  </td>
				</tr>
				<tr id="trCep"> 
				  <td width="16%" nowrap> <div align="right">CEP&nbsp;</div></td>
				  <td>&nbsp; 
										
					<xfweb:field name="cep" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o CEP do Endereço."/>
					  <xfweb:attribute name="mask" value="CEP"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="maxlength" value="9"/>
					  <xfweb:attribute name="id" value="cep"/>
					  <xfweb:attribute name="size" value="10"/>
					  <xfweb:attribute name="id" value="cep"/>
					  <xfweb:attribute name="value" value="${param.cep}" />
					</xfweb:field>
				  </td>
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
	<c:if test='${not empty param.OId}'>
		document.getElementById('iframeMunicipio').src='${pageContext.request.contextPath}/jsp/florestal/Pais/combo-municipio.jsp?fkEstado=${modelForm.municipio.estado.pkEstado}&fkMunicipio=${modelForm.municipio.pkMunicipio}';
	</c:if>
	
</script>