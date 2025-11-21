<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
	<td width="16%" nowrap>
	<div align="right">
	<h3> Comunicado Queima</h3>
	</div>
	</td>
	<td></td>
</tr>

<xfweb:method name="itemsQueima" method="TipoQueimaControlada.findAll" sort="descricao" pagesize="9999">
	<xfweb:filter name="codigo" value="0" type="Integer"/>		
</xfweb:method>

<fmt:formatNumber var="areaTotalQueimaControlada" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.ComunicadoQueima.tipoQueimaControlada.pkTipoQueimaControlada}"/>
				<tr>
					<td width="16%" nowrap>
					<div align="right">Tipo Queima Controlada &nbsp;</div></td>

					<td width="10%">&nbsp;
				  	    <xfweb:field name="ComunicadoQueima_tipoQueimaControlada.pkTipoQueimaControlada" type="select-one" load="no">
                          <xfweb:attribute name="optiontitle" value=""/>
                          <xfweb:attribute name="validationmsg" value="Informe o tipo de queima controlada"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attributes-method method="itemsQueima" text="descricao" value="pkTipoQueimaControlada"/>
                          <xfweb:attribute name="value" value="${detalhe.ComunicadoQueima.tipoQueimaControlada.pkTipoQueimaControlada}" />
                        </xfweb:field>
					  </td>
				</tr>

                    <c:if test="${processo.empreendimento.tipoEmpreendimento.item eq '9.11.1'
                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.2'
                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.3'
                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.4'
                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.5'
                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.8'
                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.7'
                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.8'
                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.9'	}">

                    <fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${processo.empreendimento.areaInformada}"></fmt:formatNumber>

                    <tr>
                        <td width="16%" nowrap>
                            <div align="right">Área Total Queima Controlada (ha):&nbsp;</div>
                        </td>
                        <td width="10%">&nbsp;
                            <c:out value="${areaAutorizada}"></c:out>
                        </td>
                    </tr>
                    </c:if>

                    <c:if test="${!(processo.empreendimento.tipoEmpreendimento.item eq '9.11.1'
                                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.2'
                                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.3'
                                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.4'
                                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.5'
                                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.8'
                                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.7'
                                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.8'
                                    or processo.empreendimento.tipoEmpreendimento.item eq '9.11.9')}">

                        <tr>
                            <td width="16%" nowrap> <div align="right">Área Total Queima Controlada (ha)&nbsp;</div></td>
                            <td>&nbsp;

                                <xfweb:field name="ComunicadoQueima_areaTotalQueimaControlada" type="text" load="no">
                                    <xfweb:attribute name="validationmsg" value="Informe a área total da queima controlada (ha)"/>
                                    <xfweb:attribute name="mask" value="FOURDECIMAL"/>
                                    <xfweb:attribute name="required" value="yes"/>
                                    <xfweb:attribute name="maxlength" value="16"/>
                                    <xfweb:attribute name="size" value="16"/>
                                    <xfweb:attribute name="value" value="${areaTotalQueimaControlada}" />
                                </xfweb:field>

                            </td>
                        </tr>
                    </c:if>

                     <tr>
                      <td width="16%" nowrap> <div align="right">Área da queima é limítrofe (vizinha) a alguma área de UC&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="ComunicadoQueima_areaQueimaLimitrofe" type="select-one" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe se a área da queima é limítrofe (vizinha) a alguma área sujeita a regime especial de proteção"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="10"/>
                          <xfweb:attributes-options>
                          	<xfweb:option value="0" text="Sim"/>
                          	<xfweb:option value="1" text="Não"/>
                          </xfweb:attributes-options>
                          <xfweb:attribute name="value" value="${detalhe.ComunicadoQueima.areaQueimaLimitrofe}" />
                        </xfweb:field> 

		    			  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Área contém restos de exploração florestal&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="ComunicadoQueima_areaQueimaRestoExploracao" type="select-one" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe se a área da queima contém restos de exploração florestal?"/>
                          <xfweb:attribute name="mask" value="SELECTED"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="maxlength" value="80"/>
                          <xfweb:attribute name="size" value="10"/>
                          <xfweb:attributes-options>
                          	<xfweb:option value="0" text="Sim"/>
                          	<xfweb:option value="1" text="Não"/>
                          </xfweb:attributes-options>
                          <xfweb:attribute name="value" value="${detalhe.ComunicadoQueima.areaQueimaRestoExploracao}" />
                        </xfweb:field> 

					  </td>
                    </tr>
                    
					<tr>
						<td width="16%" nowrap><div align="right">Distância da Sede (ou Regional) Órgão Ambiental ao Imóvel (km):&nbsp;</div></td>
						<td>&nbsp; <xfweb:field name="ComunicadoQueima_distanciaImasul" load="no" type="text">
							<xfweb:attribute name="validationmsg" value="Informe a Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria(km)" />
							<xfweb:attribute name="mask" value="POSITIVE_INTEGER" />
							<xfweb:attribute name="required" value="yes" />
							<xfweb:attribute name="maxlength" value="3" />
							<xfweb:attribute name="size" value="3" />
							<xfweb:attribute name="value" value="${detalhe.ComunicadoQueima.distanciaImasul}" />
						</xfweb:field></td>
					</tr>

                    <tr> 
                      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Objetivo da Queima Controlada&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="ComunicadoQueima_objetivoQueimaControlada" type="textarea" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Descreva o objetivo da queima controlada"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="cols" value="80"/>
                          <xfweb:attribute name="rows" value="10"/>
                          <xfweb:attribute name="value" value="${detalhe.ComunicadoQueima.objetivoQueimaControlada}" />
                        </xfweb:field> 

					  </td>
                    </tr>
                    <tr> 
                      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="ComunicadoQueima_informacaoComplementar" type="textarea" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Descreva as informações complementares que julgue necessário"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="cols" value="80"/>
                          <xfweb:attribute name="rows" value="10"/>
                          <xfweb:attribute name="value" value="${detalhe.ComunicadoQueima.informacaoComplementar}" />
                        </xfweb:field> 

					  </td>
                    </tr>

<tr>
	<td colspan="2">
		<table class="tabshadow" width="100%" border="0" cellspacing="0"
			cellpadding="0" align="center">
			<tr>
				<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
					height="4"></td>--%>
			</tr>
		</table>
	</td>
</tr>
</table>