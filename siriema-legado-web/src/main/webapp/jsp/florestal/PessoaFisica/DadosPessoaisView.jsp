<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
			
				<tr id="trTipoCad" style="display:block;">
				  <td width="16%" nowrap> <div align="right">Documento de Cadastro&nbsp;</div></td>
				  <td colspan="2">&nbsp;<strong> 
					  ${pessoa.nomeTipoIdentificacao } </strong>
				  </td>
				</tr>
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">Nome&nbsp;</div></td>
				  <td colspan="2">&nbsp;<strong> 
				  ${pessoa.nome } </strong>
				  </td>
				</tr>

				<tr >  
				  <td width="16%" nowrap> <div align="right">Documento&nbsp;</div></td>
				  <td colspan="2">&nbsp;<strong> 
				  	${pessoa.cpf }       </strong>       		
				  </td>
				</tr>

				<tr id="trRG"> 
					<td nowrap> <div align="right">RG&nbsp;</div></td>
					<td colspan="2">&nbsp;<strong> 
					${pessoa.rg }				  	</strong>                  		
					<div id="trOE" >
						<td nowrap ><div align="right">&Oacute;rg&atilde;o Emissor&nbsp;</div></td>
						<td colspan="2">&nbsp;<strong> 	  	                 		
							${pessoa.orgaoEmissor} </strong>
						</td>
					</div>
					<div id="trEE" >
						<td nowrap><div align="right">Estado Emissor&nbsp;</div></td>
						<td colspan="2">&nbsp;<strong> 			  	                 		
							${pessoa.estadoEmissor.nome }</strong>
						</td>
					</div>
					</td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Profiss&atilde;o&nbsp;</div></td>
					<td colspan="2" >&nbsp;<strong> 				  	                 		
				  ${pessoa.profissao.nome }</strong>
				  </td>
				</tr>

				<tr id="trNCP" style="display:none"> 
					<td nowrap> <div align="right">Número Conselho Profissional</div></td>
					<td colspan="2">&nbsp;<strong> 				  	                 		
						${pessoa.numeroConselhoProfissional } </strong>
					</td>
					<div id="trCP" style="display:none">
						<td nowrap ><div align="right">Conselho Profissional</div></td>
						<td colspan="2">&nbsp;<strong> 
							${pessoa.conselhoProfissional.nome }</strong> 
						</td>
					</div>
					<div id="trEECP" style="display:none">
						<td nowrap><div align="right">Estado Emissor</div></td>
						<td colspan="2">&nbsp;<strong> 
						   ${pessoa.estadoEmissorConselhoProfissional.nome }</strong>			  	                 		
						</td>
					</div>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Sexo&nbsp;</div></td>
				  <td colspan="2">&nbsp;<strong> 
				  		<c:if test="${pessoa.sexo==0 }">Masculino</c:if> 
				  		<c:if test="${pessoa.sexo==1 }">Feminino</c:if></strong> 
				  </td>
				</tr>
				<tr> 
				  <td width="16%" nowrap> <div align="right">Estado Civil&nbsp;</div></td>
				  <td colspan="2">&nbsp;<strong> 
				  <c:if test="${pessoa.estadoCivil==0 }">Solteiro</c:if> 
				  <c:if test="${pessoa.estadoCivil==1 }">Casado</c:if> 
				  <c:if test="${pessoa.estadoCivil==2 }">Separado</c:if> 
				  <c:if test="${pessoa.estadoCivil==3 }">Divorciado</c:if> 
				  <c:if test="${pessoa.estadoCivil==4 }">Viúvo</c:if> 
				  <c:if test="${pessoa.estadoCivil==5 }">União Estável</c:if></strong> 
				  </td>
				</tr>
				<tr> 
					<td width="16%" nowrap> <div align="right">Data de Nascimento&nbsp;</div></td>
					<td colspan="2">&nbsp;<strong>  
						<fmt:formatDate value="${pessoa.dataNascimento }"/></strong>
					</td>
				</tr>
				<tr> 
					<td width="16%" nowrap> <div align="right">Naturalidade&nbsp;</div></td>
					<td colspan="2">&nbsp;<strong>  
						${pessoa.naturalidade }</strong>
					</td> 
				</tr>
				<tr> 
					<td width="16%" nowrap> <div align="right">Nacionalidade&nbsp;</div></td>
					<td colspan="2">&nbsp;<strong>  
						${pessoa.nacionalidade }</strong>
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
					CÓDIGO PENAL BRASILEIRO - "Crime de Falsidade Ideológica: Art. 299 - Omitir, em documento público ou particular, declaração que dele devia constar, ou nele inserir ou fazer inserir declaração falsa ou diversa da que devia ser escrita, com o fim de prejudicar direito, criar obrigação ou alterar a verdade sobre fato juridicamente relevante."
					</td>
				</tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>