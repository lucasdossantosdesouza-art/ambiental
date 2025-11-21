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
					  	<xfweb:attribute name="name" value="btnViewImovel"/>
						<xfweb:attribute name="caption" value="Detalhes"/>
						<xfweb:attribute name="description" value="Visualizar Detalhes do Imóvel"/>
						<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(800, 600, '${pageContext.request.contextPath}/main/imovel/simpleDetail.xhtml?id='+xFWebSearch.getRecordId('imoveis'),'imoveis',1,'',1);"/>
						<xfweb:attribute name="icon"  value="icon_search.svg"/>
					  </xfweb:xfaces>
					</td>
					<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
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
							<td width="80%" align="center" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="imoveis"/>				
									<xfweb:attribute name="caption" value="Nome"/>					
								</xfweb:xfaces>
							</td>
							<td width="20%" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="imoveis"/>				
									<xfweb:attribute name="caption" value="Área Total Aferida"/>
								</xfweb:xfaces>
							</td>
						  </tr>
						</table>
						<!-- / CABEÇALHO LISTAGEM --> 
						<!-- REGISTROS -->
						
						
						<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
							<xfweb:method-result method="imoveis" variableName="imovel">
								<tr ondblclick="xFWeb.openWindow(800,600,'${pageContext.request.contextPath}/main/imovel/simpleDetail.xhtml?id='+xFWebSearch.getRecordId('imoveis'),'imoveis')" onclick="selectLine(this,'imoveis')" id="LN-<xfweb:objectAttribute name="imovel.pkImovel"/>" class="line" height="20" >										
									<td width="80%" nowrap align="left"><strong><xfweb:objectAttribute name="imovel.nome"/></strong></td> 	
									<td width="20%" nowrap align="center"><strong><fmt:formatNumber value="${imovel.imovel.areaTotal }" maxFractionDigits="4" minFractionDigits="4" /></strong></td>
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
							<xfweb:method-no-result method="imoveis"> 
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