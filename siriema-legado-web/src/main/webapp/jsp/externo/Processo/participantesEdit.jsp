<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/externo/Processo/js/Participantes.js" charset="utf-8"></script>

<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
	 		<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                      <td colspan="3">
                        <!-- CABEÇALHO LISTAGEM -->
                            	<xfweb:xfaces name="section.header">
									<xfweb:attribute name="title" value="Partícipes do Processo" />
								</xfweb:xfaces>
                        <!-- / CABEÇALHO LISTAGEM -->
                      </td>
                    </tr>
                    <tr> 
                      <td colspan="3">
                            	<ul>
								<c:forEach items="${participes}" var="participe">
									<c:if test="${participe.papel.pkPapel != papelRequerente.pkPapel}">
										<li>${participe.pessoa.nomeCompleto} - ${participe.papel.nome}</li>	
									</c:if>
								</c:forEach>
								</ul>
						</td>
					</tr>	
				</table>
						</td>
					</tr>	
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>