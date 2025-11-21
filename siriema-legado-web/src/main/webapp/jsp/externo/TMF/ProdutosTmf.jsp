<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%
	List produtos = new ArrayList();
	if(session.getAttribute("produtos") != null){
		produtos = (List) session.getAttribute("produtos");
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
                                                  <xfweb:attribute name="action" value="window.open('Produtos.jsp', '' ,'scrollbars=no ,width=680, height=200 top='+TopPosition+' left='+LeftPosition+', center=0');"/>			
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
										if( produtos != null && !produtos.isEmpty() ){
										for (ListIterator iter = produtos.listIterator(); iter.hasNext();) {
											ProdutoTMF produtoTMF = (ProdutoTMF)iter.next();
											valor += produtoTMF.getValorTMF();
									%>
									<tr class="line" onClick="selectLine(this,'<%=iter.nextIndex()%>'); recuperaIdLinha(this);" id="LN-<%=iter.nextIndex()%>" height="20">
								  		<td width="50%" nowrap><%=produtoTMF.getProdutoUnidade().getProduto().getNome()%>&nbsp;</td>
								  		<td width="15%" nowrap><%=produtoTMF.getVolume()%>&nbsp;</td>
								  		<td width="20%" nowrap><%=produtoTMF.getTipoOrigem().getNome()%>&nbsp;</td>
										<td width="15%" nowrap><%=produtoTMF.getValorTMF()%>&nbsp;</td>
									</tr>
									<tr>
										<td colspan="3" height="1" width="100%" class="separatorLine"></td>
									</tr>
									<%}}%>
								</table>
								<!-- / REGISTROS -->
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
										<td width="93%" align="right">Valor Total (R$)&nbsp;</td>
								  		<td width="7%" align="right" >
										<input type="text" id="vl" name="valorTotal" value="<%=NumberUtil.convertToString(valor)%>" size="11" disabled/>
										</td>
									</tr>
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