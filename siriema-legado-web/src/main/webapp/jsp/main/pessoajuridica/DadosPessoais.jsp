<xfweb:method name="estadosIE" method="Estado.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="pais.pkPais" value="<%=Pais.findByName("Brasil").getPkPais() %>" criteria="==" type="Integer"/>		
</xfweb:method>

                  <table width="86%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
						<xfweb:field name="status" type="hidden">
						  <xfweb:attribute name="value" value="1"/> 
						</xfweb:field>

						<xfweb:field name="tipo" type="hidden">
						  <xfweb:attribute name="value" value="1"/> 
						</xfweb:field>

						<tr>
							<td valign="top"> <div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Sua empresa é:&nbsp;</font></strong></div></td>
							<td colspan="2">
								<xfweb:field name="tipoCadastro" type="select-one" active="no" load="no"> 
									<xfweb:attribute name="id" value="tipoCadastro"/>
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
							<td width="48%" valign="top"> <div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Raz&atilde;o Social:&nbsp;</font></strong></div></td>
							<td colspan="2">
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
							<td valign="top"> <div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Nome Fantasia:&nbsp;</font></strong></div></td>
							<td colspan="2">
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
							<td valign="top"> <div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">CNPJ:&nbsp;</font></strong></div></td>
							<td colspan="2">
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
							<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Tipo Ident. Estrangeira:&nbsp;</font></strong></div></td>
							<td colspan="2">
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
							<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">N&uacute;mero Ident. Estrangeira:&nbsp;</font></strong></div></td>
							<td colspan="2">
								<xfweb:field name="identificacaoEstrangeira" type="text"> 
									<xfweb:attribute name="validationmsg" value="Informe a identificação estrangeira da empresa "/>
									<xfweb:attribute name="mask" value="TEXT"/>
									<xfweb:attribute name="required" value="yes"/>
									<xfweb:attribute name="maxlength" value="20"/>
									<xfweb:attribute name="size" value="20"/>
									<xfweb:attribute name="id" value="identificacaoEstrangeira"/>
									<xfweb:attribute name="value" value="REQUEST.identificacaoEstrangeira" />
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field> 
							</td>
						</tr>

				<tr id="trUFInscricaoEstadual"> 
				  <td valign="top"  nowrap> <div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">UF da Inscri&ccedil;&atilde;o Estadual:&nbsp;</font></strong></div></td>
				  <td colspan="2">
				  <xfweb:field name="ufInscricaoEstadual" type="select-one">
					     <xfweb:attribute name="validationmsg" value="Informe o estado"/>
					     <xfweb:attribute name="mask" value="SELECTED"/>
					     <xfweb:attribute name="required" value="no"/>
					     <xfweb:attribute name="id" value="ufInscricaoEstadual"/>
						 <xfweb:attribute name="value" value="${param.fkEstado}"/>
					     <xfweb:attribute name="optiontitle" value=""/>
					     <xfweb:attributes-method method="estadosIE" text="nome" value="uf"/>
					  </xfweb:field></td>
				</tr>
						

				<tr id="trInscricaoEstadual"> 
					<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Inscri&ccedil;&atilde;o Estadual:&nbsp;</font></strong></div></td>
					<td colspan="2">
					<xfweb:field name="inscricaoEstadual" type="inscricaoestadual"> 
					  <xfweb:attribute name="validationmsg" value="Informe a inscrição estadual"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="maxlength" value="18"/>
					  <xfweb:attribute name="size" value="18"/>
					  <xfweb:attribute name="id" value="inscricaoEstadual"/>
					  <xfweb:attribute name="id_uf" value="ufInscricaoEstadual"/>
					  <xfweb:attribute name="value" value="REQUEST.inscricaoEstadual"/>
					</xfweb:field></td>
				</tr>
						<tr id="trInscricaoMunicipal"> 
							<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Inscri&ccedil;&atilde;o Municipal:&nbsp;</font></strong></div></td>
							<td colspan="2">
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
							<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Data de In&iacute;cio das Atividades:&nbsp;</font></strong></div></td>
							<td colspan="2">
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
							<td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Natureza Jur&iacute;dica:&nbsp;</font></strong></div></td>
							<td colspan="2">
								<xfweb:field name="naturezaJuridica.pkNaturezaJuridica" type="select-one"> 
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

						<tr id="trNacionalidade"> 
							<td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Nacionalidade:&nbsp;</font></strong></div></td>
							<td id="nacEstrangeira" style="display:none">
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
							<td style="padding: 3px 1px 1px 3px; display:block" id="nacBrasileira">
								<b>BRASILEIRA</b>
							</td>
						</tr>

				<xfweb:field name="representanteLegal.pkPessoa" type="hidden">
					<xfweb:attribute name="id" value="representanteLegal.pkPessoa"/>
					<xfweb:attribute name="required" value="yes"/>
				  	<xfweb:attribute name="value" value="${modelForm.representanteLegal.pkPessoa}" />
				</xfweb:field>
				<xfweb:field name="representanteLegal2.pkPessoa" type="hidden">
					<xfweb:attribute name="id" value="representanteLegal2.pkPessoa"/>
					<xfweb:attribute name="required" value="yes"/>
				  	<xfweb:attribute name="value" value="${modelForm.representanteLegal2.pkPessoa}" />
				</xfweb:field>
				<tr> 
                  	<td width="16%" nowrap> <div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Representante Legal (CPF):&nbsp;</font></strong></div></td>
				  	<td colspan="2">
					  	<xfweb:field name="cpfRep" type="text" load="no"> 
							<xfweb:attribute name="validationmsg" value="Informe o CPF do Representante Legal"/>
						  	<xfweb:attribute name="mask" value="CPF_AJAX"/>
						  	<xfweb:attribute name="maxlength" value="100"/>
						  	<xfweb:attribute name="required" value="yes"/>
						  	<xfweb:attribute name="size" value="50"/>
						  	<xfweb:attribute name="id" value="cpf"/>
						  	<c:if test="${empty param.OId}">
						  		<xfweb:attribute name="value" value="" />
						  	</c:if>
						  	<c:if test="${not empty param.OId }">
							  	<xfweb:attribute name="value" value="${modelForm.representanteLegal.cpf} - ${modelForm.representanteLegal.nome}" />
						  	</c:if>
						</xfweb:field> 
						<span id="indicator" class="indicator" style="display: none;"></span>
					  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/responsavelAjax"
						  source="cpf"
						  target="representanteLegal.pkPessoa"
						  parameters="cpf={cpf}"
						  className="autocomplete"
						  indicator="indicator"
						  minimumCharacters="14" />
				  	</td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Segundo Representante Legal (CPF):&nbsp;</font></strong></div></td>
				  <td colspan="2"> 
				  		<xfweb:field name="cpfRep2" type="text" load="no"> 
							<xfweb:attribute name="validationmsg" value="Informe o CPF do Segundo Representante Legal"/>
						  	<xfweb:attribute name="mask" value="CPF_AJAX"/>
						  	<xfweb:attribute name="maxlength" value="100"/>
						  	<xfweb:attribute name="required" value="no"/>
						  	<xfweb:attribute name="size" value="50"/>
						  	<xfweb:attribute name="id" value="cpf2"/>
						  	<c:if test="${empty param.OId}">
						  		<xfweb:attribute name="value" value="" />
						  	</c:if>
						  	<c:if test="${not empty param.OId }">
							  	<xfweb:attribute name="value" value="${modelForm.representanteLegal2.cpf} ${modelForm.representanteLegal2.nome}" />
						  	</c:if>
						</xfweb:field> 
						<span id="indicator" class="indicator" style="display: none;"></span>
					  	<ajax:autocomplete baseUrl="${pageContext.request.contextPath}/responsavelAjax"
						  source="cpf2"
						  target="representanteLegal2.pkPessoa"
						  parameters="cpf={cpf2}"
						  className="autocomplete"
						  indicator="indicator"
						  minimumCharacters="14" />
				  </td>
				</tr>
				<tr>
	                <td colspan="3" align="center"><br><br><p><input type="button" value="Próximo" class="botao" onClick="contato()"/><br /></p></td>
                </tr>
                <tr>
	                <td align="left"><br><p>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><a href="../faleconosco/Default.jsp">Dúvida?</a></font></strong></p></td>
                   <td align="right" colspan="2"><br><p><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><a href="../pessoa/IMASUL_MANUAL_USUARIO.pdf">Manual do Usuário</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></strong><br/></p></td>
                </tr>
				</table>