<!-- / MENU SUB MÓDULO -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>				  
				<td><!-- CABEÇALHO LISTAGEM -->
					<table id=ListHeader  border=0 cellspacing=0 cellpadding=0>
						<tr>
							<td width="40%" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="items"/>
									<xfweb:attribute name="caption" value="Nome"/>
								</xfweb:xfaces>
							</td>
							<td width="20%" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="items"/>
									<xfweb:attribute name="caption" value="Porte"/>
								</xfweb:xfaces>
							</td>
							<td width="20%" nowrap>							
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="items"/>
									<xfweb:attribute name="caption" value="Unidade"/>
								</xfweb:xfaces>
							</td>
							<td width="20%" nowrap>							
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="items"/>
									<xfweb:attribute name="caption" value="Tipo Origem"/>
								</xfweb:xfaces>
							</td>
						</tr>
					</table>
					<!-- / CABEÇALHO LISTAGEM -->
					<% while (iProdutosConsumidos.hasNext()){
						ImovelAtividadeProduto imovelAtividadeProduto = (ImovelAtividadeProduto)iProdutosConsumidos.next();
					%>			
						<div style="overflow-x:auto;overflow-y:auto"> 
						<table border="0" width="100%" cellspacing="0" cellpadding="0">
							<tr class="line" height="20">
								<td width="40%" nowrap>&nbsp;<%=imovelAtividadeProduto.getAtividadeProdutoConsumido().getProduto().getNome()%></td>
								<td width="20%" align="center" nowrap>&nbsp;<%=imovelAtividadeProduto.getVolumePorte()%></td>
								<td width="20%" align="center" nowrap>&nbsp;<%=imovelAtividadeProduto.getProdutoUnidade().getUnidade().getNome()%></td>
								<td width="20%" align="center">&nbsp;<%=imovelAtividadeProduto.getTipoOrigem().getNome()%></td>
							</tr>
							<tr>
								<td colspan="4" height="1" width="100%" class="separatorLine"></td>
							</tr>
						</table>
						</div>

					<%}%>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>		