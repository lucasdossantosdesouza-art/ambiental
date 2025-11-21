<%@ page import="br.com.nexen.florestal.model.Licenca,java.util.*,br.com.nexen.xfweb.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%@ taglib tagdir="/WEB-INF/tags/processo" prefix="processo" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>

<xfweb:template>
<%
	//** RECUPERA a CARGA do PROCESSO (utilizado p/verificar a Carga, pois para Editar uma Condic.Especif. da Licença o Processo deve ver como null
	Integer pkProcessoCarga = new Integer(request.getParameter("pkProcesso"));
	Processo processoCarga = Processo.findByPrimaryKey(pkProcessoCarga);
	request.setAttribute("processoCarga", processoCarga);
%>

<head>
	<title> Editar Licença</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Licenca" facade="FacadeUpdateLicenca" destiny="core/CloseWindow.jsp">
		<xfweb:field name="processo.pkProcesso" type="hidden"> 
		  <xfweb:attribute name="value" value="${param.pkProcesso}"/>
		</xfweb:field>
		
		<xfweb:method name="condicionantesEspecifica" method="CondicionanteEspecifica.findCondicionanteEspecificaByLicenca" sort="numero" pagesize="9999">
			<xfweb:filter name="pkLicenca" type="Integer" value="${param.OId}"/>
		</xfweb:method>

		<xfweb:method name="itensRelatorio" method="TipoProcessoReport.findAllByProcesso" sort="report.name" pagesize="9999">
			<xfweb:filter name="fkProcesso" value="${param.pkProcesso}" type="Integer" />
		</xfweb:method>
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
                    <td width="91%" align="center"> Editar  Licenca </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
			<!-- CONDICIONANTE ESPECIFICA -->
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Condicionante Especifica </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>
            <!-- CONDICIONANTE ESPECIFICA -->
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
                      <td width="16%" nowrap> <div align="right">Número&nbsp;</div></td>
                      <td>&nbsp; <strong>${modelForm.numero}</strong>
					  </td>
   					  <xfweb:field name="numero" type="hidden" load="no">
						<xfweb:attribute name="value" value="${modelForm.numero}"/>
					  </xfweb:field>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Data Expedi&ccedil;&atilde;o&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="dataExpedicao" type="date"> 
                          <xfweb:attribute name="validationmsg" value="Informe a data de expedição da licença"/>
                          <xfweb:attribute name="mask" value="DATE"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Data Validade &nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="dataValidade" type="date"> 
                          <xfweb:attribute name="validationmsg" value="Informe a data de validade da licença"/>
                          <xfweb:attribute name="mask" value="DATE"/>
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
                          <c:if test="${empty modelForm.dataValidade}" >
                          	<xfweb:attribute name="checked" value="true"/>
                          </c:if>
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
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="16"/>
                        </xfweb:field> 

					  </td>
                    </tr>
                    
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Rel&aacute;torio &nbsp;</div></td>
                      <td>&nbsp;
                      
						<xfweb:field name="relatorio.pkReport" type="select-one"> 
							<xfweb:attribute name="validationmsg" value="Informe um relátorio para está licença."/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="no"/>
							<xfweb:attribute name="style" value="width: 357px"/>
							<xfweb:attribute name="id" value="pkReport"/>
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attributes-method method="itensRelatorio" value="report.pkReport" text="report.name"/>
						</xfweb:field>
					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Observacoes&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="observacoes" type="textarea"> 
                          <xfweb:attribute name="validationmsg" value="Informe o campo [Observacoes]."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="rows" value="5"/>
						  <xfweb:attribute name="cols" value="80"/>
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

<!-- Condicionante Especifica -->
<div id="tabDados_2" class="tabDataDiv">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							<%@ include file="/jsp/florestal/CondicionanteEspecifica/View.jsp" %>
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
</div>
<!-- FIM Condicionante Especifica -->
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>
