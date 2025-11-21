<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.*,java.util.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<% 
	Iterator iImovAtivProdutos = null;
	String teste = "";
	String atividade = "";
	if(request.getParameter("OId") != null){
		Integer pk = new Integer(request.getParameter("OId").toString());
		PessoaAtividade pessoaAux = (PessoaAtividade) PessoaAtividade.findByPrimaryKey(pk);
		if(pessoaAux != null){
			atividade = pessoaAux.getAtividade().getNomeCompleto();
		}else{
			PessoaAtividadeImovel pessoaAuxImovel = (PessoaAtividadeImovel) PessoaAtividadeImovel.findByPrimaryKey(pk);
			if(pessoaAuxImovel != null){
				teste = pessoaAuxImovel.getPessoaImovel().getImovel().getNome();
				atividade = pessoaAuxImovel.getPessoaAtividade().getAtividade().getNome();
				iImovAtivProdutos = ImovelAtividadeProduto.findByPessoaAtividadeImovel(pessoaAuxImovel.getPkPessoaAtividadeImovel());
			}
		}
	}	
%>
<html>
	<head>
		<title></title>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
    	<xfweb:xfaces name="template.head"/>
    </head>
	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
		<div id="tamanho">
		<table style="background:#eeeeee;border-left:0pt gray solid;border-right:0pt gray solid;border-bottom:1pt gray solid;border-top:1pt gray solid;" width="100%" border="0" cellspacing="0" cellpadding="2" align="left">
			<tr>
       		  	<td>&nbsp;Atividade:</td>
       			<td>
			  		<input type="text" name="atividade" size="100" value="<%=atividade%>" disabled/>
	  			</td>
       	  	</tr>
            <% 
				if(!teste.equals("")){
			%> 
        	<tr>
				<td>&nbsp;Im&oacute;vel:</td>
				<td>
            		<input type="text" name="imovel" size="100" value="<%=teste%>" disabled/>
				</td>
			</tr>
            <%}%>
        	<tr>
        		<td colspan="2">
            		<table width="100%">
						<%
						if (iImovAtivProdutos != null) {
						%>
						<tr>
                        	<td width="9%" rowspan="50">Produtos:</td>
                      	</tr>
                        <%	
                            while (iImovAtivProdutos.hasNext()){ 
                            	ImovelAtividadeProduto imovAtivProdutos = (ImovelAtividadeProduto)iImovAtivProdutos.next(); 
                    	%>
						<tr>
                    		<td width="91%"><table width="100%" align="left"><tr>
	  						<td width="21%">
   							  <input type="text" name="nome" size="20" value="<%=imovAtivProdutos.getProdutoUnidade().getProduto().getNome()%>" disabled/>					
					  	  </td>
                			<%
								if(imovAtivProdutos.getAtividadeProduto().getAtividade().getCategoria().getPkCategoria().intValue() == 0){
							%>
			  				<td width="14%">Porte Mensal&nbsp;</td>
			  				<%
								}else{
							%>
                            <td width="13%">Porte Anual&nbsp;</td>
							<%}%>
	  						<td width="15%">
								<input type="text" name="porte" size="15" value="<%=imovAtivProdutos.getVolumePorte()%>" disabled/>					
					  	  </td>
			  				<td width="9%">Unidade&nbsp;</td>
	  						<td width="20%">
								<input type="text" name="unidade" size="20" value="<%=imovAtivProdutos.getProdutoUnidade().getUnidade().getNome()%>" disabled/>												
						  </td></tr></table></td>
			  		  </tr>
			  			<%}}%>
              		</table>
              	</td>
            </tr>
         </table>
		<script language="JavaScript" type="text/javascript">
			parent.document.getElementById("ifrDetalhe").height = document.getElementById("tamanho").scrollHeight;
		</script>
		</div>
	</body>
</html>
</xfweb:template>