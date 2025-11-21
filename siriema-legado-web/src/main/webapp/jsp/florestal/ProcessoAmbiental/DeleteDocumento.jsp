<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*, org.apache.commons.lang.StringUtils" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<xfweb:template>
<xfweb:security type="request" action="INSERT" notification="yes">
<html>
<head>
	<title>Justificativa de exclusão de documento</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="ProcessoDocumento" facade="FacadeDeleteProcessoDocumento" destiny="core/CloseWindow.jsp">

	<!-- MENU -->
	<table id=toolbar cellspacing="0">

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
			<td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
						<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
							<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1">
								<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
								<td width="91%" align="center"> Justificativa de exclusão de documento </td>
								<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
							</tr>
						</table>

					</td>
				</tr>
			</table>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
<!-- DIV TAB -->
<div id="tabDados_1" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>&nbsp;

				<xfweb:field name="justificativaExclusao" type="textarea">
					<xfweb:attribute name="validationmsg" value="Favor informar a justificativaExclusao."/>
					<xfweb:attribute name="mask" value="TEXT"/>
					<xfweb:attribute name="required" value="yes"/>
					<xfweb:attribute name="rows" value="20"/>
					<xfweb:attribute name="cols" value="80"/>
				</xfweb:field>

			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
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
</xfweb:security>
</xfweb:template>
