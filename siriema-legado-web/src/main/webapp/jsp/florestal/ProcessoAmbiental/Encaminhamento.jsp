<%@ taglib uri="http://ajaxtags.sourceforge.net/tags/ajaxtags" prefix="ajax" %>
<xfweb:method name="itemsEtapa" method="Etapa.findProximaEtapaByProcesso" sort="proximaEtapa.nome" pagesize="9999">
<xfweb:filter name="pkProcesso" value="<%=processo.getPkProcesso()%>" type="Integer"/>		
</xfweb:method>
<script src="${pageContext.request.contextPath}/jsp/core/js/xml.js" language="javascript" />
<script type="text/javascript">
</script>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>	
		<td>&nbsp;</td>
		<td colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
	</tr>
    <tr>
        <td width="10">&nbsp;</td>
        <td>
 		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
					<table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabDataActive">
						<tr>
							<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_left.gif" height="24" width="16"></td> --%>
							<td width="91%" align="center" >Dados do Encaminhamento</td>
							<%--<td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_on_right.gif" height="24" width="16"></td>--%>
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
		</table>
		<td width="10">&nbsp;</td>
	</tr>
</table>

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td>
				<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="1">
	  					<td width="10">&nbsp;</td>
       					<tr> 
       						<td width="20%" nowrap> <div align="right">Etapa&nbsp;</div></td>
       						<td>&nbsp;  
 				  				<xfweb:field name="etapa.pkEtapa" type="select-one">
 									<xfweb:attribute name="optiontitle" value=""/>
 									<xfweb:attribute name="validationmsg" value="Informe a Etapa"/>
     								<xfweb:attribute name="mask" value="SELECTED"/>
     								<xfweb:attribute name="required" value="yes"/>
     								<xfweb:attribute name="id" value="etapa"/>
      								<xfweb:attributes-method value="pkEtapa" text="nome" method="itemsEtapa"/>
  				  				</xfweb:field>
									
							</td>
			        	</tr>
				
		       				<tr> 
                                <td width="20%" nowrap> <div align="right">Centro de Informação&nbsp;</div></td>
                                    <td>&nbsp;
                                        <xfweb:field name="centroInformacao.pkCentroInformacao" type="select-one">
                                            <xfweb:attribute name="validationmsg" value="Informe o campo [Centro Informação]."/>
                                            <xfweb:attribute name="mask" value="SELECTED"/>
                                            <xfweb:attribute name="required" value="yes"/>
                                            <xfweb:attribute name="id" value="centroInformacao"/>
                                            <xfweb:attribute name="optiontitle" value="SELECIONE O CENTRO DE INFORMAÇÃO ..."/>
                                            <xfweb:attributes-list value="pkCentroInformacao" text="nome" items="${requestScope.centroInformacoes}"/>
                                        </xfweb:field>
                                        <span id="progressMsg" style="display:none;">
                                            <img alt="Indicator" src="${pageContext.request.contextPath}/jsp/commons/ajax/indicator.gif" /> Carregando...
                                        </span>
                                        <script type="text/javascript">
                                            function mudaEtapa(){
                                                var etapa = document.getElementById('etapa');
                                                var valor = etapa.options[etapa.selectedIndex].value;
                                                new Ajax.Request('${pageContext.request.contextPath}/etapaValidarEncaminhamentoAjax',
                                                        {
                                                            method:'get',
                                                            parameters: {etapa: valor},
                                                            onSuccess:
                                                            function(transport){
                                                                var response = transport.responseText;
                                                                var xmlDoc = getXMLDocumentFromString(response);
                                                                var pessoal = xmlDoc.getElementsByTagName('value')[0].childNodes[0].nodeValue;
                                                                if (pessoal =='0') //ENCAMINHAMENTO_CENTROINFORMACAO
                                                                {
                                                                    document.getElementById('trTecnico').style.display="none";
                                                                    document.getElementById('trTecnico').required="no";

                                                                    //Encaminhar p/CentroInf;
                                                                }
                                                                else if (pessoal =='1') //ENCAMINHAMENTO_OBRIGATORIO
                                                                {
                                                                    document.getElementById('trTecnico').style.display="block";
                                                                    document.getElementById('trTecnico').required="yes";

                                                                    //Encaminhamento Obrigatorio
                                                                }
                                                                else //ENCAMINHAMENTO_OPCIONAL
                                                                {
                                                                    document.getElementById('trTecnico').style.display="block";
                                                                    document.getElementById('trTecnico').required="no";
                                                                    //Encamihamento Opcional
                                                                }
                                                            }

                                                            });
                                            }
                                        </script>


                                        <ajax:select
                                            source="etapa"
                                            target="centroInformacao"
                                            baseUrl="${pageContext.request.contextPath}/etapaCentroInformacaoAjax"
                                            parameters="etapa={etapa}"
                                            preFunction="initProgress"
                                            postFunction="mudaEtapa"
                                            errorFunction="reportError"
                                            executeOnLoad="true"/>
								</td>
							</tr>
							
							<tr>
								<div id="trTecnico">
                      			    <td width="20%" nowrap> <div align="right">Usuário Responsável&nbsp;</div></td>
                     				    <td>&nbsp;
                                            <xfweb:field name="tecnico" type="select-one" load="no">
                                                <xfweb:attribute name="optiontitle" value=""/>
                                                <xfweb:attribute name="validationmsg" value="Informe o campo [Usuario Responsável]."/>
                                                <xfweb:attribute name="required" value="no"/>
                                                <xfweb:attribute name="id" value="tecnico"/>
                                                <xfweb:attributes-list value="pkPessoa" text="nome" items="${requestScope.tecnicos}"/>
                                            </xfweb:field>
                                            <span id="progressMsg" style="display:none;">
                                                <img alt="Indicator" src="${pageContext.request.contextPath}/jsp/commons/ajax/indicator.gif" /> Carregando...
                                            </span>

                                        <ajax:select
                                            source="centroInformacao"
                                            target="tecnico"
                                            baseUrl="${pageContext.request.contextPath}/tecnicoAjax"
                                            parameters="centroInformacao={centroInformacao}"
                                            preFunction="initProgress"
                                            postFunction="postFunction"
                                            errorFunction="reportError"/>
								        </td>
                                </div>
						  	</tr>
						  	
                   			<tr> 
                     			<td width="20%" nowrap> <div align="right"> Parecer de Encaminhamento&nbsp;</div></td>
                     				<td>&nbsp; 
                                        <xfweb:field name="comentario" type="text" load="no">
                                            <xfweb:attribute name="validationmsg" value="Informe o campo [Parecer]."/>
                                            <xfweb:attribute name="mask" value="TEXT"/>
                                            <xfweb:attribute name="required" value="yes"/>
                                            <xfweb:attribute name="maxlength" value="80"/>
                                            <xfweb:attribute name="size" value="70"/>
                                        </xfweb:field>
				  				</td>
                   			</tr>
                    
                   			<tr> 
                   				<td width="20%" nowrap> <div align="right">Parecer Será Público&nbsp;</div></td>
                   				<td>&nbsp; 
				      				<xfweb:field name="publico" type="select-one" load="no"> 
                       				  	<xfweb:attribute name="optiontitle" value=""/>                          
                    				    <xfweb:attribute name="validationmsg" value="Informe o campo [Público]."/>
                    			     	<xfweb:attribute name="mask" value="SELECTED"/>
                    			     	<xfweb:attribute name="required" value="yes"/>
  									  	<xfweb:attributes-options>
									  		<xfweb:option text="NÃO" value="0"/>
					  						<xfweb:option text="SIM" value="1"/>
					  					</xfweb:attributes-options>
                       				</xfweb:field> 
								</td>
                    		</tr>
                    		<tr>    
                    			<td>&nbsp; 
                    		</tr>
					</table>

 					<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%>
						</tr>
					</table>
		  			<td width="10">&nbsp;</td>
				</table>
			</table>
