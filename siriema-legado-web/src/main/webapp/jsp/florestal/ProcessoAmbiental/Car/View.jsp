<%
	Pessoa tecnico = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	request.setAttribute("urlCasoForTecnico", tecnico != null && tecnico.isTecnico() ? "":"ProcessoLicenciamento");
%>

<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
		<tr>
			<td>
			<table width="100%" border="0" cellspacing="0" cellpadding="0" id="toolbar">
			  <tbody>
			  <script language="javascript">

                  function visualizarProcessosVinculados(){
                      xFWeb.openWindow(850, 650, '${pageContext.request.contextPath}/gpla/empreendimentocar/processos_vinculados_car.xhtml?OId=${processo.pkProcesso}&CarId=${processo.empreendimento.car_id}','', 0, window, '1');
                  }

			  </script>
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
						<xfweb:attribute name="action" value="xFWeb.openWindowWithRecord(800, 600, '${pageContext.request.contextPath}/car/imovel/simpleDetail${urlCasoForTecnico}.xhtml?id='+xFWebSearch.getRecordId('empreendimentosCar'),'empreendimentosCar',1,'',1);"/>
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
					<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
					<td>
						<xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnProcessosVinculados"/>
							<xfweb:attribute name="caption" value="Processos Vinculados"/>
							<xfweb:attribute name="description" value="Visualizar Processos Vinculados"/>
							<xfweb:attribute name="action" value="visualizarProcessosVinculados()"/>
							<xfweb:attribute name="icon" value="icon_details.svg"/>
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
							<td width="20%" align="center" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="empreendimentosCar"/>
									<xfweb:attribute name="caption" value="Número do CAR"/>
								</xfweb:xfaces>
							</td>
					    	<td width="40%" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="empreendimentosCar"/>
									<xfweb:attribute name="caption" value="Nome do Imóvel"/>
							  	</xfweb:xfaces>
						  	</td>
							  </td><td width="20%" nowrap>
							  <xfweb:xfaces name="grid.header">
								  <xfweb:attribute name="search" value="empreendimentosCar"/>
								  <xfweb:attribute name="caption" value="Situação"/>
							  </xfweb:xfaces>
						  </td>
							<td width="20%" nowrap>
								<xfweb:xfaces name="grid.header">
									<xfweb:attribute name="search" value="empreendimentosCar"/>
									<xfweb:attribute name="caption" value="Área Total do CAR"/>
								</xfweb:xfaces>
						  </tr>
						</table>
						<!-- / CABEÇALHO LISTAGEM -->
						<!-- REGISTROS -->


						<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
							<xfweb:method-result method="empreendimentosCar" variableName="car">
                                <tr ondblclick="xFWeb.openWindow(800,600,'${pageContext.request.contextPath}/car/imovel/simpleDetail${urlCasoForTecnico}.xhtml?id='
										+xFWebSearch.getRecordId('empreendimentosCar'),'empreendimentosCar')" onclick="selectLine(this,'empreendimentosCar')"
										id="LN-<xfweb:objectAttribute name="idCar"/>" class="line" height="20">

									<td width="20%" nowrap align="left"><strong><xfweb:objectAttribute name="numero"/></strong></td>
									<td width="40%" nowrap align="left"><strong><xfweb:objectAttribute name="nomeImovel"/></strong></td>
									<td width="20%" nowrap align="center"><strong><xfweb:objectAttribute name="situacaoCar"/></strong></td>
									<td width="20%" nowrap align="center"><strong><fmt:formatNumber value="${car.areaTotal}" maxFractionDigits="4" minFractionDigits="4" /></strong></td>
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
							<xfweb:method-no-result method="empreendimentosCar">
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