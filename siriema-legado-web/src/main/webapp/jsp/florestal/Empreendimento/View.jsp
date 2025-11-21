<xfweb:methodObject name="listPessoaEmpreendimento" method="PessoaEmpreendimento.findByEmpreendimento">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<c_rt:set var="totalPessoaEmpreendimento" target="" value="${fn:length(listPessoaEmpreendimento)}" />
<xfweb:methodObject name="empreendimento" method="Empreendimento.findByPrimaryKey">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<xfweb:methodObject name="listEmpreendimentoMunicipio" method="EmpreendimentoMunicipio.findByEmpreendimento">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<xfweb:methodObject name="listEmpreendimentoImovel" method="EmpreendimentoImovel.findByEmpreendimento">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<c_rt:set var="totalEmpreendimentoImovel" target="" value="${fn:length(listEmpreendimentoImovel)}" />
<xfweb:methodObject name="listEmpreendimentoBacia" method="EmpreendimentoBacia.findByEmpreendimento">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>


'<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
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
										<xfweb:attribute name="action" value="xFWeb.openWindow(800, 600, '${pageContext.request.contextPath}/main/empreendimento/simpleDetail.xhtml?id='+${empreendimento.pkEmpreendimento}, '1', window, '1');"/>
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
								<td width="10%" align="center" nowrap>
									<xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Número"/>
									</xfweb:xfaces>
								</td>
								<td width="30%" align="center" nowrap>
									<xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Nome"/>
									</xfweb:xfaces>
								</td>
								<td width="25%" align="center" nowrap>
									<xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Código - Nome do Tipo de Empreendimento"/>
									</xfweb:xfaces>
								</td>
								<td width="20%" align="center" nowrap>
									<xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Área Total do Empreendimento"/>
									</xfweb:xfaces>
								</td>
								<td width="20%" align="center" nowrap>
									<xfweb:xfaces name="grid.header">
										<xfweb:attribute name="caption" value="Situação"/>
									</xfweb:xfaces>
								</td>
							</tr>
						</table>
						<!-- / CABEÇALHO LISTAGEM -->
						<!-- REGISTROS -->


						<table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">

							<tr ondblclick="xFWeb.openWindow(800,6000,'${pageContext.request.contextPath}/main/empreendimento/simpleDetail.xhtml?id=${empreendimento.pkEmpreendimento} ')" onclick="selectLine(this)" id="LN-<xfweb:objectAttribute name="empreendimento.pkEmpreendimento"/>" class="line" height="20" >
								<td width="5%" nowrap align="right"><strong>&nbsp;${empreendimento.pkEmpreendimento} </td>
								<td width="35%" nowrap align="center"><strong>&nbsp;${empreendimento.nome}</td>
								<td width="20%" nowrap align="center"><strong>&nbsp;${empreendimento.tipoEmpreendimento.item} - ${empreendimento.tipoEmpreendimento.nome}</td>
								<td width="20%" nowrap align="center"><strong>&nbsp;<fmt:formatNumber maxFractionDigits="4" minFractionDigits="2" value="${empreendimento.areaInformada}" /> </td>
								<td width="20%" nowrap align="center"><strong>&nbsp;${empreendimento.situacaoEmpreendimento.nome}</td>
							</tr>
							<tr>
								<td height="1" width="100%" colspan="5" class="separatorLine"></td>
							</tr>
							<!-- /c_rtaa: if>  -->
						</table>
						<!-- / REGISTROS -->
						<!-- SEM REGISTRO -->
						<table border="0" cellpadding="0" cellspacing="0" width="100%">
							<xfweb:method-no-result method="emp">
								<tr>
									<td align="center" height="50" width="100%">
										N&atilde;o existem itens cadastrados.
									</td>
								</tr>
							</xfweb:method-no-result>
						</table>
						<!-- / SEM REGISTRO -->
						<!-- RODAPÉ -->
						<xfweb:method-pagination method="emp" caption="registro(s)"/>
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




























<%--
<xfweb:methodObject name="listPessoaEmpreendimento" method="PessoaEmpreendimento.findByEmpreendimento">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<c_rt:set var="totalPessoaEmpreendimento" target="" value="${fn:length(listPessoaEmpreendimento)}" />
<xfweb:methodObject name="empreendimento" method="Empreendimento.findByPrimaryKey">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<xfweb:methodObject name="listEmpreendimentoMunicipio" method="EmpreendimentoMunicipio.findByEmpreendimento">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<xfweb:methodObject name="listEmpreendimentoImovel" method="EmpreendimentoImovel.findByEmpreendimento">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<c_rt:set var="totalEmpreendimentoImovel" target="" value="${fn:length(listEmpreendimentoImovel)}" />
<xfweb:methodObject name="listEmpreendimentoBacia" method="EmpreendimentoBacia.findByEmpreendimento">
	<xfweb:filter name="pkEmpreendimento" value="${processo.empreendimento.pkEmpreendimento}" type="INTEGER" />
</xfweb:methodObject>
<c_rt:set var="totalEmpreendimentoBacia" target="" value="${fn:length(listEmpreendimentoBacia)}" />

<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDadosEmpreendimento',1)" id="tabAbaEmpreendimento_1"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Dados Gerais </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
            <table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDadosEmpreendimento',2)" id="tabAbaEmpreendimento_2"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Georreferenciamento </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
			<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDadosEmpreendimento',3)" id="tabAbaEmpreendimento_3"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> 
                <td width="91%" align="center"> Bacias/UPGs </td> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> 
              </tr> 
            </table>     
          </td>
        </tr>
      </table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="4"></td>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	
<!-- DIV TAB - DADOS GERAIS-->
<div id="tabDadosEmpreendimento_1" class="tabDataDiv">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td width="10">&nbsp;</td>
    <td>
	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left" class="tabbox-inner">
	<tr> 
		<td width="16%" height="20" nowrap> <div align="right">Número do Empreendimento:&nbsp;</div></td>
		<td class="bold">&nbsp;${empreendimento.pkEmpreendimento}</td> 
	</tr>
	<tr> 
		<td width="16%" height="20" nowrap> <div align="right">Nome do Empreendimento:&nbsp;</div></td>
		<td class="bold">&nbsp;${empreendimento.nome}</td>
	</tr>
	<tr> 
		<td height="20" nowrap> <div align="right">Valor do Investimento:&nbsp;</div></td>
		<td class="bold">&nbsp;<fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${empreendimento.investimento}" /></td> 
	</tr>
	<tr> 
		<td height="20" nowrap> <div align="right">Situa&ccedil;&atilde;o:&nbsp;</div></td>
		<td class="bold">&nbsp;${empreendimento.situacaoEmpreendimento.nome}</td> 
	</tr>
	<tr> 
		<td height="20" nowrap> <div align="right">Tipo:&nbsp;</div></td>
		<td class="bold">&nbsp;${empreendimento.tipoEmpreendimento.nome}</td> 
	</tr>
	<tr> 
		<td height="20" nowrap> <div align="right">&Aacute;rea Total do Empreendimento(ha):&nbsp;</div></td>
		<td class="bold">&nbsp;<fmt:formatNumber maxFractionDigits="4" minFractionDigits="2" value="${empreendimento.areaInformada}" /></td>
	</tr>
	<tr> 
		<td height="1" colspan="4" bgcolor="#CCCCCC"></td>
	</tr>
	<c_rt:if test="${fn:length(listEmpreendimentoMunicipio) > 0 }">
		<tr>
			<td  height="20" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Municípios:&nbsp;</div></td>
			<td width="80%" class="bold" colspan="3">
		<c_rt:forEach items="${listEmpreendimentoMunicipio}" var="empreendimentoMunicipio">
			${empreendimentoMunicipio.municipio.nome} - ${empreendimentoMunicipio.municipio.estado.nome}<br>
		</c_rt:forEach>
			</td> 
		</tr>
	</c_rt:if>		
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center" style="margin-bottom:10px;">
		<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
	</table>
	</td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
</div>
<!-- / DIV TAB - DADOS PESSOAIS-->
<!-- DIV TAB - CONTATOS E ENDEREÇO -->
<div id="tabDadosEmpreendimento_2" class="tabDataDiv">
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
  <tr> 
    <td width="10">&nbsp;</td>
    <td>
	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left" class="tabbox-inner">
	<tr> 
		<td height="20" nowrap width="16%"> <div align="right">Arquivo SHP:&nbsp;</div></td>
		<td class="bold">
			<c_rt:if test="${not empty empreendimento.shapeFileSHP}" > 
			<a href="${empreendimento.shapeFileSHP}">${empreendimento.shapeFileSHP}&nbsp;<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>&nbsp;
			</c_rt:if>
			<c_rt:if test="${empty empreendimento.shapeFileSHP}" >
				Não Informado.&nbsp;
			</c_rt:if> 
		</td> 
	</tr>
	<tr> 
		<td height="20" nowrap> <div align="right">Arquivo SHX:&nbsp;</div></td>
		<td class="bold">
			<c_rt:if test="${not empty empreendimento.shapeFileSHX}" > 
			<a href="${empreendimento.shapeFileSHX}">${empreendimento.shapeFileSHX}&nbsp;<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>&nbsp;</td> 
			</c_rt:if>
			<c_rt:if test="${empty empreendimento.shapeFileSHX}" >
				Não Informado.&nbsp;
			</c_rt:if> 
	</tr>
	<tr> 
		<td height="20" nowrap> <div align="right">Arquivo DBF:&nbsp;</div></td>
		<td class="bold">
			<c_rt:if test="${not empty empreendimento.shapeFileDBF}" > 
			<a href="${empreendimento.shapeFileDBF}">${empreendimento.shapeFileDBF}&nbsp;<img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>&nbsp;</td> 
			</c_rt:if>
			<c_rt:if test="${empty empreendimento.shapeFileDBF}" >
				Não Informado.&nbsp;
			</c_rt:if> 
	</tr>
	<tr> 
		<td height="20" nowrap> <div align="right">Proje&ccedil;&atilde;o:&nbsp;</div></td>
		<td class="bold">
		<c_rt:if test="${not empty empreendimento.projecao}" >
			&nbsp;${empreendimento.projecao.nome}
		</c_rt:if>
		<c_rt:if test="${empty empreendimento.projecao}" >Não informado.
		</c_rt:if>
		</td> 
	</tr>
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center" style="margin-bottom:10px;">
		<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
	</table>
	</td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
</div>
<!-- / DIV TAB - CONTATOS E ENDEREÇO-->

<!-- DIV TAB - BACIAS/UPGS-->
<div id="tabDadosEmpreendimento_3" class="tabDataDiv">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td width="10">&nbsp;</td>
    <td>
	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left" class="tabbox-inner">
<c_rt:if test="${totalEmpreendimentoBacia > 0 }">
	<c_rt:forEach items="${listEmpreendimentoBacia}" var="empreendimentoBacia" varStatus="status">
		<tr> 
			<td width="5%" height="20" nowrap> <div align="right">Bacia / UPG:&nbsp;</div></td>
			<td width="95%" class="bold">&nbsp;${empreendimentoBacia.bacia.nomeCompleto}</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#CCCCCC" height="1"></td>
		</tr>
	</c_rt:forEach>
</c_rt:if>
<c_rt:if test="${totalEmpreendimentoBacia == 0 }">
	<tr>
		<td colspan="4" align="center" height="50">N&atilde;o existem registros associados.</td>
	</tr>
</c_rt:if>
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center" style="margin-bottom:10px;">
		<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
	</table>
	</td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
</div>
<!-- / DIV TAB - BACIAS-->
<script language="JavaScript">
xFWeb.Tab('tabAbaEmpreendimento', 'tabDadosEmpreendimento', 1);
</script>
--%>
