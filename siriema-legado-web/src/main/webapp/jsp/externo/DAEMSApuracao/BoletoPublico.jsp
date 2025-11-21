<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.DateUtil,java.util.*,java.text.SimpleDateFormat,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template authentication="false">
	<html>
	<head>
    	<title>Carregando DAEMS</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
		<script>
			window.moveTo(20,20);
			window.resizeTo(800,600);
		</script>
    </head>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="TMF" controller="cPUBLIC" facade="FacadeGerarDAEMSTMF" destiny="core/CloseWindow.jsp">

		<xfweb:field name="pkTMF" type="hidden">
			<xfweb:attribute name="value" value="995"/>
		</xfweb:field>
		<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain" >	
			<tr>
				<td colspan="3" height="1" bgcolor="gray"></td>
			</tr>
			<tr>
				<td colspan="3" height="1" bgcolor="white"></td>
			</tr>
			<tr>
				<td>&nbsp;</td>
		        <td width="80%" style=" padding-rigth: 12px;"><b>Carregando ...<br></b></td>
				<td>&nbsp;</td>
			</tr>
		</table>
	</body>
	</xfweb:form>
	<script>
		xFWeb.formSubmit('FacadeGerarDAEMSTMF');
	</script>
</html>
</xfweb:template>
