<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="10">
				<tr>
					<td>
						<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
							<tr height="30px">
								<td><strong>Ao digitalizar os documentos do processo, sugere-se utilizar a Resolução
									de 300 dpi e cores Preto & Branco para documentos que não são mapas. Verifique o
									formato permitido para cada arquivo passando o mouse sobre o ícone ao lado do nome
									do Documento.</strong></td>
							</tr>
							<tr>
								<td height="1" width="100%" bgcolor="#C7C5C6"></td>
							</tr>
							<tr>
								<td height="10" width="100%"></td>
							</tr>
						</table>
						<!-- REGISTROS -->
						<table id="trRegistros" class="tabshadow" border="0" width="100%" cellspacing="0" cellpadding="2">
						
							<c:if test="${not empty documentos}">
								<c:forEach var="entry" items="${documentos}">
								
							<tr height="50px">
									<td min-width="3%" max-width="10%">


										<c:choose>
											<c:when test="${not empty entry.value.documento.documentoTipoArquivos}">
												<c:set var="containsTipoArquivoPDF" value="false" />
												<c:set var="containsTipoArquivoImagem" value="false" />
												<c:set var="containsTipoArquivoEXCEL" value="false" />

												<c:forEach var="item" items="${entry.value.documento.documentoTipoArquivos}">
													<c:if test="${item.tipoArquivo.nome eq 'PDF'}">
														<c:set var="containsTipoArquivoPDF" value="true" />
													</c:if>
													<c:if test="${item.tipoArquivo.nome eq 'IMAGEM'}">
														<c:set var="containsTipoArquivoImagem" value="true" />
													</c:if>
													<c:if test="${item.tipoArquivo.nome eq 'EXCEL'}">
														<c:set var="containsTipoArquivoEXCEL" value="true" />
													</c:if>
												</c:forEach>

												<c:if test="${containsTipoArquivoPDF}">
													<img src="${pageContext.request.contextPath}/jsp/core/imgs/TreeIcons/pdf.png" title="Aceita somente arquivos em formato PDF"/>
												</c:if>
												<c:if test="${containsTipoArquivoImagem}">
													<img src="${pageContext.request.contextPath}/jsp/core/imgs/TreeIcons/jpg.png" title="Aceita somente arquivos em formato JPG ou JPEG"/>
												</c:if>
												<c:if test="${containsTipoArquivoEXCEL}">
													<img src="${pageContext.request.contextPath}/jsp/core/imgs/TreeIcons/excel.png" title="Aceita somente arquivos em formato XLS"/>
												</c:if>
											</c:when>
											<c:otherwise>
												<img src="${pageContext.request.contextPath}/jsp/core/imgs/TreeIcons/new.gif" />
											</c:otherwise>
										</c:choose>
								</td>

								<td width="42%">
									<c:if test="${empty entry.value.pessoaGRF}">
										<strong>${entry.value.documento.nome} - ${entry.value.documento.descricao}</strong>
									</c:if>
									<c:if test="${not empty entry.value.pessoaGRF}">
										<strong>${entry.value.pessoaGRF.nomeCompleto} - ${entry.value.documento.nome} - ${entry.value.documento.descricao}</strong>
									</c:if>
								</td>
								<td width="50%" align="right" style="padding: 6px;">
									<table cellspacing="0" cellpadding="6" border="0">
									
										<c:if test="${empty entry.value.arquivo}">
										<tr id="toupload_${entry.value.keyDocumentoParticipante}" style="display: block;">
										</c:if>
										<c:if test="${not empty entry.value.arquivo}">
										<tr id="toupload_${entry.value.keyDocumentoParticipante}" style="display: none;">
										</c:if>

											<td>
												<xfweb:field name="arquivo" type="file" load="no">
													<xfweb:attribute name="validationmsg" value="Informe o documento digitalizado" />
													<xfweb:attribute name="mask" value="TEXT" />
													<xfweb:attribute name="required" value="no" />
													<xfweb:attribute name="id" value="documento_${entry.value.keyDocumentoParticipante}" />
													<xfweb:attribute name="maxlength" value="100" />
													<xfweb:attribute name="size" value="50" />
													<xfweb:attribute name="class" value="formulario_input" />
													<xfweb:attribute name="showbuttons" value="no" />
												</xfweb:field>
												<input type="button" value="Enviar"
													class="formulario_input"
													onclick="return ajaxFileUpload(this);"
													id="${entry.value.keyDocumentoParticipante}"
													name="${entry.value.keyDocumentoParticipante}" />

												<c:set var="docObrigatorio" value="${entry.value.docObrigatorio || not empty entry.value.pessoaGRF}" />
												<c:if test="${docObrigatorio}">
													<img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio.">
												</c:if>
											</td>
										</tr>

										<c:if test="${empty entry.value.arquivo}">
										<tr id="uploaded_${entry.value.keyDocumentoParticipante}" style="display: none; padding: 0px;">
										</c:if>
										<c:if test="${not empty entry.value.arquivo}">
										<tr id="uploaded_${entry.value.keyDocumentoParticipante}" style="display: block; padding: 0px;">
										</c:if>
										
											<td valign="bottom">
												<a id="view_${entry.value.keyDocumentoParticipante}" title="Visualizar" onclick="openWindowValid('${entry.value.arquivo}');" style="display:block;cursor:pointer;">
													<img alt="visualizar"
														src="${pageContext.request.contextPath }/jsp/core/theme/Default/Icons/icon_localizar.gif"
														border="0" /></a>
											</td>
											<td valign="bottom">
												<a id="remove_${entry.value.keyDocumentoParticipante}" title="Remover" onclick="removeFile('${entry.value.keyDocumentoParticipante}');" style="display:block;cursor:pointer;">
													<img alt="remover"
														src="${pageContext.request.contextPath }/jsp/core/theme/Default/Icons/cross.png"
														border="0" /></a>

											</td>
											<td valign="bottom">
												<c:set var="docObrigatorio" value="${entry.value.docObrigatorio  || not empty entry.value.pessoaGRF}" />
												<c:if test="${docObrigatorio}">
													<img align="absMiddle" src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/icon_required.gif" alt="Preenchimento Obrigat&oacute;rio.">
												</c:if>
											</td>

										</tr>
									</table>
								</td>
							</tr>
							<tr>
								<td height="1" width="100%" colspan="3" bgcolor="#FFFFFF"></td>
							</tr>
							
								</c:forEach>
							</c:if>
						</table>
						<!-- / REGISTROS -->
						<!-- SEM REGISTRO -->
						<c:if test="${empty documentos}">
						<table border="0" cellpadding="0" cellspacing="0" width="100%">
							<xfweb:method-no-result method="docs">
							<tr>
								<td align="center" height="50" width="100%">N&atilde;o 	existem itens cadastrados.</td>
							</tr>
							</xfweb:method-no-result>
						</table>
						</c:if>
						<!-- / SEM REGISTRO -->
					</td>
				</tr>
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td background="${pageContext.request.contextPath}/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>
				</tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>