<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<xfweb:template>

<xfweb:methodObject name="impactoAmbiental" method="ImpactoAmbiental.findByPrimaryKey">
	<xfweb:filter name="pkImpactoAmbiental" value="${param.OId}" type="INTEGER" />
</xfweb:methodObject>

<head>
<title>Visualizar Impacto Ambiental</title>
<style>
body {
	margin: 0;
	border: 0; 
	cursor: default;
}
</style> 
<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<!-- MENU -->
<table id=toolbar cellspacing="0">
<tr>
    <td>
    <table cellspacing="0">
    <tr>
        <td>
        <xfweb:xfaces name="menu.button">
        <xfweb:attribute name="name" value="btnClose"/>
        <xfweb:attribute name="caption" value="Fechar"/>
        <xfweb:attribute name="description" value="Fechar"/>			
        <xfweb:attribute name="action" value="window.close()"/>			
        <xfweb:attribute name="icon"  value="icon_close.svg"/>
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
    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr> 
		<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
		<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
		<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
			<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
			<td width="91%" align="center"> Componente A - Localização </td>
			<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
		</tr>
		</table>
		<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
		<tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
			<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
            <td width="91%" align="center"> Componente B - Fatores Amb. </td>
            <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
		</tr>
		</table>		
        <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData" style="display: <c_rt:if test="${impactoAmbiental.tipoEmpreendimento == 1}">none</c_rt:if>">
        <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3"> 
            <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
            <td width="91%" align="center"> Componente C - Sociocultural </td>
            <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
        </tr>
        </table>       
        <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
        <tr onClick="xFWeb.Tab(this,'tabDados',4)" id="tabAba_4"> 
            <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
            <td width="91%" align="center"> Componente D - Nat. Impactos </td>
            <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
        </tr>
        </table>            
		</td>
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
    </table>
    </td>
	<td width="10">&nbsp;</td>
</tr>
</table>
<!-- / TABs -->	
<!-- DIV TAB -->
<div id="tabDados_1" class="tabDataDiv">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
<tr> 
	<td width="10">&nbsp;</td>
	<td>
	<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
	<tr>
		<td> 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
		<tr>
			<td class="spc5" height="20" align="right">Usu&aacute;rio Cadastro:&nbsp;</td>
			<td class="bold" bgcolor="#FFFFFF">&nbsp; ${impactoAmbiental.pessoa.nome}</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		<tr>
			<td class="spc5" height="20" align="right">Requerente:&nbsp;</td>
			<td class="bold" bgcolor="#FFFFFF">&nbsp;
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.requerente != null}">
					<c_rt:choose>
						<c_rt:when test="${impactoAmbiental.requerente.tipo == 0}"> <!-- Pessoa Física -->
							${impactoAmbiental.requerente.nome}
						</c_rt:when>
						<c_rt:when test="${impactoAmbiental.requerente.tipo == 1}"> <!-- Pessoa Jurídica -->
							${impactoAmbiental.requerente.razaoSocial}
						</c_rt:when>
						<c_rt:when test="${impactoAmbiental.requerente.tipo == 2}"> <!-- Técnico -->
							${impactoAmbiental.requerente.nome}
						</c_rt:when>
						<c_rt:otherwise>
							Tipo de requerente n&atilde;o informado!
						</c_rt:otherwise>
					</c_rt:choose>
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.nomeRequerente != ''}">
					${impactoAmbiental.nomeRequerente} - ${impactoAmbiental.idRequerente}
				</c_rt:when>
				<c_rt:otherwise>
					Requerente n&atilde;o informado!
				</c_rt:otherwise>
			</c_rt:choose>
			</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		<tr>
			<td class="spc5" height="20" align="right">Data Cadastro:&nbsp;</td>
			<td class="bold" bgcolor="#FFFFFF">&nbsp; <fmt:formatDate value="${impactoAmbiental.dataCadastro}" pattern="dd/MM/yyyy hh:mm"/></td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		<tr> 
			<td width="8%" nowrap="nowrap" height="20" align="right">Tipo Empreendimento:&nbsp;</td>                     
			<td width="92%" class="bold" bgcolor="#FFFFFF">&nbsp; 
				<c_rt:choose>
					<c_rt:when test="${impactoAmbiental.tipoEmpreendimento == 0}">
						Empreendimentos do Setor P&uacute;blico
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.tipoEmpreendimento == 1}">
						Atividade de supress&atilde;o vegetal
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.tipoEmpreendimento == 2}">
						Outros
					</c_rt:when>
				</c_rt:choose>
			</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		<tr> 
			<td nowrap height="20" align="right">Valor Investimento:&nbsp;</td>
			<td class="bold" bgColor="#FFFFFF">&nbsp; R$ <fmt:formatNumber maxFractionDigits="2" minFractionDigits="2" value="${impactoAmbiental.valorInvestimento}"></fmt:formatNumber></td>
		</tr>
		<tr>
		  <td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		<tr> 
		  <td nowrap height="20" align="right">N&uacute;mero Processo:&nbsp;</td>
		  <td class="bold" bgColor="#FFFFFF">&nbsp; ${impactoAmbiental.numeroProcesso}</td>
		</tr>
		<tr>
			<td colspan="2" height="20"></td>
		</tr>
		<tr>
			<td colspan="2">A1- proximidade com Ucs de prote&ccedil;&atilde;o integral e RPPN</td>
		</tr>
		<tr>
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp;
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoA1 == 0.1}">
					&lt;= 4km
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA1 == 0.07}">
					&gt; 4km e &lt;= 6km
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA1 == 0.05}">
					&gt; 6km e &lt;= 8km
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA1 == 0.02}">
					&gt; 8km e &lt;= 10km
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA1 == 0}">
					&gt;10km
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		<tr> 
			<td colspan="2">A2 - interior de UC do grupo de uso sustent&aacute;vel</td>
		</tr>
		<tr>
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoA2 == 0.1}">
					Situada dentro de UC
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA2 == 0.0}">
					N&atilde;o situada dentro de UC
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		<tr> 
			<td colspan="2">A3 - corredores de biodiversidade * definidos no ZEE-MS</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoA3 == 0.0}">
					N&atilde;o inserido em corredor
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA3 == 0.1}">
					Parcialmente inserido em corredor
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA3 == 0.2}">
					Totalmente inserido em corredor
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		<tr> 
			<td colspan="2">A4 - bacias hidrogr&aacute;ficas</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoA4 == 0.05}">
					Apor&eacute; ou Nabileque
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA4 == 0.1}">
					Apa, Amamba&iacute;, Santana, Quit&eacute;ria, Iguatemi, Negro ou Correntes
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA4 == 0.15}">
					Sucuri&ucirc; ou Verde
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA4 == 0.2}">
					Ivinhema, Pardo, Miranda ou Taquari
				</c_rt:when>
			</c_rt:choose>
		</td>
		</tr>
		<tr> 
			<td colspan="2">A5 - &Aacute;reas priorit&aacute;rias federais</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoA5 == 0.0}">
					N&aacute;o h&aacute; ocorr&ecirc;ncia ou h&aacute; sobreposi&ccedil;&atilde;o da APF com UC
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA5 == 0.1}">
					Prioridade alta
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA5 == 0.15}">
					Prioridade muito alta
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoA5 == 0.2}">
					Insuficientemente conhecida ou prioridade extremamente alta
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		<tr>
			<td colspan="2" height="40"> * Considera-se uma faixa de 10 km de largura, sendo 5 km de cada lado dos eixos propostos.<br></td>
		</tr>
		</table>
		</td>
	</tr>	
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
		<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
	</tr>
	</table>
	</td>
	<td width="10">&nbsp;</td>
</tr>
</table>
</div>
<div id="tabDados_2" class="tabDataDiv">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
<tr> 
	<td width="10">&nbsp;</td>
	<td>
	<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
	<tr>
		<td> 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
		<tr>
			<td colspan="2">B1 - Fragmenta&ccedil;&aacute;o de habitats (RA + RC)</td>
		</tr>
		<tr> 
			<td colspan="2">RA - Redução de &aacute;rea por supress&atilde;o vegetal<br>(%) RA = (área suprimida ÷ &aacute;rea total do remanescente) x 100</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoB1_1 == 0.0}">
					N&atilde;o se aplica
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB1_1 == 0.01}">
					&lt; 10%
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB1_1 == 0.03}">
					10-15%
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB1_1 == 0.03}">
					&gt; 15%
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		<tr> 
			<td colspan="2">RC - Redu&ccedil;&atilde;o de conectividade</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20"> 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoB1_2 == 0.0}">
					N&atilde;o se aplica ou o bloco remanescente ser&acute; &uacute;nico e o fluxo permanecer&aacute; cont&iacute;nuo
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB1_2 == 0.03}">
					A fragmenta&ccedil;&atilde;o formar&aacute; grandes blocos e a conex&atilde;o ser&aacute; parcial entre os fragmentos
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB1_2 == 0.04}">
					A fragmenta&ccedil;&atilde;o formar&aacute; v&aacute;rios blocos pequenos e isolados com conex&atilde;o parcial entre os fragmentos
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB1_2 == 0.05}">
					A fragmenta&ccedil;&atilde;o formar&aacute; dois ou mais blocos, mas colocar&aacute; em risco a integridade dos remanescentes (a exemplo de estradas de rodagem e ferrovias)
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		<tr> 
			<td colspan="2">B2 - Flora</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoB2 == 0.0}">
					N&atilde;o h&aacute; ocorr&ecirc;ncia
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB2 == 0.1}">
					H&aacute; ocorr&ecirc;ncia
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		<tr> 
			<td colspan="2">B3 - Fauna</td>
		</tr>
		
				<c_rt:if test="${impactoAmbiental.questaoB3_1 == 0.02}">
				<tr>  
					<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">
						H&aacute; ocorr&ecirc;ncia, tr&acirc;nsito ou reprodu&ccedil;&atilde;o de esp&eacute;cies da fauna end&ecirc;mica, rara, vulner&aacute;vel ou amea&ccedil;ada de extin&ccedil;&atilde;o?
					</td>
				</tr>
				<tr>
					<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
				</tr>
				</c_rt:if>
				<c_rt:if test="${impactoAmbiental.questaoB3_2 == 0.03}">
				<tr>  
					<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">
						Haver&aacute; interrup&ccedil;&atilde;o da circula&ccedil;&atilde;o da fauna nativa terrestre?
					</td>
				</tr>
				<tr>
					<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
				</tr>
				</c_rt:if>
				<c_rt:if test="${impactoAmbiental.questaoB3_3 == 0.03}">
				<tr>  
					<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">
						Haver&aacute; preju&iacute;zo ou interrup&ccedil;&atilde;o da migra&ccedil;&atilde;o e ou reprodu&ccedil;&atilde;o da ictiofauna?
					</td>
				</tr>
				<tr>
					<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
				</tr>
				</c_rt:if>
				<c_rt:if test="${impactoAmbiental.questaoB3_4 == 0.05}">
				<tr>  
					<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">
						Haver&aacute; introdu&ccedil;&atilde;o de esp&eacute;cies al&oacute;ctones?
					</td>
				</tr>
				<tr>
					<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
				</tr>
				</c_rt:if>
				<c_rt:if test="${impactoAmbiental.questaoB3_5 == 0.05}">
				<tr>  
					<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">
						A instala&ccedil;&atilde;o do empreendimento facilitar&acute; a dispers&atilde;o de esp&eacute;cies al&oacute;ctones?
					</td>
				</tr>
				<tr>
					<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
				</tr>
				</c_rt:if>
				<c_rt:if test="${impactoAmbiental.questaoB3_6 == 0.01}">
				<tr>  
					<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">
						A instala&ccedil;&atilde;o do empreendimento causar&aacute; altera&ccedil;&atilde;o na din&acirc;mica de vetores?
					</td>
				</tr>
				<tr>
					<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
				</tr>
				</c_rt:if>
<c_rt:if test="${impactoAmbiental.tipoEmpreendimento != 1}">
		<tr> 
			<td colspan="2">B4 - Solo e Subsolo</td>
		</tr>
		<c_rt:if test="${impactoAmbiental.questaoB4_1 == 0.02}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Interven&ccedil;&otilde;es nos solos poder&atilde;o gerar consequencias negativas irrevers&iacute;veis &agrave; permeabilidade do solo e sua macro e micro drenagem?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB4_2 == 0.02}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">As interven&ccedil;&otilde;es nos solos poder&atilde;o potencializar a erodibilidade e carreamento de sedimentos que possam provocar assoreamentos nos cursos d'&aacute;gua?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB4_3 == 0.02}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">O empreendimento &eacute; incompat&iacute;vel com os usos do solo no entorno, tais como recrea&ccedil;&atilde;o, agricultuta, florestas?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB4_4 == 0.02}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Haver&aacute; deposi&ccedil;&atilde;o de produtos que possam gerar contamina&ccedil;&atilde;o dos solos?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB4_5 == 0.02}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Haver&aacute; perda da camada superficial do solo, com preju&iacute;zo ao banco de sementes e fauna associada?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<tr>
			<td colspan="2">B5 - Recursos H&iacute;dricos (B51 + B52 + B53)</td>
		</tr>
		<tr> 
			<td colspan="2">B51 - Altera&ccedil;&atilde;o do sistema hidrol&oacute;gico, ecossistema aqu&aacute;tico e associado</td>
		</tr>
		<c_rt:if test="${impactoAmbiental.questaoB5_1_1 == 0.008}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">O empreendimento causar&aacute; a diminui&ccedil;&atilde;o da vaz&atilde;o ou do volume de &aacute;gua dos corpos de &aacute;gua?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_1_2 == 0.009}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Poder&aacute; afetar irreversivelmente o padr&atilde;o de drenagem da &aacute;rea?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_1_3 == 0.009}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">O empreendimento causar&aacute; altera&ccedil;&otilde;es nos padr&otilde;es de qualidade da &aacute;gua?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_1_4 == 0.009}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Poder&aacute; ocorrer o rebaixamento do len&ccedil;ol fre&aacute;tico, com preju&iacute;zo &agrave; recarga do aqu&iacute;fero?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_1_5 == 0.005}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Haver&aacute; altera&ccedil;&atilde;o no curso original do corpo h&iacute;drico superficial?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_1_6 == 0.005}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Poder&aacute; resultar em altera&ccedil;&otilde;es no leito e margens dos cursos d'&aacute;gua?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_1_7 == 0.005}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Haver&aacute; preju&iacute;zo à din&acirc;mica da popula&ccedil;&atilde;o de ictiofauna e demais comunidades de organismos do meio aqu&aacute;tico?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<tr> 
			<td colspan="2">B52 - Usos da &aacute;gua</td>
		</tr>
		<c_rt:if test="${impactoAmbiental.questaoB5_2_1 == 0.001}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Dom&eacute;stico</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_2_2 == 0.006}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Industrial</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_2_3 == 0.005}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Irriga&ccedil;&atilde;o</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_2_4 == 0.009}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Recep&ccedil;&atilde;o e dilui&ccedil;&atilde;o de efluente l&iacute;quido</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_2_5 == 0.002}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Gera&ccedil;&atilde;o de energia</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB5_2_6 == 0.002}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">Navega&ccedil;&atilde;o</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<tr> 
			<td colspan="2">B53 - Efici&ecirc;ncia de gera&ccedil;&atilde;o de energia el&eacute;trica (para empreendimentos Hidrel&eacute;tricos) Rela&ccedil;&atilde;o AI/P - &aacute;rea inundada (ha) dividida pela pot&ecirc;ncia </td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoB5_3 == 0.005}">
					AI/P &lt;= 1,0
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB5_3 == 0.01}">
					1,0 &lt; AI/P &lt;= 20,0
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB5_3 == 0.015}">
					20,0 &lt; AI/P &lt;= 40,0
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB5_3 == 0.02}">
					40,0 &lt; AI/P &lt;= 60,0
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB5_3 == 0.025}">
					&gt;= 60,0
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		<tr> 
			<td colspan="2">B6 - Recursos Atmosf&eacute;ricos (AR)  (B61 + B62 + B63)</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:if test="${impactoAmbiental.questaoB6_1 == 0.025}">
				B61 - Emiss&atilde;o de material particulado
			</c_rt:if>
			<c_rt:if test="${impactoAmbiental.questaoB6_1 == ''}">
				N&atilde;o selecionado
			</c_rt:if>
			</td>
		</tr>
		<tr> 
			<td colspan="2">B62 - Emiss&atilde;o de gases</td>
		</tr>
		<c_rt:if test="${impactoAmbiental.questaoB6_2_1 == 0.01}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">NOx</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB6_2_2 == 0.01}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">SOx</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB6_2_3 == 0.01}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">CH4</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB6_2_4 == 0.01}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">CO</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB6_2_5 == 0.01}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">CO2</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB6_2_6 == 0.01}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">COV</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<tr> 
			<td colspan="2">B63 - Demais vari&aacute;veis</td>
		</tr>
		<c_rt:if test="${impactoAmbiental.questaoB6_3_1 == 0.05}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">A dire&ccedil;&atilde;o predominante dos ventos &eacute; em relação a cidade ou aglomerados populacionais?</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
		<c_rt:if test="${impactoAmbiental.questaoB6_3_2 == 0.03}">
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" style="padding-top: 2px; padding-bottom: 2px; padding-left: 5px;" height="20">H&aacute; algum fator climm&aacute;tico que possa influenciar a dispers&atilde;o de poluentes? (inversão t&eacute;rmica, velocidade do vento, calmaria, classe de estabilidade atmosf&eacute;rica)</td>
		</tr>
		<tr>
			<td colspan="2" bgcolor="#EEEEEE" height="1"></td>
		</tr>
		</c_rt:if>
</c_rt:if>		
		<tr> 
			<td colspan="2">B7 - Paisagem</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
			<c_rt:choose>
				<c_rt:when test="${impactoAmbiental.questaoB7 == 0.1}">
					Pouco comprometida
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB7 == 0.05}">
					Medianamente comprometida
				</c_rt:when>
				<c_rt:when test="${impactoAmbiental.questaoB7 == 0.0}">
					Muito comprometida
				</c_rt:when>
			</c_rt:choose>
			</td>
		</tr>
		</table>
		</td>
	</tr>	
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
		<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
	</tr>
	</table>
	</td>
	<td width="10">&nbsp;</td>
</tr>
</table>
</div>
<div id="tabDados_3" class="tabDataDiv">
<c_rt:if test="${impactoAmbiental.tipoEmpreendimento != 1}">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
		<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
		<tr>
			<td> 
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
			<tr> 
				<td colspan="2">C1- Remanejamento ou assentamento</td>
			</tr>
			<tr>  
				<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
				<c_rt:if test="${impactoAmbiental.questaoC1 == 0.1}">
					Haver&aacute; remanejamento e/ou assentamento da comunidade em fun&ccedil;&atilde;o da instala&ccedil;&atilde;o do empreendimento?
				</c_rt:if>
				<c_rt:if test="${impactoAmbiental.questaoC1 == ''}">
					N&atilde;o selecionado
				</c_rt:if>
				</td>
			</tr>
			<tr>
				<td colspan="2">C2- Patrim&ocirc;nio Cultural</td>
			</tr>
			<tr> 
				<td colspan="2">Bens imateriais</td>
			</tr>
			<tr>  
				<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
				<c_rt:choose>
					<c_rt:when test="${impactoAmbiental.questaoC2_1 == 0.06}">
						Perda total
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_1 == 0.04}">
						Redu&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_1 == 0.02}">
						Altera&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_1 == 0.0}">
						N&atilde;o se aplica
					</c_rt:when>
				</c_rt:choose>
				</td>
			</tr>
			<tr> 
				<td colspan="2">Patrim&ocirc;nio hist&oacute;rico e art&iacute;stico</td>
			</tr>
			<tr>  
				<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
				<c_rt:choose>
					<c_rt:when test="${impactoAmbiental.questaoC2_2 == 0.06}">
						Perda total
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_2 == 0.04}">
						Redu&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_2 == 0.02}">
						Altera&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_2 == 0.0}">
						N&atilde;o se aplica
					</c_rt:when>
				</c_rt:choose>
				</td>
			</tr>
			<tr> 
				<td colspan="2">Patrim&ocirc;nio espeleol&oacute;gico</td>
			</tr>
			<tr>  
				<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
				<c_rt:choose>
					<c_rt:when test="${impactoAmbiental.questaoC2_3 == 0.06}">
						Perda total
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_3 == 0.04}">
						Redu&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_3 == 0.02}">
						Altera&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_3 == 0.0}">
						N&atilde;o se aplica
					</c_rt:when>
				</c_rt:choose>
				</td>
			</tr>
			<tr> 
				<td colspan="2">Mat&eacute;ria-Prima</td>
			</tr>
			<tr>  
				<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
				<c_rt:choose>
					<c_rt:when test="${impactoAmbiental.questaoC2_4 == 0.06}">
						Perda total
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_4 == 0.04}">
						Redu&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_4 == 0.02}">
						Altera&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_4 == 0.0}">
						N&atilde;o se aplica
					</c_rt:when>
				</c_rt:choose>
				</td>
			</tr>
			<tr> 
				<td colspan="2">Acessibilidade ao patrim&ocirc;nio cultural</td>
			</tr>
			<tr>  
				<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
				<c_rt:choose>
					<c_rt:when test="${impactoAmbiental.questaoC2_5 == 0.06}">
						Perda total
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_5 == 0.04}">
						Redu&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_5 == 0.02}">
						Altera&ccedil;&atilde;o
					</c_rt:when>
					<c_rt:when test="${impactoAmbiental.questaoC2_5 == 0.0}">
						N&atilde;o se aplica
					</c_rt:when>
				</c_rt:choose>
				</td>
			</tr>
			</table>
			</td>
		</tr>	
		</table>
		<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
		</tr>
		</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
	</table>&nbsp;
</c_rt:if>
</div>
<div id="tabDados_4" class="tabDataDiv">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
<tr> 
	<td width="10">&nbsp;</td>
	<td>
	<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
	<tr>
		<td> 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
		<tr> 
			<td colspan="2">D1 Ab - Abrang&ecirc;ncia territorial</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
            <c_rt:choose>
                <c_rt:when test="${impactoAmbiental.questaoD1_1 == 0.03}">
	                Impactos limitados &agrave; &aacute;rea de uma microbacia
                </c_rt:when>
                <c_rt:when test="${impactoAmbiental.questaoD1_1 == 0.06}">
    	            Impactos que ultrapassem a &aacute;rea de uma microbacia, mas limitados &agrave; &aacute;rea de uma bacia de 3ª ordem
                </c_rt:when>
                <c_rt:when test="${impactoAmbiental.questaoD1_1 == 0.1}">
        	        Impactos que ultrapassem a &aacute;rea de uma bacia de 3ª ordem
                </c_rt:when>
            </c_rt:choose>
            </td>
		</tr>
		<tr> 
			<td colspan="2">D2 T - Temporalidade (referente &agrave; resili&ecirc;ncia do ambiente)</td>
		</tr>
		<tr>  
			<td colspan="2" bgColor="#FFFFFF" class="bold" height="20">&nbsp; 
            <c_rt:choose>
                <c_rt:when test="${impactoAmbiental.questaoD1_2 == 0.03}">
	                Imediata: at&eacute; 5 anos ap&oacute;s a instala&ccedil;&atilde;o do empreendimento
                </c_rt:when>
                <c_rt:when test="${impactoAmbiental.questaoD1_2 == 0.05}">
    	            Curta: superior a 5 e at&eacute; 15 anos ap&oacute;s a instala&ccedil;&atilde;o do empreendimento
                </c_rt:when>
                <c_rt:when test="${impactoAmbiental.questaoD1_2 == 0.07}">
        	        M&eacute;dia: superior a 15 e at&eacute; 30 anos ap&oacute;s a instala&ccedil;&atilde;o do empreendimento
                </c_rt:when>
                <c_rt:when test="${impactoAmbiental.questaoD1_2 == 0.1}">
            	    Longa: superior a 30 anos ap&oacute;s a instala&ccedil;&atilde;o do empreendimento
                </c_rt:when>
            </c_rt:choose>
			</td>
		</tr>
		</table>
		</td>
	</tr>	
	</table>
    <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr>
    	<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
	</tr>
	</table>
	</td>
	<td width="10">&nbsp;</td>
</tr>
</table>
</div>	
<!-- / DIV TAB -->
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
