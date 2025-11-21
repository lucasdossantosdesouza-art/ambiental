<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<xfweb:template>
<head>
	<title>Nova Licen&ccedil;a</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<xfweb:method name="itensRelatorio" method="TipoProcessoReport.findAllByProcesso" sort="report.name" pagesize="9999">
	<xfweb:filter name="fkProcesso" value="${pkProcesso}" type="Integer" />
</xfweb:method>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Licenca" facade="FacadeInsertLicenca" destiny="core/CloseWindow.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Salvar"/>
						<xfweb:attribute name="description" value="Salvar e Fechar"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
					  </xfweb:xfaces>
		  			</td>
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

<!-- TABs -->	
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Nova Licen&ccedil;a </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
            
          </td>
        </tr>
      </table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td>--%>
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
<div id="tabDados_1" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
                <table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
                    <tr> 
                     <!-- Desabilitado a Numeração Manual 
                      <td width="16%" nowrap> <div align="right">N&uacute;mero&nbsp;</div></td>
                      <td>&nbsp;  
				  	  <!--   <xfweb:field name="numero" type="text" load="no">  
                      <!--   <xfweb:attribute name="validationmsg" value="Informe o número da licença"/>  
                      <!--    <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>  
                      <!--    <xfweb:attribute name="required" value="no"/>  
                      <!--    <xfweb:attribute name="maxlength" value="80"/>  
                      <!--    <xfweb:attribute name="value" value="${novoNumeroLicenca}"/>  
                      <!--    <xfweb:attribute name="size" value="15"/>  
                      <!--  </xfweb:field> 
 						
 						<!-- Apenas a Opção de Numeração Automática ficará disponível -->
              <!--      <td width="16%" nowrap> <div align="right">Numeração Automática&nbsp;</div></td>
    	      <!--           <td>&nbsp;  
			  <!--		  	    <xfweb:field name="numeroSequencial" type="checkbox" active="yes" load="no"> 
              <!--           <xfweb:attribute name="validationmsg" value=""/>
              <!--            <xfweb:attribute name="mask" value="TEXT"/>
              <!--            <xfweb:attribute name="value" value="1"/>
              <!--            <xfweb:attribute name="required" value="yes"/>
              <!--            <xfweb:attribute name="maxlength" value="80"/>
              <!--            <xfweb:attribute name="size" value="20"/>
	          <!--            <xfweb:attribute name="checked" value="1"/>
              <!--         </xfweb:field><br>
			  <!-- --></td>
					  <xfweb:field name="numeroSequencial" type="hidden" active="yes" load="no">
						<xfweb:attribute name="value" value="1"/>
		              </xfweb:field>
					  
                    </tr>
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Data Expedi&ccedil;&atilde;o&nbsp;</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="dataExpedicao" type="date"> 
                          <xfweb:attribute name="validationmsg" value="Informe a data de expedição da licença"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Data Validade&nbsp;</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="dataValidade" type="date"> 
                          <xfweb:attribute name="validationmsg" value="Informe a data de validade da licença"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                        </xfweb:field> 

   				  	    <xfweb:field name="perpetuo" type="checkbox" active="yes" load="no"> 
                          <xfweb:attribute name="validationmsg" value=""/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="value" value="1"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="20"/>
	                      <xfweb:attribute name="checked" value=""/>
                        </xfweb:field>&nbsp; Sem Data de Validade<br>
                        
					  </td>
                    </tr>
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Ano Validade&nbsp;</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="anoValidade" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a quantidade de anos válidos da licença"/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="2"/>
                          <xfweb:attribute name="size" value="4"/>
                        </xfweb:field> 
					  </td>
                    </tr>
                    
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Rel&aacute;torio &nbsp;</div></td>
                      <td>&nbsp;
                      
						<xfweb:field name="relatorio.pkReport" type="select-one"> 
							<xfweb:attribute name="validationmsg" value="Informe um relátorio para está licença."/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="style" value="width: 323px"/>
							<xfweb:attribute name="id" value="pkReport"/>
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attributes-method method="itensRelatorio" value="report.pkReport" text="report.name"/>
						</xfweb:field>
					  </td>
                    </tr>
                    
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Observa&ccedil;&atilde;o&nbsp;</div></td>
                      <td>&nbsp; 
				  	    <xfweb:field name="observacoes" type="textarea"> 
                          <xfweb:attribute name="validationmsg" value="Informe a observa&ccedil;&atilde;o"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="rows" value="5"/>
						  <xfweb:attribute name="cols" value="75"/>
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
<xfweb:field name="processo.pkProcesso" type="hidden" load="no"> 
  <xfweb:attribute name="value" value="${pkProcesso}"/>
</xfweb:field> 

<c:if test="${not empty sessionScope.pkProcesso}">
	<c:set var="pkProcesso" value="<%=null %>" scope="session"/>
</c:if>  
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
