<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
			
				<tr id="trTipoCad" style="display:block;">
				  <td width="16%" nowrap> <div align="right">Cadastro a partir de&nbsp;</div></td>
				  <td colspan="2">&nbsp; 	  	                 		
					<xfweb:field name="tipoCadastro" type="select-one" load="no"> 
					  <xfweb:attribute name="validationmsg" value="Informe o tipo de cadastro"/>
					  <xfweb:attribute name="mask" value="SELECTED"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="tipoCadastro"/>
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
				  <td width="16%" nowrap> <div align="right">Nome&nbsp;</div></td>
				  <td colspan="2">&nbsp; 
										
					<xfweb:field name="nome" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o nome da pessoa"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="maxlength" value="50"/>
					  <xfweb:attribute name="size" value="30"/>
					  <xfweb:attribute name="value" value="REQUEST.nome" />
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>

				<tr id="trCPF" style="display:none">  
				  <td width="16%" nowrap> <div align="right">CPF&nbsp;</div></td>
				  <td colspan="2">&nbsp;              		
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

				<tr id="trRG" style="display:none"> 
					<td nowrap> <div align="right">RG&nbsp;</div></td>
					<td colspan="2">&nbsp;				  	                 		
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
					<div id="trOE" style="display:none">
						<td nowrap ><div align="right">&Oacute;rg&atilde;o Emissor&nbsp;</div></td>
						<td colspan="2">&nbsp;	  	                 		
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
					</div>
					<div id="trEE" style="display:none">
						<td nowrap><div align="right">Estado Emissor&nbsp;</div></td>
						<td colspan="2">&nbsp;			  	                 		
							<xfweb:field name="estadoEmissor.pkEstado" type="select-one" > 
								<xfweb:attribute name="validationmsg" value="Informe o estado emissor do RG"/>
								<xfweb:attribute name="optiontitle" value=""/>
								<xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="id" value="estEmi"/>
								<xfweb:attributes-model method="Estado.findAll" text="uf" value="pkEstado"/>
								<xfweb:attribute name="value" value="${param.estadoEmissor.pkEstado}" />
							</xfweb:field> 
						</td>
					</div>
				</tr>
				<tr id="trPassaporte" style="display:none">  
				  <td width="16%" nowrap> <div align="right">Número do Passaporte&nbsp;</div></td>
				  <td colspan="2">&nbsp; 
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
				<tr id="trDataPassaporte" style="display:none">  
				  <td width="16%" nowrap> <div align="right">Emissão do Passaporte&nbsp;</div></td>
				  <td colspan="2">&nbsp; 
					<!-- Não deu para usar a tag attribute id neste campo, pois dava erro no javascript -->             		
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
				  <td width="16%" nowrap> <div align="right">Profiss&atilde;o&nbsp;</div></td>
				  <td colspan="5">&nbsp; 
					<xfweb:field name="profissao.pkProfissao" type="select-one"> 
					  <xfweb:attribute name="optiontitle" value=""/>
					  <xfweb:attribute name="validationmsg" value="Informe o campo Profissão."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attributes-model method="Profissao.findAll" text="nome" value="pkProfissao"/>
					</xfweb:field> 
				  </td>
				</tr>

				<tr id="trNCP" style="display:none"> 
					<td nowrap> <div align="right">Número Conselho Profissional</div></td>
					<td colspan="2">&nbsp;				  	                 		
						<xfweb:field name="numeroConselhoProfissional" type="text" > 
							<xfweb:attribute name="validationmsg" value="Informe o Número do Conselho Profissional"/>
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="maxlength" value="20"/>
							<xfweb:attribute name="id" value="numeroConselhoProfissional"/>
							<xfweb:attribute name="size" value="20"/>
							<xfweb:attribute name="value" value="REQUEST.rg" />
							<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
					</td>
					<div id="trCP" style="display:none">
						<td nowrap ><div align="right">Conselho Profissional</div></td>
						<td colspan="2">&nbsp;	  	                 		
							<xfweb:field name="conselhoProfissional.pkConselhoProfissional" type="select-one" > 
								<xfweb:attribute name="validationmsg" value="Informe o Conselho Profissional"/>
								<xfweb:attribute name="optiontitle" value=""/>
								<xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="id" value="conselhoProfissional"/>
								<xfweb:attributes-model method="ConselhoProfissional.findAll" text="sigla" value="pkConselhoProfissional"/>
								<xfweb:attribute name="value" value="${param.conselhoProfissional.pkConselhoProfissional}" />
							</xfweb:field> 
						</td>
					</div>
					<div id="trEECP" style="display:none">
						<td nowrap><div align="right">Estado Emissor</div></td>
						<td colspan="2">&nbsp;			  	                 		
							<xfweb:field name="estadoEmissorConselhoProfissional.pkEstado" type="select-one" > 
								<xfweb:attribute name="validationmsg" value="Informe o estado emissor do Conselho Profissional"/>
								<xfweb:attribute name="optiontitle" value=""/>
								<xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="id" value="estEmiConselhoProfissional"/>
								<xfweb:attributes-model method="Estado.findAll" text="uf" value="pkEstado"/>
								<xfweb:attribute name="value" value="${param.estadoEmissorConselhoProfissional.pkEstado}" />
							</xfweb:field> 
						</td>
					</div>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Sexo&nbsp;</div></td>
				  <td colspan="2">&nbsp; 
										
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
				  <td width="16%" nowrap> <div align="right">Estado Civil&nbsp;</div></td>
				  <td colspan="2">&nbsp; 
										
					<xfweb:field name="estadoCivil" type="select-one"> 
					  <xfweb:attribute name="optiontitle" value=""/>
					  <xfweb:attribute name="validationmsg" value="Informe o estado civil da pessoa"/>
					  <xfweb:attribute name="mask" value="SELECTED"/>
					  <xfweb:attribute name="required" value="no"/>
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
					<td width="16%" nowrap> <div align="right">Data de Nascimento&nbsp;</div></td>
					<td colspan="2">&nbsp; 

						<xfweb:field name="dataNascimento" type="date"> 
							<xfweb:attribute name="validationmsg" value="Informe a data de nascimento da pessoa"/>
							<xfweb:attribute name="mask" value="DATE"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="maxlength" value="80"/>
							<xfweb:attribute name="size" value="70"/>
							<xfweb:attribute name="value" value="REQUEST.dataNascimento" />
						</xfweb:field> 

					</td>
				</tr>
				<tr> 
					<td width="16%" nowrap> <div align="right">Naturalidade&nbsp;</div></td>
					<td colspan="2">&nbsp; 

						<xfweb:field name="naturalidade" type="text"> 
							<xfweb:attribute name="validationmsg" value="Informe a naturalidade da pessoa"/>
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="maxlength" value="30"/>
							<xfweb:attribute name="size" value="20"/>
							<xfweb:attribute name="value" value="REQUEST.naturalidade" />
							<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 

					</td> 
				</tr>
				<tr> 
					<td width="16%" nowrap> <div align="right">Nacionalidade&nbsp;</div></td>
					<td colspan="2">&nbsp; 

						<xfweb:field name="nacionalidade" type="text"> 
							<xfweb:attribute name="validationmsg" value="Informe a nacionalidade da pessoa"/>
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="maxlength" value="30"/>
							<xfweb:attribute name="size" value="20"/>
							<xfweb:attribute name="value" value="REQUEST.nacionalidade" />
							<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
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