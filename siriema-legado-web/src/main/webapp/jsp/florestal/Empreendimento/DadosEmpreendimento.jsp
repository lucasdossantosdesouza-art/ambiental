<%  
	String urlSHP = "";
	String urlDBF = "";
	String urlSHX = "";
	String urlMapa = "";
	Integer OId = null;

	if (request.getParameter("OId") != null && !request.getParameter("OId").equals("null")){
		OId = new Integer(request.getParameter("OId"));
		urlSHP = empreendimento.getShapeFileSHP();
		urlDBF = empreendimento.getShapeFileDBF();	
		urlSHX = empreendimento.getShapeFileSHX();
	}
%>

<script type="text/javascript">
    /*
     * USER DEFINED FUNCTIONS
     */

    window.initProgress = function() {
        Element.show('progressMsg');
    };

    window.resetProgress = function(request) {
        Effect.Fade('progressMsg');
    };

    window.reportError = function() {
        $('errorMsg').innerHTML = "AjaxTag busted!";
        Element.show('errorMsg');
        setTimeout("Effect.DropOut('errorMsg')", 2500);
    };

</script>

<!-- script do cpf cnpj aqui  -->

<c:set var="constanteCPF" value="<%=Pessoa.CPF %>" ></c:set>
<c:set var="constanteCNPJ" value="<%=Pessoa.CNPJ %>" ></c:set>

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
					  <xfweb:attribute name="validationmsg" value="Informe um Nome para o Empreendimento. Exemplo: SUPRESSAO VEGETAL NA FAZENDA SANTA RITA"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="nome" />
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="size" value="70"/>
					  <xfweb:attribute name="maxlength" value="80"/>
					  <xfweb:attribute name="value" value="${param.nome}" />
					  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
					</xfweb:field> 

				  </td>
				</tr>
				
				<!-- AQUI A CONSULTA DE CPF E CNPJ DO RESPONSAVEL PELO EMPREENDIMENTO -->
				
				<tr> 
				  <td width="16%" nowrap> <div align="right">Valor do Investimento&nbsp;</div></td>
				  <td>&nbsp; 
					<xfweb:field name="investimento" type="text"> 
					  <xfweb:attribute name="validationmsg" value="Informe o Valor do Investimento."/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="investimento" />
					  <xfweb:attribute name="mask" value="REAL"/>
					  <xfweb:attribute name="maxlength" value="20"/>
					  <xfweb:attribute name="size" value="15"/>
					  <xfweb:attribute name="value" value="${param.investimento}" />
					</xfweb:field>
				  </td>
				</tr>


				<tr> 
				  <td width="16%" nowrap> <div align="right">Tipo(Atividade)&nbsp;</div></td>
				  <td>&nbsp; 		
					<xfweb:field name="tipoEmpreendimento.pkTipoEmpreendimento" type="select-one"> 
					  <xfweb:attribute name="optiontitle" value=""/>
					  <xfweb:attribute name="value" value="${param.tipoEmpreendimento}"/>
					  <xfweb:attribute name="validationmsg" value="Informe o Tipo (Atividade) do Empreendimento."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="style" value="width: 490px"/>
					  <xfweb:attribute name="id" value="tipoEmpreendimento.pkTipoEmpreendimento"/>
					  <xfweb:attributes-model method="TipoEmpreendimento.findAll" text="nome" value="pkTipoEmpreendimento"/>
					</xfweb:field> 
				  </td>
				</tr>


				<tr> 
				  <td width="16%" nowrap> <div align="right">Situa&ccedil;&atilde;o&nbsp;</div></td>
				  <td>&nbsp; 		
					<xfweb:field name="situacaoEmpreendimento.pkSituacaoEmpreendimento" type="select-one"> 
					  <xfweb:attribute name="optiontitle" value=""/>
					  <xfweb:attribute name="value" value="${param.situacaoEmpreendimento}"/>
					  <xfweb:attribute name="validationmsg" value="Informe a Situação do Empreendimento/Atividade. Para as Atividades Florestais INSTALADO = Atividade JÁ REALIZADA. PLANEJADO = Atividade A REALIZAR"/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="yes"/>
					  <xfweb:attribute name="id" value="situacaoEmpreendimento.pkSituacaoEmpreendimento"/>
					  <xfweb:attributes-model method="SituacaoEmpreendimento.findAll" text="nome" value="pkSituacaoEmpreendimento"/>
					</xfweb:field> 
				  </td>
				</tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Arquivo Shape&nbsp; <font color="#124d80"><b>.shp</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileSHP" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Arquivo Shape .shp do Empreendimento."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="id" value="shapeFileSHP" />
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>
                        <c:if test='${not empty  modelForm.shapeFileSHP}'>
							<a href="${modelForm.shapeFileSHP}"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>
						</c:if>
					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Arquivo Shape&nbsp; <font color="#124d80"><b>.dbf</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileDBF" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Arquivo Shape .dbf do Empreendimento."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="id" value="shapeFileDBF" />
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>
                        <c:if test='${not empty  modelForm.shapeFileDBF}'>
							<a href="${modelForm.shapeFileDBF}"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>
						</c:if>
					  </td>
                    </tr>
				
			          <tr> 
                      <td width="16%" nowrap> <div align="right">Arquivo Shape&nbsp; <font color="#124d80"><b>.shx</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileSHX" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Arquivo Shape .shx do Empreendimento."/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="id" value="shapeFileSHX" />
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>
                        <c:if test='${not empty  modelForm.shapeFileSHX}'>
							<a href="${modelForm.shapeFileSHX}"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>
						</c:if>
					  </td>
                    </tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Proje&ccedil;&atilde;o&nbsp;</div></td>
				  <td>&nbsp; 		
					<xfweb:field name="projecao.pkProjecao" type="select-one"> 
					  <xfweb:attribute name="optiontitle" value=""/>
					  <xfweb:attribute name="value" value="${param.projecao}"/>
					  <xfweb:attribute name="validationmsg" value="Informe a Projeção Utilizada nos Arquivos Shape."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="projecao.pkProjecao"/>
					  <xfweb:attributes-model method="Projecao.findAll" text="nome" value="pkProjecao"/>
					</xfweb:field> 
				  </td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">&Aacute;rea Total (ha)&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="areaInformada" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Área Total do Empreendimento/Atividade (ha). Para as Atividades Florestais Representa a Área da Atividade(Área do Projeto)"/>
						  <xfweb:attribute name="mask" value="FOURDECIMAL"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="id" value="areaInformada" />
						  <xfweb:attribute name="maxlength" value="16"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr> 

				<tr> 
				  <td width="16%" nowrap> <div align="right">Per&iacute;metro (m)&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="perimetroInformado" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Perímetro do Empreendimento/Atividade (m). Para as Atividades Florestais Representa o Perímetro da Atividade(Perímetro do Projeto)"/>
						  <xfweb:attribute name="mask" value="FOURDECIMAL"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="id" value="perimetroInformado" />
						  <xfweb:attribute name="maxlength" value="16"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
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
