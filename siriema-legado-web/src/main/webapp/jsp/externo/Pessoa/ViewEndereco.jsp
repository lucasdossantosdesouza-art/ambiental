


<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

				<tr> 
					<td width="16%" nowrap> <div align="right">Tipo Logradouro&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getTipoLogradouro() != null) {
									out.print(pessoa.getTipoLogradouro());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Nome Logradouro&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getNomeLogradouro() != null) {
									out.print(pessoa.getNomeLogradouro());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">N&uacute;mero&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getNumero() != null) {
									out.print(pessoa.getNumero());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Complemento&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getComplemento() != null) {
									out.print(pessoa.getComplemento());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Bairro&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getBairro() != null) {
									out.print(pessoa.getBairro());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Pa&iacute;s&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getPais() != null) {
									out.print(pessoa.getPais().getNome());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Estado/Prov&iacute;ncia&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getEstado() != null) {
									out.print(pessoa.getEstado().getNome());
							} else if (pessoa.getProvincia() != null) {
									out.print(pessoa.getProvincia());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Munic&iacute;pio/Cidade&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getMunicipio() != null) {
									out.print(pessoa.getMunicipio().getNome());
							} else if (pessoa.getCidade() != null) {
									out.print(pessoa.getCidade());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">CEP&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getCep() != null) {
									out.print(pessoa.getCep());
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
 