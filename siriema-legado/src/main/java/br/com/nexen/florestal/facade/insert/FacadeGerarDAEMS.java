package br.com.nexen.florestal.facade.insert;

import java.io.OutputStream;
import java.util.Map;
import java.util.TreeMap;

import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import br.com.nexen.florestal.domain.wrapper.ConsultaDAEMSWrapper;
import br.com.nexen.florestal.domain.wrapper.DadosTMFWrapper;
import br.com.nexen.florestal.webservice.daemswebserviceclient.imp.DaemsWebServiceClientImp;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.util.FacadeUtil;
import org.apache.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.nexen.florestal.dto.daems.Daems;
import br.com.nexen.florestal.dto.daems.DaemsPrincipal;
import br.com.nexen.florestal.model.DAEMSTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.florestal.util.DAEMSUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * Facade responsável por recuperar o numero do documento da DAEMS e seta-lo na
 * TMF
 * 
 * @author abrito
 * @version 1.0
 */
public class FacadeGerarDAEMS extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String HTTP_CODE = "HTTP_CODE";
	
	private static final String DAEMS = "DAEMS";
	
	protected static Logger logger = Logger.getRootLogger();
	
	public void execute( XFacadeContext facadeContext ) throws FacadeInfoException, FacadeErrorException, FacadeException {
		DaemsWebServiceClientImp daemsWebServiceClientImp = new DaemsWebServiceClientImp();

		Integer pkTMF = new Integer( facadeContext.getFields().get( "pkTMF" ).toString() );
		TMF tmf = TMF.findByPrimaryKey( pkTMF );

		try {

			DadosTMFWrapper daemsURL = DAEMSUtil.getDadosURLHTTP(tmf);

			Map<String, Object> daemsMap = executeDaems(daemsURL);

			DaemsPrincipal daemsPrincipal = (DaemsPrincipal)daemsMap.get(DAEMS);

			DAEMSTMF daemstmf = new DAEMSTMF();

			if (daemsPrincipal != null) {

				String numeroDaems = daemsPrincipal.getWsDaemsProc().getDaems().getInfodaems().getNumeroTarjaEditada();
				numeroDaems = numeroDaems.replaceAll("[\\.\\-_ ]", "");
				daemstmf.setNumeroDAEMS(numeroDaems);
				daemstmf.setTmf(tmf);

				// Salvando a DAEMSTMF com o numero do documento DAEMS e a fkTMF
				facadeContext.getEntityManager().persist(daemstmf);


				Daems daems = daemsPrincipal.getWsDaemsProc().getDaems();

				// verifica se ja existe DAEMS no mainframe

				if (daems != null && daems.getInfodaems().getNumeroTarjaEditada() != null) {
					String numeroDocumento = daems.getInfodaems().getNumeroTarjaEditada().replaceAll("\\D+", "");
					ConsultaDAEMSWrapper result = daemsWebServiceClientImp.consultaDAEMSNumero(numeroDocumento);

					if (result.getNumeroTarjaEditada() != null ) {
						// seta campos transient
						daems.getInfodaems().setLinhaDigitavelcomDv(result.getLinhaDigitavelComDv());
						daems.getInfodaems().setRazaoSocial(result.getRazaoSocial());
					}
				}

				byte[] pdf = daemsWebServiceClientImp.obteNumeroDAEMSEmFormatoBinario(daems.getInfodaems().getNumeroTarjaEditada());

				HttpServletResponse response = facadeContext.getResponse();

				response.setContentType("application/pdf");
				response.setHeader("Content-disposition", "inline; filename=\"daems.pdf\"");
				OutputStream output = response.getOutputStream();
				output.write(pdf);
				output.close();
			}
		} catch (ServiceException e1) {
			e1.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			FacadeUtil.sendMessage(facadeContext, e.getMessage());
		}
	}
	
	private Map<String, Object> executeDaems(DadosTMFWrapper dadosTMFWrapper) throws Exception {
		DaemsWebServiceClientImp daemsWebServiceClientImp = new DaemsWebServiceClientImp();

		Map<String, Object> daemsReturn = new TreeMap<String, Object>();

		String response = daemsWebServiceClientImp.obterTributo515Siriema(dadosTMFWrapper);
		
		String json = response.replaceAll("\\?xml", "xml");
		json = json.replaceAll("@", "");
		json = json.replaceAll("WSDAEMSProc", "wsDaemsProc");
		json = json.replaceAll("DAEMS", "daems");
		json = json.replaceAll("Id", "id");
		json = json.replaceAll("InscricaoEstadualEditada", "inscricaoEstadualEditada");
		json = json.replaceAll("RazaoSocial", "razaoSocial");
		json = json.replaceAll("Tributo", "tributo");
		json = json.replaceAll("Referencia", "referencia");
		json = json.replaceAll("VencimentoEditado", "vencimentoEditado");
		json = json.replaceAll("Periodo", "periodo");
		json = json.replaceAll("DataPagamento", "dataPagamento");
		json = json.replaceAll("ValorPrincipal", "valorPrincipal");
		json = json.replaceAll("ValorPrincipalEditado", "valorPrincipalEditado");
		json = json.replaceAll("ValorMultaEditado", "valorMultaEditado");
		json = json.replaceAll("ValorJurosEditado", "valorJurosEditado");
		json = json.replaceAll("ValorCorrecaoMonetariaEditado", "valorCorrecaoMonetariaEditado");
		json = json.replaceAll("ValorTotalEditado", "valorTotalEditado");
		json = json.replaceAll("NumeroTarjaEditada", "numeroTarjaEditada");
		json = json.replaceAll("Historicos", "historicos");
		json = json.replaceAll("Historico", "historico");
		json = json.replaceAll("Erro", "erro");
		json = json.replaceAll("InscricaoEstadual", "inscricaoEstadual");
		json = json.replaceAll("ReferenciaEditada", "referenciaEditada");
		json = json.replaceAll("DataPagamentoEditada", "dataPagamentoEditada");
		json = json.replaceAll("CnpjCpfEditada", "cnpjCpfEditada");
		json = json.replaceAll("MensagemPagDinheiro", "mensagemPagDinheiro");
		json = json.replaceAll("LinhaDigitavelsemDv", "linhaDigitavelsemDv");
		json = json.replaceAll("LinhaDigitavelcomDv", "linhaDigitavelcomDv");
		json = json.replaceAll("CodigoMunicipio", "codigoMunicipio");
		
		ObjectMapper mapper = new ObjectMapper();
		
		DaemsPrincipal daemsPrincipal = mapper.readValue(json, DaemsPrincipal.class);

		if(!daemsPrincipal.getWsDaemsProc().getDaems().getInfodaems().getErro().isEmpty()) {
			throw new FacadeWarnException(daemsPrincipal.getWsDaemsProc().getDaems().getInfodaems().getErro());
		}
		
		daemsReturn.put(DAEMS, daemsPrincipal);
		
		return daemsReturn;
	}

}
