<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*,br.com.nexen.xfweb.security.*"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c" %>
<jsp:include page="/jsp/commons/ajax/ajax.jsp"></jsp:include>
<%
	//** RECUPERA PROCESSO, USUARIO DA SESSÃO, PESSOA
	Login login = (Login)session.getAttribute("XFWEB_LOGIN");
	Integer user = login.getUser().getPkUser();
	PessoaFisica pessoa = (PessoaFisica) PessoaFisica.findByUser(user);
	Integer pkPessoaProcesso = new Integer(request.getParameter("OId"));
	PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(pkPessoaProcesso);
	Processo processo = pessoaProcesso.getProcesso();
%>

<c_rt:set var="processo" scope="page" value="<%=processo %>"/>
<c_rt:set var="pessoa" scope="page" value="<%=pessoa %>"/>

<xfweb:template>
<xfweb:security type="request" action="RETERPROCESSO" notification="yes">
<html>
	<head>
    	<title>Reter Processo</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    </head>



	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<xfweb:form model="Caminho" facade="FacadeReterProcesso" destiny="core/CloseWindow.jsp">

		<xfweb:field name="processo" type="hidden">
			<xfweb:attribute name="value" value="${processo}"/>
		</xfweb:field>
		<xfweb:field name="pkProcesso" type="hidden" load="no">
			<xfweb:attribute name="value" value="<%=processo.getPkProcesso().toString() %>"/>
		</xfweb:field>

		<!-- MENU -->
		<table id="toolbar" cellspacing="0">
			<tr>
				<td>
					<table cellspacing="0">
						<tr>
							<td>
							  <xfweb:xfaces name="menu.submit">
								<xfweb:attribute name="name" value="btnReter"/>
								<xfweb:attribute name="caption" value="Reter"/>
								<xfweb:attribute name="description" value="Reter"/>
								<xfweb:attribute name="id" value="btnReter"/>
								<xfweb:attribute name="icon" value="button_yes.gif"/>						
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
      	
		<!-- TAB -->
		<div>
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td>
					<table class="tabbox" width="100%" border="0" cellspacing="10"
						cellpadding="12" align="center">
						<tr>
							<td>
								<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
									<tr>
										<td width="16%" nowrap>
											<div align="right">N&uacute;mero Processo:&nbsp;</div>
										</td>
										<td>&nbsp; 
											<strong>
												<c_rt:choose>
													<c_rt:when test="${processo != null && processo.numero != null}">
														<c_rt:out value="${processo.numero}" />
													</c_rt:when>
													<c_rt:otherwise>
														<c_rt:out value="--" />
													</c_rt:otherwise>
												</c_rt:choose>
									 		</strong>
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Empreendimento:&nbsp;</div>
										</td>
										<td>&nbsp;
											<strong>
												<c_rt:choose>
													<c_rt:when test="${processo != null && processo.empreendimento.nome != null}">
														<c_rt:out value="${processo.empreendimento.nome}" />
													</c_rt:when>
													<c_rt:otherwise>
														<c_rt:out value="--" />
													</c_rt:otherwise>
												</c_rt:choose>
									 		</strong>
	 									</td>
									</tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Tipo Empreendimento:&nbsp;</div>
										</td>
										<td>&nbsp;  
	 										<strong>
												<c_rt:choose>
													<c_rt:when test="${processo != null && processo.empreendimento.tipoEmpreendimento.nome != null}">
														<c_rt:out value="${processo.empreendimento.tipoEmpreendimento.nome}" />
													</c_rt:when>
													<c_rt:otherwise>
														<c_rt:out value="--" />
													</c_rt:otherwise>
												</c_rt:choose>
									 		</strong>
										</td>
									</tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Tipo Processo:&nbsp;</div>
										</td>
										<td>&nbsp; 
	 										<strong>
												<c_rt:choose>
													<c_rt:when test="${processo != null && processo.tipoProcesso.nome != null}">
														<c_rt:out value="${processo.tipoProcesso.nome}" />
													</c_rt:when>
													<c_rt:otherwise>
														<c_rt:out value="--" />
													</c_rt:otherwise>
												</c_rt:choose>
									 		</strong>
										</td>
									</tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Etapa:&nbsp;</div>
										</td>
										<td>&nbsp;
	 										<strong>
												<c_rt:choose>
													<c_rt:when test="${processo != null && processo.caminho.etapa.nome != null}">
														<c_rt:out value="${processo.caminho.etapa.nome}" />
													</c_rt:when>
													<c_rt:otherwise>
														<c_rt:out value="--" />
													</c_rt:otherwise>
												</c_rt:choose>
									 		</strong>
										</td>
									</tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Centro de Informa&ccedil;&atilde;o:&nbsp;</div>
										</td>
										<td>&nbsp; 
											<strong>
												<c_rt:choose>
													<c_rt:when test="${pessoa != null && pessoa.propriedadesTecnico.centroInformacao.nome != null}">
														<c_rt:out value="${pessoa.propriedadesTecnico.centroInformacao.nome}" />
													</c_rt:when>
													<c_rt:otherwise>
														<c_rt:out value="--" />
													</c_rt:otherwise>
												</c_rt:choose>
									 		</strong>
										</td>
									</tr>
									<tr>
										<td width="16%" nowrap>
											<div align="right">Usu&aacute;rio Respons&aacute;vel:&nbsp;</div>
										</td>
										<td>&nbsp;
	 										<strong>
												<c_rt:choose>
													<c_rt:when test="${pessoa != null && pessoa.nomePessoa != null}">
														<c_rt:out value="${pessoa.nomePessoa}" />
													</c_rt:when>
													<c_rt:otherwise>
														<c_rt:out value="--" />
													</c_rt:otherwise>
												</c_rt:choose>
									 		</strong>
										</td>
									</tr>
									<tr> 
	                     				<td width="20%" nowrap> <div align="right"> Parecer&nbsp;:</div></td>
	                     				<td>&nbsp; 
					  	    				<xfweb:field name="comentario" type="text" load="no"> 
		                        				<xfweb:attribute name="validationmsg" value="Informe o campo parecer."/>
		                         				<xfweb:attribute name="mask" value="TEXT"/>
		                         				<xfweb:attribute name="required" value="yes"/>
												<xfweb:attribute name="maxlength" value="80"/>
												<xfweb:attribute name="size" value="60"/>
						    				</xfweb:field>
					  					</td>
	                   				</tr>
	                   				<tr></tr><tr></tr><tr></tr>                    
	                   				<tr> 
	                   				<td width="20%" nowrap> <div align="right">Público?&nbsp;:</div></td>
	                   					<td>&nbsp; 
						      				<xfweb:field name="publico" type="select-one" load="no"> 
		                       				  	<xfweb:attribute name="optiontitle" value=""/>                          
		                    				    <xfweb:attribute name="validationmsg" value="Informe o campo publico."/>
		                    			     	<xfweb:attribute name="mask" value="SELECTED"/>
		                    			     	<xfweb:attribute name="required" value="yes"/>
		  									  	<xfweb:attributes-options>
											  		<xfweb:option text="NÃO" value="0"/>
							  						<xfweb:option text="SIM" value="1"/>
							  					</xfweb:attributes-options>
		                       				</xfweb:field> 
										</td>
	                    			</tr>
								</table>
							</td>
						</tr>
					</table>		
				</td>
			</tr>		  			
			</table>
		
		</div>
	<!-- / DIV TAB --> 
	</xfweb:form>
	</body>

</html>
</xfweb:security>
</xfweb:template>


