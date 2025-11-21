<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>

<xfweb:template>
<head>
<title>Restituir Boleto</title>
<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Boleto" facade="FacadeInsertRestituirBoleto" destiny="core/CloseWindow.jsp">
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
			<xfweb:attribute name="description" value="Salvar e Fechar"/>			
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
	<td> 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr> 
			<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
			<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
			<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
				<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
				<td width="91%" align="center"> Restituir Boleto </td>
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
<c:if test="${modelForm.pessoa.tipoIdentificacao == 0 }">				
				<tr>
					<td width="20%" height="20" nowrap><div align="right">Contribuinte:</div></td>
					<td class="bold">&nbsp; ${modelForm.pessoa.cpf} - ${modelForm.pessoa.nome}</td>
				</tr>
</c:if>				
<c:if test="${modelForm.pessoa.tipoIdentificacao == 2 }">				
				<tr>
					<td width="20%" height="20" nowrap><div align="right">Contribuinte:</div></td>
					<td class="bold">&nbsp; ${modelForm.pessoa.cnpj} - ${modelForm.pessoa.razaoSocial}</td>
				</tr>
</c:if>				
				<tr>
					<td width="20%" height="20" nowrap><div align="right">N&uacute;mero Processo:</div></td>
					<td class="bold">&nbsp; ${modelForm.numeroProcesso}</td>
				</tr>
				<tr> 
					<td width="20%" height="20" nowrap> <div align="right">Data Vencimento</div></td>
					<td class="bold">&nbsp; <fmt:formatDate value="${modelForm.dataVencimento}" pattern="dd/MM/yyyy" /></td>
				</tr>
				<tr> 
					<td width="20%" height="20" nowrap> <div align="right">Valor (Uferms):</div></td>
					<td class="bold">&nbsp; <fmt:formatNumber value="${modelForm.valorUferms}" minFractionDigits="2" maxFractionDigits="2" /></td>
				</tr>
				<tr> 
					<td width="20%" height="20" nowrap> <div align="right">Valor (R$):</div></td>
					<td class="bold">&nbsp; <fmt:formatNumber value="${modelForm.valorReal}" minFractionDigits="2" maxFractionDigits="2" /></td>
				</tr>
				<tr> 
					<td width="20%" height="20" nowrap> <div align="right">Tipo Arrecada&ccedil;&atilde;o:</div></td>
					<td class="bold">&nbsp; ${modelForm.tipoArrecadacaoBoleto.nome}</td>
				</tr>
				<tr> 
					<td width="20%" height="20" nowrap> <div align="right">Observa&ccedil;&atilde;o boleto:</div></td>
					<td class="bold">&nbsp; ${modelForm.observacao}</td>
				</tr>
				<tr> 
					<td width="20%" height="20" nowrap> <div align="right">Valor (R$):</div></td>
					<td>&nbsp; 
					<xfweb:field name="valorMovimento" type="text" load="no"> 
						<xfweb:attribute name="mask" value="REAL"/>                          
						<xfweb:attribute name="optiontitle" value=""/>                          
						<xfweb:attribute name="validationmsg" value="Informe o valor (R$) a restituir."/>
						<xfweb:attribute name="required" value="yes"/>
					</xfweb:field> 
					</td>
				</tr>
				<tr> 
					<td width="20%" height="20" nowrap valign="top" style="padding-top: 4px;"> <div align="right">Observa&ccedil;&atilde;o:</div></td>
					<td>&nbsp; 
					<xfweb:field name="observacaoMovimento" type="textarea" load="no"> 
						<xfweb:attribute name="optiontitle" value=""/>                          
						<xfweb:attribute name="validationmsg" value="Informe a observação com no máximo 8000 caracteres."/>
						<xfweb:attribute name="rows" value="3"/>
						<xfweb:attribute name="required" value="yes"/>
						<xfweb:attribute name="style" value="width: 90%"/>
						<xfweb:attribute name="size" value="8000"/>
					</xfweb:field> 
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
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
