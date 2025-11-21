<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*, org.apache.commons.lang.StringUtils" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<html>
<head>
	<title>Receber Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Caminho" facade="CaminhoUpdate" destiny="core/CloseWindow.jsp">

<!-- MENU -->
<table id="toolbar" cellspacing="0">
<tr>
	<td>
	<table cellspacing="0">
	<tr>
		<td>
		  <xfweb:xfaces name="menu.submit">
		  	<xfweb:attribute name="name" value="btnSave"/>
			<xfweb:attribute name="caption" value="Salvar"/>
			<xfweb:attribute name="description" value="Aceitar/Recusar Processo"/>			
			<xfweb:attribute name="icon"  value="icon_save.svg"/>
		  </xfweb:xfaces>
		</td>
		<td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnCancel"/>
			<xfweb:attribute name="caption" value="Cancelar"/>
			<xfweb:attribute name="description" value="Cancelar e Fechar"/>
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
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="1%" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="98%" align="center" style="padding-left: 3px; padding-right: 3px;" nowrap="nowrap"> Aceitação </td>
                    <td width="1%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
          </td>
        </tr>
      </table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td background=".${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>
        </tr>
      </table></td>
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
					<td colspan="2">Este processo foi encaminhado por <strong>${caminho.caminhoAnterior.tecnico.nome}</strong> - <strong>${caminho.caminhoAnterior.centroInformacao.nome}</strong>, aceita recebê-lo?</td>
				</tr>
				<tr> 
					<td width="16%" nowrap="nowrap" height="25"> <div align="right">Processo:&nbsp;</div></td>
					<td class="bold">&nbsp;${processo.numero}</td>
				</tr> 
				<tr> 
					<td width="16%" nowrap="nowrap" height="25"> <div align="right">Tipo Processo:&nbsp;</div></td>
					<td class="bold">&nbsp;${processo.tipoProcesso.nome}</td>
				</tr> 
				<tr> 
					<td width="16%" nowrap="nowrap" height="25"><div align="right">Situação:&nbsp;</div></td>
					<td class="bold">&nbsp;${processo.statusProcesso}</td>
				</tr> 
				<tr> 
					<td width="16%" nowrap="nowrap" height="25"> <div align="right">Resposta:&nbsp;</div></td>
					<td>&nbsp; 
						<xfweb:field name="statusEncaminhamento" load="no" type="select-one"> 
							<xfweb:attribute name="validationmsg" value="Informe a resposta."/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="size" value="70"/>
							<xfweb:attribute name="optiontitle" value="Informe SIM ou NÃO" />
							<xfweb:attributes-options>
								<xfweb:option value="<%=String.valueOf(Caminho.StatusEncaminhamento.ACEITO.ordinal())%>" text="SIM"/>	
								<xfweb:option value="<%=String.valueOf(Caminho.StatusEncaminhamento.RECUSADO.ordinal())%>" text="NÃO"/>	
							</xfweb:attributes-options>
						</xfweb:field>
					</td>
				</tr>
				<tr> 
					<td width="16%" nowrap="nowrap" valign="top" style="padding-top: 3px;"><div align="right">Justificativa:&nbsp;</div></td>
					<td>&nbsp; 
						<xfweb:field name="parecerRecusa" load="no" type="text"> 
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="validationmsg" value="Informe a justificativa"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="maxlength" value="80"/>
							<xfweb:attribute name="size" value="70"/>
						</xfweb:field>
					</td>
				</tr>
				</table>
				</td>
				</tr>	
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
	</table>
	</div>
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
