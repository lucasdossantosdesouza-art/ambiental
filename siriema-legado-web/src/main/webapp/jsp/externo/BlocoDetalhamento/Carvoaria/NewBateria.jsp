<html>
<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<xfweb:template>
<head>
	<title>Novo Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
	<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="BateriaForno" facade="FacadeAdicionaBateriaForno" destiny="externo/BlocoDetalhamento/Carvoaria/Close.jsp">
<!-- MENU -->
<table id="toolbar" cellspacing="0">
	<tr>
		<td> 
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
					  	<xfweb:attribute name="id" value="save"/>
						<xfweb:attribute name="caption" value="Salvar"/>
						<xfweb:attribute name="description" value="Salvar a bateria de fornos"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
					  </xfweb:xfaces>
		  			</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->

<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> 
	<xfweb:xfaces name="section.header">
		<xfweb:attribute name="title" value="Bateria de Fornos" />
	</xfweb:xfaces>
</td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	


<script language="javascript" src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/js/carvoaria.jsp?ModId=${ModId}"></script>

<!-- DIV TAB -->	
<div id="tabDados_1" class="tabDataDiv" style="display: block;">
   	<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
  	  <td width="10">&nbsp;</td>
		<td>
		  <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
			 <tr>
			  <td> 
				<table style="background:#eeeeee;border-left:0pt gray solid;border-right:0pt gray solid;border-bottom:0pt gray solid;" width="100%" border="0" cellspacing="0" cellpadding="2" align="center">
				<tr>
					<td width="16%" nowrap>
					<div align="right">Nome da Bateria&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="nome"
						type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe um nome para identificar unicamente sua bateria dentro da sua carvoaria." />
						<xfweb:attribute name="mask" value="TEXT" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="4" />
						<xfweb:attribute name="size" value="5" />
						<xfweb:attribute name="value" value="${nome}" />
					</xfweb:field></td>
				</tr>
				

				<c:set var="random" value="<%=Math.random() %>" ></c:set>
				<tr>
					<td width="16%" nowrap>
					<div align="right">Área da Bateria (ha)&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="areaBateria"
						type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a área da Bateria de Fornos (ha)" />
						<xfweb:attribute name="mask" value="FOURDECIMAL" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="80" />
						<xfweb:attribute name="size" value="10" />
						<xfweb:attribute name="value" value="${areaBateria}" />
					</xfweb:field></td>
				</tr>
				
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Distância Mínima de Coleção Hídrica (km)&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="distanciaColecaoHidrica"
						type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a distância mínima aproximada de Coleção Hídrica (km). (Distância mínima permitida de 200 m)." />
						<xfweb:attribute name="mask" value="FOURDECIMAL" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="80" />
						<xfweb:attribute name="size" value="10" />
						<xfweb:attribute name="value" value="${distanciaColecaoHidrica}" />
					</xfweb:field></td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Distância Mínima de Rodovias (km)&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="distanciaRodovia"
						type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a distância mínima aproximada de Rodovias (km). (Distância mínima permitida de 500 m)." />
						<xfweb:attribute name="mask" value="FOURDECIMAL" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="80" />
						<xfweb:attribute name="size" value="10" />
						<xfweb:attribute name="value" value="${distanciaRodovia}" />
					</xfweb:field></td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Dist.Mínima Per.Urbano ou Concentr.Hab.(km)&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="distanciaPerimetroUrbano"
						type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a distância mínima aproximada de Perímetro Urbano ou Concentração Habitacional (km). (Distância mínima permitida de 3 km)." />
						<xfweb:attribute name="mask" value="FOURDECIMAL" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="80" />
						<xfweb:attribute name="size" value="10" />
						<xfweb:attribute name="value" value="${distanciaPerimetroUrbano}" />
					</xfweb:field></td>
				</tr>

				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Destinação do Carvão&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="destinoCarvao"
						type="select-one" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a destinação do carvão." />
						<xfweb:attribute name="mask" value="SELECTED" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="80" />
						<xfweb:attribute name="size" value="70" />
						<xfweb:attribute name="onchange"
							value="showOutros(this,'trOutrosDestino');" />
						<xfweb:attribute name="value" value="${destinoCarvao}" />
						<xfweb:attributes-options>
							<xfweb:option
								value="<%=String.valueOf(BateriaForno.DestinoCarvao.COMERCIO.ordinal()) %>"
								text="<%=BateriaForno.DestinoCarvao.COMERCIO.getNome() %>" />
							<xfweb:option
								value="<%=String.valueOf(BateriaForno.DestinoCarvao.INDUSTRIA.ordinal()) %>"
								text="<%=BateriaForno.DestinoCarvao.INDUSTRIA.getNome() %>" />
							<xfweb:option
								value="<%=String.valueOf(BateriaForno.DestinoCarvao.OUTRO.ordinal()) %>"
								text="<%=BateriaForno.DestinoCarvao.OUTRO.getNome() %>" />
						</xfweb:attributes-options>
					</xfweb:field></td>
				</tr>
				
				<tr id='trOutrosDestino' style="display: none">
					<td width="16%" nowrap>
					<div align="right">Outros&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="outrosDestino" type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe o destino alternativo do carvão." />
						<xfweb:attribute name="mask" value="TEXT" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attribute name="maxlength" value="80" />
						<xfweb:attribute name="size" value="10" />
						<xfweb:attribute name="value" value="${outrosDestino}" />
					</xfweb:field></td>
				</tr>
				
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Qtde de Mão de Obra no Adm.&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="maoObraAdm" type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a quantidade de mão de obra empregada no setor adminsitrativo." />
						<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="size" value="10" />
						<xfweb:attribute name="value" value="${maoObraAdm}" />
					</xfweb:field></td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Qtde de Mão de Obra na Prod.&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="maoObraProducao"
						type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a quantidade de mão de obra empregada no setor produtivo." />
						<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="size" value="10" />
						<xfweb:attribute name="value" value="${maoObraProducao}" />
					</xfweb:field></td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Qtde de Mão de Obra em Outros Locais&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="maoObraOutro" type="text" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a quantidade de mão de obra empregada nos demais setores." />
						<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="size" value="10" />
						<xfweb:attribute name="value" value="${maoObraOutro}" />
					</xfweb:field></td>
				</tr>
				
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Localização dos Fornos&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="localizacaoForno"
						type="select-one" load="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a localização dos fornos." />
						<xfweb:attribute name="mask" value="SELECTED" />
						<xfweb:attribute name="required" value="yes" />
						<xfweb:attribute name="maxlength" value="80" />
						<xfweb:attribute name="size" value="70" />
						<xfweb:attribute name="value" value="${localizacaoForno}" />
						<xfweb:attributes-options>
							<xfweb:option
								value="<%=String.valueOf(BateriaForno.LocalizacaoForno.PROPRIA.ordinal()) %>"
								text="<%=BateriaForno.LocalizacaoForno.PROPRIA.getNome() %>" />
							<xfweb:option
								value="<%=String.valueOf(BateriaForno.LocalizacaoForno.TERCEIRO.ordinal()) %>"
								text="<%=BateriaForno.LocalizacaoForno.TERCEIRO.getNome() %>" />
						</xfweb:attributes-options>
					</xfweb:field></td>
				</tr>

				<tr>
					<td colspan="6">
					<xfweb:xfaces name="section.header">
						<xfweb:attribute name="title" value="Tipos de Forno" />
					</xfweb:xfaces>
					</td>
				
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Tipo de Forno&nbsp;</div>
					</td>
					<td width="10%">&nbsp; <xfweb:field
						name="CarvoariaTipoForno_tipoForno" type="select-one" active="no">
						<xfweb:attribute name="validationmsg" value="Informe o tipo de forno." />
						<xfweb:attribute name="mask" value="SELECTED" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attributes-model value="pkTipoForno" text="nome"
							method="TipoForno.findAll" />
					</xfweb:field></td>
					<td width="10%" nowrap>
					<div align="right">Qtde. de Fornos&nbsp;</div>
					</td>
					<td width="10%">&nbsp; <xfweb:field
						name="CarvoariaTipoForno_qtdeForno" type="text" active="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a quantidade de fornos." />
						<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="id" value="CarvoariaTipoForno_qtdeForno" />
						<xfweb:attribute name="size" value="10" />
					</xfweb:field></td>
				
				
				</tr>
				<tr>
					<td width="16%" nowrap>
					<div align="right">Área do Forno(m2)&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="CarvoariaTipoForno_areaFornos"
						type="text" active="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a área ocupada pelo forno (m2)." />
						<xfweb:attribute name="mask" value="REAL" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attribute name="id" value="CarvoariaTipoForno_areaFornos" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="size" value="10" />
					</xfweb:field></td>
					<td width="16%" nowrap>
					<div align="right">Produção por Forno(mdc)&nbsp;</div>
					</td>
					<td width="10%">&nbsp; <xfweb:field
						name="CarvoariaTipoForno_producaoForno" type="text" active="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a produção dos fornos (mdc)." />
						<xfweb:attribute name="mask" value="REAL" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="id" value="CarvoariaTipoForno_producaoForno" />
						<xfweb:attribute name="size" value="10" />
					</xfweb:field></td>
				</tr>
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Qtde. de Fornadas(mês)&nbsp;</div>
					</td>
					<td>&nbsp; <xfweb:field name="CarvoariaTipoForno_qtdeFornada"
						type="text" active="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a quantidade de fornadas por mês." />
						<xfweb:attribute name="mask" value="REAL" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attribute name="id" value="CarvoariaTipoForno_qtdeFornada" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="size" value="10" />
					</xfweb:field></td>
					<td width="16%" nowrap>
					<div align="right">Capacidade de Produção(mdc/mês)&nbsp;</div>
					</td>
					<td width="10%">&nbsp; <xfweb:field
						name="CarvoariaTipoForno_capacidadeMes" type="text" active="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a capacidade de produção dos fornos por mês (mdc)." />
						<xfweb:attribute name="mask" value="REAL" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attribute name="id" value="CarvoariaTipoForno_capacidadeMes" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="size" value="10" />
					</xfweb:field></td>
				</tr>
				
				
				<tr>
				
					<td width="10%" nowrap>
					<div align="right">Capacidade de Produção(mdc/ano)&nbsp;</div>
					</td>
					<td width="10%">&nbsp; <xfweb:field
						name="CarvoariaTipoForno_capacidadeAno" type="text" active="no">
						<xfweb:attribute name="validationmsg"
							value="Informe a capacidade de produção dos fornos por ano (mdc)." />
						<xfweb:attribute name="mask" value="REAL" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attribute name="id" value="CarvoariaTipoForno_capacidadeAno" />
						<xfweb:attribute name="maxlength" value="10" />
						<xfweb:attribute name="size" value="10" />
					</xfweb:field></td>
				
				</tr>
				<tr>
					<td>&nbsp;</td>
					<td>&nbsp;
					<div align="center">
					<table width="50%" border="0">
						<tr>
							<td width="20%"><xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnSaveTipoForno" />
								<xfweb:attribute name="caption" value="Adicionar Tipo de Forno" />
								<xfweb:attribute name="description" value="Adicionar Tipo de Forno" />
								<xfweb:attribute name="icon"  value="icon_save.svg" />
								<xfweb:attribute name="action" value="adicionaTipoForno()" />
								
							</xfweb:xfaces></td>
						</tr>
					</table>
					</div>
					</td>
				</tr>
				<tr>
					<td colspan="6">
				
				<iframe width="100%" id="iframeTipoForno" frameborder="0" scrolling="no"
					src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/TipoForno.jsp?random=${random}"></iframe>
				
					</td>
				
				</tr>
				
				<tr>
					<td colspan="6">
					<xfweb:xfaces name="section.header">
						<xfweb:attribute name="title" value="Fontes de Materia Prima " />
					</xfweb:xfaces>
					</td>
				
				</tr>
				
				
				<tr>
					<td width="16%" nowrap>
					<div align="right">Fonte de Matéria Prima&nbsp;</div>
					</td>
					<td width="10%">&nbsp; <xfweb:field
						name="CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria" type="select-one" active="no">
						<xfweb:attribute name="validationmsg" value="Informe a fonte de materia prima." />
						<xfweb:attribute name="mask" value="SELECTED" />
						<xfweb:attribute name="required" value="no" />
						<xfweb:attribute name="id" value="CarvoariaFonteMateriaPrimaCarvoaria_fonteMateriaPrimaCarvoaria" />
						<xfweb:attributes-model value="pkFonteMateriaPrimaCarvoaria" text="nome"
							method="FonteMateriaPrimaCarvoaria.findAll" />
					</xfweb:field></td>
				</tr>
				<tr>
					<td>&nbsp;</td>
					<td>&nbsp;
					<div align="center">
					<table width="50%" border="0">
						<tr>
							<td width="20%"><xfweb:xfaces name="menu.button">
								<xfweb:attribute name="name" value="btnSaveFonteMateriaPrima" />
								<xfweb:attribute name="caption" value="Adicionar uma Fonte de Materia Prima" />
								<xfweb:attribute name="description" value="Adicionar uma Fonte de Materia Prima" />
								<xfweb:attribute name="icon"  value="icon_save.svg" />
								<xfweb:attribute name="action" value="adicionaFonteMateriaPrima()" />
							</xfweb:xfaces></td>
						</tr>
					</table>
					</div>
					</td>
				</tr>
				<tr>
					<td colspan="6">
				
				<iframe width="100%" id="iframeFonteMateriaPrima" frameborder="0" scrolling="no"
					src="${pageContext.request.contextPath}/jsp/externo/BlocoDetalhamento/Carvoaria/FonteMateriaPrimaCarvoaria.jsp?random=${random}"></iframe>
				
					</td>
				
				</tr>

				<tr>
					<td colspan="6">
					<table class="tabshadow" width="100%" border="0" cellspacing="0"
						cellpadding="0" align="center">
						<tr>
							<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
								height="4"></td>--%>
						</tr>
					</table>
					</td>
				</tr>
				</table>
				</td>
				</tr>
	</table>
	</td>
	<td width="10">&nbsp;</td>
	</tr>
<!-- / TABs -->
	</table>
</xfweb:form>
</body>
</xfweb:template>
</html>