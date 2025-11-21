<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
  <xfweb:method name="items" method="Parametro.findAll"  pagesize="99999">
    <xfweb:filter name="evento.pkEvento" value="${param.fkEvento}" type="Integer"/>
  </xfweb:method>
  <html>
  <head>
  <title></title>
  <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
  <script language="javascript">
  	function changeValor(parametro){
		if(parametro == null && parametro == ""){
			document.getElementById("valor").value = "";
		}
	}
  </script>
  </head>
  <body onload="parent.carregaCombo('divParametro','iframeParametro')">
  <div id="divCombo">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td width="10%">Parametro:&nbsp;</td>
			<td>&nbsp;
			  <xfweb:field name="paremetros" type="select-one" active="no" load="false">
			  <xfweb:attribute name="validationmsg" value="Informe o parametro"/>
				<xfweb:attribute name="mask" value="SELECTED"/>
				<xfweb:attribute name="required" value="no"/>
				<xfweb:attribute name="size" value="50"/>
				<%if ((request.getParameter("fkEvento")!=null) && (!request.getParameter("fkEvento").equals(""))){%>
				<xfweb:attribute name="optiontitle" value="" />
				<xfweb:attributes-method method="items" text="nome" value="pkParametro"/>
				<%}else{%>
				<xfweb:attribute name="optiontitle" value="SELECIONE PRIMEIRO O EVENTO ..."/>
				<%}%>
			  </xfweb:field>
			</td>
		</tr>
		<tr>
			<td>Valor:&nbsp;</td>
			<td>&nbsp;
			  <xfweb:field name="valor" type="text" active="no" load="false">
				<xfweb:attribute name="validationmsg" value="Informe o valor do parametro"/>
				<xfweb:attribute name="mask" value="TEXT"/>
				<xfweb:attribute name="required" value="no"/>
				<xfweb:attribute name="id" value="valor"/>
				<xfweb:attribute name="maxlength" value="80"/>
				<xfweb:attribute name="size" value="50"/>
			  </xfweb:field>
			</td>
		</tr>
	</table>
  </div>
  </body>
  </html>
</xfweb:template>
