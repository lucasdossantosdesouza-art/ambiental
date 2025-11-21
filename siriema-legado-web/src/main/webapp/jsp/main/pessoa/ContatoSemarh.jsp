                  <table width="86%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
                                    <tr> 
                                      <td valign="top" nowrap><div align="right">Telefone:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="telefone" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o telefone da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="20"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="value" value="REQUEST.telefone" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top" nowrap><div align="right">Telefone Alternativo:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="telefoneAlternativo1" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o telefone alternativo da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="20"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="value" value="REQUEST.telefoneAlternativo1" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top" nowrap><div align="right">Telefone Alternativo 2:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="telefoneAlternativo2" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o telefone alternativo 2 da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="20"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="value" value="REQUEST.telefoneAlternativo2" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">E-mail:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="email" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o e-mail da pessoa"/>
										  <xfweb:attribute name="mask" value="EMAIL"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="50"/>
										  <xfweb:attribute name="size" value="30"/>
										  <xfweb:attribute name="value" value="REQUEST.email" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">E-mail Alternativo:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="emailAlternativo" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o e-mail alternativo da pessoa"/>
										  <xfweb:attribute name="mask" value="EMAIL"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="50"/>
										  <xfweb:attribute name="size" value="30"/>
										  <xfweb:attribute name="value" value="REQUEST.emailAlternativo" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">Fax:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="fax" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o fax da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="20"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="value" value="REQUEST.fax" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">Fax Alternativo:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="faxAlternativo" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o fax alternativo da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="20"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="value" value="REQUEST.faxAlternativo" />
										</xfweb:field> 
                                        </td>
                                    </tr>
                                
					</table>
				  <p align="center"> 
					<input type="button" value="Anterior" class="botao" onClick="dadosPessoais()"/>
					<input type="button" value="Próximo" class="botao" onClick="endereco()"/><br />
				  </p>
