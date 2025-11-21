<html>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,br.com.nexen.florestal.model.detalhe.*, java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>


<xfweb:template>
<head>
	<title>Novo Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<script language="JavaScript">
	function voltar(){
		document.getElementById('XFWEB_FACADE').value = 'FacadeProcessoVoltarEtapa1';
		document.getElementById('XFWEB_DESTINY').value = 'externo/Processo/Etapa1.jsp';
		xFWeb.formSubmit('FacadeProcessoEtapa2');
	}
</script>

<body bgcolor="#FFFFFF" text="#000000"
	leftmargin="0" topmargin="0" marginwidth="0" marginheight="0"  onload="loadLabels();">

<script type="text/javascript">
	
	function loadLabels() {
		if(document.getElementById('unidadeMedidaReflorestamento') != null) {
			changeUnidadeR();	
		}
		
		if(document.getElementById('unidadeMedidaPlantio') != null) {
			changeUnidadeL();	
		}
	}
	
	function changeUnidadeR() {
		var tipo = document.getElementById('unidadeMedidaReflorestamento').value;
		
		if(tipo == '0'){
			document.getElementById("labelVolumeMensurado").innerHTML = "Volume Mensurado(m3): ";
			document.getElementById("labelTotalCorte").innerHTML = "Volumetria Total do Corte(m3): ";
		} else if(tipo == '1'){
			document.getElementById("labelVolumeMensurado").innerHTML = "Quantidade Mensurada(Estirpe): ";
			document.getElementById("labelTotalCorte").innerHTML = "Quantidade Total do Corte(Estirpe): ";
		} else if(tipo == '2'){
			document.getElementById("labelVolumeMensurado").innerHTML = "Quantidade Mensurada(Kg): ";
			document.getElementById("labelTotalCorte").innerHTML = "Quantidade Total do Corte(Kg): ";
		} else if(tipo == '3'){
			document.getElementById("labelVolumeMensurado").innerHTML = "Volume Mensurado(l): ";
			document.getElementById("labelTotalCorte").innerHTML = "Volumetria Total do Corte(l): ";
		} else {
			document.getElementById("labelVolumeMensurado").innerHTML = "Volume Mensurado(m3): ";
			document.getElementById("labelTotalCorte").innerHTML = "Volumetria Total do Corte(m3): ";
		}
 	}
	
	function changeUnidadeL() {
		var tipo = document.getElementById('unidadeMedidaPlantio').value;

		if(tipo == '0'){
			document.getElementById("labelVolumetria").innerHTML = "Volumetria Prevista (m3): ";
		} else if(tipo == '1'){
			document.getElementById("labelVolumetria").innerHTML = "Quantidade Prevista (Estirpe): ";
		} else if(tipo == '2'){
			document.getElementById("labelVolumetria").innerHTML = "Quantidade Prevista (Kg): ";
		} else if(tipo == '3'){
			document.getElementById("labelVolumetria").innerHTML = "Volumetria Prevista (l): ";
		} else {
			document.getElementById("labelVolumetria").innerHTML = "Volumetria Prevista (m3): ";
		}
	}
	
	
</script>

<xfweb:form model="Processo" facade="FacadeProcessoEtapa2" destiny="externo/Processo/Etapa3.jsp">
<!-- MENU -->
<table id="toolbar" cellspacing="0">
	<tr>
		<td> 
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnVoltar"/>
					  	<xfweb:attribute name="id" value="voltar"/>
					  	<xfweb:attribute name="caption" value="Voltar"/>
						<xfweb:attribute name="description" value="Voltar Etapa"/>			
						<xfweb:attribute name="icon" value="icon_circle_triangle_left.svg"/>
						<xfweb:attribute name="action" value="voltar();"/>
					  </xfweb:xfaces>
		  			</td>
					<td>
					  <xfweb:xfaces name="menu.submit">
					  	<xfweb:attribute name="name" value="btnSave"/>
					  	<xfweb:attribute name="id" value="proximo"/>
						<xfweb:attribute name="caption" value="Próximo"/>
						<xfweb:attribute name="description" value="Próxima Etapa"/>			
						<xfweb:attribute name="icon" value="button_forward.gif"/>						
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
    <td> 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr> 
				<td align="left" nowrap > 
					<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
						<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
							<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
							<td width="91%" align="center"> 2ª Etapa </td>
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
          <%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB -->	
	<div id="tabDados_1" class="tabDataDiv" >
    	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
					<tr>
						<td> 
							<table style="background:#eeeeee;border-left:0pt gray solid;border-right:0pt gray solid;border-bottom:0pt gray solid;" width="100%" border="0" cellspacing="0" cellpadding="2" align="center">
							    <c:catch var="catchException">
									<c:forEach items="${blocos}" var="item">
										<c:import url="${item.url}New.jsp"></c:import>
									</c:forEach>
								</c:catch>
								<c:if test = "${catchException!=null}">
									 <strong>Bloco de Detalhamento Ainda não Criado para o Sistema!!!<br>
									Favor Contate o Administrador do Sistema!<br></strong>
								</c:if>
							</table>
						</td>
    				</tr>
    			</table>
    		</td>
    		<td width="10">&nbsp;</td>
    	</tr>
    	</table>
    </div>
    <!-- DIV TAB -->
	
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
