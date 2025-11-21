<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<xfweb:template>
<%
   Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
                	                       					 					
   Double valor = 0.0;
   Double desconto = 0.0;
   Double devido = 0.0;
%>
<xfweb:method name="notas" method="TMF.findPosPagasByPeriodo" sort="dataNotaFiscal" pagesize="999999999" >
   <xfweb:filter name="dataInicio" value="${param.dataInicial}" criteria=">=" type="date" />
   <xfweb:filter name="dataFim" value="${param.dataFinal}" criteria="<=" type="date" />
   <xfweb:filter name="fkDestinatario" value="<%=pessoa.getCaf().getPkCaf() %>" />
   <xfweb:filter name="tipoPagamento" value="<%=TMF.POS_PAGA %>"/>
</xfweb:method>   

<html>
	<head>
		<title></title>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<xfweb:xfaces name="template.head"/>
	</head>
	<body id="tamanho" bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td width="9">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="5" align="center">
						<tr>				  
				  			<td><!-- CABEÇALHO LISTAGEM -->
								<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
					  				<tr>
										<td width="35%" nowrap>
											<xfweb:xfaces name="grid.header">
												<xfweb:attribute name="caption" value="Numero da Nota Fiscal"/>
											</xfweb:xfaces>
										</td>
										<td width="20%" nowrap>							
											<xfweb:xfaces name="grid.header">
                                                <xfweb:attribute name="caption" value="Data Emissão"/>
											</xfweb:xfaces>
										</td>
										<td width="25%" nowrap>
											<xfweb:xfaces name="grid.header">
                                                <xfweb:attribute name="caption" value="Valor T.M.F. (R$)"/>
											</xfweb:xfaces>
										</td>
                                        <td width="20%" nowrap>
											<xfweb:xfaces name="grid.header">
                                                <xfweb:attribute name="caption" value="Desconto T.M.F. (R$)"/>
											</xfweb:xfaces>
										</td>
					  				</tr>
								</table>
							<!-- / CABEÇALHO LISTAGEM -->
							<!-- REGISTROS -->
                    			<table  class="List" border="0" width="100%" cellspacing="0" cellpadding="0">

                                              <xfweb:method-result method="notas" variableName="tmf">
												<tr id="LN-<xfweb:objectAttribute name="pkTMF"/>" height="20">
													<td width="28%" nowrap><xfweb:objectAttribute name="numeroNotaFiscal"/>&nbsp;</td>
													<td align="center" width="17%" nowrap><xfweb:objectAttribute name="dataNotaFiscal" mask="DATE"/>&nbsp;</td>
													<td align="center" width="20%" nowrap><xfweb:objectAttribute name="valorTotalProdutos" mask="REAL"/>&nbsp;</td>
                                                    <td align="center" width="20%" nowrap><xfweb:objectAttribute name="valorTotalDesconto" mask="REAL"/>&nbsp;</td>
												</tr>
												<tr>
													<td colspan="4" height="1" width="100%" class="separatorLine"></td>
												</tr>
												<%
                                                TMF tmf = (TMF) pageContext.getAttribute("tmf", PageContext.REQUEST_SCOPE);
												if(tmf!=null){
													valor += tmf.getValorTotalProdutos();
	                                                desconto += tmf.getValorTotalDesconto();
	                                                devido += tmf.getValorDevido();
												}
												%>
                                              </xfweb:method-result>
                                                                        <xfweb:method-no-result method="notas">
											<!-- SEM REGISTRO -->
											<tr>
												<td align="center" height="50" width="100%" > N&atilde;o existem registros associados. </td>
											</tr>
											<!-- / SEM REGISTRO -->

                                             </xfweb:method-no-result>
								</table>
                                                                        
								<!-- / REGISTROS -->


								
								<table width="100%" border="0" cellspacing="0" cellpadding="0" style="background-color:#eeeeee;">
									<tr>
										<td height="10" width="100%" colspan="4" ></td>
                                    </tr>
									
									<td colspan="4" style="padding:5px; background-color:#f6f6f6;">
											<table width="100%" border="0" cellpadding="2" cellspacing="0">
												<tr bgcolor="#E5E5E5">
													<td width="85%" align="left"><strong>Valor Total (R$)&nbsp;</strong></td>
													<td width="15%" nowrap align="right" >
													<xfweb:field name="valorTotal" type="hidden">
														<xfweb:attribute name="id" value="vl"/>
														<xfweb:attribute name="value" value="<%=NumberUtil.convertFourToString(valor)%>"/> 
													</xfweb:field>
													<%=NumberUtil.convertToString(valor)%>
													</td>
												</tr>
												<tr>
													<td height="1" width="100%" colspan="4" class="separatorLine"></td>
												</tr>
												<tr>
													<td width="85%" align="left"><b>Valor Total de Descontos (R$)&nbsp;</b></td>
													<td width="15%" nowrap align="right"><b>	<%out.print(NumberUtil.convertToString(desconto));%></b>
													</td>
												</tr>
												<tr>
													<td height="1" width="100%" colspan="4" class="separatorLine"></td>
												</tr>
												<tr>
													<td width="85%" align="left" style="background-color:#f0f0f0; color:#009900;"><b>Valor Total a Pagar (R$)&nbsp;</b></td>
													<td width="15%" nowrap align="right" style="background-color:#f0f0f0; color:#009900;"><b>	<%out.print(NumberUtil.convertToString(devido));%></b>
													</td>
												</tr>
												</table>
										</td>
								</table>
			  				</td>
						</tr>
              		</table>
				</td>
          	</tr>
		</table>
	</body>
	<script>
	parent.document.getElementById("ifrProdutos").height = document.getElementById("tamanho").scrollHeight;
	parent.document.getElementById("valorTotalProdutos").value = '<%=NumberUtil.convertToString(valor)%>';
	parent.document.getElementById("valorTotalDesconto").value = '<%=NumberUtil.convertToString(desconto)%>';
	parent.document.getElementById("valorDevido").value = '<%=NumberUtil.convertToString(devido)%>';
</script>
</html>
</xfweb:template>
