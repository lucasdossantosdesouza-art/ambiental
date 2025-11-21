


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
					  <xfweb:attribute name="validationmsg" value="Informe o tipo do logradouro"/>
					  <xfweb:attribute name="mask" value="SELECTED"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="size" value="10"/>
					  <xfweb:attribute name="value" value="REQUEST.tipoLogradouro" />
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
						<xfweb:option text="VIELA" value="VIELA" />
						<xfweb:option text="VILA" value="VILA" />                   
					  </xfweb:attributes-options>
					</xfweb:field> 


				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Nome Logradouro&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="nomeLogradouro" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o nome do logradouro"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="maxlength" value="50"/>
					  <xfweb:attribute name="size" value="30"/>
					  <xfweb:attribute name="value" value="REQUEST.nomeLogradouro" />
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Número&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="numero" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o número do endereço"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="maxlength" value="7"/>
					  <xfweb:attribute name="size" value="5"/>
					  <xfweb:attribute name="value" value="REQUEST.numero" />
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Complemento&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="complemento" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o complemento do endereço"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="maxlength" value="80"/>
					  <xfweb:attribute name="size" value="30"/>
					  <xfweb:attribute name="value" value="REQUEST.complemento" />
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Bairro&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="bairro" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o bairro"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="maxlength" value="30"/>
					  <xfweb:attribute name="size" value="20"/>
					  <xfweb:attribute name="value" value="REQUEST.bairro" />
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>


				<tr> 
				  <td width="16%" nowrap> <div align="right">País&nbsp;</div></td>
				  <td>&nbsp; 
						<xfweb:field name="pais.pkPais" type="select-one"> 
						  <xfweb:attribute name="optiontitle" value=""/>
						  <xfweb:attribute name="validationmsg" value="Informe o País."/>
						  <xfweb:attribute name="mask" value="SELECTED"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="id" value="pais"/>
						  <xfweb:attribute name="onchange" value="changePais(this.value)"/>
						  <xfweb:attributes-model method="Pais.findAll" text="nome" value="pkPais"/>
						</xfweb:field>
				  </td>
				</tr>
				<tr id="displayComboEstado" style="display:block;">
				  <td width="16%" nowrap ><div align="right">Estado/Província&nbsp;</div></td>
				  <td>
						<div id="divEstado" style="padding:2px 5px 1px 6px;"></div>						
				  </td>
				</tr>
				<tr id="displayProvincia" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">Estado/Província&nbsp;</div></td>
				  <td>&nbsp;      		 
						<xfweb:field name="provincia" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Província."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="maxlength" value="50"/>
						  <xfweb:attribute name="id" value="provincia"/>
						  <xfweb:attribute name="size" value="30"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 					
				  </td>
				</tr>
				<tr id="displayComboMun" style="display:block;"> 
				  <td width="16%" nowrap> <div align="right">Município/Cidade&nbsp;</div></td>
				  <td>
							<div id="divMunicipio" style="padding:1px 5px 1px 6px;"></div>				
				  </td>
				</tr>
				<tr id="displayCidade" style="display:none;"> 
				  <td width="16%" nowrap> <div align="right">Município/Cidade&nbsp;</div></td>
				  <td>&nbsp; 
						<xfweb:field name="cidade" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Cidade."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="50"/>
						  <xfweb:attribute name="id" value="cidade"/>
						  <xfweb:attribute name="size" value="30"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 					
				  </td>
				</tr>
				<tr id="trCep"> 
				  <td width="16%" nowrap> <div align="right">CEP&nbsp;</div></td>
				  <td>&nbsp; 
										
					<xfweb:field name="cep" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o CEP"/>
					  <xfweb:attribute name="mask" value="CEP"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="maxlength" value="9"/>
					  <xfweb:attribute name="id" value="cep"/>
					  <xfweb:attribute name="size" value="10"/>
					  <xfweb:attribute name="value" value="REQUEST.cep" />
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
			<table border="1">
				<tr>
					<td>
					CÓDIGO PENAL BRASILEIRO - "Crime de Falsidade Ideológica: Art. 299 - Omitir, em documento público ou particular, declaração que dele devia constar, ou nele inserir ou fazer inserir declaração falsa ou diversa da que devia ser escrita, com o fim de prejudicar direito, criar obrigação ou alterar a verdade sobre fato juridicamente relevante."
					</td>
				</tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>
<iframe src="../../florestal/Pais/combo-estado.jsp" width="500" height="100" id="iframeEstado" style="display:none"></iframe>
<iframe src="../../florestal/Pais/combo-municipio.jsp" width="500" height="100" id="iframeMunicipio" style="display:none"></iframe>
