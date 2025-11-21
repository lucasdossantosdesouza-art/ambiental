<%@ page import="br.com.nexen.florestal.model.detalhe.*"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp"%>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
<tr>
<tr>
	<td colspan="4" nowrap="nowrap"><table><h3>PRADE - Projeto de Recuperação de Área Degradada</h3></table></td>
</tr>
</tr>

<fmt:formatNumber var="areaProjeto" maxFractionDigits="4" minFractionDigits="4" value="${detalhe.Prade.areaProjeto}"></fmt:formatNumber>
<fmt:formatDate var="previsaoInicio" value="${detalhe.Prade.previsaoInicio}" pattern="dd/MM/yyyy" />
<fmt:formatDate var="previsaoFim" value="${detalhe.Prade.previsaoFim}" pattern="dd/MM/yyyy" />


                    <c:if test="${processo.empreendimento.tipoEmpreendimento.item eq '9.13.0'}">


                   <fmt:formatNumber var="areaAutorizada" maxFractionDigits="2" minFractionDigits="2" value="${processo.empreendimento.areaInformada}"></fmt:formatNumber>

                    <tr>
                        <td width="16%" nowrap>
                            <div align="right">Área do Projeto (ha):&nbsp;</div>
                        </td>
                        <td width="10%">&nbsp;
                            <c:out value="${areaAutorizada}"></c:out>
                        </td>
                    </tr>
                    </c:if>

                    <c:if test="${!(processo.empreendimento.tipoEmpreendimento.item eq '9.13.0')}">

                        <tr>
                            <td width="16%" nowrap> <div align="right">Área do Projeto (ha):&nbsp;</div></td>
                            <td>&nbsp;

                                <xfweb:field name="Prade_areaProjeto" type="text" load="no">
                                    <xfweb:attribute name="validationmsg" value="Informe a área do Projeto (ha)"/>
                                    <xfweb:attribute name="mask" value="FOURDECIMAL"/>
                                    <xfweb:attribute name="required" value="yes"/>
                                    <xfweb:attribute name="maxlength" value="16"/>
                                    <xfweb:attribute name="size" value="16"/>
                                    <xfweb:attribute name="value" value="${areaProjeto}" />
                                </xfweb:field>

                            </td>
                        </tr>
                    </c:if>

                    <tr> 
                      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Previsão de Início:&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Prade_previsaoInicio" type="date" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a Data de Previsão de Início da Execução do Prade)"/>
                          <xfweb:attribute name="mask" value="DATE"/>
					      <xfweb:attribute name="required" value="yes" />
						  <xfweb:attribute name="maxlength" value="10" />
						  <xfweb:attribute name="size" value="10" />
                          <xfweb:attribute name="value" value="${previsaoInicio}" />
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Previsão de Conclusão:&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Prade_previsaoFim" type="date" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe a Data de Previsão de Conclusão da Execução do Prade)"/>
                          <xfweb:attribute name="mask" value="DATE"/>
					      <xfweb:attribute name="required" value="yes" />
						  <xfweb:attribute name="maxlength" value="10" />
						  <xfweb:attribute name="size" value="10" />
                          <xfweb:attribute name="value" value="${previsaoFim}" />
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Cronograma da Execução:&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Prade_cronogramaExecucao" type="textarea" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Cronogrma de Execução do Projeto (com previsão de inicio, fim e, se couber, por etapas)"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="cols" value="80"/>
                          <xfweb:attribute name="rows" value="10"/>
                          <xfweb:attribute name="value" value="${detalhe.Prade.cronogramaExecucao}" />
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Descrição da Degradação/Objetivo do Projeto:&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Prade_objetivoProjeto" type="textarea" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Descreva a Degradação e o objetivo do Projeto"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="cols" value="80"/>
                          <xfweb:attribute name="rows" value="10"/>
                          <xfweb:attribute name="value" value="${detalhe.Prade.objetivoProjeto}" />
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Descrição do Projeto:&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Prade_descricaoProjeto" type="textarea" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Descreva o Projeto com Metas e Etapas, quando couber"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="yes"/>
                          <xfweb:attribute name="cols" value="80"/>
                          <xfweb:attribute name="rows" value="10"/>
                          <xfweb:attribute name="value" value="${detalhe.Prade.descricaoProjeto}" />
                        </xfweb:field> 

					  </td>
                    </tr>

                    <tr> 
                      <td width="16%" nowrap valign="top" style="padding-top: 3px;"> <div align="right">Informações Complementares:&nbsp;</div></td>
                      <td>&nbsp; 
				  	                 		
				  	    <xfweb:field name="Prade_informacaoComplementar" type="textarea" load="no"> 
                          <xfweb:attribute name="validationmsg" value="Descreva as informações complementares que julgue necessário"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
                          <xfweb:attribute name="cols" value="80"/>
                          <xfweb:attribute name="rows" value="10"/>
                          <xfweb:attribute name="value" value="${detalhe.Prade.informacaoComplementar}" />
                        </xfweb:field> 

					  </td>
                    </tr>

<tr>
	<td colspan="2">
		<table class="tabshadow" width="100%" border="0" cellspacing="0"
			cellpadding="0" align="center">
			<tr>
				<td background="../../core/theme/Default/dg_bottom_shadow.gif"
					height="4"></td>
			</tr>
		</table>
	</td>
</tr>
</table>