<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="org.apache.commons.lang.*" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
	<title>  Localizar Pessoa</title>
	<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="javascript">
  function showHide(tipo){
	var valor = tipo.value;
		if (valor=="PF"){	
			document.all['displayCpf'].style.display = "block";
			document.all['displayPas'].style.display = "block";
			document.all['displayNome'].style.display = "block";
			document.all['displayCnpj'].style.display = "none";
			document.all['displayId'].style.display = "none";
			document.all['displayRazaoSoc'].style.display = "none";
		}else if (valor=="PJ"){
			document.all['displayCnpj'].style.display = "block";
			document.all['displayId'].style.display = "block";
			document.all['displayRazaoSoc'].style.display = "block";
			document.all['displayCpf'].style.display = "none";
			document.all['displayPas'].style.display = "none";
			document.all['displayNome'].style.display = "none";
		}
	}
</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<form action="SearchObjectList.jsp" method="get">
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
		  			<td><img height=20 src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnCancel"/>
						<xfweb:attribute name="caption" value="Cancelar"/>
						<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
						<xfweb:attribute name="action" value="window.close()"/>			
						<xfweb:attribute name="icon"  value="icon_close.svg"/>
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
          <td width="4%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/ModIcons/icon_so_search.svg" width="32" height="32" hspace="5"> </td>
          <td width="96%" align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><span class="titleSubModule">Localizar Pessoa</span><br>
            Informe um dos campos abaixo para localizar a pessoa desejada.<br></td>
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
                      <td width="14%" nowrap> <div align="right">Tipo de pessoa</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="tipoPessoa" type="select-one" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o tipo de pessoa."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="onchange" value="showHide(this)"/>
						  <xfweb:attribute name="id" value="tipoPessoa"/>
						  <xfweb:attribute name="optiontitle" value=""/>
						  <xfweb:attribute name="value" value="PF"/>
                          <xfweb:attributes-options>
							  <xfweb:option text="Pessoa Física" value="PF"/>
							  <xfweb:option text="Pessoa Jurídica" value="PJ"/>
						  </xfweb:attributes-options>
                        </xfweb:field> 
					  </td>
                    </tr>
					
					<tr id="displayNome" style="display:none;"> 
                      <td width="14%" nowrap> <div align="right">Nome</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="nome" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o nome para pesquisa."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="40"/>
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 
					  </td>
                    </tr>

					<tr id="displayRazaoSoc" style="display:none;"> 
                      <td width="14%" nowrap> <div align="right">Razão Social</div></td>
                      <td>&nbsp; 
					  	<xfweb:field name="razaoSocial" type="text" active="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a Razão Social para pesquisa."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="40"/>
                          <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 
					  </td>
                    </tr>

					<tr  id="displayCpf" style="display:none;"> 
							<td width="16%" nowrap><div align="right">CPF</div></td>
							<td>&nbsp;                  		
								<xfweb:field name="cpf" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Favor informar o CPF."/>
									<xfweb:attribute name="mask" value="CPF"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="14"/>
									<xfweb:attribute name="value" value="${param.cpf}"/>
									<xfweb:attribute name="size" value="14"/>
								</xfweb:field> 
							</td>
                    </tr>

					<tr  id="displayPas" style="display:none;"> 
							<td width="16%" nowrap><div align="right">Passaporte</div></td>
							<td>&nbsp;                  		
								<xfweb:field name="passaporte" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Favor informar o Passaporte."/>
									<xfweb:attribute name="mask" value="TEXT"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="14"/>
									<xfweb:attribute name="value" value="${param.passaporte}"/>
									<xfweb:attribute name="size" value="14"/>
								</xfweb:field> 
							</td>
                    </tr>

					<tr  id="displayCnpj" style="display:none;"> 
							<td width="16%" nowrap><div align="right">CNPJ</div></td>
							<td>&nbsp;                  		
								<xfweb:field name="cnpj" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Favor informar o CNPJ."/>
									<xfweb:attribute name="mask" value="CNPJ"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="18"/>
									<xfweb:attribute name="value" value="${param.cnpj}"/>
									<xfweb:attribute name="size" value="18"/>
								</xfweb:field> 
							</td>
                    </tr>

					<tr  id="displayId" style="display:none;"> 
							<td width="16%" nowrap><div align="right">Idenficação Estrangeira</div></td>
							<td>&nbsp;                  		
								<xfweb:field name="identificacaoEstrangeira" type="text" active="no"> 
									<xfweb:attribute name="validationmsg" value="Favor informar a Identificação Estrangeira."/>
									<xfweb:attribute name="mask" value="CNPJ"/>
									<xfweb:attribute name="required" value="no"/>
									<xfweb:attribute name="maxlength" value="20"/>
									<xfweb:attribute name="value" value="${param.identificacaoEstrangeira}"/>
									<xfweb:attribute name="size" value="20"/>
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
<script>
if (document.getElementById('tipoPessoa').options[document.getElementById('tipoPessoa').options.selectedIndex]!=0){
	if (document.getElementById('tipoPessoa').options[document.getElementById('tipoPessoa').options.selectedIndex].value=="PF"){
		document.all['displayCpf'].style.display = "block";
		document.all['displayPas'].style.display = "block";
		document.all['displayNome'].style.display = "block";	
	}else if (document.getElementById('tipoPessoa').options[document.getElementById('tipoPessoa').options.selectedIndex].value=="PJ"){
		document.all['displayCnpj'].style.display = "block";
		document.all['displayId'].style.display = "block";
		document.all['displayRazaoSoc'].style.display = "block";	
	}
}
</script>
</xfweb:template>