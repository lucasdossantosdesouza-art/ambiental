<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*, org.apache.commons.lang.StringUtils" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import = "java.util.Date" %>
<%@ page import = "java.text.SimpleDateFormat" %>
<xfweb:template>
<xfweb:security type="request" action="INSERT" notification="yes">
<xfweb:methodObject name="processo" method="Processo.findByPrimaryKey">
	<xfweb:filter name="pkProcesso" value="${param.pkProcesso}" type="Integer"/>
</xfweb:methodObject>
<script language="JavaScript" type="text/javascript" src="js/Documento.js"></script>
<html>
<head>
	<title>Incluir Documento</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<script>
	function upperCase(obj){
		obj.value = obj.value.toUpperCase();
	}
</script>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="ProcessoDocumento" facade="FacadeInsertProcessoDocumento" controller="cUPLOAD" type="MULTIPART" destiny="core/CloseWindow.jsp">
<script>
function save() {
	var pos = window.opener.location.href.indexOf('&numeroAba='); 
	var numeroAba = '9';
	if(pos != -1) {
		window.opener.location.href = window.opener.location.href.substring(0, pos) + "&numeroAba=" + numeroAba;
	} else {
		window.opener.location.href += "&numeroAba=" + numeroAba;
	}
	xFWeb.formSubmit('FacadeInsertProcessoDocumento');
}

</script>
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
			<xfweb:attribute name="description" value="Salvar Documento"/>			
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
          <td align="left" nowrap="nowrap" background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Dados do Recebimento </td>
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
						<td align="right" height="25">Processo&nbsp;</td>
						<td>&nbsp; ${processo.numero}</td>
					</tr>
						<tr>
							<td width="16%" height="25" nowrap="nowrap"> <div align="right">Documento&nbsp;</div></td>
							<td>&nbsp;
								<xfweb:field name="documento.pkDocumento" type="select-one">
									<xfweb:attribute name="validationmsg" value="Informe o documento"/>
									<xfweb:attribute name="mask" value="SELECTED"/>
									<xfweb:attribute name="required" value="yes"/>
									<xfweb:attribute name="optiontitle" value="Selecione o documento"/>
									<xfweb:attributes-model method="Documento.findAll" text="nome" value="pkDocumento"/>
									<xfweb:attribute name="style" value="50%"/>
								</xfweb:field>
							</td>
						</tr>
						<tr>
							<td height="25" nowrap="nowrap">
								<div align="right">Situação&nbsp;</div>
							</td>
							<td>&nbsp;
								<xfweb:field name="status" type="select-one">
									<xfweb:attribute name="validationmsg" value="Informe a situação do documento"/>
									<xfweb:attribute name="mask" value="SELECTED"/>
									<xfweb:attribute name="required" value="yes"/>
									<xfweb:attribute name="optiontitle" value="Selecione..."/>
									<xfweb:attributes-model method="ProcessoDocumento.populaList" text="valor" value="id"/>
									<xfweb:attribute name="style" value="50%"/>
									<xfweb:attribute name="onchange" value="changeDataDocumento(this.value)"/>
								</xfweb:field>
							</td>
						</tr>
						<tr id="dataRecebimentoTR" >
							<td height="25" nowrap="nowrap"> <div align="right">Data de Recebimento&nbsp;</div></td>
							<td>&nbsp;
								<%
									SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
									String date = sdf.format(new Date());
									out.print(date);

								%>
							</td>
						</tr>
						<tr id="documentoTR">
							<td height="25" nowrap="nowrap"> <div align="right">Documento&nbsp;</div></td>
							<td>&nbsp;
								<xfweb:field name="arquivo" type="file">
									<xfweb:attribute name="validationmsg" value="Informe o documento digitalizado"/>
									<xfweb:attribute name="mask" value="TEXT"/>
									<xfweb:attribute name="required" value="yes"/>
									<xfweb:attribute name="maxlength" value="100"/>
									<xfweb:attribute name="size" value="50"/>
									<xfweb:attribute name="class" value="formulario_input"/>
								</xfweb:field>
							</td>
						</tr>
					</table>
					</td>
				</tr>	
				</table>
				<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	</div>
<!-- / DIV TAB -->
<xfweb:field name="processo.pkProcesso" type="hidden"> 
	<xfweb:attribute name="value" value="${param.pkProcesso}"/>
</xfweb:field> 
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
	var status =  document.getElementsByName('status_on')[0].value;
    if(status == 1 ){
        document.getElementById("dataRecebimentoTR").style.display = "table-row";
        document.getElementById("documentoTR").style.display = "table-row";
	}else{
        document.getElementById("dataRecebimentoTR").style.display = "none";
        document.getElementById("documentoTR").style.display = "none";
	}


</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:security>
</xfweb:template>
