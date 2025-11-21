<style>
	.bgAtividadePai{
			background:#1d5d8f;
			border-left:0pt gray solid;
			border-right:0pt gray solid;
			border-top:1pt gray solid;
			color:white
	}
	.bgAtividade{
			background:#c5dff2;
			border-left:0pt gray solid;
			border-right:0pt gray solid;
			border-bottom:1pt gray solid;
			border-top:1pt gray solid;
			color:#184c74
	}
</style>

<!-- DADOS DO CAF -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
							<tr> 
								<td width="16%" nowrap> <div align="right">Status:&nbsp;</div></td>
								<td>&nbsp;<strong> <%if (caf != null && caf.getStatus() != null) {
									out.print(caf.getNomeStatus());}%><strong>
				 
							    </td>
							</tr>
							<tr></tr><tr></tr><tr></tr>
							<tr> 
								<td width="16%" nowrap> <div align="right">Data de Registro:&nbsp;</div></td>
								<td>&nbsp;<strong> <%if (caf != null && caf.getDataRegistro() != null) {
									out.print(caf.getStringDataRegistroFormatada());}%><strong>
				 
							    </td>
							</tr>
							<tr></tr><tr></tr><tr></tr>
							<tr> 
								<td width="16%" nowrap> <div align="right">Data de Validade:&nbsp;</div></td>
								<td>&nbsp;<strong> <%out.print(caf.getStringDataValidadeFormatada());%><strong>
												 
								</td>
							</tr>
							<tr></tr><tr></tr><tr></tr>
							<tr> 
								<td width="16%" nowrap> <div align="right">Data da &Uacute;ltima Revalida&ccedil;&atilde;o:&nbsp;</div></td>
								<td>&nbsp;<strong> <%out.print(caf.getStringDataUltimaRevalidacaoFormatada());%><strong>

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
<!-- FIM DADOS DO CAF -->

<!-- ATIVIDADES DO CAF -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<%--<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>--%>
	</tr>
	<tr>
		<td width="10">&nbsp;</td>
		<td> 
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td align="left" nowrap>
						<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
							<tr>
								<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
								<td width="91%" align="center">Atividades</td>
								<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
						  </tr>
						</table>
					</td>
				</tr>
			</table>
			<table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
				</tr>
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
				</tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>

<%
	List listaComum = pessoa.getAtividades();
	PessoaAtividade pessoaAtividade;
%>

<table width="99%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>				  
					<td>
						<table width="100%" border="0" cellspacing="0" cellpadding="2" align="center">
						<% if( listaComum != null && !listaComum.isEmpty() ){
							for (ListIterator iter = listaComum.listIterator(); iter.hasNext();) {
								Object obj = iter.next();
								if (obj instanceof PessoaAtividade){
									pessoaAtividade = (PessoaAtividade) obj;
						%>
						
						<!-- PESSOA SOMENTE COM ATIVIDADE -->
							<tr>
								<td width="550px" colspan="3" class="bgAtividadePai" nowrap><div align="left">&nbsp;<b><%=pessoaAtividade.getAtividade().getAtividade().getNomeCompleto()%></b></div></td>
							</tr>							
							<tr>
								<td width="550px" colspan="3" class="bgAtividade" nowrap><div align="left">&nbsp;<b><%=pessoaAtividade.getAtividade().getNomeCompleto()%></b></div></td>
							</tr>
							<tr><td >&nbsp;</td></tr>
							<tr><td >&nbsp;</td></tr>
						<!-- /PESSOA SOMENTE COM ATIVIDADE -->

						<%}}}else{%>	
							<tr>
								<td align="center" height="50" width="100%"> N&atilde;o existem registros associados. </td>
							</tr'>
						<%}%>

					</table>	
				</div>
			  </td>
			</tr>
		</table>
	</td>
</tr>
</table>		

<!-- FIM ATIVIDADES DO CAF -->
