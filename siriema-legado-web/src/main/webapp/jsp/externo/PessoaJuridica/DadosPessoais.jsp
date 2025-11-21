<xfweb:method name="estadosIE" method="Estado.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="pais.pkPais" value="<%=Pais.findByName("Brasil").getPkPais() %>" criteria="==" type="Integer"/>		
</xfweb:method><table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
			<c:if test="${empty param.OId}">
				  <td width="16%" nowrap> <div align="right">Sua empresa &eacute;&nbsp;</div></td>
				  <td>&nbsp; 	  	                 		
					<xfweb:field name="tipoCadastro" type="select-one"> 
					  <xfweb:attribute name="validationmsg" value="Informe o tipo de cadastro"/>
					  <xfweb:attribute name="mask" value="SELECTED"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="value" value="REQUEST.tipoCadastro" />
					  <xfweb:attribute name="id" value="tipoCadastro" />
					  <xfweb:attribute name="onchange" value="changeTipoCadastro();"/>
					  <xfweb:attributes-options>	
						<xfweb:option value="0" text="NACIONAL"/>
						<xfweb:option value="1" text="ESTRANGEIRA"/>
					  </xfweb:attributes-options>
					</xfweb:field> 
				  </td>
				</tr>
				</c:if>
				<tr id="trRazaoSocial"> 
				  <td width="16%" nowrap> <div align="right">Raz&atilde;o Social:&nbsp;</div></td>
				  <td>&nbsp; 
					<xfweb:field name="razaoSocial" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe a razão social da empresa"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="maxlength" value="50"/>
					  <xfweb:attribute name="size" value="30"/>
					  <xfweb:attribute name="id" value="razaoSocial"/>
					  <xfweb:attribute name="value" value="REQUEST.razaoSocial"/>
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>

			<!-- NACIONAL -->

				<tr id="trNomeFantasia"> 
				  <td width="16%" nowrap> <div align="right">Nome Fantasia:&nbsp;</div></td>
				  <td>&nbsp; 
										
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
				  <td width="16%" nowrap> <div align="right">CNPJ:&nbsp;</div></td>
				  <td>&nbsp; 
					
					<input type="text" onkeyup="upperCase(this);" name="cnpj_on" size="18" id="cnpj" maxlength="18" required="yes" mask="CNPJ"  validationmsg="Informe o CNPJ da pessoa" title="Informe o CNPJ da pessoa" 
					<%if (!StringUtils.isEmpty(request.getParameter("OId"))){%>
					DISABLED value="<xfweb:getField name="cnpj"/>"
					<%}%>
					>
					<img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio. Informe o CNPJ da pessoa">

				  </td>
				</tr>

			<!--/ NACIONAL -->

			<!-- ESTRANGEIRA -->

				<tr id="trTipoIdentificacaoEstrangeira"> 
				  <td width="16%" nowrap> <div align="right">Tipo Ident. Estrangeira:&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="tipoIdentificacaoEstrangeira" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o tipo da identificação estrangeira da empresa associada ao imóvel"/>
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
				  <td width="16%" nowrap> <div align="right">N&uacute;mero Ident. Estrangeira:&nbsp;</div></td>
				  <td>&nbsp; 

					<input type="text" onkeyup="upperCase(this);" name="identificacaoEstrangeira_on" size="20" id="identificacaoEstrangeira" maxlength="20" required="yes" mask="TEXT"  validationmsg="Informe a identificação estrangeira da empresa" title="Informe a identificação estrangeira da empresa" 
					<%if (!StringUtils.isEmpty(request.getParameter("OId"))){%>
					DISABLED value="<xfweb:getField name="identificacaoEstrangeira"/>"
					<%}%>
					>
					<img align="absMiddle" hspace="2" border="0" height="12" width="12" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio. Informe a identificação estrangeira da empresa">

				  </td>
				</tr>

			<!-- /ESTRANGEIRA-->


			<!-- NACIONAL -->
				<tr id="trUFInscricaoEstadual"> 
				  <td width="16%" nowrap> <div align="right">UF da Inscri&ccedil;&atilde;o Estadual:&nbsp;</div></td>
				  <td style="padding-left: 6px;">
				  	<xfweb:field name="ufInscricaoEstadual.pkEstado" type="select-one" load="no">
					     <xfweb:attribute name="validationmsg" value="Informe o estado da Inscrição Estadual"/>
					     <xfweb:attribute name="mask" value="SELECTED"/>
					     <xfweb:attribute name="required" value="no"/>
					     <xfweb:attribute name="id" value="ufInscricaoEstadual"/>
						 <xfweb:attribute name="value" value="${modelForm.ufInscricaoEstadual.uf}"/>
					     <xfweb:attribute name="optiontitle" value=""/>
					     <xfweb:attributes-method method="estadosIE" text="nome" value="uf"/>
				 	</xfweb:field>
				 </td>
				</tr>

				<tr id="trInscricaoEstadual"> 
				  <td width="16%" nowrap> <div align="right">Inscri&ccedil;&atilde;o Estadual:&nbsp;</div></td>
				  <td>&nbsp; 
										
					<xfweb:field name="inscricaoEstadual" type="inscricaoestadual"> 
					  <xfweb:attribute name="validationmsg" value="Informe a inscrição estadual"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="maxlength" value="18"/>
					  <xfweb:attribute name="size" value="18"/>
					  <xfweb:attribute name="id" value="inscricaoEstadual"/>
					  <xfweb:attribute name="id_uf" value="ufInscricaoEstadual"/>
					  <xfweb:attribute name="value" value="REQUEST.inscricaoEstadual"/>
					</xfweb:field> 

				  </td>
				</tr>

				<tr id="trInscricaoMunicipal"> 
				  <td width="16%" nowrap> <div align="right">Inscri&ccedil;&atilde;o Municipal:&nbsp;</div></td>
				  <td>&nbsp; 
										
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


			<!--/ NACIONAL -->

				<tr> 
				  <td width="16%" nowrap> <div align="right">Data de In&iacute;cio das Atividade:&nbsp;</div></td>
				  <td>&nbsp; 
										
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

			<!-- NACIONAL -->

				<tr id="trNaturezaJuridica"> 
				  <td width="16%" nowrap> <div align="right">Natureza Jur&iacute;dica:&nbsp;</div></td>
				  <td>&nbsp; 
										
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


			<!--/ NACIONAL -->

				<tr id="trNacionalidade"> 
				  <td width="16%" nowrap> <div align="right">Nacionalidade:&nbsp;</div></td>
				  <td>&nbsp; 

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
				<xfweb:field name="representanteLegal.pkPessoa" type="hidden" load="no">
					<xfweb:attribute name="required" value="yes"/>
					<xfweb:attribute name="id" value="representanteLegal.pkPessoa"/>
				  	<xfweb:attribute name="value" value="${modelForm.representanteLegal.pkPessoa}" />
				</xfweb:field>
				<xfweb:field name="representanteLegal2.pkPessoa" type="hidden" load="no">
					<xfweb:attribute name="id" value="representanteLegal2.pkPessoa"/>
					<xfweb:attribute name="required" value="no"/>
				  	<xfweb:attribute name="value" value="${modelForm.representanteLegal2.pkPessoa}" />
				</xfweb:field>
				<tr> 
                  	<td width="16%" nowrap> <div align="right">Representante Legal (CPF):&nbsp;</div></td>
				  	<td>&nbsp;
					  	<xfweb:field name="cpfRep" type="text" active="no" load="no"> 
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
				  <td width="16%" nowrap> <div align="right">Segundo Representante Legal (CPF) &nbsp;</div></td>
				  <td>&nbsp; 
				  
				  		<xfweb:field name="cpfRep2" type="text" active="no" load="no"> 
							<xfweb:attribute name="validationmsg" value="Informe o CPF da Segundo Representante Legal"/>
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
					C&Oacute;DIGO PENAL BRASILEIRO - "Crime de Falsidade Ideol&oacute;gica: Art. 299 - Omitir, em documento p&uacute;blico ou particular, declara&ccedil;&atilde;o que dele devia constar, ou nele inserir ou fazer inserir declara&ccedil;&atilde;o falsa ou diversa da que devia ser escrita, com o fim de prejudicar direito, criar obriga&ccedil;&atilde;o ou alterar a verdade sobre fato juridicamente relevante."
					</td>
				</tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>
