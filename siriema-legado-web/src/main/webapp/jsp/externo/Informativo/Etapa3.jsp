<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<xfweb:method name="docs" method="TipoProcessoTipoEmpreendimentoDocumento.findAll" sort="documento.nome" pagesize="9999999">
	<xfweb:filter name="tipoProcesso.pkTipoProcesso" value="${processo.tipoProcesso.pkTipoProcesso}" type="Integer"/>
	<xfweb:filter name="tipoEmpreendimento.pkTipoEmpreendimento" value="${processo.empreendimento.tipoEmpreendimento.pkTipoEmpreendimento}" type="Integer"/>
</xfweb:method>

<xfweb:template>

<html>
	<head>
    	<title>Documentos</title>
		<style>
			BODY { border: 0; margin: 0; cursor: default; }
        </style>
    	<xfweb:xfaces name="template.head"/>
    	<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath }/jsp/js/jquery-1.4.min.js"></script>
    	<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath }/jsp/js/ajaxfileupload.js"></script>
    	<script language="JavaScript" type="text/javascript" src="${pageContext.request.contextPath }/jsp/externo/Informativo/js/informativo.js"></script>
        <script language="javascript" src="${pageContext.request.contextPath}/jsp/commons/download/download.js"></script>

		<script>
            function voltar(){
                if(document.getElementById('XFWEB_MESSAGE')!=null && document.getElementById('XFWEB_MESSAGE').value!=null &&
                    document.getElementById('XFWEB_MESSAGE')!=''){
                    history.go(-2);
                } else {
                    if( window.localStorage && localStorage.getItem('backEtapa3')){
                        localStorage.removeItem('backEtapa3');
                        window.history.go(-(window.history.length - 2));
                    }else{
                        history.back();
					}
                }
            }

            function backEtapa4()
            {
                if( window.localStorage && localStorage.getItem('backEtapa4'))
                {
					localStorage.removeItem('backEtapa4');

                    if( window.localStorage && !localStorage.getItem('backEtapa3') ){
                        localStorage['backEtapa3'] = true;
                    }

					window.location.reload(true);
                }
            }
            window.onload=backEtapa4;
		</script>
    </head>

	<body bgcolor="#FFFFFF" text="#000000"  leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
	<script>
		function ajaxFileUpload(obj)
		{
			//nao deixa enviar em branco
			if($('#documento_'+obj.id).val()==''){
				util.WindowExclamation('Favor selecionar o arquivo digital do documento.');
				$("#documento_"+obj.id).focus();
				return false;
			}
			
			//dados do envio
			var dados = {
					XFWEB_FACADE:'DocumentoProcessoFacade',
		    		XFWEB_OID:'',
		    		XFWEB_MOD_ID:'${ModId}',
		    		XFWEB_MODEL:'DocumentoProcesso',
		    		XFWEB_DESTINY:'Etapa4.jsp',
		    		XFWEB_ORIGIN: 'Etapa3.jsp',
		    		pkDocumento_on: obj.id};
    		
    		//upload no modo ajax
			$.ajaxFileUpload 
			( 
				{
					url:'/servlet/xuploadcontroller', 
			        secureuri:false,
			        fileElementId: 'documento_'+obj.id,
			        dataType: 'json', 
			        data:dados,
					beforeSend:function()
					{
						//alert('send');
					},
					complete:function()
					{
						// mostra os links de visualizar e remover
						jQuery("#uploaded_"+obj.id).toggle();
						jQuery("#toupload_"+obj.id).toggle();
					},				
					success: function (data, status)
					{
						//limpa os listeners de evento para evitar duplicacao de clicks
						jQuery('#view_'+obj.id).attr("onclick","");
						jQuery('#remove_'+obj.id).attr("onclick","");
						jQuery('#view_'+obj.id).unbind();
						jQuery('#remove_'+obj.id).unbind();

						
						// adiciona as funcoes visualizar e excluir aos links
						jQuery('#view_'+obj.id).click(function (){
                            	openWindowValid(data.content);
							});
						jQuery('#remove_'+obj.id).click(
								function (){
									var facadeURL = xFWeb.getFacadeURL('DocumentoProcessoDelete','','',${ModId},'pkDocumento_on='+obj.id);
									$.getJSON(facadeURL, function(data){
										if(data.content!=null){
											if(data.content!='ok'){
												alert(data.content);
											}
										}
										// esconde os links de visualizar e remover
										jQuery("#uploaded_"+obj.id).toggle();
										jQuery("#toupload_"+obj.id).toggle();
									});
								}
								);
					},
					error: function (data, status, e)
					{
						//alert(data);
					}
				} 
			);
			return false;
		}

		function removeFile(id){
			var facadeURL = xFWeb.getFacadeURL('DocumentoProcessoDelete','','',${ModId},'pkDocumento_on='+id);
			$.getJSON(facadeURL, function(data){
				if(data.content!=null){
					if(data.content!='ok'){
						alert(data.content);
					}
				}
				// esconde os links de visualizar e remover
				jQuery("#uploaded_"+id).toggle();
				jQuery("#toupload_"+id).toggle();
			});
		}
		
		function viewFile(url){
			window.open(url,'_blank','scrollbars=false, resizable=true, scrollbars=no, status=no');
		}				
	</script>

	<xfweb:form model="Processo" facade="FacadeProcessoEtapa3" destiny="externo/Informativo/Etapa4.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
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
      	
		<!-- TAB -->
      	<table width="100%" border="0" cellspacing="0" cellpadding="0">
           <tr>
               <td height="6" colspan="3"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="5"></td>
           </tr>
            <tr>
                <td width="10">&nbsp;</td>
                <td>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
                        <tr>
                            <td align="left" nowrap="nowrap" background="${pageContext.request.contextPath}/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif">
                                <table width="200" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
                                    <tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1" >
                                        <td width="3%"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
                                        <td width="91%" align="center">Documentos do Processo</td>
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
              </table>
		</td>
    		<td width="10">&nbsp;</td>
  		</tr>
      	</table>

	<div id="tabDados_1" class="tabDataDiv">
		<%@ include file="Documentos.jsp" %>
					
	</div>
	
	 <!-- / DIV TAB -->
	
	</xfweb:form>
	</body>

	<!-- SELECIONA O PRIMEIRO TAB -->
	<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
	</script>
	<!-- / SELECIONA O PRIMEIRO TAB -->

</html>
</xfweb:template>


