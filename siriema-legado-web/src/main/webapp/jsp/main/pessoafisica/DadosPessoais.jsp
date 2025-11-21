<table width="100%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
	<xfweb:field name="status" type="hidden">
		<xfweb:attribute name="value" value="1"/> 
	</xfweb:field>

	<xfweb:field name="tipo" type="hidden">
		<xfweb:attribute name="value" value="0"/> 
	</xfweb:field>

	<tr> 
		<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Cadastro a partir de:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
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
		</font></td>
	</tr>
	<tr> 
		<td width="48%" valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Nome:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
			<xfweb:field name="nome" type="text"> 
				<xfweb:attribute name="validationmsg" value="Informe o nome da pessoa"/>
				<xfweb:attribute name="mask" value="TEXT"/>
				<xfweb:attribute name="required" value="yes"/>
				<xfweb:attribute name="maxlength" value="50"/>
				<xfweb:attribute name="size" value="40"/>
				<xfweb:attribute name="value" value="REQUEST.nome" />
				<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
			</xfweb:field> 
		</font></td>
	</tr>
	<tr id="trCPF">  
		<td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">CPF:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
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
	<tr id="trRG"> 
		<td valign="top"> 
			<div align="right">
				<strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">RG:&nbsp;</font></strong>
			</div>
		</td>
		<td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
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
		</font></td>

		<div id="trOE">
			<td width="5px" valign="top">
				<div nowrap align="right">
					<font size="2" face="Verdana, Arial, Helvetica, sans-serif"><strong>&nbsp;&Oacute;rg&atilde;o:&nbsp;</strong></font>
				</div>
			</td>
			<td width="5px"><font size="2" face="Verdana, Arial, Helvetica, sans-serif">   		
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
			</font></td>
		</div>
		<div id="trEE">
			<td valign="top"><div nowrap align="right"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><strong>&nbsp;Estado Emissor:&nbsp;</strong><font></div></td>
			<td width="5px" colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif">    		
				<xfweb:field name="estadoEmissor.pkEstado" type="select-one" > 
					<xfweb:attribute name="validationmsg" value="Informe o estado emissor do RG"/>
					<xfweb:attribute name="optiontitle" value=""/>
					<xfweb:attribute name="mask" value="SELECTED"/>
					<xfweb:attribute name="required" value="no"/>
					<xfweb:attribute name="id" value="estEmi"/>
					<xfweb:attributes-model method="Estado.findAll" text="uf" value="pkEstado"/>
					<xfweb:attribute name="value" value="REQUEST.fkEstadoEmissor" />
				</xfweb:field>
			</font></td>
		</div>
	</tr>
	<tr id="trPassaporte" >  
		<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Número do Passaporte:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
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
		</font></td>
	</tr>
	<tr id="trDataPassaporte" >  
		<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Data Emissão Passaporte:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
			<xfweb:field name="dataPassaporte" type="date"> 
				<xfweb:attribute name="validationmsg" value="Informe a data de emissão do passaporte da pessoa"/>
				<xfweb:attribute name="required" value="yes"/>
				<xfweb:attribute name="mask" value="DATE"/>
				<xfweb:attribute name="value" value="REQUEST.dataPassaporte" />
				<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
			</xfweb:field> 
		</font></td>
	</tr>
	<tr> 
		<td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Profissão:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
			<xfweb:field name="profissao.pkProfissao" type="select-one"> 
				<xfweb:attribute name="optiontitle" value=""/>
				<xfweb:attribute name="validationmsg" value="Informe o campo Profissão."/>
				<xfweb:attribute name="mask" value="TEXT"/>
				<xfweb:attribute name="required" value="yes"/>
				<xfweb:attributes-model method="Profissao.findAll" text="nome" value="pkProfissao"/>
			</xfweb:field> 
		</font></td>
	</tr>
	
	
	<tr id="trNCP"> 
		<td valign="middle"> 
			<div align="right">
				<strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Nº Conselho Profis.:&nbsp;</font></strong>
			</div>
		</td>
		<td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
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
		</font></td>

		<div id="trCP">
			<td width="5px" valign="middle">
				<div nowrap align="right">
					<font size="2" face="Verdana, Arial, Helvetica, sans-serif"><strong>&nbsp;Cons.Profis.&nbsp;</strong></font>
				</div>
			</td>
			<td width="5px"><font size="2" face="Verdana, Arial, Helvetica, sans-serif">   		
				<xfweb:field name="conselhoProfissional.pkConselhoProfissional" type="select-one" > 
					<xfweb:attribute name="validationmsg" value="Informe o Conselho Profissional"/>
					<xfweb:attribute name="optiontitle" value=""/>
					<xfweb:attribute name="mask" value="SELECTED"/>
					<xfweb:attribute name="required" value="no"/>
					<xfweb:attribute name="id" value="conselhoProfissional"/>
					<xfweb:attributes-model method="ConselhoProfissional.findAll" text="sigla" value="pkConselhoProfissional"/>
					<xfweb:attribute name="value" value="${param.conselhoProfissional.pkConselhoProfissional}" />
				</xfweb:field> 
			</font></td>
		</div>
		<div id="trEECP">
			<td valign="middle"><div nowrap align="right"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><strong>&nbsp;Estado Emissor:&nbsp;</strong><font></div></td>
			<td width="5px" colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif">    		
				<xfweb:field name="estadoEmissorConselhoProfissional.pkEstado" type="select-one" > 
					<xfweb:attribute name="validationmsg" value="Informe o estado emissor do Conselho Profissional"/>
					<xfweb:attribute name="optiontitle" value=""/>
					<xfweb:attribute name="mask" value="SELECTED"/>
					<xfweb:attribute name="required" value="no"/>
					<xfweb:attribute name="id" value="estEmiConselhoProfissional"/>
					<xfweb:attributes-model method="Estado.findAll" text="uf" value="pkEstado"/>
					<xfweb:attribute name="value" value="${param.estadoEmissorConselhoProfissional.pkEstado}" />
					</xfweb:field> 
			</font></td>
		</div>
	</tr>
	
	
	<tr> 
		<td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Sexo:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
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
		</font></td>
	</tr>
	<tr> 
		<td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Estado Civil:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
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
		</font></td>
	</tr>
	<tr> 
		<td valign="top" nowrap><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Data de Nascimento:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
			<xfweb:field name="dataNascimento" type="date"> 
				<xfweb:attribute name="validationmsg" value="Informe a data de nascimento da pessoa"/>
				<xfweb:attribute name="mask" value="DATE"/>
				<xfweb:attribute name="required" value="yes"/>
				<xfweb:attribute name="value" value="REQUEST.dataNascimento" />
			</xfweb:field> 
		</font></td>
	</tr>
	<tr> 
		<td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Naturalidade:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
			<xfweb:field name="naturalidade" type="text"> 
				<xfweb:attribute name="validationmsg" value="Informe a naturalidade da pessoa"/>
				<xfweb:attribute name="mask" value="TEXT"/>
				<xfweb:attribute name="required" value="yes"/>
				<xfweb:attribute name="maxlength" value="30"/>
				<xfweb:attribute name="size" value="20"/>
				<xfweb:attribute name="value" value="REQUEST.naturalidade" />
				<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
			</xfweb:field> 
		</td> 
	</tr>
	<tr> 
		<td valign="top"><div align="right"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Nacionalidade:&nbsp;</font></strong></div></td>
		<td colspan="5"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
			<xfweb:field name="nacionalidade" type="text"> 
				<xfweb:attribute name="validationmsg" value="Informe a nacionalidade da pessoa"/>
				<xfweb:attribute name="mask" value="TEXT"/>
				<xfweb:attribute name="required" value="yes"/>
				<xfweb:attribute name="maxlength" value="30"/>
				<xfweb:attribute name="size" value="20"/>
				<xfweb:attribute name="value" value="REQUEST.nacionalidade" />
				<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
			</xfweb:field> 
		</font></td>
	</tr>
	<tr>
		<td colspan="6" align="center"><br><br><p><input type="button" value="Próximo" class="botao" onClick="contato()"/><br /></p></td>
	</tr>
	<tr>
		<td align="left"><br><p>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif"><a href="../faleconosco/Default.jsp">Dúvida?</a></font></strong></p></td>
		<td>&nbsp;</td>
		<td>&nbsp;</td>
		<td>&nbsp;</td>
		<td colspan="2" nowrap style="color:#009900;" align="right"><br><p><strong><font size="2" color="white"face="Verdana, Arial, Helvetica, sans-serif"><a target="_blank" href="manuais.jsp">Manual do Usuário</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></strong><br/></p></td>
	</tr>
	<tr>
    	<td colspan="6">&nbsp;</td>
	</tr>
	<tr>
		<td colspan="6"><p align="center"><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Esse site é homologado somente para o navegador Internet Explorer 6.0 ou superior</font></strong><br/></p></td>
	</tr>
</table>