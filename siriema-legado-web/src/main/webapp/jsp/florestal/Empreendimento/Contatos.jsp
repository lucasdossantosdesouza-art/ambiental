<script>
function maskTelefone()
{
	var mask = "(99) 9999-9999";
	new MaskedInput('#telefone',mask);
	new MaskedInput('#telefoneAlternativo1',mask);
	new MaskedInput('#telefoneAlternativo2',mask);
	new MaskedInput('#fax',mask);
	new MaskedInput('#faxAlternativo',mask);
}
</script>

<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td> 
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
				<tr> 
				  <td width="16%" nowrap> <div align="right">Telefone&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="telefone" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Telefone para Contato."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="telefone" />
					  <xfweb:attribute name="maxlength" value="20"/>
					  <xfweb:attribute name="size" value="14"/>
					  <xfweb:attribute name="value" value="${param.telefone}" />
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Telefone Alternativo&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="telefoneAlternativo1" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Telefone Alternativo para Contato."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="telefoneAlternativo1" />
					  <xfweb:attribute name="maxlength" value="20"/>
					  <xfweb:attribute name="size" value="14"/>
					  <xfweb:attribute name="value" value="${param.telefoneAlternativo1}" />
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Telefone Alternativo 2&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="telefoneAlternativo2" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o 2º Telefone Alternativo para Contato."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="telefoneAlternativo2" />
					  <xfweb:attribute name="maxlength" value="20"/>
					  <xfweb:attribute name="size" value="14"/>
					  <xfweb:attribute name="value" value="${param.telefoneAlternativo2}" />
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">E-mail&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="email" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o E-mail para Contato."/>
					  <xfweb:attribute name="mask" value="EMAIL"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="email" />
					  <xfweb:attribute name="maxlength" value="50"/>
					  <xfweb:attribute name="size" value="30"/>
					  <xfweb:attribute name="value" value="${param.email}" />
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">E-mail Alternativo&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="emailAlternativo" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o E-mail Alternativo para Contato."/>
					  <xfweb:attribute name="mask" value="EMAIL"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="emailAlternativo" />
					  <xfweb:attribute name="maxlength" value="50"/>
					  <xfweb:attribute name="size" value="30"/>
					  <xfweb:attribute name="value" value="${param.emailAlternativo}" />
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Fax&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="fax" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Fax para Contato."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="fax" />
					  <xfweb:attribute name="maxlength" value="20"/>
					  <xfweb:attribute name="size" value="14"/>
					  <xfweb:attribute name="value" value="${param.fax}" />
					</xfweb:field> 

				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Fax Alternativo&nbsp;</div></td>
				  <td>&nbsp; 

					<xfweb:field name="faxAlternativo" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Fax Alternativo para Contato."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="faxAlternativo" />
					  <xfweb:attribute name="maxlength" value="20"/>
					  <xfweb:attribute name="size" value="14"/>
					  <xfweb:attribute name="value" value="${param.faxAlternativo}" />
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
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>
<script>
   maskTelefone();
</script>