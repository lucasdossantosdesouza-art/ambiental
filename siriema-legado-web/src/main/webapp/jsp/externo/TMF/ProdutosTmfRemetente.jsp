<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%
	List produtos = new ArrayList();
	if(session.getAttribute("produtos") != null){
		produtos = (List) session.getAttribute("produtos");
	}

	List descontosTMF = new ArrayList();
	if(session.getAttribute("descontosTMF") != null){
		descontosTMF = (List) session.getAttribute("descontosTMF");
	}

	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	Caf caf = pessoa.getCaf();
	String fkRemetente = "";
	if(caf != null){
		fkRemetente = caf.getPkCaf().toString();
		session.setAttribute("fkRemetente",fkRemetente);
	}
%>
<script language="JavaScript">
	var OId = "";
	LeftPosition = (screen.width) ? (screen.width-400)/2 : 0;
	TopPosition = (screen.height) ? (screen.height-200)/2 : 0;
	
	function recuperaIdLinha(campo){
		OId = campo.id;
	}
	
	function abrePopup(){
		if(OId == ""){
			util.WindowExclamation("Selecione algum item!");
		}else{
			window.open('Delete.jsp?Indice='+OId, '' ,'scrollbars=no ,width=400, height=200 top='+TopPosition+' left='+LeftPosition+', center=0');
			OId = "";
		}
	}
	
	function adicionarProduto(){
		if (parent.document.getElementById('identificacao').value != ''){
			window.open('Produtos.jsp', '' ,'scrollbars=no ,width=680, height=210 top='+TopPosition+' left='+LeftPosition+', center=0');
		}else{
			util.WindowExclamation("Informe o Destinatário da nota.");
		}
	}

</script>
<xfweb:template>
<html>
	<head>
		<title></title>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<xfweb:xfaces name="template.head"/>
	</head>
	<body id="tamanho" bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
    <table width="100%" border="0" cellpadding="0">
		<tr>
			<td width="1%">&nbsp;</td>
            <td width="100%">
				<table class="tabbox" width="100%" cellspacing=0>
					<tbody> 
                  		<tr> 
                    		<td> 
                      			<table cellspacing=0>
                        			<tbody> 
                        				<tr onselectstart="return false"> 
                        					<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
                        					<td>
												<xfweb:xfaces name="menu.button">
                                                  <xfweb:attribute name="name" value="btnAdicionar"/>
                                                  <xfweb:attribute name="caption" value="Adicionar"/>
                                                  <xfweb:attribute name="description" value="Adicionar Produto"/>			
                                                  <xfweb:attribute name="action" value="adicionarProduto()"/>			
                                                   <xfweb:attribute name="icon" value="plus.svg"/>
                                                </xfweb:xfaces>
                        					</td>
                        					<td>
												<xfweb:xfaces name="menu.button">
												  <xfweb:attribute name="name" value="btnDelete"/>
                                                  <xfweb:attribute name="caption" value="Excluir"/>
                                                  <xfweb:attribute name="description" value="Excluir Produto"/>	<xfweb:attribute name="action" value="abrePopup()"/>
                                                  <xfweb:attribute name="icon" value="button_minus.gif"/>
                                                </xfweb:xfaces>
                        					</td>
                        				</tr>
                        			</tbody>
                      			</table>
                    		</td>
                  		</tr>
                  	</tbody>
				</table>
			</td>
		</tr>
	</table>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td width="9">&nbsp;</td>
				<td>
					<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="5" align="center">
						<tr>				  
				  			<td><!-- CABEÇALHO LISTAGEM -->
								<table id=ListHeader border=0 cellspacing=0 cellpadding=0>
					  				<tr>
										<td width="50%" nowrap>
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="Nome"/>
											</xfweb:xfaces>
										</td>
										<td width="15%" nowrap>							
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="Volume"/>
											</xfweb:xfaces>
										</td>
										<td width="20%" nowrap>
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="Origem"/>
											</xfweb:xfaces>
										</td>
										<td width="15%" nowrap>
											<xfweb:xfaces name="grid.header">
                                              <xfweb:attribute name="caption" value="Valor (R$)"/>
											</xfweb:xfaces>
										</td>
					  				</tr>
								</table>
							<!-- / CABEÇALHO LISTAGEM -->
							<!-- REGISTROS -->
                    			<table id="tab" class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
									<INPUT type="Hidden" id="XFWEB_SEARCH_LISTACOMUM_SELECTED" name="XFWEB_SEARCH_LISTACOMUM_SELECTED" value="">
									<INPUT type="Hidden" id="XFWEB_SEARCH_LISTACLASS_SELECTED" name="XFWEB_SEARCH_LISTACLASS_SELECTED" value="">
									<% 
										Double valor = 0.0;
										Double valorDescontoTMF = 0.0;
										if( produtos != null && !produtos.isEmpty() ){
											for (ListIterator<ProdutoTMF> iter = produtos.listIterator(); iter.hasNext();) {
												ProdutoTMF produtoTMF = iter.next();
												valor += produtoTMF.getValorTMF();
									%>
												<tr class="line" onClick="selectLine(this,'<%=iter.nextIndex()%>'); recuperaIdLinha(this);" id="LN-<%=iter.nextIndex()%>" height="20">
													<td width="50%" nowrap><%=produtoTMF.getProdutoUnidade().getProduto().getNome()%>&nbsp;</td>
													<td align="center" width="15%" nowrap><fmt:formatNumber value="<%=produtoTMF.getVolume()%>" maxFractionDigits="2"  minFractionDigits="2"/> &nbsp;</td>
													<td align="center" width="20%" nowrap><%=produtoTMF.getTipoOrigem().getNome()%>&nbsp;</td>
													<td align="right" width="15%" nowrap><fmt:formatNumber value="<%=produtoTMF.getValorTMF()%>" maxFractionDigits="2"  minFractionDigits="2"/> &nbsp;</td>
												</tr>
												<tr>
													<td colspan="4" height="1" width="100%" class="separatorLine"></td>
												</tr>
									<%
											}
										}else{
									%>
											<!-- SEM REGISTRO -->
											<tr>
												<td align="center" height="50" width="100%"> N&atilde;o existem registros associados. </td>
											</tr>
											<!-- / SEM REGISTRO -->
									<%
										}
									%>
								</table>
								<!-- / REGISTROS -->

								<table width="100%" border="0" cellspacing="0" cellpadding="0">
									<tr>
										<td height="10" width="100%" colspan="4"></td>
                                    </tr>
									
									<tr>
										<td colspan="4" style="padding:5px; background-color:#f6f6f6;" align="center">
											<%if( descontosTMF != null && !descontosTMF.isEmpty() ){%>
												<strong>Descontos Concedidos&nbsp;</strong>
												<table width="100%" border="0" cellpadding="2" cellspacing="0">
													<tr height="15" bgcolor="#E5E5E5">
														<td width="65%"><strong>Nome</strong> </td>
														<td width="22%"><strong>Percentual (%)</strong> </td>
														<td width="22%"><strong>Valor (R$)</strong> </td>
													</tr>
												
													<% 
														for (ListIterator<DescontoTMF> iDescontos = descontosTMF.listIterator(); iDescontos.hasNext();) {
															DescontoTMF descontoTMF = (DescontoTMF)iDescontos.next();
															valorDescontoTMF += descontoTMF.getValor();
													%>
														<tr height="15">
															<td width="65%"><%=descontoTMF.getDescontoSolicitadoTMF().getTipoDescontoTMF().getNome()%> </td>
															<td width="22%" align="center"><fmt:formatNumber value="<%=descontoTMF.getDescontoSolicitadoTMF().getTipoDescontoTMF().getPercentual()%>" maxFractionDigits="2" minFractionDigits="2" /></td>
															<td align="right" width="22%">&nbsp;<fmt:formatNumber value="<%=descontoTMF.getValor()%>" maxFractionDigits="2" minFractionDigits="2" />  </td>
														</tr>
														<tr>
															<td height="1" width="100%" colspan="4" class="separatorLine"></td>
														</tr>
													<%}}%>	
											</table>
										</td>
									</tr>							
								</table>
								
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
									
									<tr>
										<td height="10" width="100%" colspan="4"></td>
                                    </tr>
									
									<td colspan="4" style="padding:5px; background-color:#f6f6f6;">
											<table width="100%" border="0" cellpadding="2" cellspacing="0">
									
									<tr>
										<td width="85%" align="left"><strong>Valor Devido da TMF (R$)&nbsp;</strong></td>
								  		<td width="15%" nowrap align="right" >
								        <xfweb:field name="valorTotal" type="hidden">
											<xfweb:attribute name="id" value="vl"/>
											<xfweb:attribute name="value" value="<%=NumberUtil.convertToString(valor)%>"/> 
									    </xfweb:field>
										<%=NumberUtil.convertToString(valor)%>
										</td>
									</tr>
									<tr>
										<td height="1" width="100%" colspan="4" class="separatorLine"></td>
                                    </tr>
									<tr>
										<td width="85%" align="left"><b>Valor Total de Descontos (R$)&nbsp;</b></td>
										<td width="15%" nowrap align="right"><b><fmt:formatNumber value="<%=valorDescontoTMF%>" maxFractionDigits="2"  minFractionDigits="2"/></b></td>
										</td>
									</tr>
									<tr>
										<td height="1" width="100%" colspan="4" class="separatorLine"></td>
                                    </tr>
									<tr>
										<td width="85%" align="left" style="background-color:#f0f0f0; color:#009900;"><b>Valor Total a Pagar (R$)&nbsp;</b></td>
								  		<td width="15%" nowrap align="right" style="background-color:#f0f0f0; color:#009900;"><b>   <%out.print(NumberUtil.convertToString(valor-valorDescontoTMF));%></b>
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
</html>
</xfweb:template>
<script>
	parent.document.getElementById("ifrProdutos").height = document.getElementById("tamanho").scrollHeight;
	parent.document.getElementById("idValor").value = document.getElementById("vl").value;
</script>