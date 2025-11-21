<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>


<xfweb:template>
	<html>
	<head>
    	<title>Processo</title>
		<style>
    BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>

	<body bgcolor="#FFFFFF" text="#000000" background="" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">


		<!-- CONFIRMACAO CADASTRO -->
      	<table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0">
        	<tr>
        		<td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                        <tr>
                            <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                        <tr>
                            <td width="10">&nbsp;</td>
                            <td>
                                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                                    <tr>
                                        <td align="center"><b>Seu processo foi solicitado com sucesso! Favor imprimir seu requerimento antes de se dirigir a central do ÓRGÃO AMBIENTAL</b><br> <br></td>
                                    </tr>
									<tr>
										<td>
											<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
												<tr><%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
											</table>
										</td>
									</tr>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td height="10" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
                        </tr>
                    </table>
     			</td>
          		<td width="10">&nbsp;</td>
        	</tr>
      	</table>
      <!-- /CONFIRMACAO CADASTRO -->

	</body>
</html>
</xfweb:template>

