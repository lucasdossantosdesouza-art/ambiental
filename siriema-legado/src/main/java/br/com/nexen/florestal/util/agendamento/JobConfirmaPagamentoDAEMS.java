package br.com.nexen.florestal.util.agendamento;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import javax.enterprise.inject.Default;
import javax.persistence.Persistence;
import javax.xml.ws.WebServiceException;

import br.com.nexen.florestal.domain.wrapper.InfoDAEMSPagasWrapper;
import br.com.nexen.florestal.util.DataUtil;
import br.com.nexen.florestal.webservice.daemswebserviceclient.imp.DaemsWebServiceClientImp;

import br.com.nexen.florestal.model.DAEMSTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.util.NumberUtil;

/**
 * Facade responsável por ler o arquivo de confirmação de pagamento de DAEMS e
 * setar na TMF, as informações referentes ao pagamento e alterar o status do
 * pagamento para PAGO. Formato do arquivo: CNPJ/CPF/IE Numérico de 14. Nº do
 * Documento Numérico de 11. Valor arrecadado Numérico de 11. Data de referêcia
 * Numérico de 6 (MMAAAA). Data de pagamento Numérico de 8 (DDMMAAAA).
 * 
 * @author abrito
 */
@Default
public class JobConfirmaPagamentoDAEMS extends Job {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute() {

		try{
			DaemsWebServiceClientImp daemsWebServiceClientImp = new DaemsWebServiceClientImp();

			InfoDAEMSPagasWrapper infoDaemsPagas = daemsWebServiceClientImp.consultarDAEMSPagos("515","IMASUL","IMASUL","30");

			if (infoDaemsPagas == null || (infoDaemsPagas.getMensagemErro() != null && !infoDaemsPagas.getMensagemErro().isEmpty())) {
				log.error("Erro ao obter DAEMS : " + infoDaemsPagas.getMensagemErro());
				throw new WebServiceException(infoDaemsPagas.getMensagemErro());
			}

			em = Persistence.createEntityManagerFactory("xfweb").createEntityManager();
			em.getTransaction().begin();

			for(InfoDAEMSPagasWrapper.DAEMSWrapper daemsPaga : infoDaemsPagas.getDaemsPagas()) {

					String numeroDaems = daemsPaga.getNumeroDaems();
					String dataPagamento = daemsPaga.getDataPagamento();
					String valorPago = daemsPaga.getValorPago();

					DAEMSTMF daemstmf = DAEMSTMF.findDAEMSTMFByNumeroDAEMS(numeroDaems);

					TMF tmf = null;
					if (daemstmf != null) {
						daemstmf = em.merge(daemstmf);

						if (daemstmf.getTmf() != null) {
							tmf = daemstmf.getTmf();
							tmf.setNumeroDAEMS(daemstmf.getNumeroDAEMS());

							if (TMF.StatusPagamento.NAO_PAGO.equals(daemstmf.getTmf().getStatusPagamento())) {
								Date dataPagamento_ = formatarData(formatarDataPagamento(dataPagamento));
								tmf.setDataPagamento(dataPagamento_);
								tmf.setValorPago(NumberUtil.convertToDouble(valorPago.trim()));
								tmf.setStatusPagamento(TMF.StatusPagamento.PAGO);
								daemstmf.setTmf(tmf);
							}

							//Apagar os DAEMS anteriores que não foram pagos
							Iterator<DAEMSTMF> iDAEMSTMF = DAEMSTMF.findAllDAEMSTMFByPkTMFAndNumeroDAEMS(tmf.getPkTMF(), tmf.getNumeroDAEMS());
							while (iDAEMSTMF.hasNext()) {
								DAEMSTMF delDaems = iDAEMSTMF.next();
								delDaems = em.merge(delDaems);
								em.remove(delDaems);
							}
						}
						em.merge(daemstmf);
					}
			}
			em.getTransaction().commit();

	} catch (Exception e) {
		e.printStackTrace();
		log.error(e);
	}finally {
			em.close();
	}
}

	private String formatarDataPagamento(String data) {
		return data.substring(6,8) + "/" + data.substring(4,6) +  "/" + data.substring(0, 4);
	}

	private Date formatarData(String data){
		try {
			return new SimpleDateFormat("dd/MM/yyyy").parse(data);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}

}
