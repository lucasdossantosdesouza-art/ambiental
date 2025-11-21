<%@ page import="br.com.nexen.xfweb.util.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<head>
<title>Relatório de TMFs impressas por período</title>
<style>
	BODY { border: 0; margin: 0; cursor: default; }
	</style>
<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<script>

	var dataAtual = new Date();
	var dataComeco = '01/07/2008';
	var mes = dataAtual.getMonth()+1;
	if(mes == 1 || mes == 2 || mes == 3 || mes == 4 || mes == 5 || mes == 6 || mes == 7 || mes == 8 || mes == 9){
		mes = "0"+mes;
	}
	
	var data = dataAtual.getDate()+"/";
	data += mes+"/";
	data += ""+dataAtual.getFullYear();
	
	function validaData(){
		var dataIni = document.getElementById("dtInicio").value;
		var dataFim = document.getElementById("dtFim").value;
		var dtIni = new Date();
		dtIni.setDate(dataIni.substring(0,2));
		dtIni.setMonth(dataIni.substring(3,5));
		dtIni.setFullYear(dataIni.substring(6,10));
		var dtFim = new Date();
		dtFim.setDate(dataFim.substring(0,2));
		dtFim.setMonth(dataFim.substring(3,5));
		dtFim.setFullYear(dataFim.substring(6,10));
		if (dtIni > dtFim){
			util.WindowExclamation("A data final deve ser maior ou igual a data de início.");
			return false;
		}
		return true;
	}

	function gerarRelatorio(){	
		var datainicio = document.getElementById("dtInicio").value;
		var datafim = document.getElementById("dtFim").value;
		if (validaData()){
			if(datainicio != '' && datafim != ''){	xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId='+document.getElementById("ReportId").value+'&dtInicio_on='+datainicio+'&dtFim_on='+datafim);
			}else{	xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId='+document.getElementById("ReportId").value+'&dtInicio_on='+dataComeco+'&dtFim_on='+data);
			}
		}
		/*if (validaData()){
			xFWeb.openWindow(950,700,'../../servlet/xreportcontroller?ReportId='+document.getElementById("ReportId").value+'&dtInicio_on='+document.getElementById("dtInicio").value+'&dtFim_on='+document.getElementById("dtFim").value);
		}*/
	}

 </script>
 <xfweb:form model="Report" facade="facadeInsert" controller="xreportcontroller" destiny="core/CloseWindow.jsp">
<xfweb:field name="ReportId" type="hidden" active="no" load="no"> 
  <xfweb:attribute name="id" value="ReportId"/>
  <xfweb:attribute name="value" value="REQUEST.OId"/>
</xfweb:field> 
<!-- MENU -->

<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
        <td><img src="../../core/theme/Default/pix.gif" width="3" height="1"></td>
        <td>
		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnNew"/>
			<xfweb:attribute name="caption" value="Gerar Relatório"/>
			<xfweb:attribute name="description" value="Gerar Relatório"/>
			<xfweb:attribute name="action" value="gerarRelatorio()"/>
			<xfweb:attribute name="icon" value="icon_details.svg"/>
		  </xfweb:xfaces>
		</td>
		<td>
		  <xfweb:xfaces name="menu.button">
			<xfweb:attribute name="name" value="btnCancel"/>
			<xfweb:attribute name="caption" value="Fechar"/>
			<xfweb:attribute name="description" value="Cancelar e Fechar"/>			
			<xfweb:attribute name="action" value="window.close()"/>			
			<xfweb:attribute name="icon"  value="icon_close.svg"/>
		  </xfweb:xfaces>
		</td>		
        <td><img height=20 src="../../core/theme/Default/Icons/button_seperator.gif" width=12 align=absMiddle></td>
        <td>

		  <xfweb:xfaces name="menu.button">
		  	<xfweb:attribute name="name" value="btnRefresh"/>
            <xfweb:attribute name="caption" value="Atualizar"/>
			<xfweb:attribute name="description" value="Atualizar Página"/>			
			<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
			<xfweb:attribute name="icon"  value="icon_update.svg"/>
		  </xfweb:xfaces>
		</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->
  <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
    <tr> 
      <td colspan="3"><img src="../../core/theme/Default/pix.gif" height="5"></td> 
    </tr> 
    <tr> 
      <td width="10">&nbsp;</td> 
      <td> <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr>
          <td align="left" nowrap background="../../core/theme/Default/Tabs/tab_top_background_runner.gif"><table width="290" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(tabAba,tabDados,1)" id="tabAba">
                <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
                <td width="91%" align="center"> Filtro </td>
                <td width="3%"><img src="../../core/theme/Default/pix.gif" height="24" width="16"></td>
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
      </table></td> 
      <td width="10">&nbsp;</td> 
    </tr> 
  </table> 

  <div id="tabDados" class="tabDataDivActive"> 
    <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
      <tr> 
        <td width="10">&nbsp;</td> 
        <td> <table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center"> 
            <tr> 
              <td> <table width="100%" border="0" cellspacing="2" cellpadding="0" align="left"> 
                    <tr> 
                      <td width="4%"  nowrap> <div align="left">Data de &nbsp;</div></td>
                      <td width="96%"   align="left" colspan="3">	
						<xfweb:field name="dtInicio" type="date" active="no" load="no"> 
						  <xfweb:attribute name="validationmsg" value="Informe a data de cadastro inicial"/>
  						  <xfweb:attribute name="id" value="dtInicio"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="mask" value="DATE"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> &nbsp; a &nbsp; 
						<xfweb:field name="dtFim" type="date" active="no" load="no"> 
 						  <xfweb:attribute name="id" value="dtFim"/>
						  <xfweb:attribute name="validationmsg" value="Informe a data de cadastro final"/>
						  <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="mask" value="DATE"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
  					  </td>
					</tr>						
                </table></td> 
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
  </div> 

<input style="width:0px;height:0px;position:absolute; left:-10px; top:-10px;" name="tmpSubmitOculto" value="" align="left" type="submit"> 
</xfweb:form>
</body>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab(tabAba,tabDados,1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->

</html>
</xfweb:template>
