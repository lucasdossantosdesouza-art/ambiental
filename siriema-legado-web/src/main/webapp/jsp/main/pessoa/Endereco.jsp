                  <table width="86%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
                                    <tr> 
                                      <td valign="top"><div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Tipo de Logradouro:&nbsp;</font></strong></div></td>
                                      <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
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
											<xfweb:option text="PRACA" value="PRACA" />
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
                                        </font></td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Nome do Logradouro:&nbsp;</font></strong></div></td>
                                      <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
										<xfweb:field name="nomeLogradouro" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o nome do logradouro"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="50"/>
										  <xfweb:attribute name="size" value="30"/>
										  <xfweb:attribute name="value" value="REQUEST.nomeLogradouro" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </font></td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">N&uacute;mero:&nbsp;</font></strong></div></td>
                                      <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
										<xfweb:field name="numero" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o número do endereço"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="7"/>
										  <xfweb:attribute name="size" value="5"/>
										  <xfweb:attribute name="value" value="REQUEST.numero" />
										</xfweb:field> 
                                        </font></td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Complemento:&nbsp;</font></strong></div></td>
                                      <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
										<xfweb:field name="complemento" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o complemento do endereço"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="80"/>
										  <xfweb:attribute name="size" value="30"/>
										  <xfweb:attribute name="value" value="REQUEST.complemento" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </font></td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Bairro:&nbsp;</font></strong></div></td>
                                      <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
										<xfweb:field name="bairro" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o bairro"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="30"/>
										  <xfweb:attribute name="size" value="20"/>
										  <xfweb:attribute name="value" value="REQUEST.bairro" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </font></td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Pa&iacute;s:&nbsp;</font></strong></div></td>
                                      <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
										<xfweb:field name="pais.pkPais" type="select-one"> 
										  <xfweb:attribute name="optiontitle" value=""/>
										  <xfweb:attribute name="validationmsg" value="Informe o País."/>
										  <xfweb:attribute name="mask" value="SELECTED"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="id" value="pais"/>
										  <xfweb:attribute name="onchange" value="changePais(this.value)"/>
										  <xfweb:attributes-model method="Pais.findAll" text="nome" value="pkPais"/>
										</xfweb:field>
                                        </font></td>
                                    </tr>
									<tr id="displayComboEstado" style="display:block;">
                                      <td valign="top" nowrap><div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Estado/Prov&iacute;ncia:&nbsp;</font></strong></div></td>
									  <td>
										<div id="divEstado"></div>						
									  </td>
									</tr>
									<tr id="displayProvincia" style="display:none;"> 
                                      <td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Estado/Prov&iacute;ncia:&nbsp;</font></strong></div></td>
									  <td>
											<xfweb:field name="provincia" type="text"> 
											  <xfweb:attribute name="validationmsg" value="Informe a Província."/>
											  <xfweb:attribute name="mask" value="TEXT"/>
											  <xfweb:attribute name="required" value="yes"/>
											  <xfweb:attribute name="maxlength" value="50"/>
											  <xfweb:attribute name="id" value="provincia"/>
											  <xfweb:attribute name="size" value="30"/>
											  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
											</xfweb:field>
									  </td>
									</tr>
									<tr id="displayComboMun" style="display:block;"> 
                                      <td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Munic&iacute;pio/Cidade:&nbsp;</font></strong></div></td>
									  <td>
												<div id="divMunicipio"></div>				
									  </td>
									</tr>
									<tr id="displayCidade" style="display:none;"> 
                                      <td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Munic&iacute;pio/Cidade:&nbsp;</font></strong></div></td>
									  <td>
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
									<iframe src="../../florestal/Pais/combo-estado.jsp" width="500" height="100" id="iframeEstado" style="display:none"></iframe>
									<iframe src="../../florestal/Pais/combo-municipio.jsp" width="500" height="100" id="iframeMunicipio" style="display:none"></iframe>
									
                                    <tr id="trCep"> 
                                      <td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">CEP:&nbsp;</font></strong></div></td>
                                      <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
										<xfweb:field name="cep" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o CEP"/>
										  <xfweb:attribute name="mask" value="CEP"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="9"/>
										  <xfweb:attribute name="id" value="cep"/>
										  <xfweb:attribute name="size" value="10"/>
										  <xfweb:attribute name="value" value="REQUEST.cep" />
										</xfweb:field>
                                        </font></td>
                                    </tr>


									<tr>
										<td colspan="2" align="center"><br><br>
											<p> 
												<input type="button" value="Anterior" class="botao" onClick="contato()"/>
												<input type="button" value="Próximo" class="botao" onClick="ramoDeAtividade()"/><br />
											</p>
										</td>
									</tr>
									<tr>
										<td align="left"><br>
											<p>&nbsp;&nbsp;&nbsp;
												<strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><a href="../faleconosco/Default.jsp">D&uacute;vida?</a></font></strong>	
											</p>
										</td>
										<td align="right"><br>
											<p>
												<strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><a href="../pessoa/IMASUL_MANUAL_USUARIO.pdf">Manual do Usu&aacute;rio</a>&nbsp;&nbsp;</font></strong><br/>
											</p>
										</td>
									</tr>
					</table>
