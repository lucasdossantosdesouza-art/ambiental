<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
		<tr>
			<td>
			<table width="100%" border="0" cellspacing="0" cellpadding="0" id="toolbar">
			  <tbody> 
			  <tr> 
			    <td> 
			      <table cellspacing=0>
			        <tbody> 
			        <tr onselectstart="return false"> 
			        <td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
			        <td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnRefreshDocumentoProcesso"/>
			            <xfweb:attribute name="caption" value="Atualizar"/>
						<xfweb:attribute name="description" value="Atualizar Página"/>			
						<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
						<xfweb:attribute name="icon"  value="icon_update.svg"/>
					  </xfweb:xfaces>
					</td>
			        </tr>
			        </tbody>
			      </table>
			    </td>
			  </tr>
			  </tbody>
			</table>
			<!-- / MENU SUB MÓDULO -->	
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td>
						<!-- CABEÇALHO LISTAGEM -->
						<table id="ListHeader" border="0" cellspacing="0" cellpadding="0" width="100%">
						  <tr> 
							<td width="55%" align="center" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="participantes"/>				
									<xfweb:attribute name="caption" value="Nome/Razão Social"/>					
								</xfweb:xfaces>
							</td>
							<td width="15%" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="participantes"/>				
									<xfweb:attribute name="caption" value="CPF/CNPJ"/>
								</xfweb:xfaces>
							</td>
							<td width="20%" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="participantes"/>				
									<xfweb:attribute name="caption" value="Papel"/>
								</xfweb:xfaces>
							</td>
							<td width="10%" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="participantes"/>				
									<xfweb:attribute name="caption" value="Detalhes"/>
								</xfweb:xfaces>
							</td>
						  </tr>
						</table>
						<!-- / CABEÇALHO LISTAGEM --> 
						<!-- REGISTROS -->
						<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
							<xfweb:method-result method="participantes" variableName="participante">
								<tr onclick="selectLine(this,'participantes')" id="LN-<xfweb:objectAttribute name="pkPessoaProcesso"/>" class="line" height="20" >										
									<td width="55%" nowrap align="left"><strong><xfweb:objectAttribute name="pessoa.nomePessoa"/></strong></td> 	
									<td width="15%" nowrap align="center"><strong><xfweb:objectAttribute name="pessoa.numeroIdentificacao" /></strong></td>
									<td width="20%" nowrap align="left"><strong><xfweb:objectAttribute name="papel.nome" /></strong></td>
									<c_rt:choose>
										<c_rt:when test="${participante.pessoa.tipo == 1}">
											<td width="10%" align="center" title="Visualizar" onClick="javascript:xFWeb.openWindow(800,600,'${pageContext.request.contextPath}/main/pessoajuridica/simpleDetail.xhtml?id=${participante.pessoa.pkPessoa}',0,window,1);void(0)" id="btnVisualizarImagem" nowrap><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_search.gif" align="middle"></td>
										</c_rt:when>
										<c_rt:otherwise>
											<td width="10%" align="center" title="Visualizar" onClick="javascript:xFWeb.openWindow(800,600,'${pageContext.request.contextPath}/main/pessoafisica/simpleDetail.xhtml?id=${participante.pessoa.pkPessoa}',0,window,1);void(0)" id="btnVisualizarImagem" nowrap><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_search.gif" align="middle"></td>
										</c_rt:otherwise>
									</c_rt:choose>
								</tr>
								<tr>
                                       <td height="1" width="100%" colspan="5" class="separatorLine"></td>
                                   </tr>
                                   <!-- /c_rtaa: if>  -->
							</xfweb:method-result>
						</table>  
						<!-- / REGISTROS -->
						<!-- SEM REGISTRO -->
						<table border="0" cellpadding="0" cellspacing="0" width="100%">
							<xfweb:method-no-result method="participantes"> 
								<tr>
									<td align="center" height="50" width="100%">
									N&atilde;o existem itens cadastrados.
									</td>
								</tr>
							</xfweb:method-no-result>
						</table>
						<!-- / SEM REGISTRO -->
						<!-- RODAPÉ -->
							<xfweb:method-pagination method="participantes" caption="registro(s)"/>
						<!-- / RODAPÉ -->
					</td>
				</tr>	
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
			</table>
			</td>
		</tr>	
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
	</table>