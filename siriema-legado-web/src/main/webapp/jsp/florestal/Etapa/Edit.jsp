<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.XContext"%>
<xfweb:template>
<xfweb:security module="#1077" action="UPDATEETAPA" notification="yes">
<head>
	<title> Editar  Etapa</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>

	<script language="JavaScript" type="text/javascript" src="js/Evento.js"></script>
	<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath}/jsp/core/js/Cookies.js"></script>
	<script language="JavaScript">
		function salvar() 
		{	
			var valido = validaCentros();
			if(valido){
				selecionaCentros();
				xFWeb.formSubmit('FacadeUpdateEtapa');
			}
        }
	</script>
	<%	
	    Integer pkEtapa = new Integer(request.getParameter("OId"));
	    Etapa etapaEdit = Etapa.findByPrimaryKey(pkEtapa);
		Fluxo fluxo = etapaEdit.getFluxo();
	    Iterator iEtapas = fluxo.getEtapas();
	    boolean existePreProcesso = false;  
	    while(iEtapas.hasNext()){
		  Etapa etapa = (Etapa)iEtapas.next();	
		  if (etapa.getTipo().intValue()==Etapa.PRE_PROCESSO){
		     existePreProcesso = true;
		  }	
	    }
		String OId = "";
		if (request.getParameter("OId") != null && !request.getParameter("OId").equalsIgnoreCase("") && !request.getParameter("OId").equals("null")){
			OId = request.getParameter("OId");
		}
	%>
</head>
<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Etapa" facade="FacadeUpdateEtapa" destiny="core/CloseWindow.jsp">
<xfweb:field name="pkEtapa" type="hidden">
	<xfweb:attribute name="value" value="${param.OId}" />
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
						<xfweb:attribute name="action" value="salvar()"/>	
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
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Editar  Etapa </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>
			<table width="150" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center"> Centros de Informa&ccedil;&atilde;o</td> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
              </tr> 
            </table>
			<table width="100" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData"> 
              <tr onClick="xFWeb.Tab(this,'tabDados',3)" id="tabAba_3"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
                <td width="91%" align="center"> Eventos</td> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td> --%>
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
                      <td width="16%" nowrap> <div align="right">Nome&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="nome" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o nome da etapa"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Tipo&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="tipo" type="select-one"> 
                          <xfweb:attribute name="validationmsg" value="Informe o o tipo da etapa"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="size" value="70"/>
						  <xfweb:attributes-options>
							<% if(!existePreProcesso || etapaEdit.getTipo() == Etapa.PRE_PROCESSO){%>
							<xfweb:option text="PRÉ-PROCESSO" value="<%=String.valueOf(Etapa.PRE_PROCESSO) %>"/>
							<%}%>
							<xfweb:option text="UNIDADE DE CONSERVACAO" value="<%=String.valueOf(Etapa.UNIDADE_CONSERVACAO) %>"/>
							<xfweb:option text="VISTORIA" value="<%=String.valueOf(Etapa.VISTORIA) %>"/>
							<xfweb:option text="TRANSIÇÃO" value="<%=String.valueOf(Etapa.TRANSICAO) %>"/>
							<xfweb:option text="ARQUIVAMENTO DEFERIDO" value="<%=String.valueOf(Etapa.ARQUIVO_DEFERIDO) %>"/>
							<xfweb:option text="ARQUIVAMENTO INDEFERIDO" value="<%=String.valueOf(Etapa.ARQUIVO_INDEFERIDO) %>"/>
							<xfweb:option text="CONCLUÍDO" value="<%=String.valueOf(Etapa.CONCLUIDO) %>"/>
						  </xfweb:attributes-options>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Prazo&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="prazo" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o prazo máximo da etapa (em dias)"/>
                          <xfweb:attribute name="mask" value="POSITIVE_INTEGER"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="7"/>
                          <xfweb:attribute name="size" value="5"/>
                        </xfweb:field> 

					  </td>
                    </tr>

					<tr> 
                      <td width="16%" nowrap> <div align="right">Encaminhamento&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="pessoal" type="select-one"> 
                          <xfweb:attribute name="validationmsg" value="Informe o campo ativo"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="optiontitle" value="" />
                          <xfweb:attribute name="size" value="70"/>
						  <xfweb:attributes-options>
							<xfweb:option text="DISPONÍVEL PARA O CENTRO DE INFORMAÇÃO" value="0"/>
							<xfweb:option text="OBRIGATÓRIO" value="1"/>
							<xfweb:option text="OPCIONAL" value="2"/>
						  </xfweb:attributes-options>
                        </xfweb:field> 

					  </td>
                    </tr>
                
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Descri&ccedil;&atilde;o&nbsp;</div></td>
                      <td>&nbsp; 

						  <xfweb:field name="descricao" type="text">
							  <xfweb:attribute name="validationmsg" value="Informe a descrição do papel de processo"/>
							  <xfweb:attribute name="mask" value="TEXT"/>
							  <xfweb:attribute name="required" value="no"/>
							  <xfweb:attribute name="maxlength" value="1000"/>
							  <xfweb:attribute name="size" value="90"/>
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
<!-- DIV TAB - CENTROS DE INFORMAÇÃO-->
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="EtapaCentroInformacao.jsp"%>
</div>
<!-- / DIV TAB - CENTROS DE INFORMAÇÃO-->
<!-- DIV TAB - EVENTOS-->
<div id="tabDados_3" class="tabDataDiv">
	<%@ include file="EtapaEvento.jsp"%>
</div>
<!-- / DIV TAB - EVENTOS-->
</xfweb:form>
<!-- SELECIONA O TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
	<%if(session.getAttribute("XFWEB_MESSAGE") == null){ %>
		setCookie("ckcentros"," ",1);
		setCookie("ckparametros"," ",1);
	<%} %>
	recuperaCookie();
	recuperaCookieEvento();
</script>
<!-- / SELECIONA O TAB -->
<script language="JavaScript" type="text/javascript" src="js/CentroInformacao.js"></script>

<script language="JavaScript" type="text/javascript">
    var inputNome = document.getElementById('nome_on');
    inputNome.addEventListener('blur', function () {
        const valor = inputNome.value;
        putNome(valor);
    });

    var inputTipo = document.getElementById('tipo_on');
    inputTipo.addEventListener('blur', function () {
        const valor = inputTipo.value;
        putTipo(valor);
    });

    var inputPessoal = document.getElementById('pessoal_on');
    inputPessoal.addEventListener('blur', function () {
        const valor = inputPessoal.value;
        putPessoal(valor);
    });

    var inputPrazo = document.getElementById('prazo_on');
    inputPrazo.addEventListener('blur', function () {
        const valor = inputPrazo.value;
        putPrazo(valor);
    });

    var inputDesc = document.getElementById('descricao_on');
    inputDesc.addEventListener('blur', function () {
        const valor = inputDesc.value;
        putDescricao(valor);
    });


</script>

</body>
</html>
</xfweb:security>
</xfweb:template>
