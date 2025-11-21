                  <table width="100%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
								<xfweb:field name="status" type="hidden">
								  <xfweb:attribute name="value" value="1"/> 
								</xfweb:field>

								<xfweb:field name="tipo" type="hidden">
								  <xfweb:attribute name="value" value="0"/> 
								</xfweb:field>
                                  <table width="100%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
                                    <tr> 
                                      <td valign="top" nowrap> <div align="right">Cadastro a partir de:&nbsp;</div></td>
                                      <td colspan="2"> 
										<xfweb:field name="tipoCadastro" type="select-one" active="no" load="no"> 
										  <xfweb:attribute name="validationmsg" value="Informe o tipo de cadastro"/>
										  <xfweb:attribute name="mask" value="SELECTED"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attributes-options>	
											<xfweb:option value="0" text="CPF"/>
											<xfweb:option value="1" text="PASSAPORTE"/>
										  </xfweb:attributes-options>
										  <xfweb:attribute name="value" value="REQUEST.tipoCadastro" />
										  <xfweb:attribute name="onchange" value="changeTipoCadastro();"/>
										</xfweb:field> 
                                      </td>
	                                </tr>
                                    <tr> 
                                      <td width="48%" valign="top"> <div align="right">Nome:&nbsp;</div></td>
                                      <td colspan="2"> 
										<xfweb:field name="nome" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o nome da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="50"/>
										  <xfweb:attribute name="size" value="40"/>
										  <xfweb:attribute name="value" value="REQUEST.nome" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
									<tr id="trCPF">  
                                      <td valign="top"> <div align="right">CPF:&nbsp;</div></td>
                                      <td colspan="2"> 
										<xfweb:field name="cpf" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
										  <xfweb:attribute name="mask" value="CPF"/>
										  <xfweb:attribute name="maxlength" value="14"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="id" value="cpf"/>
										  <xfweb:attribute name="value" value="REQUEST.cpf" />
										</xfweb:field> 
                                        </td>
                                    </tr>
									<tr id="trRG"> 
                                      <td valign="top"> <div align="right">RG:&nbsp;</div></td>
                                      <td> 
										<xfweb:field name="rg" type="text" > 
										  <xfweb:attribute name="validationmsg" value="Informe o RG da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="14"/>
										  <xfweb:attribute name="id" value="rg"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="value" value="REQUEST.rg" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
									</tr>
									<tr id="trOE">
										<td valign="top"><div align="right">&Oacute;rg&atilde;o Emissor:&nbsp;</div></td>
									  <td>   		
										<xfweb:field name="orgaoEmissor" type="text" > 
										  <xfweb:attribute name="validationmsg" value="Informe o órgão emissor do RG"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="50"/>
										  <xfweb:attribute name="id" value="orgEmi"/>
										  <xfweb:attribute name="size" value="10"/>
										  <xfweb:attribute name="value" value="REQUEST.orgaoEmissor" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									   </td>
									</tr>
									<tr id="trEE">
									   <td valign="top"><div align="right">Estado Emissor:&nbsp;</strong><font></div></td>
									   <td>    		
										<xfweb:field name="estadoEmissor" type="text" > 
										  <xfweb:attribute name="validationmsg" value="Informe o estado eemissor do RG"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="50"/>
										  <xfweb:attribute name="id" value="estEmi"/>
										  <xfweb:attribute name="size" value="10"/>
										  <xfweb:attribute name="value" value="REQUEST.estadoEmissor" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
									   </td>
                                    </tr>
									<tr id="trPassaporte" >  
                                      <td valign="top" nowrap><div align="right">Número do Passaporte:&nbsp;</div></td>
                                      <td colspan="2"> 
										<xfweb:field name="passaporte" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o número do passaporte da pessoa"/>
										  <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
										  <xfweb:attribute name="maxlength" value="14"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="id" value="passaporte"/>
										  <xfweb:attribute name="value" value="REQUEST.passaporte" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                       </td>
                                    </tr>
									<tr id="trDataPassaporte" >  
                                      <td valign="top" nowrap><div align="right">Data Emissão Passaporte:&nbsp;</div></td>
                                      <td colspan="2"> 
										<xfweb:field name="dataPassaporte" type="date"> 
										  <xfweb:attribute name="validationmsg" value="Informe a data de emissão do passaporte da pessoa"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="mask" value="DATE"/>
										  <xfweb:attribute name="value" value="REQUEST.dataPassaporte" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">Profissão:&nbsp;</div></td>
                                      <td colspan="5"> 
										<xfweb:field name="fkProfissao" type="select-one"> 
										  <xfweb:attribute name="optiontitle" value=""/>
										  <xfweb:attribute name="validationmsg" value="Informe o campo Profissão."/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attributes-model method="Profissao.findAll" text="nome" value="pkProfissao"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">Sexo:&nbsp;</div></td>
                                      <td colspan="2"> 
										<xfweb:field name="sexo" type="select-one"> 
										  <xfweb:attribute name="optiontitle" value=""/>
										  <xfweb:attribute name="validationmsg" value="Informe o sexo da pessoa"/>
										  <xfweb:attribute name="mask" value="SELECTED"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attributes-options>	
											<xfweb:option value="0" text="MASCULINO"/>
											<xfweb:option value="1" text="FEMININO"/>
										  </xfweb:attributes-options>
										  <xfweb:attribute name="value" value="REQUEST.sexo" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">Estado Civil:&nbsp;</div></td>
                                      <td colspan="2"> 
										<xfweb:field name="estadoCivil" type="select-one"> 
										  <xfweb:attribute name="optiontitle" value=""/>
										  <xfweb:attribute name="validationmsg" value="Informe o estado civil da pessoa"/>
										  <xfweb:attribute name="mask" value="SELECTED"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attributes-options>	
											<xfweb:option value="0" text="SOLTEIRO"/>
											<xfweb:option value="1" text="CASADO"/>
											<xfweb:option value="2" text="SEPARADO"/>
											<xfweb:option value="3" text="DIVORCIADO"/>
											<xfweb:option value="4" text="VIÚVO"/>
											<xfweb:option value="5" text="UNIÃO ESTÁVEL"/>
										  </xfweb:attributes-options>
										  <xfweb:attribute name="value" value="REQUEST.estadoCivil" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top" nowrap><div align="right">Data de Nascimento:&nbsp;</div></td>
                                      <td colspan="2"> 
										<xfweb:field name="dataNascimento" type="date"> 
										  <xfweb:attribute name="validationmsg" value="Informe a data de nascimento da pessoa"/>
										  <xfweb:attribute name="mask" value="DATE"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="value" value="REQUEST.dataNascimento" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">Nacionalidade:&nbsp;</div></td>
                                      <td colspan="3"> 
										<xfweb:field name="nacionalidade" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe a nacionalidade da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="30"/>
										  <xfweb:attribute name="size" value="20"/>
										  <xfweb:attribute name="value" value="REQUEST.nacionalidade" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>                              
					</table>

					<div>
						<p align="center"> 
							<input type="button" value="Próximo" class="botao" onClick="contato()"/>
						</p>
					</div>