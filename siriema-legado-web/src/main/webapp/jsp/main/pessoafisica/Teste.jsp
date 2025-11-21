                  <table width="86%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
								<xfweb:field name="status" type="hidden">
								  <xfweb:attribute name="value" value="1"/> 
								</xfweb:field>

								<xfweb:field name="tipo" type="hidden">
								  <xfweb:attribute name="value" value="0"/> 
								</xfweb:field>
                                  <table width="86%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
									<tr id="trCPF">  
                                      <td valign="top"> <div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">CPF:&nbsp;</font></strong></div></td>
                                      <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
										<xfweb:field name="cpf" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o CPF da pessoa"/>
										  <xfweb:attribute name="mask" value="CPF"/>
										  <xfweb:attribute name="maxlength" value="14"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="size" value="14"/>
										  <xfweb:attribute name="id" value="cpf"/>
										  <xfweb:attribute name="value" value="REQUEST.cpf" />
										</xfweb:field> 
                                        </font></td>
                                    </tr>
                         
					</table>
				  <p align="center"> 
					<input type="button" value="Salvar" class="botao" onClick="salvar()"/><br />
				  </p>
