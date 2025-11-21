<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security type="REQUEST" action="INSERTUNIDADECONSERVACAO">

<xfweb:method name="tipos" method="TipoUnidadeConservacao.findAll" sort="nome" pagesize="99999"/>

<head>
	<title>Novo Unidade Conserva&ccedil;&atilde;o</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>

<% if(session.getAttribute("XFWEB_MESSAGE") == null){%>
		<script> 
			setCookie("ckmunicipios"," ",1);
		</script>
<%}%>

<script>

	function changeTI(valor){
		if (valor == '1'){
			document.getElementById('trSituacaoTI').style.display='block';
		}else{
			document.getElementById('trSituacaoTI').style.display='none';
		}
	} 

	function fechar(){
		setCookie("ckmunicipios"," ",1);
		window.close();
	}

</script>

<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<xfweb:form model="UnidadeConservacao" facade="FacadeInsertUnidadeConservacao" controller="cUPLOAD" type="MULTIPART" destiny="core/CloseWindow.jsp">

<xfweb:field name="active" type="hidden"> 
  <xfweb:attribute name="value" value="1"/>
</xfweb:field> 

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
						<xfweb:attribute name="action" value="fechar();"/>	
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
            <table width="230" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Nova Unidade de Conserva&ccedil;&atilde;o </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
              </tr>
            </table>     
			<table width="230" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
              <tr onClick="xFWeb.Tab(this,'tabDados',2)" id="tabAba_2"> 
                <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
                    <td width="91%" align="center"> Munic&iacute;pios </td>
                    <%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>--%>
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

<!-- DIV TAB - DADOS DA UC-->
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
						<td width="35%"> <div align="right">Terra Ind&iacute;gena&nbsp;</div></td>
						<td>&nbsp;
							<xfweb:field name="terraIndigena" type="select-one"> 
								<xfweb:attribute name="mask" value="SELECTED"/>
								<xfweb:attribute name="required" value="yes"/>
								<xfweb:attributes-options>
									<xfweb:option text="NÃO" value="0"/>
									<xfweb:option text="SIM" value="1"/>
								</xfweb:attributes-options>
								<xfweb:attribute name="onchange" value="changeTI(this.value);"/>
							</xfweb:field> 			    
						</td>
					</tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Nome&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="nome" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o nome da unidade de conservação."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 

					  </td>
                    </tr>
					

					<tr id="trSituacaoTI" style="display:none">  
						<td width="16%" nowrap> <div align="right">Situa&ccedil;&atilde;o da Terra Ind&iacute;gena&nbsp;</div></td>
						<td>&nbsp;              		
							<xfweb:field name="situacaoTI" type="select-one"> 
							<xfweb:attribute name="validationmsg" value="Informe a denominação da unidade de conservação."/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="yes"/>
							<xfweb:attributes-options>
								<xfweb:option text="A IDENTIFICAR" value="0"/>
								<xfweb:option text="IDENTIFICADA" value="1"/>
								<xfweb:option text="DECLARADA" value="2"/>
								<xfweb:option text="DELIMITADA" value="3"/>
								<xfweb:option text="HOMOLOGADA" value="4"/>
								<xfweb:option text="REGISTRADA" value="5"/>
								<xfweb:option text="RESERVADA/DOMINIAIS" value="6"/>
							</xfweb:attributes-options>
							</xfweb:field> 
						</td>
					</tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Categoria&nbsp;</div></td>
                      <td>&nbsp; 				  	                 		
				  	    <xfweb:field name="tipoUnidadeConservacao.pkTipoUnidadeConservacao" type="select-one"> 
                          <xfweb:attribute name="validationmsg" value="Informe o tipo de unidade de conservação."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attributes-method method="tipos" text="nome" value="pkTipoUnidadeConservacao" />
                        </xfweb:field> 
					  </td>
                    </tr>    

                    <tr> 
                      <td width="16%" nowrap> <div align="right">&Acirc;mbito&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="ambito" type="select-one"> 
                          <xfweb:attribute name="validationmsg" value="Informe a denominação da unidade de conservação."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attributes-options>
							<xfweb:option text="MUNICIPAL" value="0"/>
							<xfweb:option text="ESTADUAL" value="1"/>
							<xfweb:option text="FEDERAL" value="2"/>
						  </xfweb:attributes-options>
                        </xfweb:field> 

					  </td>
                    </tr>          

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Grupo&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="grupo" type="select-one"> 
                          <xfweb:attribute name="validationmsg" value="Informe a categoria da unidade de conservação."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attributes-options>
							<xfweb:option text="PROTEÇÃO INTEGRAL" value="0"/>
							<xfweb:option text="USO SUSTENTÁVEL" value="1"/>
						  </xfweb:attributes-options>
                        </xfweb:field> 

					  </td>
                    </tr>
                    
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Domínio&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="dominioUnidadeConservacao" type="select-one"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Domínio de Unidade de Conservação."/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attributes-options>
							<xfweb:option text="Público" value="0"/>
							<xfweb:option text="Privado" value="1"/>
						  </xfweb:attributes-options>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">&Aacute;rea Total&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="area" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe a área da unidade de conservação."/>
                          <xfweb:attribute name="mask" value="REAL"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="13"/>
                          <xfweb:attribute name="size" value="13"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Org&atilde;o&nbsp; Gestor</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="orgao" type="text"> 
                          <xfweb:attribute name="validationmsg" value="Informe o nome Órgão Gestor"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="70"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right"> Arquivo Shape&nbsp; <font color="#124d80"><b>.shp</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileSHP" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o arquivo shape .shp da unidade de conservação."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Arquivo SHX&nbsp; <font color="#124d80"><b>.shx</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileSHX" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o arquivo shape .shx da unidade de conservação."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Arquivo Shape&nbsp; <font color="#124d80"><b>.dbf</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileDBF" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o arquivo shape .dbf da unidade de conservação."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap>&nbsp;</td>
					  <td style="padding:6px;">&nbsp;<font color="#124d80"><b>* Os arquivos shape devem estar em projeção geográfica SAD69 lat/long.</td>
                    </tr>

					<tr> 
						<td width="16%" nowrap> <div align="right">Descri&ccedil;&atilde;o&nbsp;</div></td>
						<td>&nbsp; 	
							<xfweb:field name="descricao" type="textarea"> 
								<xfweb:attribute name="validationmsg" value="Informe a descrição do papel de processo."/>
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
<!-- / DIV TAB - DADOS DA UC-->

<!-- DIV TAB - MUNICIPIOS-->
<div id="tabDados_2" class="tabDataDiv">
	<%@ include file="Municipios.jsp"%>
</div>
<!-- / DIV TAB - MUNICIPIOS-->

</xfweb:form>

</body>
</html>

<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->

</xfweb:security>
</xfweb:template>
