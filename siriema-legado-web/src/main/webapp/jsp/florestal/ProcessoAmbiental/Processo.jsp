<script>
function maskSPI() {
	var mask = "99/999999/9999";
	new MaskedInput('#spi', mask);
}
</script>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
				<tr> 
				  <td width="16%" nowrap> <div align="right">&nbsp;</div></td>
				  <td>&nbsp;
					<strong>
						
					</strong> 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>
								
				<tr> 
				  <td width="16%" nowrap> <div align="right">N&uacute;mero Processo:&nbsp;</div></td>
				  <td>&nbsp;
					<strong>					
						<%if (processo != null && processo.getNumero() != null) {
							out.print(processo.getNumero());}
						else{
							out.print("--");
						}%>
					</strong> 
				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Empreendimento:&nbsp;</div></td>
				  <td>&nbsp;
					<strong>
						<%if (processo != null && processo.getEmpreendimento().getNome() != null) {
							out.print(processo.getEmpreendimento().getNome());}
						else{
							out.print("--");
						}%>
					</strong> 
				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">Tipo Empreendimento:&nbsp;</div></td>
				  <td>&nbsp;
					<strong>
						<%if (processo != null && processo.getEmpreendimento().getTipoEmpreendimento().getNome() != null) {
							out.print(processo.getEmpreendimento().getTipoEmpreendimento().getNome());}
						else{
							out.print("--");
						}%>
					</strong> 
				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Tipo Processo:&nbsp;</div></td>
				  <td>&nbsp;
					<strong>
						<%if (processo != null && processo.getTipoProcesso().getNome() != null) {
							out.print(processo.getTipoProcesso().getNome());}
						else{
							out.print("--");
						}%>
					</strong> 
				 
				  </td>
				</tr>

				<tr></tr><tr></tr><tr></tr>
				
				<xfweb:method name="itemsEtapa" method="Etapa.findProximaEtapaByProcesso" sort="proximaEtapa.nome" pagesize="9999">
					<xfweb:filter name="pkProcesso" value="<%=processo.getPkProcesso() %>" type="Integer"/>		
				</xfweb:method>
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">Etapa&nbsp;:</div></td>
				  <td>&nbsp; 
					<xfweb:field name="pkEtapa" type="select-one" load="no"> 
						<xfweb:attribute name="validationmsg" value="Informe a Etapa"/>
					    <xfweb:attribute name="mask" value="SELECTED"/>
					    <xfweb:attribute name="required" value="yes"/>
					    <xfweb:attribute name="id" value="etapa"/>
					    <xfweb:attribute name="optiontitle" value=""/>
					    <xfweb:attributes-method method="itemsEtapa" text="nome" value="pkEtapa"/>
					</xfweb:field>
				  </td>
				</tr>
				
				<tr></tr><tr></tr><tr></tr>
				
				<tr> 
                  	<td width="20%" nowrap> <div align="right"> SPI:</div></td>
                  	<td>&nbsp; 
  	    				<xfweb:field name="spi" type="text" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o número SPI"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="14"/>
                          <xfweb:attribute name="size" value="14"/>
                          <xfweb:attribute name="id" value="spi"/>
                        </xfweb:field>
	  				</td>
                </tr>
				<tr></tr><tr></tr><tr></tr>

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
