<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="org.apache.commons.lang.*, br.com.nexen.florestal.model.TMF" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
	<title>  Localizar </title>
	<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="javascript">
function changeTipoCadastroRem(){
		var valor = document.getElementById('tipoCadastroRem').options.selectedIndex;

		//tipo CPF
		if (valor == '0'){
			//ESCONDE CNPJ
			document.getElementById('cnpjRem').style.display='none';
			document.getElementById('cnpjRem').value='';
			
			//ESCONDE PASSAPORTE
			document.getElementById('passaporteRem').style.display='none';
			document.getElementById('passaporteRem').value='';

			//ESCONDE ID ESTRANGEIRA
			document.getElementById('identificacaoEstrangeiraRem').style.display='none';
			document.getElementById('identificacaoEstrangeiraRem').value='';

			//MOSTRA CPF
			document.getElementById('cpfRem').style.display='';

		//tipo CNPJ
		}else if (valor == '1'){
			//ESCONDE CPF
			document.getElementById('cpfRem').style.display='none';
			document.getElementById('cpfRem').value='';
			
			//ESCONDE PASSAPORTE
			document.getElementById('passaporteRem').style.display='none';
			document.getElementById('passaporteRem').value='';

			//ESCONDE ID ESTRANGEIRA
			document.getElementById('identificacaoEstrangeiraRem').style.display='none';
			document.getElementById('identificacaoEstrangeiraRem').value='';
				
			//MOSTRA CNPJ
			document.getElementById('cnpjRem').style.display='';

		//tipo PASSAPORTE
		}else if (valor == '2'){
			//ESCONDE CPF
			document.getElementById('cpfRem').style.display='none';
			document.getElementById('cpfRem').value='';

			//ESCONDE CNPJ
			document.getElementById('cnpjRem').style.display='none';
			document.getElementById('cnpjRem').value='';

			//ESCONDE ID ESTRANGEIRA
			document.getElementById('identificacaoEstrangeiraRem').style.display='none';
			document.getElementById('identificacaoEstrangeiraRem').value='';
				
			//MOSTRA PASSAPORTE
			document.getElementById('passaporteRem').style.display='';

		//tipo ID ESTRANGEIRA
		}else if (valor == '3'){
			//ESCONDE CPF
			document.getElementById('cpfRem').style.display='none';
			document.getElementById('cpfRem').value='';

			//ESCONDE CNPJ
			document.getElementById('cnpjRem').style.display='none';
			document.getElementById('cnpjRem').value='';
			
			//ESCONDE PASSAPORTE
			document.getElementById('passaporteRem').style.display='none';
			document.getElementById('passaporteRem').value='';
				
			//MOSTRA IDENTIFICACAO ESTRANGEIRA
			document.getElementById('identificacaoEstrangeiraRem').style.display='';

		}
}
function changeTipoCadastroDes(){
		var valor = document.getElementById('tipoCadastroDes').options.selectedIndex;

		//tipo CPF
		if (valor == '0'){
			//ESCONDE CNPJ
			document.getElementById('cnpjDes').style.display='none';
			document.getElementById('cnpjDes').value='';
			
			//ESCONDE PASSAPORTE
			document.getElementById('passaporteDes').style.display='none';
			document.getElementById('passaporteDes').value='';

			//ESCONDE ID ESTRANGEIRA
			document.getElementById('identificacaoEstrangeiraDes').style.display='none';
			document.getElementById('identificacaoEstrangeiraDes').value='';

			//MOSTRA CPF
			document.getElementById('cpfDes').style.display='';

		//tipo CNPJ
		}else if (valor == '1'){
			//ESCONDE CPF
			document.getElementById('cpfDes').style.display='none';
			document.getElementById('cpfDes').value='';
			
			//ESCONDE PASSAPORTE
			document.getElementById('passaporteDes').style.display='none';
			document.getElementById('passaporteDes').value='';

			//ESCONDE ID ESTRANGEIRA
			document.getElementById('identificacaoEstrangeiraDes').style.display='none';
			document.getElementById('identificacaoEstrangeiraDes').value='';
				
			//MOSTRA CNPJ
			document.getElementById('cnpjDes').style.display='';

		//tipo PASSAPORTE
		}else if (valor == '2'){
			//ESCONDE CPF
			document.getElementById('cpfDes').style.display='none';
			document.getElementById('cpfDes').value='';

			//ESCONDE CNPJ
			document.getElementById('cnpjDes').style.display='none';
			document.getElementById('cnpjDes').value='';

			//ESCONDE ID ESTRANGEIRA
			document.getElementById('identificacaoEstrangeiraDes').style.display='none';
			document.getElementById('identificacaoEstrangeiraDes').value='';
				
			//MOSTRA PASSAPORTE
			document.getElementById('passaporteDes').style.display='';

		//tipo ID ESTRANGEIRA
		}else if (valor == '3'){
			//ESCONDE CPF
			document.getElementById('cpfDes').style.display='none';
			document.getElementById('cpfDes').value='';

			//ESCONDE CNPJ
			document.getElementById('cnpjDes').style.display='none';
			document.getElementById('cnpjDes').value='';
			
			//ESCONDE PASSAPORTE
			document.getElementById('passaporteDes').style.display='none';
			document.getElementById('passaporteDes').value='';
				
			//MOSTRA IDENTIFICACAO ESTRANGEIRA
			document.getElementById('identificacaoEstrangeiraDes').style.display='';

		}
}
</script>

<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<form action="Default.jsp" method="get">
<input type="hidden" name="title" value="<%=request.getParameter("title")%>">
<input type="hidden" name="ModId" value="<%=request.getParameter("ModId")%>">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Localizar"/>
						<xfweb:attribute name="description" value="Localizar"/>			
						<xfweb:attribute name="icon"  value="icon_search.svg"/>
					  </xfweb:xfaces>
		  			</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->
<!-- TÍTULO SUB MÓDULO -->

<!-- /TÍTULO MÓDULO -->
<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td width="4%" align="left" nowrap><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/ModIcons/icon_so_search.svg" width="32" height="32" hspace="5"> </td>
          <td width="96%" align="left" nowrap><span class="titleSubModule">Localizar TMF</span><br>
            Informe um dos campos abaixo para localizar a TMF desejada.<br></td>
        </tr>
      </table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <%--<tr> --%>
          <%--<td background="../../core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
        <%--</tr>--%>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <%--<tr> --%>
          <%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
        <%--</tr>--%>
    </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB -->
<div id="tabDados"> 
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">		
					<tr> 
                      <td width="14%" nowrap> <div align="right">Nº Nota Fiscal</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="numeroNotaFiscal" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a Razão Social para pesquisa."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="40"/>
                        </xfweb:field> 
					  </td>
                    </tr>

					<tr> 
                      <td width="14%" nowrap> <div align="right">Data da Nota Fiscal</div></td>
                      <td>&nbsp; 
						<xfweb:field name="dataNotaFiscal" type="date" active="no"> 
							<xfweb:attribute name="validationmsg" value="Informe a Data da Nota Fiscal."/>
							<xfweb:attribute name="mask" value="DATE"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="id" value="dataNotaFiscal"/>
						</xfweb:field> 
					  </td>
                    </tr>

					<tr> 
							<td width="16%" nowrap><div align="right">Remetente</div></td>
							<td>&nbsp; 	
								<xfweb:field name="tipoCadastroRem" type="select-one" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o tipo Remetente"/>
									<xfweb:attribute name="mask" value="SELECTED"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="id" value="tipoCadastroRem"/>
									<xfweb:attributes-options>	
										<xfweb:option value="0" text="CPF"/>
										<xfweb:option value="1" text="CNPJ"/>
										<xfweb:option value="2" text="PASSAPORTE"/>
										<xfweb:option value="3" text="IDENTIFICAÇÃO ESTRANGEIRA"/>
									</xfweb:attributes-options>
									<xfweb:attribute name="onchange" value="changeTipoCadastroRem();"/>
								</xfweb:field>  
								
								<xfweb:field name="cpfRem" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o CPF."/>
									<xfweb:attribute name="mask" value="CPF"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="14"/>
									<xfweb:attribute name="size" value="14"/>
									<xfweb:attribute name="id" value="cpfRem"/>
									<xfweb:attribute name="style" value="display:;"/>
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field>
								
								<xfweb:field name="cnpjRem" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o CNPJ."/>
									<xfweb:attribute name="mask" value="CNPJ"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="18"/>
									<xfweb:attribute name="size" value="18"/>
									<xfweb:attribute name="id" value="cnpjRem"/>
									<xfweb:attribute name="style" value="display:none;"/>
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field> 

								<xfweb:field name="passaporteRem" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o Passaporte."/>
									<xfweb:attribute name="mask" value="TEXT"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="18"/>
									<xfweb:attribute name="size" value="18"/>
									<xfweb:attribute name="id" value="passaporteRem"/>
									<xfweb:attribute name="style" value="display:none;"/>
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field> 

								<xfweb:field name="identificacaoEstrangeiraRem" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe a Identificação Estrangeira."/>
									<xfweb:attribute name="mask" value="TEXT"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="18"/>
									<xfweb:attribute name="size" value="18"/>
									<xfweb:attribute name="id" value="identificacaoEstrangeiraRem"/>
									<xfweb:attribute name="style" value="display:none;"/>
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field> 
							</td>
                    </tr>

					<tr> 
							<td width="16%" nowrap><div align="right">Destinatário</div></td>
							<td>&nbsp;                  		
								<xfweb:field name="tipoCadastroDes" type="select-one" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o tipo Remetente"/>
									<xfweb:attribute name="mask" value="SELECTED"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="id" value="tipoCadastroDes"/>
									<xfweb:attributes-options>	
										<xfweb:option value="0" text="CPF"/>
										<xfweb:option value="1" text="CNPJ"/>
										<xfweb:option value="2" text="PASSAPORTE"/>
										<xfweb:option value="3" text="IDENTIFICAÇÃO ESTRANGEIRA"/>
									</xfweb:attributes-options>
									<xfweb:attribute name="onchange" value="changeTipoCadastroDes();"/>
								</xfweb:field>  
								
								<xfweb:field name="cpfDes" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o CPF."/>
									<xfweb:attribute name="mask" value="CPF"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="14"/>
									<xfweb:attribute name="size" value="14"/>
									<xfweb:attribute name="id" value="cpfDes"/>
									<xfweb:attribute name="style" value="display:;"/>
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field>
								
								<xfweb:field name="cnpjDes" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o CNPJ."/>
									<xfweb:attribute name="mask" value="CNPJ"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="18"/>
									<xfweb:attribute name="size" value="18"/>
									<xfweb:attribute name="id" value="cnpjDes"/>
									<xfweb:attribute name="style" value="display:none;"/>
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field> 

								<xfweb:field name="passaporteDes" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe o Passaporte."/>
									<xfweb:attribute name="mask" value="TEXT"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="18"/>
									<xfweb:attribute name="size" value="18"/>
									<xfweb:attribute name="id" value="passaporteDes"/>
									<xfweb:attribute name="style" value="display:none;"/>
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field> 

								<xfweb:field name="identificacaoEstrangeiraDes" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Informe a Identificação Estrangeira."/>
									<xfweb:attribute name="mask" value="TEXT"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="18"/>
									<xfweb:attribute name="size" value="18"/>
									<xfweb:attribute name="id" value="identificacaoEstrangeiraDes"/>
									<xfweb:attribute name="style" value="display:none;"/>
									<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
								</xfweb:field> 
						</td>				
                    </tr>
					<tr>
						<td width="16%" nowrap><div align="right">Status Impressão</div></td>
						<td>&nbsp;          
							<xfweb:field name="statusImpressao" type="select-one" active="no"> 
								<xfweb:attribute name="validationmsg" value="Informe o status da impressão"/>
								<xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="id" value="statusImpressao"/>
							    <xfweb:attribute name="optiontitle" value=""/>
								<xfweb:attributes-options>	
									<xfweb:option value="0" text="PENDENTE"/>
									<xfweb:option value="1" text="AUTORIZADO REMETENTE"/>
									<xfweb:option value="2" text="IMPRESSO DESTINATARIO"/>
									<xfweb:option value="3" text="IMPRESSO REMETENTE"/>
									<xfweb:option value="4" text="CANCELADA"/>
								</xfweb:attributes-options>
							</xfweb:field>  
						</td>
					</tr>
					<tr>
						<td width="16%" nowrap><div align="right">Data de Impressão</div></td>
						<td>&nbsp;          
							<xfweb:field name="dataImpressao" type="date" active="no"> 
							<xfweb:attribute name="validationmsg" value="Informe a Data de Impressão."/>
							<xfweb:attribute name="mask" value="DATE"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="id" value="dataImpressao"/>
						</xfweb:field> 
						</td>
					</tr>
					<tr>
						<td width="16%" nowrap><div align="right">Status Pagamento</div></td>
						<td>&nbsp;          
							<xfweb:field name="statusPagamento" type="select-one" active="no"> 
								<xfweb:attribute name="validationmsg" value="Informe o status do pagamento"/>
								<xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="id" value="statusPagamento"/>
							    <xfweb:attribute name="optiontitle" value=""/>
								<xfweb:attributes-options>	
									<xfweb:option value="<%=String.valueOf(TMF.StatusPagamento.NAO_PAGO.ordinal()) %>" text="<%=TMF.StatusPagamento.NAO_PAGO.getNome() %>"/>
									<xfweb:option value="<%=String.valueOf(TMF.StatusPagamento.PAGO.ordinal()) %>" text="<%=TMF.StatusPagamento.PAGO.getNome() %>"/>
									<xfweb:option value="<%=String.valueOf(TMF.StatusPagamento.NAO_INFORMADO.ordinal()) %>" text="<%=TMF.StatusPagamento.NAO_INFORMADO.getNome() %>"/>
								</xfweb:attributes-options>
							</xfweb:field>  
						</td>
					</tr>
					<tr>
						<td width="16%" nowrap><div align="right">Data do Pagamento</div></td>
						<td>&nbsp;          
							<xfweb:field name="dataPagamento" type="date" active="no"> 
							<xfweb:attribute name="validationmsg" value="Informe a Data do Pagamento."/>
							<xfweb:attribute name="mask" value="DATE"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="id" value="dataPagamento"/>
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
<input style="width:0px;height:0px;position:absolute; left:-10px; top:-10px;" name="tmpSubmitOculto" value="" align="left" type="submit">
</form>
</body>
</html>


</xfweb:template>