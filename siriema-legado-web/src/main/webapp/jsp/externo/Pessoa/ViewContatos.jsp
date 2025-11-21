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
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getTelefone() != null) {
									out.print(pessoa.getTelefone());
							}
						%><strong>
					</td>
				</tr>
				
				<tr></tr><tr></tr><tr></tr>
				
				<tr> 
					<td width="16%" nowrap> <div align="right">Telefone Alternativo&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getTelefoneAlternativo1() != null) {
									out.print(pessoa.getTelefoneAlternativo1());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Telefone Alternativo 2&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getTelefoneAlternativo2() != null) {
									out.print(pessoa.getTelefoneAlternativo2());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">E-mail&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getEmail() != null) {
									out.print(pessoa.getEmail());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">E-mail Alternativo&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getEmailAlternativo() != null) {
									out.print(pessoa.getEmailAlternativo());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Fax&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getFax() != null) {
									out.print(pessoa.getFax());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Fax Alternativo&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getFaxAlternativo() != null) {
									out.print(pessoa.getFaxAlternativo());
							}
						%><strong>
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
