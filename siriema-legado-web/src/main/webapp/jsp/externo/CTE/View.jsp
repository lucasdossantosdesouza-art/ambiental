<!-- DADOS DO CTE -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td width="10">&nbsp;</td>
		<td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
							<tr></tr>
							<tr></tr>
							<tr></tr>
							<tr>
								<td width="16%" nowrap><div align="right">Data de Registro:&nbsp;</div></td>
								<td>&nbsp;
									<strong>
									<%out.print(cte.getStringDataRegistroFormatada());%>
									<strong>
								</td>
							</tr>
							<tr></tr>
							<tr></tr>
							<tr></tr>
							<tr>
								<td width="16%" nowrap><div align="right">Data de Validade:&nbsp;</div></td>
								<td>&nbsp;
									<strong>
									<%out.print(cte.getStringDataValidadeFormatada());%>
									<strong>
								</td>
							</tr>
							<tr></tr>
							<tr></tr>
							<tr></tr>
							<tr>
								<td width="16%" nowrap><div align="right">Data da &Uacute;ltima Revalida&ccedil;&atilde;o:&nbsp;</div></td>
								<td>&nbsp;
									<strong>
									<%out.print(cte.getStringDataUltimaRevalidacaoFormatada());%>
									<strong>
								</td>
							</tr>
						</table></td>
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
<!-- /DADOS DO CTE -->


<!-- SITUAÇÃO DO CTE -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
	</tr>
	<tr>
		<td width="10">&nbsp;</td>
		<td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="160" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
							<tr  >
								<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td>
								<td width="91%" align="center" >Regularidade</td>
								<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
							</tr>
						</table></td>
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
		<td><table style="background:#eeeeee" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
							<tr>
								<td width="16%" nowrap><div align="right">Situa&ccedil;&atilde;o:&nbsp;</div></td>
								<td style="color:<%=cte.getColorStatus()%>">&nbsp;
									<strong>
										<% out.print(cte.getNomeStatus());%>
									</strong> 
								</td> 
							</tr>
						</table></td>
				</tr>
			</table>
		</td>
	</tr>
	<tr>
		<td width="10">&nbsp;</td>
		<td><table class="tabbox" style="padding-left:12px;padding-right:12px;padding-bottom:12px;" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td><!-- CABEÇALHO LISTAGEM -->
						<table class="List" id=toolbar border=0 cellspacing=0 cellpadding=0>
							<tr>
								<td nowrap align="center">Lista de Pend&ecirc;ncias</td>
							</tr>
						</table>
						<!-- / CABEÇALHO LISTAGEM -->
						
						<!-- REGISTROS -->
						<%
							List<Pendencia> listaPendencias = (List<Pendencia>)  request.getSession(true).getAttribute("listaPendencias");
							if(listaPendencias != null && !listaPendencias.isEmpty()){
						%>
						
						<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
								<%
								for (Iterator iter = listaPendencias.iterator(); iter.hasNext();) {
									Pendencia pendencia = (Pendencia) iter.next();
								%>
									<tr class="line" height="20">
										<td width="100%" nowrap>
											<%=cte.getImageStatus()%>&nbsp;
											<%=pendencia.getDescricao()%>
										</td>
									</tr>
									<tr>
										<td height="1" colspan="1" width="100%" class="separatorLine"></td>
									</tr>
								<%}%>
						</table>
						<%} else{%>
						<!-- / REGISTROS -->

						<!-- SEM REGISTRO -->
							<TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
								<TR>
									<TD align="center" height="30" width="100%" style="background:#FFFFFF"> N&atilde;o existem pend&ecirc;ncias. </TD>
								</TR>
								<tr>
									<td height="1" colspan="1" width="100%" class="separatorLine"></td>
								</tr>
							</table>
						<%}%>
						<!-- / SEM REGISTRO -->
						</div>
					</td>
				</tr>
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
				</tr>
			</table></td>
			<td width="10">&nbsp;</td>
			</td>
	</tr>
</table>
<!-- /SITUAÇÃO DO CTE -->


<!-- ATIVIDADES POTENCIALMENTE POLUIDORAS -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
	</tr>
	<tr>
		<td width="10">&nbsp;</td>
		<td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="300" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
							<tr  >
								<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td>
								<td width="91%" align="center" >Atividade(s) Potencialmente Poluidora(s)</td>
								<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
							</tr>
						</table></td>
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
		<td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td><!-- CABEÇALHO LISTAGEM -->
						<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
							<tr>
								<td width="88%" nowrap>
									<xfweb:xfaces name="grid.header">
										<xfweb:attribute name="search" value="items"/>
										<xfweb:attribute name="caption" value="Atividade"/>
									</xfweb:xfaces>
								</td>
								<td width="12%" nowrap>
									<xfweb:xfaces name="grid.header">
										<xfweb:attribute name="search" value="items"/>
										<xfweb:attribute name="caption" value="Potencial Poluidor"/>
									</xfweb:xfaces>
								</td>
							</tr>
						</table>
						<!-- / CABEÇALHO LISTAGEM -->
						<!-- REGISTROS -->
						<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
							<xfweb:method-result method="items">
								<tr class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkCteAtividadePotencialmentePoluidora"/>
								">
									<td width="88%" nowrap>
										<xfweb:objectAttribute name="atividadePotencialmentePoluidora.nomeCompleto"/>
										
									</td>
									<td width="12%" nowrap><nobr>
										<xfweb:objectAttribute name="atividadePotencialmentePoluidora.potencialPoluidor.nome"/>
										</nobr>
									</td>
								</tr>
								<tr>
									<td height="1" colspan="2" width="100%" class="separatorLine"></td>
								</tr>
							</xfweb:method-result>
						</table>
						<!-- / REGISTROS -->
						<!-- SEM REGISTRO -->
						<xfweb:method-no-result method="items">
							<TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
								<TR>
									<TD align="center" height="30" width="100%" style="background:#FFFFFF"> N&atilde;o existem itens cadastrados. </TD>
								</TR>
								<tr>
									<td height="1" colspan="1" width="100%" class="separatorLine"></td>
								</tr>
							</table>
						</xfweb:method-no-result>
						<!-- / SEM REGISTRO -->
						</div>
					</td>
				</tr>
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
				</tr>
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td height="4"></td>
				</tr>
			</table></td>
			<td width="10">&nbsp;</td>
	</tr>
</table>
<!-- /ATIVIDADES POTENCIALMENTE POLUIDORAS -->