package br.gov.ms.imasul.siriema.bo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.rmi.RemoteException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.ejb.Local;
import javax.ejb.Schedule;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.swing.text.MaskFormatter;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.helpers.DefaultValidationEventHandler;
import javax.xml.rpc.ServiceException;
import javax.xml.ws.WebServiceException;

import br.com.nexen.florestal.domain.wrapper.ConsultaDAEMSWrapper;
import br.com.nexen.florestal.domain.wrapper.DadosTFRMRespostaWrapper;
import br.com.nexen.florestal.domain.wrapper.DadosTFRMWrapper;
import br.com.nexen.florestal.webservice.daemswebserviceclient.imp.DaemsWebServiceClientImp;
import br.gov.ms.sgi.client.daems.*;
import br.gov.ms.sgi.client.daems.binding.InfoDAEMSPagas;

import br.gov.ms.imasul.siriema.domain.SituacaoDAEMS;
import br.gov.ms.imasul.siriema.entity.DAEMS;
import br.gov.ms.sgi.client.service.ReportDAEMS;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless
@Local(IDAEMSBO.class)
public class DAEMSBO extends BaseBO<DAEMS> implements IDAEMSBO {

	private String rootPath = null;

	@Inject
	private DaemsWebServiceClientImp daemsWebServiceClientImp;

	@Override
	public DAEMS findByNumeroDocumento(String numeroDocumento) throws SGIException {
		try {
			return dao.<DAEMS> runNamedQuery("DAEMS.findByNumeroDocumento")
					.setParam("numeroDocumento", numeroDocumento).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public DAEMS recuperaDAEMS(DAEMS daems) {
		// verifica se ja existe DAEMS no mainframe
		if (daems != null && daems.getNumeroDocumento() != null) {
			String numeroDocumento = daems.getNumeroDocumento().replaceAll("\\D+", "");

			ConsultaDAEMSWrapper consultaDAEMSWrapper = daemsWebServiceClientImp.consultaDAEMSNumero(numeroDocumento);

			if (consultaDAEMSWrapper.getNumeroTarjaEditada() != null ) {
				// seta campos transient
				daems.setCodigoBarras(consultaDAEMSWrapper.getLinhaDigitavelComDv());
				daems.setNomeContribuinte(consultaDAEMSWrapper.getRazaoSocial());
				return daems;
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

	@Override
	public byte[] gerarPDF(DAEMS daems) throws SGIException {
		try {
			return daemsWebServiceClientImp.obteNumeroDAEMSEmFormatoBinario(daems.getNumeroDocumento());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e);
			throw new SGIErrorException("Não foi possível recuperar o DAEMS para exibição.");
		}
	}

	@Override
	public DAEMS gerarTFRM(DAEMS daems) throws WebServiceException, SGIException {
		try {
			DAEMS daemsAtual = recuperaDAEMS(daems);
			if (daemsAtual != null) {
				daemsAtual.setObservacaoLinha1("Taxa de Controle, Acompanhamento e Fiscalização");
				daemsAtual.setObservacaoLinha2("das Atividades de Pesquisa, Lavra, Extração, Transporte");
				daemsAtual.setObservacaoLinha3("e de Aproveitamento de Recursos Minerários (TFRM).");
				return daemsAtual;
			}

			DateFormat df = new SimpleDateFormat("ddMMyyyy");
			String mesAnoReferencia = daems.getMesAnoReferencia().replace("/", "");
			String cnpj = daems.getIdentificacaoContribuinte().replaceAll("\\.", "").replace("/", "").replace("-", "");

			DadosTFRMWrapper dadosTFRMWrapper = buildDadosTFRM(
					"", // inscricaoEstadual
					cnpj, // cpf ou cnpj
					daems.getNomeContribuinte(), // nome do contribuinte
					df.format(daems.getDataVencimento()), // dataVencimento
					mesAnoReferencia,  // dataReferencia
					df.format(daems.getDataPagamento()), // dataPagamento
					(new BigDecimal(daems.getValorPrincipal()).setScale(2, RoundingMode.HALF_UP)).toString(),// valorPrincipal
					"", // historico1
					"", // historico2
					"",  // historico3
					"",  // historico4
					"",  // historico5
					"E", // opcao "E" para gerar novo
					"IMASUL", // usuario
					"IMASUL"); // senha

			DadosTFRMRespostaWrapper dadosTFRMRespostaWrapper = daemsWebServiceClientImp.obterTributo518(dadosTFRMWrapper);

			if (!dadosTFRMRespostaWrapper.getErro().isEmpty()) {
				logger.error("Erro ao obter DAEMS : "+dadosTFRMRespostaWrapper.getErro());
				throw new WebServiceException(dadosTFRMRespostaWrapper.getErro());
			}

			// seta campos com DAEMS retornado
			daems.setNumeroDocumento(dadosTFRMRespostaWrapper.getNumeroTarjaEditado());
			daems.setCodigoTributo(Integer.parseInt(dadosTFRMRespostaWrapper.getTributo()));
			daems.setValorPrincipal(formatDecimalEditado(dadosTFRMRespostaWrapper.getValorPrincipalEditado()));
			daems.setAtualizacaoMonetaria(formatDecimalEditado(dadosTFRMRespostaWrapper.getValorCorrecaoMonetariaEditado()));
			daems.setJuros(formatDecimalEditado(dadosTFRMRespostaWrapper.getValorJurosEditado()));
			daems.setMulta(formatDecimalEditado(dadosTFRMRespostaWrapper.getValorMultaEditado()));
			daems.setValorTotal(formatDecimalEditado(dadosTFRMRespostaWrapper.getValorTotalEditado()));


			// persiste o objeto daems
			try {
				daems = save(daems);
			} catch (SGIException e) {
				throw new SGIErrorException(e.getMessage());
			}

			// seta campos transientes
			daems.setCodigoBarras(dadosTFRMRespostaWrapper.getLinhaDigitavelComDv());
			daems.setNomeContribuinte(dadosTFRMRespostaWrapper.getRazaoSocial());
			daems.setObservacaoLinha1("Taxa de Controle, Acompanhamento e Fiscalização");
			daems.setObservacaoLinha2("das Atividades de Pesquisa, Lavra, Extração, Transporte");
			daems.setObservacaoLinha3("e de Aproveitamento de Recursos Minerários (TFRM).");
			return daems;

		} catch (NumberFormatException e) {
			logger.error("Erro de formatação numérica.", e);
			throw new SGIErrorException(e.getMessage());
		}catch(Exception e){
			logger.error("Exception.", e);
			throw new SGIErrorException(e.getMessage());
		}


	}

	private DadosTFRMWrapper buildDadosTFRM(String inscricaoEstadual, String cnpj, String nomeContribuinte, String dataVencimento, String dataReferencia,
											String dataPagamento, String valorPrincipal, String historico1, String historico2, String historico3,
											String historico4, String historico5, String opcao, String usuario, String senha) {
		DadosTFRMWrapper dadosTFRMWrapper = new DadosTFRMWrapper();
		dadosTFRMWrapper.setInscricaoEstadual(inscricaoEstadual);
		dadosTFRMWrapper.setCnpj(cnpj);
		dadosTFRMWrapper.setNomeContribuinte(nomeContribuinte);
		dadosTFRMWrapper.setDataVencimento(dataVencimento);
		dadosTFRMWrapper.setDataReferencia(dataReferencia);
		dadosTFRMWrapper.setDataPagamento(dataPagamento);
		dadosTFRMWrapper.setValorPrincipal(valorPrincipal);
		dadosTFRMWrapper.setHistorico1(historico1);
		dadosTFRMWrapper.setHistorico2(historico2);
		dadosTFRMWrapper.setHistorico3(historico3);
		dadosTFRMWrapper.setHistorico4(historico4);
		dadosTFRMWrapper.setHistorico5(historico5);
		dadosTFRMWrapper.setOpcao(opcao);
		dadosTFRMWrapper.setUsuario(usuario);
		dadosTFRMWrapper.setSenha(senha);

		return dadosTFRMWrapper;
	}

	@Override
	public DAEMS gerarTMF(DAEMS daems) throws Exception {
		// TODO Criação do método para geração da TMF via WS
		try {
			DaemsWebService client = new DaemsWebServiceLocator();
			DaemsWebServiceSoap service = client.getDaemsWebServiceSoap();

			DAEMS daemsAtual = recuperaDAEMS(daems);
			if (daemsAtual != null) {
				daemsAtual.setObservacaoLinha1("Taxa de Controle, Acompanhamento e Fiscalização");
				daemsAtual.setObservacaoLinha2("das Atividades de Pesquisa, Lavra, Extração, Transporte");
				daemsAtual.setObservacaoLinha3("e de Aproveitamento de Recursos Minerários (TFRM).");
				return daemsAtual;
			}


		} catch (NumberFormatException e) {
			logger.error("Erro de formatação numérica.", e);
			throw new SGIErrorException(e.getMessage());
		}catch(Exception e){
			logger.error("Exception.", e);
			throw new SGIErrorException(e.getMessage());
		}

		return null;
	}

	/**
	 - CPF/CNPJ				N 14
	 - Número do DAEMS		N 11
	 - Código do Tributo	N 3
	 - Data do Pagamento	N 8
	 - Valor do Pagamento	N 11,2 (virgula virtual, as últimas duas posições são os centavos)
	 */
	@Schedule(second="0", hour="20", minute="0",  info="ScheduleTFRM-atualizaDAEMS")
	public void atualizaSituacaoPagamento() throws SGIException, ParseException {

		try{

			DaemsWebService client = new DaemsWebServiceLocator();
			DaemsWebServiceSoap service = client.getDaemsWebServiceSoap();

			ConsultarDAEMSPagoResponseConsultarDAEMSPagoResult result = service.consultarDAEMSPago("518","IMASUL","IMASUL","");

			Object xmlContent = result.get_any()[0].getChildren().get(0);

			JAXBContext jaxbContext = JAXBContext.newInstance(InfoDAEMSPagas.class);

			Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
			unmarshaller.setEventHandler(new DefaultValidationEventHandler());

			InfoDAEMSPagas infoDaemsPagas = (InfoDAEMSPagas) unmarshaller.unmarshal(((org.w3c.dom.Node) xmlContent).getFirstChild());

			if (infoDaemsPagas == null || (infoDaemsPagas.getMensagemErro() != null && !infoDaemsPagas.getMensagemErro().isEmpty())) {
				throw new WebServiceException(infoDaemsPagas.getMensagemErro());
			}

			MaskFormatter maskFormatter = new MaskFormatter("###.###.###-##");
			maskFormatter.setValueContainsLiteralCharacters(false);

			SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");

			for(InfoDAEMSPagas.DaemsPagas daemsPaga : infoDaemsPagas.getDaemsPagas()) {

				for (InfoDAEMSPagas.DAEMS daems_ : daemsPaga.getDaems()) {

					String numeroDaems = daems_.getNumeroDaems();
					String dataPagamento = daems_.getDataPagamento();
					String valorPago = daems_.getValorPago();

					DAEMS daems = findByNumeroDocumento(maskFormatter.valueToString(numeroDaems));

					if (daems != null && !daems.getSituacao().equals(SituacaoDAEMS.PAGO)) {
						daems.setDataPagamentoRealizado(dateFormat.parse(dataPagamento));
						daems.setValorPagamento(Double.valueOf(valorPago));
						if (daems.getValorPagamento() >= daems.getValorTotal()) {
							daems.setSituacao(SituacaoDAEMS.PAGO);
						} else {
							daems.setSituacao(SituacaoDAEMS.PAGO_PARCIALMENTE);
						}
						save(daems);
					}
				}
			}

		} catch (ServiceException e) {
			e.printStackTrace();
		} catch (RemoteException e) {
			e.printStackTrace() ;
		} catch (JAXBException e) {
            e.printStackTrace();
		}
	}

	/**
	 * @return the rootPath
	 */
	private String getRootPath() {
		Context ctx;
		try {
			ctx = new InitialContext();
			rootPath = (String) ctx.lookup("java:app/data/root");
		} catch (NamingException e) {
			logger.error(e.getMessage(),e);
		}
		return rootPath;
	}
	
	private Double formatDecimalEditado(String number) {
		 number = number.replaceAll("\\.", "").replace("," ,".");
		 return Double.parseDouble(number);
	}
	
	private String formatDecimalReport(Double number) {
		NumberFormat nf = NumberFormat.getCurrencyInstance();
		DecimalFormatSymbols decimalFormatSymbols = ((DecimalFormat) nf).getDecimalFormatSymbols();
		decimalFormatSymbols.setCurrencySymbol("");
		((DecimalFormat) nf).setDecimalFormatSymbols(decimalFormatSymbols);
		String n = nf.format(number);
		return n;
	}

    private ReportDAEMS setReport(DAEMS daems) {
        DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        ReportDAEMS report = new ReportDAEMS();
        report.setAtualizacaoMonetaria(formatDecimalReport(daems.getAtualizacaoMonetaria()));
        report.setCodigoBarrasTexto(daems.getCodigoBarras());
        report.setDocumento(daems.getNumeroDocumento());
        report.setCodigoTributo(daems.getCodigoTributo().toString());
        report.setDataReferencia(daems.getMesAnoReferencia());
        report.setDataVencimento(df.format(daems.getDataVencimento()));
        report.setDataPagamento(df.format(daems.getDataPagamento()));
        report.setDocumentoContribuinte(daems.getIdentificacaoContribuinte());
        report.setJuros(formatDecimalReport(daems.getJuros()));
        report.setMulta(formatDecimalReport(daems.getMulta()));
        report.setNomeContribuinte(daems.getNomeContribuinte());
        report.setTotal(formatDecimalReport(daems.getValorTotal()));
        report.setValorPrincipal(formatDecimalReport(daems.getValorPrincipal()));
        report.setLinha4(daems.getObservacaoLinha1());
        report.setLinha5(daems.getObservacaoLinha2());
        report.setLinha6(daems.getObservacaoLinha3());
        report.setLinha8(daems.getObservacaoLinha4());
        return report;
    }

}
			