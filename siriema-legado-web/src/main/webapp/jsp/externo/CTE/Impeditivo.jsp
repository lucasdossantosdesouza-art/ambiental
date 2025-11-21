<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,br.com.nexen.florestal.util.*,br.com.nexen.florestal.webservice.IrregularidadeWS, br.gov.ibama.tucunare.projetos.ctf.ws.impl.PessoaImpl"%>
<%
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");
	String numeroCpfCnpj = pessoa.getNumeroIdentificacao();
	PessoaFisica pessoaFisica = null;
	PessoaJuridica pessoaJuridica = null;
	List<IrregularidadeWS> irregularidades = null;
	try{
		PessoaImpl pessoaWS = XWebServiceIBAMAUtil.conectaPessoaConsultaIBAMA(numeroCpfCnpj, "NC");
		irregularidades = XWebServiceIBAMAUtil.getIrregularidadePessoaIBAMA(pessoaWS);
	} catch (Exception e) {
		response.sendRedirect("ServicoIndisponivel.jsp");
	}
	String identificacao = "";
	String nome = "";
	boolean naoCadastrada = false;
	if(pessoa.getTipo().intValue() == Pessoa.FISICA){
		pessoaFisica = PessoaFisica.findByPrimaryKey(pessoa.getPkPessoa());
		identificacao = "CPF";
		nome = "Nome";
	}
	if(pessoa.getTipo().intValue() == Pessoa.JURIDICA){
		pessoaJuridica = PessoaJuridica.findByPrimaryKey(pessoa.getPkPessoa());
		identificacao = "CNPJ";
		nome = "Razão Social";
	}
%>
<xfweb:template>
  <head>
  <style>
BODY {
	border: 0;
	margin: 0;
	cursor: default;
}
</style>
  <xfweb:xfaces name="template.head"/>
  </head>
  <body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
  
	<!-- TABs -->
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
		  <td height="6" colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
		</tr>
		<tr>
		  <td width="10">&nbsp;</td>
		  <td><table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			  <tr>
				<td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="220" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
					<tr onClick="xFWeb.Tab(tabAba,tabDados,1)" id="tabAba">
					  <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
					  <td width="91%" align="center">Dados do Solicitante</td>
					  <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
					</tr>
				  </table></td>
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
    <div id="tabDados" class="tabDataDiv">
      <table width="100%" border="0" cellspacing="0" cellpadding="0">
        <tr>
          <td width="10">&nbsp;</td>
          <td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
              <tr>
                <td>
					<table width="100%" border="0" cellspacing="4" cellpadding="4" align="left">
						<tr height="15" bgcolor="#E5E5E5">
							<td width="15%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong><%=nome%></strong>&nbsp;</div></td>
							<td width="85%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pessoaFisica != null ? pessoaFisica.getNome():pessoaJuridica.getRazaoSocial()%></td>
						</tr>
						<tr height="15" bgcolor="#E5E5E5">
							<td width="15%" style="background-color:#f6f6f6;" nowrap><div align="right"><strong><%=identificacao%></strong>&nbsp;</div></td>
							<td width="85%" style="background-color:#f6f6f6;" align="left">&nbsp;<%=pessoaFisica != null ? pessoaFisica.getCpf():pessoaJuridica.getCnpj()%></td>
						</tr>
					</table>
				</td>
			  </tr>
			</table>
            <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
				</tr>
			</table>
		  </td>
		  <td width="10">&nbsp;</td>
		</tr>
	  </table>
    </div>
	<!-- / DIV TAB -->
	<%
		if(irregularidades != null && !irregularidades.isEmpty()){
	%>

	<!-- TAB IMPEDITIVOS -->
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td height="6" colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td>
		</tr>
		<tr>
			<td width="10">&nbsp;</td>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td width="16%" align="left" valign="baseline" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif">
							<table width="230" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
								<tr>
									<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td>
									<td width="91%" align="center" >Lista de Irregularidades</td>
									<td width="3%"><img src="../../core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>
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
				</table>
			</td>
		</tr>
	</table>
	<!-- / TAB IMPEDITIVOS -->

	<!-- IMPEDITIVOS -->
	<table width="101%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td>
							<!-- CABEÇALHO LISTAGEM -->
							<table id=ListHeader border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td nowrap width="40%">
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="Tipo"/>
										</xfweb:xfaces>
									</td>
									<td nowrap width="60%">
										<xfweb:xfaces name="grid.header">
											<xfweb:attribute name="caption" value="Descrição"/>
										</xfweb:xfaces>
									</td>
								</tr>
							</table>
							<!-- / CABEÇALHO LISTAGEM -->

						

							<!-- REGISTROS -->
							<table class="List" width="100%" border="0" cellspacing="0" cellpadding="0">

						<%
								for (Iterator iter = irregularidades.iterator(); iter.hasNext();) {
									IrregularidadeWS irregularidade = (IrregularidadeWS) iter.next();
						%>
								<tr class="line" height="20">
									<td width="40%" nowrap><%=irregularidade.getInconsistencia()%></td>
									<td width="60%" nowrap><%=irregularidade.getInconsistenciaMensagem()%></td>
								</tr>
								<tr>
									<td height="1" colspan="3" width="100%" class="separatorLine"></td>
								</tr>
						<%
								}
						%>
							</table>
							<!-- / REGISTROS -->
						<%}%>
						</td>
					</tr>

				</table>
				<table bgcolor="#EEEEEE"width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>				  
						<%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
					</tr>
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
	<!-- / IMPEDITIVOS -->

	<div align="center" style="padding:80px; left:500px; font:Verdana, Arial, Helvetica, sans-serif; font-weight:bold; color:#006633">
    	<div align="center"><a href="http://www.ibama.gov.br/cogeq/index.php" target="_blank"><img src="../../core/imgs/logo_ibama.gif" border="0"/></a></div>
		<p style="font-size:16px;">Voc&ecirc; possui pend&ecirc;ncias junto ao IBAMA</p> 
        <p style="font-size:16px; width:550px;"><a href="http://www.ibama.gov.br/cogeq/index.php" target="_blank">Clique aqui</a> e acesse o servi&ccedil;o online do IBAMA para regularizar sua situa&ccedil;&atilde;o cadastral.</p>
	</div> 

  <!-- SELECIONA O PRIMEIRO TAB -->
  <script language="JavaScript">
	xFWeb.Tab(tabAba,tabDados,1);
  </script>
  <!-- / SELECIONA O PRIMEIRO TAB -->
  </body>
  </html>
</xfweb:template>
