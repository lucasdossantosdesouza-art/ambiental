
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
		
				
				<tr> 
					<td width="16%" nowrap> <div align="right">Nome&nbsp;</div></td>
					<td colspan="3" nowrap>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getNome() != null) {
									out.print(pessoa.getNome());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>
	
				<% if (pessoa != null && pessoa.getCpf() != null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">CPF&nbsp;</div></td>
					<td colspan="3">&nbsp;	
						<strong> <% 
							out.print(pessoa.getCpf()); 
						%> <strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>

				<% if (pessoa != null && pessoa.getRg() != null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">RG&nbsp;</div></td>
					<td width="10%">&nbsp;
						<strong> 
						<% if (pessoa.getRg() != null) { 
							out.print(pessoa.getRg()); 
						} %> 
						<strong>
					</td>
					<td width="16%" nowrap><div align="right">&Oacute;rg&atilde;o Emissor:&nbsp;</div></td>
					<td width="10%">&nbsp;
						<strong>
						<%if (pessoa.getOrgaoEmissor() != null){ 	
							out.print(pessoa.getOrgaoEmissor());
						}%>
						<strong>
					</td>
					<td width="16%" nowrap><div align="right">Estado Emissor:&nbsp;</div></td>
					<td>&nbsp;
						<strong>
						<%if (pessoa.getEstadoEmissor() != null){ 	
							out.print(pessoa.getEstadoEmissor().getNome());
						}%>
						<strong>
					</td>
				</tr>
				<%}%>

				<% if (pessoa != null && pessoa.getPassaporte() != null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">Número do Passaporte&nbsp;</div></td>
					<td colspan="3">&nbsp;
						<strong> <%
							out.print(pessoa.getPassaporte()); 
						%> <strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>

				<% if (pessoa != null && pessoa.getPassaporte() != null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">Data de Emissão do Passaporte&nbsp;</div></td>
					<td colspan="3">&nbsp;
						<strong> 
						<c_rt:if test="${pessoa!=null && pessoa.dataPassaporte !=null }" >
							<fmt:formatDate pattern="dd/MM/yyyy" value="${pessoa.dataPassaporte}" />
						</c_rt:if>
						<strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Profiss&atilde;o&nbsp;</div></td>
					<td colspan="3">&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getProfissao() != null) {
									out.print(pessoa.getProfissao().getNome());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>
				<% if (pessoa != null && pessoa.getNumeroConselhoProfissional() != null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">Número Conselho Profissional&nbsp;</div></td>
					<td width="15%">&nbsp;
						<strong> 
						<% if (pessoa.getNumeroConselhoProfissional() != null) { 
							out.print(pessoa.getNumeroConselhoProfissional()); 
						} %> 
						<strong>
					</td>
					<td width="16%" nowrap><div align="right">Conselho Profissional:&nbsp;</div></td>
					<td width="10%">&nbsp;
						<strong>
						<%if (pessoa.getConselhoProfissional() != null){ 	
							out.print(pessoa.getConselhoProfissional().getSigla());
						}%>
						<strong>
					</td>
					<td width="16%" nowrap><div align="right">Estado Emissor:&nbsp;</div></td>
					<td>&nbsp;
						<strong>
						<%if (pessoa.getEstadoEmissorConselhoProfissional() != null){ 	
							out.print(pessoa.getEstadoEmissorConselhoProfissional().getNome());
						}%>
						<strong>
					</td>
				</tr>
				<%}%>
				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Sexo&nbsp;</div></td>
					<td colspan="3">&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getNomeSexo() != null) {
									out.print(pessoa.getNomeSexo());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Estado Civil&nbsp;</div></td>
					<td colspan="3">&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getNomeEstadoCivil() != null) {
									out.print(pessoa.getNomeEstadoCivil());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Data de Nascimento&nbsp;</div></td>
					<td colspan="3">&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getDataNascimento() != null) { %>
						
							<fmt:formatDate pattern="dd/MM/yyyy" value="${pessoa.dataNascimento}" />
						<%	} %>
						<strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Naturalidade&nbsp;</div></td>
					<td colspan="3">&nbsp;<strong>  

						<% if (pessoa != null && pessoa.getNaturalidade() != null) {
									out.print(pessoa.getNaturalidade());
							}
						%><strong>

					</td> 
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Nacionalidade&nbsp;</div></td>
					<td colspan="3">&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getNacionalidade() != null) {
									out.print(pessoa.getNacionalidade());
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
