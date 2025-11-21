<style>
	.bgAtividade{
			background:#4580ac;
			border-left:0pt #7e93a6 solid;
			border-right:0pt #7e93a6 solid;
			border-bottom:1pt #7e93a6 solid;
			border-top:1pt #7e93a6 solid;
			color:#f6f7f8
	}
	.bgPotencial{
			BACKGROUND-COLOR: #c2d3e0;
			border-bottom:1pt #7e93a6 solid;
	}
	.bgValorDevido{
			border-bottom:1pt #c1d1de solid;
			border-top:1pt #c1d1de solid;
	}
</style>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">


				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Data de Registro:&nbsp;</div></td>
				  <td>&nbsp;<strong> <%if (cte != null && cte.getDataRegistro() != null) {
					out.print(cte.getStringDataRegistroFormatada());
					}%></strong>
				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Data de Validade:&nbsp;</div></td>
				  <td>&nbsp;<strong> <%if (cte != null && cte.getDataValidade() != null) {
										out.print(cte.getStringDataValidadeFormatada());
									  }%>
							</strong>				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Data da &Uacute;ltima Revalida&ccedil;&atilde;o:&nbsp;</div></td>
				  <td>&nbsp;<strong> <%if (cte != null && cte.getDataUltimaRevalidacao() != null) {
										out.print(cte.getStringDataUltimaRevalidacaoFormatada());
									 }%>
							</strong>
				 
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

<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
	<td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr>
	<td width="10">&nbsp;</td>
	<td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
		  <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
			<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
			  <tr  >
				<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td>
				<td width="91%" align="center" >Atividades</td>
				<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
			  </tr>
			</table>            </td>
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
	  </table></td>
	<td width="10">&nbsp;</td>
  </tr>
</table>



<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						<!-- REGISTROS -->
						<table class="List" border="0" width="100%" cellspacing="0" cellpadding="2">
							<xfweb:method-result method="items">
								<tr>
									<td  class="bgAtividade"><div align="left">&nbsp;<b><xfweb:objectAttribute name="atividadePotencialmentePoluidora.nomeCompleto"/></b></div></td>
								</tr>
								<tr>
									<td class="bgPotencial" nowrap><nobr>Potencial Poluidor:&nbsp;<strong><xfweb:objectAttribute name="atividadePotencialmentePoluidora.potencialPoluidor.nome" /></strong></nobr></td>
								</tr>
								<tr height="10"></tr>
							</xfweb:method-result>
						</table>  
						<!-- / REGISTROS -->

						<!-- SEM REGISTRO -->
						<table border=0 cellpadding=0 cellspacing=0 width=100%>
							<xfweb:method-no-result method="items"> 
								<tr>
									<td align="center" height="50" width="100%">
									N&atilde;o existem itens cadastrados.
									</td>
								</tr>
							</xfweb:method-no-result>
						</table>
						<!-- / SEM REGISTRO -->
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
