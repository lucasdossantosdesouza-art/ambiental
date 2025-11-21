<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
		

				<tr> 
					<td width="16%" nowrap> <div align="right">N&uacute;mer”RG√O AMBIENTAL&nbsp;</div></td>
					<td colspan="3" nowrap>&nbsp;
						<strong>
							<%if (pessoa != null && pessoa.getNumeroIMASUL() != null) {
								out.print(pessoa.getNumeroIMASUL());}
							else{
								out.print("--");
							}%>
						</strong> 
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Raz&atilde;o Social&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getRazaoSocial() != null) {
									out.print(pessoa.getRazaoSocial());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<% if (pessoa != null && pessoa.getCnpj() != null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">Nome Fantasia&nbsp;</div></td>
					<td>&nbsp;	<strong> 
						<% if (pessoa != null && pessoa.getNomeFantasia() != null) {
									out.print(pessoa.getNomeFantasia());
							}
						%><strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>

				<% if (pessoa != null && pessoa.getCnpj() != null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">CNPJ&nbsp;</div></td>
					<td>&nbsp;	
						<strong> <% 
							out.print(pessoa.getCnpj()); 
						%> <strong>
					</td>
				</tr>
				<%}%>

				<% if (pessoa != null && pessoa.getCnpj() == null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">Tipo Ident. Estrangeira&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getTipoIdentificacaoEstrangeira() != null) {
									out.print(pessoa.getTipoIdentificacaoEstrangeira());
							}
						%><strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>

				<% if (pessoa != null && pessoa.getCnpj() == null) { %>
				<tr>  
					<td width="16%" nowrap> <div align="right">N&uacute;mero Ident. Estrangeira&nbsp;</div></td>
					<td>&nbsp;	
						<strong> <% 
							out.print(pessoa.getIdentificacaoEstrangeira()); 
						%> <strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>

				<% if (pessoa != null && pessoa.getCnpj() != null) { %>
				<tr> 
					<td width="16%" nowrap> <div align="right">Inscri&ccedil;&atilde;o Estadual&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getInscricaoEstadual() != null) {
									out.print(pessoa.getInscricaoEstadual());
							}
						%><strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>

				<% if (pessoa != null && pessoa.getCnpj() != null) { %>
				<tr> 
					<td width="16%" nowrap> <div align="right">Inscri&ccedil;&atilde;o Municipal&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getInscricaoMunicipal() != null) {
									out.print(pessoa.getInscricaoMunicipal());
							}
						%><strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>
				<c:if test="${(pessoa!=null) && (pessoa.dataInicioAtividade !=null) }" >
				<tr> 
					<td width="16%" nowrap> <div align="right">Data de In&iacute;cio das Atividade&nbsp;</div></td>
					<td>&nbsp;<strong> 
				
							<fmt:formatDate pattern="dd/MM/yyyy" value="${pessoa.dataInicioAtividade}" />
						
						<strong>
					</td>
				</tr>
				<tr></tr><tr></tr><tr></tr>
				</c:if>
				<% if (pessoa != null && pessoa.getCnpj() != null) { %>
				<tr> 
					<td width="16%" nowrap> <div align="right">Natureza Jur&iacute;dica&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getNaturezaJuridica() != null) {
									out.print(pessoa.getNaturezaJuridica().getNome());
							}
						%><strong>
					</td>
				</tr>
				<%}%>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Nacionalidade&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getNacionalidade() != null) {
									out.print(pessoa.getNacionalidade());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Representante Legal&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getRepresentanteLegal() != null) {
									out.print(pessoa.getRepresentanteLegal().getNome());
							}
						%><strong>
					</td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">Segundo Representante Legal&nbsp;</div></td>
					<td>&nbsp;<strong> 
						<% if (pessoa != null && pessoa.getRepresentanteLegal2() != null) {
									out.print(pessoa.getRepresentanteLegal2().getNome());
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
