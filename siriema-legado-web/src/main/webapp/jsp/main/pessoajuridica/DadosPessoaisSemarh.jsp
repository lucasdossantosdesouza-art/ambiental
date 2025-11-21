                  <table width="86%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
								<xfweb:field name="status" type="hidden">
								  <xfweb:attribute name="value" value="1"/> 
								</xfweb:field>

								<xfweb:field name="tipo" type="hidden">
								  <xfweb:attribute name="value" value="1"/> 
								</xfweb:field>
                                    <tr> 
									
                                      <td valign="top"> <div align="right">Sua empresa é:&nbsp;</div></td>
									
									  <td>
										<xfweb:field name="tipoCadastro" type="select-one" active="no" load="no"> 
										  <xfweb:attribute name="validationmsg" value="Informe o tipo de cadastro"/>
										  <xfweb:attribute name="mask" value="SELECTED"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attributes-options>	
											<xfweb:option value="0" text="NACIONAL"/>
											<xfweb:option value="1" text="ESTRANGEIRA"/>
										  </xfweb:attributes-options>
										  <xfweb:attribute name="value" value="REQUEST.tipoCadastro" />
										  <xfweb:attribute name="onchange" value="changeTipoCadastro();"/>
										</xfweb:field> 
                                      </td>
	                                </tr>

									
                                    <tr id="trRazaoSocial"> 									
                                      <td width="48%" valign="top"> <div align="right">Razão Social:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="razaoSocial" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe a razão social da empresa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="50"/>
										  <xfweb:attribute name="size" value="40"/>
										  <xfweb:attribute name="id" value="razaoSocial"/>
										  <xfweb:attribute name="value" value="REQUEST.razaoSocial"/>
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
									
									<tr id="trNomeFantasia"> 
                                      <td valign="top"> <div align="right">Nome Fantasia:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="nomeFantasia" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o nome fantasia da empresa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="50"/>
										  <xfweb:attribute name="size" value="30"/>
										  <xfweb:attribute name="id" value="nomeFantasia"/>
										  <xfweb:attribute name="value" value="REQUEST.nomeFantasia"/>
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
									<tr id="trCnpj"> 
                                      <td valign="top"> <div align="right">CNPJ:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="cnpj" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o CNPJ da empresa"/>
										  <xfweb:attribute name="mask" value="CNPJ"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="18"/>
										  <xfweb:attribute name="size" value="18"/>
										  <xfweb:attribute name="id" value="cnpj"/>
										  <xfweb:attribute name="value" value="REQUEST.cnpj"/>
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
									<tr id="trTipoIdentificacaoEstrangeira"> 
                                      <td valign="top" nowrap><div align="right">Tipo Ident. Estrangeira:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="tipoIdentificacaoEstrangeira" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o tipo da identificação estrangeira da empresa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="30"/>
										  <xfweb:attribute name="size" value="30"/>
										  <xfweb:attribute name="id" value="tipoIdentificacaoEstrangeira"/>
										  <xfweb:attribute name="value" value="REQUEST.tipoIdentificacaoEstrangeira" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
									<tr id="trIdentificacaoEstrangeira">  
                                      <td valign="top" nowrap><div align="right">Número Ident. Estrangeira:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="identificacaoEstrangeira" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe a identificação estrangeira da empresa "/>
										  <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="20"/>
										  <xfweb:attribute name="size" value="20"/>
										  <xfweb:attribute name="id" value="identificacaoEstrangeira"/>
										  <xfweb:attribute name="value" value="REQUEST.identificacaoEstrangeira" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr id="trInscricaoEstadual"> 
                                      <td valign="top" nowrap><div align="right">Inscrição Estadual:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="inscricaoEstadual" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe a inscrição estadual"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="18"/>
										  <xfweb:attribute name="size" value="18"/>
										  <xfweb:attribute name="id" value="inscricaoEstadual"/>
										  <xfweb:attribute name="value" value="REQUEST.inscricaoEstadual"/>
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr id="trInscricaoMunicipal"> 
                                      <td valign="top" nowrap><div align="right">Inscrição Municipal:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="inscricaoMunicipal" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe a inscrição municipal"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="18"/>
										  <xfweb:attribute name="size" value="18"/>
										  <xfweb:attribute name="id" value="inscricaoMunicipal"/>
										  <xfweb:attribute name="value" value="REQUEST.inscricaoMunicipal"/>
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top" nowrap><div align="right">Data de Início das Atividades:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="dataInicioAtividade" type="date"> 
										  <xfweb:attribute name="validationmsg" value="Informe a data de início das atividades da empresa"/>
										  <xfweb:attribute name="mask" value="DATE"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="80"/>
										  <xfweb:attribute name="size" value="70"/>
										  <xfweb:attribute name="value" value="REQUEST.dataInicioAtividade" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr id="trNaturezaJuridica"> 
                                      <td valign="top"><div align="right">Natureza Jurídica:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="fkNaturezaJuridica" type="select-one"> 
										  <xfweb:attribute name="optiontitle" value=""/>
										  <xfweb:attribute name="value" value="REQUEST.fkNaturezaJuridica"/>
										  <xfweb:attribute name="validationmsg" value="Informe o campo natureza juridica."/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="id" value="fkNaturezaJuridica"/>
										  <xfweb:attributes-model method="NaturezaJuridica.findAll" text="nome" value="pkNaturezaJuridica"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr id="trCnaeFiscal"> 
                                      <td valign="top"><div align="right">CNAE Fiscal:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="cnaeFiscal" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe o CNAE Fiscal da empresa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="no"/>
										  <xfweb:attribute name="maxlength" value="14"/>
										  <xfweb:attribute name="size" value="9"/>
										  <xfweb:attribute name="id" value="cnaeFiscal"/>
										  <xfweb:attribute name="value" value="REQUEST.cnaeFiscal"/>
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr id="trNacionalidade"> 
                                      <td valign="top"><div align="right">Nacionalidade:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="nacionalidade" type="text"> 
										  <xfweb:attribute name="validationmsg" value="Informe a nacionalidade da pessoa"/>
										  <xfweb:attribute name="mask" value="TEXT"/>
										  <xfweb:attribute name="required" value="yes"/>
										  <xfweb:attribute name="maxlength" value="30"/>
										  <xfweb:attribute name="size" value="20"/>
										  <xfweb:attribute name="id" value="nacionalidade"/>
										  <xfweb:attribute name="value" value="REQUEST.nacionalidade" />
										  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
										</xfweb:field> 
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">Representante Legal:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="fkRepresentanteLegal" type="search-object">
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="validationmsg" value="Favor informar o Representante Legal"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="id" value="fkRepresentanteLegal"/>
											<xfweb:attribute name="required" value="yes"/>
											<xfweb:attribute name="size" value="35"/>
											<xfweb:attribute name="width" value="500"/>
											<xfweb:attribute name="height" value="450"/>
											<xfweb:attribute name="page" value="../pessoafisica/SearchObjectRepresentante.jsp"/>
											<xfweb:attribute name="title" value="Localizar Pessoa Física"/>
											<%if (request.getParameter("fkRepresentanteLegal") == null && request.getParameter("OId") != null 
											&& !request.getParameter("OId").equals("null")){%>	
												<xfweb:attribute name="text" value="FORM.representanteLegal.cpfPassaporteNome"/>
											<%}%>
										</xfweb:field>
                                        </td>
                                    </tr>
                                    <tr> 
                                      <td valign="top"><div align="right">Representante Legal 2:&nbsp;</div></td>
                                      <td>
										<xfweb:field name="fkRepresentanteLegal2" type="search-object">
											<xfweb:attribute name="optiontitle" value=""/>
											<xfweb:attribute name="validationmsg" value="Favor informar o Representante Legal 2"/>
											<xfweb:attribute name="mask" value="TEXT"/>
											<xfweb:attribute name="id" value="fkRepresentanteLegal2"/>
											<xfweb:attribute name="required" value="no"/>
											<xfweb:attribute name="size" value="35"/>
											<xfweb:attribute name="width" value="500"/>
											<xfweb:attribute name="height" value="450"/>
											<xfweb:attribute name="page" value="../pessoafisica/SearchObjectRepresentante2.jsp"/>
											<xfweb:attribute name="title" value="Localizar Pessoa Física"/>
											<%if (request.getParameter("fkRepresentanteLegal2") == null && request.getParameter("OId") != null 
											&& !request.getParameter("OId").equals("null")){%>	
												<xfweb:attribute name="text" value="FORM.representanteLegal2.cpfPassaporteNome"/>
											<%}%>
										</xfweb:field>
                                        </td>
                                    </tr>
                              
					</table>
				  <p align="center"> 
					<input type="button" value="Próximo" class="botao" onClick="contato()"/><br />
				  </p>
