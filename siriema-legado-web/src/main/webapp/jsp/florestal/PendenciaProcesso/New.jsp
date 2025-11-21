<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<xfweb:template>
<xfweb:security type="REQUEST" action="INSERTUNIQUENAME" notification="yes">
<html>
<head>
	<title>Nova Pend&ecirc;ncia do Processo</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>

	<script language="JavaScript" type="text/javascript" src="js/Documento.js"></script>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<script>
    window.onunload = refreshParent;
    function refreshParent() {
        var pos = window.opener.location.href.indexOf('&numeroAba=');
        var numeroAba = '7';

        if(pos != -1) {
            window.opener.location.href = window.opener.location.href.substring(0, pos) + "&numeroAba=" + numeroAba;
        } else {
            window.opener.location.href += "&numeroAba=" + numeroAba;
        }
    }

</script>



<xfweb:form model="PendenciaProcesso" facade="FacadeInsertPendenciaProcesso" controller="cUPLOAD" type="MULTIPART"  destiny="core/CloseWindow.jsp">
<script>
function save() {
    var pos = location.href.indexOf('&numeroAba=');
    var numeroAba = '7';
    if (pos != -1){
        window.opener.location.href = window.opener.location.href.substring(0, pos) + "&numeroAba=" + numeroAba;
    }else {
        window.opener.location.href += "&numeroAba=" + numeroAba;
	}
	xFWeb.formSubmit('FacadeInsertPendenciaProcesso');
}

</script>	
	<xfweb:field name="pkProcesso" type="hidden"> 
	  <xfweb:attribute name="value" value="${param.pkProcesso}"/>
	</xfweb:field>
	
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnSave"/>
						<xfweb:attribute name="caption" value="Salvar"/>
						<xfweb:attribute name="description" value="Salvar e Fechar"/>			
						<xfweb:attribute name="icon"  value="icon_save.svg"/>
						<xfweb:attribute name="action" value="save();"/>								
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
          <td align="left" nowrap background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
            <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Nova Pend&ecirc;ncia do Processo </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
<!--             <table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                    <td width="91%" align="center"> Documentos </td>
                    <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
              </tr>
            </table>  -->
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
	                      <td width="16%" nowrap> <div align="right">T&iacute;tulo&nbsp;</div></td>
	                      <td>&nbsp; 
					  	                 		
					  	    <xfweb:field name="titulo" type="text"> 
	                          <xfweb:attribute name="validationmsg" value="Informe o título da pendência"/>
	                          <xfweb:attribute name="mask" value="TEXT"/>
	                          <xfweb:attribute name="required" value="yes"/>
	                          <xfweb:attribute name="maxlength" value="80"/>
	                          <xfweb:attribute name="size" value="70"/>
							  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
	                        </xfweb:field> 
	
						  </td>
	                    </tr>
	
	                    <tr> 
	                      <td width="16%" nowrap> <div align="right">Descri&ccedil;&atilde;o&nbsp;</div></td>
	                      <td>&nbsp; 
					  	                 		
							<xfweb:field name="descricao" type="textarea"> 
								<xfweb:attribute name="validationmsg" value="Informe campo Descrição"/>
								<xfweb:attribute name="mask" value="TEXT"/>
								<xfweb:attribute name="required" value="no"/>
								<xfweb:attribute name="rows" value="25"/>
								<xfweb:attribute name="cols" value="120"/>
								<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
							</xfweb:field> 
	
						  </td>
	                    </tr>
				    <tr> 
                      <td width="16%" nowrap> <div align="right">Informar p/Email?&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="enviarEmail" type="select-one" load="no"> 
						  <xfweb:attribute name="validationmsg" value="Informe se Será Enviado um email Alertando sobre a Pendência aos Participantes"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
	  					  <xfweb:attributes-options>
							<xfweb:option text="SIM" value="0" />
							<xfweb:option text="NAO" value="1" />
	  					  </xfweb:attributes-options>
                        </xfweb:field> 

					  </td>
                    </tr>
	                    
	                  </table>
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
	
	<!-- DIV TAB - DOCUMENTO -->
 <!-- 	<div id="tabDados_2" class="tabDataDiv"> --> 
<!--  include file="Documento.jsp"%> -->
<!-- 	</div>  -->  
<!-- / DIV TAB -->



</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:security>
</xfweb:template>
