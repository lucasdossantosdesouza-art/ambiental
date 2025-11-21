package br.gov.ms.imasul.siriema.schedule;

import br.com.nexen.florestal.facade.insert.FacadeInsertPessoaFisica;
import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.client.MicroServiceSicarClient;
import br.gov.ms.imasul.siriema.dao.CarDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.repository.MovimentacaoCompensacaoRepository;
import br.gov.ms.imasul.siriema.repository.TcraeCarRepository;
import br.gov.ms.imasul.siriema.util.Util;
import br.gov.ms.imasul.siriema.wrapper.CarConflitoWrapper;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;
import org.joda.time.LocalDate;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.validation.ConstraintViolationException;
import java.io.IOException;
import java.util.*;

@Stateless
@LocalBean
public class CARSchedule {
	
	@EJB IBaseDAO dao;
	
	@EJB CarDAO carDAO;
	
	@EJB ICarBO carBO;

	@EJB IOficioPendenciaBO oficioPendenciaBO;

	@EJB ITransferenciaCotasBO transferenciaCotasBO;

	@EJB ConflitoPerimetroCarBO conflitoPerimetroCarBO;

	@EJB MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

	@Inject	TcraeCarRepository tcraeCarRepository;

	@EJB TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

	@Inject	MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;

	@EJB IAnaliseCarBO analiseCarBO;

	@EJB
	ITcraeCarBO tcraeCarBO;

	@EJB
	PendenciaFinanceiraTcraeCarBO pendenciaFinanceiraTcraeCarBO;

	private static final Logger logger = Logger.getLogger( CARSchedule.class );

	@Resource(lookup = "java:app/data/temp")
	private String pathTemp = null;
	
	

	public void atualizarSituacaoPagamento() throws SGIException {
		try {

			List<CAR> carsAEnviarEmail = new ArrayList<CAR>();
			List<ProcessoAdministrativoBoleto> listProcessoAdministrativoBoleto
				= getProcessoAdministrativoBoletoBySituacaoPagamentoAndSituacaoUltimoBoleto(SituacaoPagamentoCar.PENDENTE, EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO));

			listProcessoAdministrativoBoleto.addAll(
					findAllByUltimoBoletoEmAbertoQuePossuaTcrae(SituacaoPagamentoTcrae.PENDENTE, EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO))
			);

			if(CollectionUtils.isNotEmpty(listProcessoAdministrativoBoleto)) {
				for (ProcessoAdministrativoBoleto pab : listProcessoAdministrativoBoleto) {

					CAR car = (CAR) pab.getProcessoAdministrativo();
					if(pab.getBoleto() != null) {
						dao.refresh(pab.getBoleto());
					}
					validaBoletoCAR(carsAEnviarEmail, pab, car);
					validaBoletoTcrae(pab, car);

					pendenciaFinanceiraTcraeCarBO.resolvePendenciaFinanceiraTcrae(car);

					carBO.save(car);
				}

				enviaEmailCAR(carsAEnviarEmail);
			}
		} catch (Exception e) {
			logger.error( "@Schedule->CAR->atualizarSituacaoPagamento ... ERRO: " + e.getMessage(), e );
			e.printStackTrace();
			return;
		}
		logger.info( "@Schedule->CAR->atualizarSituacaoPagamento ... OK" );
	}

	private void validaBoletoTcrae(ProcessoAdministrativoBoleto pab, CAR car) {
		if (pab.getTcraeCar() != null && !existeBoletoTcraeEmitido(pab.getTcraeCar())) {
            validaPagamentoBoletosTcraes(car);
            carDAO.update(car);
        }
	}

	private void validaBoletoCAR(List<CAR> carsAEnviarEmail, ProcessoAdministrativoBoleto pab, CAR car) {
		if (!existeBoletoEmitidoCar(pab.getProcessoAdministrativo())) {
            car.setSituacaoPagamento(SituacaoPagamentoCar.PAGO);
            carDAO.update(car);
			carsAEnviarEmail.add(car);
			if(verificaPendenciaFinanceiraCAR(car)){
                car.setSituacaoCar(SituacaoCar.INSCRITO);
                carDAO.update(car);
            }
		}
	}

	private void enviaEmailCAR(List<CAR> carsAEnviarEmail) throws Exception {
		if(CollectionUtils.isNotEmpty(carsAEnviarEmail)){
			for (CAR car : carsAEnviarEmail) {
				String path = car.isPendencia() ? "car/templates/pospagamentoinscritopedente.html" : "car/templates/pospagamentoinscrito.html";
				enviaEmailParticipesCAR(car.getProcessoAdministrativoParticipes(), car, path, "ÓRGÃO AMBIENTAL::CAR - análise Automática");
			}
		}
	}

	private boolean existeBoletoTcraeEmitido(TcraeCar tcraeCar) throws SGIException {
		try {
			List <ProcessoAdministrativoBoleto> list =  dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllByProcessoAdministrativoAndSituacaoBoletoByTcraeCar")
					.setParam("tcraeCar", tcraeCar)
					.setParam("processoAdministrativo", tcraeCar.getCar())
					.setParam("situacaoBoleto", SituacaoBoleto.EMITIDO)
					.getResultList();

			return CollectionUtils.isNotEmpty(list);

		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	private void validaPagamentoBoletosTcraes(CAR car) {

		try {
			List<TcraeCar> tcraes = tcraeCarRepository.findAllByCAR(car);

			if(CollectionUtils.isNotEmpty(tcraes)){
				for (TcraeCar tcrae : tcraes) {

					List<ProcessoAdministrativoBoleto> boletosTcrae
							= getProcessoAdministrativoBoletoBySituacaoPagamentoTcraeAndSituacaoUltimoBoletoAndTcrae(SituacaoPagamentoTcrae.PENDENTE, EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO), tcrae);

					for(ProcessoAdministrativoBoleto boletoTcrae : boletosTcrae){

						if(!existeBoletoTcraeEmitido(boletoTcrae.getTcraeCar())){
							TcraeCar tcraeCar = boletoTcrae.getTcraeCar();
							tcraeCar.setSituacaoPagamentoTcrae(SituacaoPagamentoTcrae.PAGO);
							tcraeCarBO.save(tcrae);
						}
					}
				}
			}

		} catch (Exception e) {
			System.out.println("@Schedule->CAR->TCRAE->validaPagamentoBoletosTcraes ... ERRO");
			e.printStackTrace();
		}

		System.out.println("@Schedule->CAR->TCRAE->validaPagamentoBoletosTcraes ... OK");

	}

	public void verificarPendenciaVencida() throws SGIException {
		try {
			List<ProcessoAdministrativoPendencia> listPendencias = dao.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia.findAllFromCARBySituacao")
					.setParam("situacao", SituacaoPendencia.ABERTA)
					.getResultList();

			List<ProcessoAdministrativoPendencia> listaEnviarEmail = new ArrayList<>();
			if(listPendencias != null) {

				for (ProcessoAdministrativoPendencia pendencia : listPendencias) {
					CAR car = (CAR) pendencia.getProcessoAdministrativo();
					Integer prazo = pendencia.getPrazo();


					if (prazo != null && !EnumSet.of(SituacaoCar.CANCELADO,
							SituacaoCar.IRREGULAR,
							SituacaoCar.SUSPENSO)
							.contains(car.getSituacaoCar())) {

						Calendar endDate = Calendar.getInstance();
						endDate.setTime(pendencia.getDataCriacao());
						if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.DAY_OF_MONTH)) {
							endDate.add(Calendar.DAY_OF_MONTH, prazo);

						} else if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.MONTH)) {
							endDate.add(Calendar.MONTH, prazo);
						}

						Date dataVencimento = Util.format(endDate.getTime(), "dd/MM/yyyy");
						Date dataAtual = Util.format(new Date(), "dd/MM/yyyy");

						if (dataVencimento.before(dataAtual)) {
							car.setSituacaoCar(SituacaoCar.PENDENTE);
							dao.update(car);
							listaEnviarEmail.add(pendencia);
						}
					}
				}

				try {
					for (ProcessoAdministrativoPendencia pendencias : listaEnviarEmail) {
						CAR car = (CAR) pendencias.getProcessoAdministrativo();
						String path = getPathFileEmailNotificacaoPendencia(pendencias);
						if (path != null && car.getProcessoAdministrativoParticipes() != null) {
							for (ProcessoAdministrativoParticipe participe : car.getProcessoAdministrativoParticipes()) {
								carScheduleEnviaEmail(participe.getPessoa(), car, path, "ÓRGÃO AMBIENTAL::CAR");
							}
						}
					}

				} catch (FalhaEnvioEmailException e) {
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			System.out.println("@Schedule->CAR->verificarPendenciaVencida ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->CAR->verificarPendenciaVencida ... OK");
	}

	
	private List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletoBySituacaoPagamentoAndSituacaoUltimoBoleto(SituacaoPagamentoCar situacaoPagamentoCar, 
			EnumSet<SituacaoBoleto> situacaoBoleto) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllBySituacaoPagamentoCarAndSituacaoUltimoBoleto")
					.setParam("situacaoPagamento", situacaoPagamentoCar)
					.setParam("situacaoBoleto", situacaoBoleto)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	private List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletoBySituacaoPagamentoTcraeAndSituacaoUltimoBoletoAndTcrae(SituacaoPagamentoTcrae situacaoPagamentoTcrae,
																																	  EnumSet<SituacaoBoleto> situacaoBoleto,
																																	  TcraeCar tcraeCar) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllBySituacaoPagamentoCarAndSituacaoUltimoBoletoByTcraeCar")
					.setParam("situacaoPagamentoTcrae", situacaoPagamentoTcrae)
					.setParam("situacaoBoleto", situacaoBoleto)
					.setParam("tcraeCar", tcraeCar)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	private List<ProcessoAdministrativoBoleto> findAllByUltimoBoletoEmAbertoQuePossuaTcrae(SituacaoPagamentoTcrae situacaoPagamentoTcrae,
																																	  EnumSet<SituacaoBoleto> situacaoBoleto
																																	  ) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllByUltimoBoletoEmAbertoQuePossuaTcrae")
					.setParam("situacaoPagamentoTcrae", situacaoPagamentoTcrae)
					.setParam("situacaoBoleto", situacaoBoleto)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	private boolean existeBoletoEmitidoCar(ProcessoAdministrativo processoAdministrativo) throws SGIException {
		try {
			List <ProcessoAdministrativoBoleto> list =  dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllByProcessoAdministrativoAndSituacaoBoleto")
					.setParam("processoAdministrativo", processoAdministrativo)
					.setParam("situacaoBoleto", SituacaoBoleto.EMITIDO)
					.getResultList();
			if(list==null || list.size()==0){
				return false;
			}
			return true;

		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	private void enviaEmailParticipesCAR(List<ProcessoAdministrativoParticipe> participes, CAR model, String path, String subject) throws Exception{
		for(ProcessoAdministrativoParticipe participe : participes){
			carScheduleEnviaEmail(participe.getPessoa(), model, path, subject);
		}
	}
	
	private void carScheduleEnviaEmail(Pessoa pessoa, CAR model, String path, String subject) throws Exception {
		if(pessoa == null){
			throw new Exception("Pessoa Não encontrada!");
		}
		
		if(pessoa.getEmail() == null || pessoa.getEmail().isEmpty()){
			throw new Exception("E-mail Não encontrado!");
		}
		try{
			MailSenderUtil mail = new MailSenderUtil("", "");
			
			String messageTemplate = mail.templateFromFile(path);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("PESSOA.NOME", pessoa.getNomePessoa());
			map.put("IMOVEL.NOME", model.getImovel().getNome());
			map.put("CAR.NUMERO", model.getNumero());
			map.put("PESSOA.EMAIL", pessoa.getEmail());
			map.put("SERVER.HOST", mail.getHostName());

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);
			
			mail.addEmail(pessoa.getEmail());
			mail.setSubject(subject);
			mail.setMessage(messageBody);
			mail.send();
		}catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
		}
	}
	

	private String getPathFileEmailNotificacaoPendencia(
			ProcessoAdministrativoPendencia pendencia) {
		String path = null;
		switch(pendencia.getTipo()){
			case FINANCEIRO:
				path = "car/templates/scheduleavisopendenciafinanceira.html";
				break;
			case PASSIVO_DE_APP:
				path = "car/templates/scheduleavisopendenciapassivoapp.html";
				break;
			case PASSIVO_DE_RESERVA_LEGAL:
				path = "car/templates/scheduleavisopendenciapassivoRL.html";
				break;
			default:
				break;
		}
		return path;
	}

	public void verificarOficioPendenciaVencido() throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("categoria", CategoriaProcessoAdministrativo.CAR);
			TipoProcessoAdministrativo tipoProcessoAdministrativo = dao.findOneByFilter(TipoProcessoAdministrativo.class, filters);
			Date dataAtual = new Date();
			Date dataAtualFormatada = Util.format(dataAtual, "dd/MM/yyyy");

			List<OficioPendencia> listOficioPendencia = carDAO.findOficiosCARVencidosBySituacao(SituacaoOficioPendencia.ENVIADO);
			for(OficioPendencia oficioPendencia : listOficioPendencia){
				if(oficioPendencia.getDataVencimento() != null){
					Date dataVencimento = Util.format(oficioPendencia.getDataVencimento(), "dd/MM/yyyy");
					if(dataVencimento.before(dataAtualFormatada)){
						CAR car = (CAR) oficioPendencia.getProcessoAdministrativo();
						car.setSituacaoCar(SituacaoCar.SUSPENSO);
						car.setDataHoraSuspensao(new Date());
						dao.update(car);
					}
				}

			}
			try{
				for(OficioPendencia oficioPendencias : listOficioPendencia){
					if(oficioPendencias.getDataVencimento() != null) {
						Date dataVencimento = Util.format(oficioPendencias.getDataVencimento(), "dd/MM/yyyy");
						if (dataVencimento.before(dataAtualFormatada)) {
							CAR car = (CAR) oficioPendencias.getProcessoAdministrativo();
							enviaEmailParticipesCAR(car.getProcessoAdministrativoParticipes(), car, "car/templates/carirregular.html", "ÓRGÃO AMBIENTAL::CAR - análise Automática");
						}
					}
				}

			}catch (FalhaEnvioEmailException e) {
				e.printStackTrace();
			}
		}catch (Exception e) {
			System.out.println("@Schedule->CAR->verificarPendenciaVencida ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->CAR->verificarPendenciaVencida ... OK");
	}

	public void verificarPrazoTituloCotasEMatricula() throws SGIException {
		try {
			List<ProcessoAdministrativoPendencia> pendencias = carBO.findAllPendeciaDocumentalTcraeByCarNaoFinalizada();

			for(ProcessoAdministrativoPendencia pendencia : pendencias) {
				CAR car = (CAR) pendencia.getProcessoAdministrativo();
				Integer prazo = pendencia.getPrazo();

				if (prazo != null && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {

					Calendar endDate = Calendar.getInstance();
					endDate.setTime(pendencia.getDataCriacao());
					if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.DAY_OF_MONTH)) {
						endDate.add(Calendar.DAY_OF_MONTH, prazo);

					} else if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.MONTH)) {
						endDate.add(Calendar.MONTH, prazo);
					}

					Date dataVencimento = Util.format(endDate.getTime(), "dd/MM/yyyy");
					Date dataAtual = Util.format(new Date(), "dd/MM/yyyy");

					long diasAtePrazo = ((dataVencimento.getTime() - dataAtual.getTime()) + 3600000) / 86400000L;

					if ((dataAtual.before(dataVencimento) && diasAtePrazo <= 10) || dataAtual.equals(dataVencimento)) {


						for(ProcessoAdministrativoParticipe participe : car.getProcessoAdministrativoParticipes()) {
							try {
								carBO.enviaEmailPrazoTituloCotasMatricula(participe.getPessoa(), car);
							}catch (FalhaEnvioEmailException e) {
								e.printStackTrace();
								continue;
							}
						}

					}
				}
			}
		}catch (Exception e) {
			System.out.println("@Schedule->CAR->verificarPrazoTituloCotasEMatricula ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->CAR->verificarPrazoTituloCotasEMatricula ... OK");
	}

	private List<ProcessoAdministrativoPendencia> getPendenciasByCARAndSituacao(CAR car,
			SituacaoPendencia situacaoPendencia) throws SGIException {
		try {
			return carDAO.<ProcessoAdministrativoPendencia> runNamedQuery("ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndSituacao")
					.setParam("processoAdministrativo", car)
					.setParam("situacao", situacaoPendencia)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	private boolean verificaPendenciaFinanceiraCAR(CAR car) throws SGIException {
		try {
			List<ProcessoAdministrativoPendencia> listPendencia = getPendenciasByCARAndSituacao(car, 
					SituacaoPendencia.ABERTA);
			boolean semPendencia = true;

			if(!listPendencia.isEmpty()){
				for(ProcessoAdministrativoPendencia pendencia : listPendencia){
					if(pendencia.getTipo().equals(TipoPendenciaProcessoAdministrativo.FINANCEIRO)){
						pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
						pendencia.setDataFinalizacao(new Date());
						carDAO.update(pendencia);
					} else if(!pendencia.getTipo().equals(TipoPendenciaProcessoAdministrativo.FINANCEIRO) && pendencia.getSituacao().equals(SituacaoPendencia.ABERTA)){
						semPendencia = false;
					}
				}
			}

			return semPendencia;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		
	}

	private void resolvePendenciaTcraeByCar(CAR car) throws SGIException {
		try {
			List<ProcessoAdministrativoPendencia> listPendenciaTcrae = getPendenciasByCARAndSituacao(car,
					SituacaoPendencia.ABERTA);

			if(!listPendenciaTcrae.isEmpty()){
				for(ProcessoAdministrativoPendencia pendencia : listPendenciaTcrae){
					if(pendencia.getTipo().equals(TipoPendenciaProcessoAdministrativo.FINANCEIRO_TCRAE)){
						pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
						pendencia.setDataFinalizacao(new Date());
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}

	}
	
	public void atualizaSituacaoPendenciaCompensacao(){
		List<CAR> cars = carBO.findAllByTipoPendenciaAndAlternativaCompensacao(TipoPendenciaProcessoAdministrativo.TCRAE, SituacaoPendencia.ABERTA);
		if (!cars.isEmpty()) {
			for (CAR car : cars) {
				List<TcraeCar> tcraes = carBO.findAllTcraeCARByCARBeneficiarioAndNotSituacoes(car, EnumSet.of(SituacaoTcraeCar.REGULAR));
				if (tcraes!= null && tcraes.isEmpty()) {
					List<ProcessoAdministrativoPendencia> pendencias = car.getProcessoAdministrativoPendencias();
					if (!pendencias.isEmpty()) {
						for (ProcessoAdministrativoPendencia processoAdministrativoPendencia : pendencias) {
							if (TipoPendenciaProcessoAdministrativo.TCRAE.equals(processoAdministrativoPendencia.getTipo())) {
								processoAdministrativoPendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
								processoAdministrativoPendencia.setDataFinalizacao(new Date());
							}
						}
					}
				}
			}
		}
	}
	
	
	/**
	 * Esse schedule será chamado assim que definir as novas regras de conflitos de perimetro.
	 */
	public void reprocessarCarsComConflitos() throws Throwable{
		try {
			/**
			 * Somente CARs com situação diferente de Incompleto, Excluído, Retificado e Cancelado devem ser reprocessados.
			 */
			EnumSet<SituacaoCar> situacoes = EnumSet.allOf(SituacaoCar.class);
			situacoes.remove(SituacaoCar.INCOMPLETO);
			situacoes.remove(SituacaoCar.RETIFICADO);
			situacoes.remove(SituacaoCar.CANCELADO);
			situacoes.remove(SituacaoCar.EM_RETIFICACAO);
			
			List<CAR> carsComConflito = dao
					.getEntityManager()
					.createQuery(
							"Select c From CAR c Where c.situacaoCar in :situacoes")
					.setParameter("situacoes", situacoes)
					.getResultList();
			
			for(CAR car: carsComConflito){
				carBO.resolveConflitosPerimetroAnteriores(car);

				List<CarConflitoWrapper> conflitosWrapper = conflitoPerimetroCarBO.findJsonCARsConflitantes(car.getId());
				List<ConflitoPerimetroCar> conflitos = conflitoPerimetroCarBO.convertJsonToConflitoPerimetroCar(car, conflitosWrapper);

				if(!CollectionUtils.isNotEmpty(conflitos)){
					
					conflitoPerimetroCarBO.processaSituacoesCarsConflitantes(conflitos, car);
					
					List<ConflitoPerimetroCar> listConflitosPerimetros = conflitoPerimetroCarBO.createListConflitoPerimetroCarByConflitos(conflitos);
					
					criaPendenciasPerimetroCAR(car, conflitos);
					
					if (SituacaoCar.INSCRITO.equals(car.getSituacaoCar())) {
						resolveAllPendenciasByProcessoAdministrativoAndTipo(
								car,
								TipoPendenciaProcessoAdministrativo.CONFLITO);
					}
					
					saveCarAndConflitoPerimetro(car, listConflitosPerimetros);
					car.setSituacaoCar(SituacaoCar.INSCRITO);
					carBO.verificaSeCarPendente(car);
					car = carDAO.update(car);
					List<ConflitoPerimetroCar> conflitosPerimetro = carBO.getConflitosPerimetroByCAR(car);
					List<CAR> carsPendentesConflitoPerimetro = carBO.construirListaCarsPendentesPorConflitoDePerimetro(conflitosPerimetro);
					
					/**
					 * Aqui deverá ser enviado os emails para os CARs que estáo com conflitos
					 * A MENSAGEM será IMPLEMENTADA FUTURAMENTE, ASSIM QUE MUDAR AS REGRAS DE CONFLITOS
					 */
				}
			}
			System.out.println("@Schedule->CAR->reprocessarCarsComConflitos ... OK");
		} catch (Exception e) {
			System.out.println("@Schedule->CAR->reprocessarCarsComConflitos ... ERRO");
			e.printStackTrace();
		}
	}
	
	private boolean isValidJson(String jsonConflitos) {
		return jsonConflitos != null && jsonConflitos.replace("[]", "").length() > 0;
	}

	public CAR saveCarAndConflitoPerimetro(CAR car, List<ConflitoPerimetroCar> list) throws Exception{
		car =  carDAO.update(car);
		saveCarsConflitantes(list);
		insertConflitoPerimetroCares(car, list);
		return car;
	}
	
	public void saveCarsConflitantes(List<ConflitoPerimetroCar> list) throws Exception{
		for (ConflitoPerimetroCar conflitoPerimetroCar : list) {
			conflitoPerimetroCar.setCarConflitante(carDAO.update(conflitoPerimetroCar.getCarConflitante()));
		}
	}
	
	public void insertConflitoPerimetroCares(CAR car, List<ConflitoPerimetroCar> list) throws Exception {
		for (ConflitoPerimetroCar item : list) {
			deleteConflitoPerimetroCar(item.getCAR(), item.getCarConflitante());
			carDAO.update(item);
	        if (!car.getConflitoPerimetroCars().contains(item)) {
	        	car.getConflitoPerimetroCars().add(item);
	        }
		}
	}
	
	private void criaPendenciasPerimetroCAR(CAR car, List<ConflitoPerimetroCar> listConflitos) throws Exception{
		if(car.getSituacaoCar().equals(SituacaoCar.PENDENTE)) {
			if(findAllByProcessoAdministrativoAndTipoAndSituacao(
							car, SituacaoPendencia.ABERTA, 
							TipoPendenciaProcessoAdministrativo.CONFLITO).isEmpty()) {
				criaAndSavePendenciaConflitoPerimetro(car);
			}
		
		}
		
		for(ConflitoPerimetroCar conflito : listConflitos) {
			if(conflito.getCarConflitante().getSituacaoCar().equals(SituacaoCar.PENDENTE)) {
				if(findAllByProcessoAdministrativoAndTipoAndSituacao(
								conflito.getCarConflitante(), SituacaoPendencia.ABERTA, 
								TipoPendenciaProcessoAdministrativo.CONFLITO).isEmpty()) {
					criaAndSavePendenciaConflitoPerimetro(conflito.getCarConflitante());
				}
			}
		}
		
		
	}
	
	public void criaAndSavePendenciaConflitoPerimetro(CAR car) throws ConstraintViolationException, Exception {
		ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
		pendencia.setDataCriacao(new Date());
		pendencia.setProcessoAdministrativo(car);
		pendencia.setTipo(TipoPendenciaProcessoAdministrativo.CONFLITO);
		pendencia.setTitulo("Conflito de sobreposição de Perímetro");
		pendencia.setSituacao(SituacaoPendencia.ABERTA); 
		pendencia.setDescricao("pendência gerada automaticamente pelo sistema: foi identificado um conflito de sobreposição de Perímetro "
							 + "com outro imóvel. Por esse motivo, seu CAR encontra-se Pendente e é necessário "
							 + "que resolva essa pendência para podermos dar prosseguimento na sua análise. "
							 + "Para visualizar o conflito, acesse o Mapa do imóvel.");
		
		dao.insert(pendencia);
	}
	
	@SuppressWarnings("unchecked")
	public List<ProcessoAdministrativoPendencia> findAllByProcessoAdministrativoAndTipoAndSituacao(ProcessoAdministrativo processoAdministrativo, 
			SituacaoPendencia situacaoPendencia, TipoPendenciaProcessoAdministrativo tipoPendencia){
		
		return (List<ProcessoAdministrativoPendencia>) dao.getEntityManager().createQuery("Select pap From ProcessoAdministrativoPendencia pap "
				+ "Where pap.processoAdministrativo = :processoAdministrativo And pap.situacao = :situacao And pap.tipo = :tipo")
				 .setParameter("processoAdministrativo", processoAdministrativo)
				 .setParameter("situacao", situacaoPendencia)
				 .setParameter("tipo", tipoPendencia)
				 .getResultList();
	}
	
	public void resolveAllPendenciasByProcessoAdministrativoAndTipo(ProcessoAdministrativo processoAdministrativo, TipoPendenciaProcessoAdministrativo tipoPendencia){
		carDAO.createQuery("Update ProcessoAdministrativoPendencia pap Set pap.situacao = :situacao, pap.dataFinalizacao = :dataFinalizacao "
				+ "Where pap.processoAdministrativo = :processoAdministrativo And pap.tipo = :tipo")
				 .setParameter("processoAdministrativo", processoAdministrativo)
				 .setParameter("situacao", SituacaoPendencia.RESOLVIDA)
				 .setParameter("tipo", tipoPendencia)
				 .setParameter("dataFinalizacao", new Date())
				 .executeUpdate();
	}
	
	public void deleteConflitoPerimetroCar(CAR car, CAR carConflitante) throws Exception {
		carDAO.getEntityManager().createQuery("Delete from ConflitoPerimetroCar a "
										 + "Where a.car = :car And a.carConflitante = :carConflitante")
										 .setParameter("car", car)
										 .setParameter("carConflitante", carConflitante)
										 .executeUpdate();
		car.getConflitoPerimetroCars().clear();
	}

	public void atualizaCarsCanceladosSicar() throws IOException {
		new MicroServiceSicarClient().enviaCarsCanceladosSicar();
	}

	//Pega um ofício de pendência enviado e seta nova data de vencimento do Ofício (dataAtual + os dias do prazo do tipo de processo)
	public void verificaCarsSuspensosAndOficiosPendencia() {
		List<CAR> cars = findAllCarsSuspensosComBoletoPago();
		for (CAR car : cars) {
			List<OficioPendencia> oficiosByCar = oficioPendenciaBO.findAllByProcessoAdministrativo(car);
			for (OficioPendencia oficio : oficiosByCar) {
				if (oficio.getSituacao().equals(SituacaoOficioPendencia.ENVIADO)){
					oficio.setDataVencimento(buildDataPrazo(new Date(), car.getTipoProcesso().getPrazo()));
					car.setSituacaoCar(SituacaoCar.PENDENTE);
					oficioPendenciaBO.save(oficio);
					try {
						enviaEmailParticipesCAR(car.getProcessoAdministrativoParticipes(),car,
								"car/templates/reativacaocar.html", "CAR-Reativação" );
					} catch (Exception e) {
						e.printStackTrace();
					}

				}

			}
		}

	}

	private Date buildDataPrazo(Date dataDeHoje, Integer prazo) {
		Calendar c = Calendar.getInstance();
		c.setTime(dataDeHoje);
		c.add(Calendar.DATE,+ prazo);
		return c.getTime();
	}

	@SuppressWarnings("unchecked")
	public List<CAR> findAllCarsSuspensosComBoletoPago(){

		return (List<CAR>) dao.getEntityManager().createQuery("select c from CAR c, ProcessoAdministrativoBoleto pb"
				+ " Where c = pb.processoAdministrativo" +
				" and pb.boleto.situacaoBoleto in (br.gov.ms.imasul.siriema.domain.SituacaoBoleto.PAGO," +
				" br.gov.ms.imasul.siriema.domain.SituacaoBoleto.DUPLICADO)" +
				" and c.situacaoCar = br.gov.ms.imasul.siriema.domain.SituacaoCar.SUSPENSO" +
				" and pb.reativacao = true").getResultList();
	}

	public void verificacaoCarSuspensosAMaisdeUmAno() {
		List<CAR> carsSuspensos = findAllCarsSuspensos();
		for (CAR car :carsSuspensos) {
            car.setSituacaoCar(SituacaoCar.CANCELADO);
            car.setJustificativaCancelamento("Cancelamento do CAR realizado automaticamente pelo sistema devido " +
                    "ao cadastro estar a mais de uma ano na situação Suspenso.");
            car.setDataCancelamento(new Date());
            car.setSituacaoProcesso(SituacaoProcesso.CANCELADO);
            carBO.atualizaAreaImovelByCAR(car);
			carBO.save(car);
		}
	}

	@SuppressWarnings("unchecked")
	public List<CAR> findAllCarsSuspensos(){

		return (List<CAR>) dao.getEntityManager().createQuery("select c from CAR c"
				+ " Where c.situacaoCar = br.gov.ms.imasul.siriema.domain.SituacaoCar.SUSPENSO" +
				" and c.dataHoraSuspensao < :dataVencida")
				.setParameter("dataVencida", LocalDate.now().minusYears(1).toDate())
				.getResultList();
	}


	public void verificarPrazoTermoCompensacaoEMatricula() throws SGIException{
		try {
			List<ProcessoAdministrativoPendencia> pendencias = carBO.findAllPendenciaDocumentalTransacaoByCarNaoFinalizada();

			for(ProcessoAdministrativoPendencia pendencia : pendencias) {
				CAR car = (CAR) pendencia.getProcessoAdministrativo();
				Integer prazo = pendencia.getPrazo();

				if (prazo != null && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {

					Calendar endDate = Calendar.getInstance();
					endDate.setTime(pendencia.getDataCriacao());
					if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.DAY_OF_MONTH)) {
						endDate.add(Calendar.DAY_OF_MONTH, prazo);

					} else if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.MONTH)) {
						endDate.add(Calendar.MONTH, prazo);
					}

					Date dataVencimento = Util.format(endDate.getTime(), "dd/MM/yyyy");
					Date dataAtual = Util.format(new Date(), "dd/MM/yyyy");

					long diasAtePrazo = ((dataVencimento.getTime() - dataAtual.getTime()) + 3600000) / 86400000L;

					if ((diasAtePrazo <= 10 && dataAtual.before(dataVencimento)) || dataAtual.equals(dataVencimento)) {
						try {
							carBO.enviaEmailBeneficiario(car);
						}catch (FalhaEnvioEmailException e){
							e.printStackTrace();
							continue;
						}

					}
				}
			}

		}catch (FalhaEnvioEmailException e) {
			e.printStackTrace();
		}catch (Exception e) {
			System.out.println("@Schedule->CAR->verificarPrazoTituloCotasEMatricula ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->CAR->verificarPrazoTituloCotasEMatricula ... OK");

	}


	public void verificarPrazoTermoCancelamentoTcrae() throws SGIException{
		try {
			List<ProcessoAdministrativoPendencia> pendencias = carBO.findAllPendenciaDocumentalCancelamentoTcraeAberta();

			for(ProcessoAdministrativoPendencia pendencia : pendencias) {
				CAR car = (CAR) pendencia.getProcessoAdministrativo();
				Integer prazo = pendencia.getPrazo();

				if (prazo != null && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {

					Calendar endDate = Calendar.getInstance();
					endDate.setTime(pendencia.getDataCriacao());
					if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.DAY_OF_MONTH)) {
						endDate.add(Calendar.DAY_OF_MONTH, prazo);

					} else if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.MONTH)) {
						endDate.add(Calendar.MONTH, prazo);
					}

					Date dataVencimento = Util.format(endDate.getTime(), "dd/MM/yyyy");
					Date dataAtual = Util.format(new Date(), "dd/MM/yyyy");

					long diasAtePrazo = ((dataVencimento.getTime() - dataAtual.getTime()) + 3600000) / 86400000L;

					if ((diasAtePrazo <= 10 && dataAtual.before(dataVencimento)) || dataAtual.equals(dataVencimento)) {
						try {
							analiseCarBO.enviaEmailValidacaoSolicitacaoCancelamento(car);
						}catch (FalhaEnvioEmailException e){
							e.printStackTrace();
							continue;
						}

					}
				}
			}

		}catch (FalhaEnvioEmailException e) {
			e.printStackTrace();
		}catch (Exception e) {
			System.out.println("@Schedule->CAR->verificarPrazoTermoCancelamentoTcrae ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->CAR->verificarPrazoTermoCancelamentoTcrae ... OK");

	}

    public void verificaPrazoPendenciaDocumentalTcraeDoador() {
        try {
            List<ProcessoAdministrativoPendencia> pendencias = carBO.findAllPendeciaDocumentalTcraeByCarNaoFinalizada();

            for(ProcessoAdministrativoPendencia pendencia : pendencias) {
                CAR car = (CAR) pendencia.getProcessoAdministrativo();
                Integer prazo = pendencia.getPrazo();

                if (prazo != null && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {

                    Calendar endDate = Calendar.getInstance();
                    endDate.setTime(pendencia.getDataCriacao());
                    if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.DAY_OF_MONTH)) {
                        endDate.add(Calendar.DAY_OF_MONTH, prazo);

                    } else if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.MONTH)) {
                        endDate.add(Calendar.MONTH, prazo);
                    }

                    Date dataVencimento = Util.format(endDate.getTime(), "dd/MM/yyyy");
                    Date dataAtual = Util.format(new Date(), "dd/MM/yyyy");

                    if(dataAtual.after(dataVencimento)){
                        List<MovimentacaoCompensacao> movimentacaoCompensacoesList = movimentacaoCompensacaoRepository.findMovimentacoesByCarByDoacao(car);
                        cancelarTcraeCar(car);

                        cancelarMovimentacaoesCompensacaoesTcrae(movimentacaoCompensacoesList);
                        car.setSituacaoCar(SituacaoCar.IRREGULAR);
                        carBO.save(car);
                    }
                }
            }

        }catch (Exception e) {
            System.out.println("@Schedule->CAR->verificaPrazoPendenciaDocumentalTcraeDoador ... ERRO");
            e.printStackTrace();
            return;
        }
        System.out.println("@Schedule->CAR->verificaPrazoPendenciaDocumentalTcraeDoador ... OK");
    }

    public void verificaPrazoPendenciaDocumentalTcraeBeneficiario() {
        try {
            List<ProcessoAdministrativoPendencia> pendencias = carBO.findAllPendeciaDocumentalTcraeByCarNaoFinalizada();

            for(ProcessoAdministrativoPendencia pendencia : pendencias) {
                CAR car = (CAR) pendencia.getProcessoAdministrativo();
                Integer prazo = pendencia.getPrazo();

                if (prazo != null && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {

                    Calendar endDate = Calendar.getInstance();
                    endDate.setTime(pendencia.getDataCriacao());
                    if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.DAY_OF_MONTH)) {
                        endDate.add(Calendar.DAY_OF_MONTH, prazo);

                    } else if (pendencia.getTipo().getUnidadePrazo().equals(Calendar.MONTH)) {
                        endDate.add(Calendar.MONTH, prazo);
                    }

                    Date dataVencimento = Util.format(endDate.getTime(), "dd/MM/yyyy");
                    Date dataAtual = Util.format(new Date(), "dd/MM/yyyy");

                    if(dataAtual.after(dataVencimento)){
                        List<MovimentacaoCompensacao> movimentacaoCompensacoesList
                                = movimentacaoCompensacaoRepository.findAllMovimentacoesPedido(car, TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
                        cancelarTransacaoMovimentacaoCompensacao(car);

                        cancelarMovimentacaoesCompensacaoesTcrae(movimentacaoCompensacoesList);
                        car.setSituacaoCar(SituacaoCar.IRREGULAR);
                        carBO.save(car);
                    }

                }
            }

        }catch (Exception e) {
            System.out.println("@Schedule->CAR->verificaPrazoPendenciaDocumentalTcraeBeneficiario ... ERRO");
            e.printStackTrace();
            return;
        }
        System.out.println("@Schedule->CAR->verificaPrazoPendenciaDocumentalTcraeBeneficiario ... OK");
    }

	private void cancelarTcraeCar(CAR car) {
		TcraeCar tcraeCar = tcraeCarRepository.buscaTcraeCarByCar(car);
		tcraeCar.setSituacaoTcraeCar(SituacaoTcraeCar.CANCELADO);
		dao.update(tcraeCar);
	}

	private void cancelarTransacaoMovimentacaoCompensacao(CAR car) {
		List<TransacaoMovimentacaoCompensacao> transacaoMovimentacaoCompensacoesList = transacaoMovimentacaoCompensacaoBO.findByMovimentacaoCompensacao(car);

		for(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao : transacaoMovimentacaoCompensacoesList){
			transacaoMovimentacaoCompensacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.CANCELADA);
			transacaoMovimentacaoCompensacaoBO.save(transacaoMovimentacaoCompensacao);
		}
	}

	private void cancelarMovimentacaoesCompensacaoesTcrae(List<MovimentacaoCompensacao> movimentacaoCompensacoesList) {
		for(MovimentacaoCompensacao movimentacaoCompensacao : movimentacaoCompensacoesList){
			movimentacaoCompensacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.CANCELADO);
			movimentacaoCompensacao.setDataCancelamento(new Date());
			movimentacaoCompensacao.setRazaoCancelamento(RazaoCancelamentoCompensacao.DOCUMENTAL_TCRAE);
			TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao = movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao();
			transacaoMovimentacaoCompensacao.setMotivoRecusa(" Transação Cancelada automaticamente pelo sistema devido a Não apresentação " +
															 "da documentação de TCRAE por parte do CAR detentor das cotas dentro do prazo estabelecido.");
			movimentacaoCompensacaoBO.save(movimentacaoCompensacao);
			transacaoMovimentacaoCompensacaoBO.save(transacaoMovimentacaoCompensacao);

		}
	}

	public void verificaPrazoAverbacaoTermoTransferenciaCotas() {
		try {
			List<TransferenciaCotasTCRAE> transferencias = transferenciaCotasBO.
					findAllTransferenciaCotasTCRAEBySituacaoAndCAROrigemNotNull(EnumSet.of(SituacaoTransferencia.AGUARDANDODOCUMENTACAO));

			for(TransferenciaCotasTCRAE transferencia : transferencias) {
				int prazo = 90;
				GregorianCalendar vencimento = new GregorianCalendar();
				vencimento.setTime(transferencia.getDataAceiteRecusaTransferencia());
				vencimento.add(Calendar.DAY_OF_MONTH, prazo);

				Date dataVencimento = Util.format(vencimento.getTime(), "dd/MM/yyyy");
				Date dataAtual = Util.format(new Date(), "dd/MM/yyyy");

				long diasAtePrazo = ((dataVencimento.getTime() - dataAtual.getTime()) + 3600000) / 86400000L;

				if ((diasAtePrazo <= 10 && dataAtual.before(dataVencimento)) || dataAtual.equals(dataVencimento)) {
					try {
						enviaEmailParticipesCARTransferenciaCotas(transferencia,"car/templates/avisoparticipestransferencia.html");
					}catch (FalhaEnvioEmailException e){
						e.printStackTrace();
					}
				}
			}
		} catch (Exception e) {
			System.out.println("@Schedule->CAR->verificaPrazoAverbacaoTermoTransferenciaCotas ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->CAR->verificaPrazoAverbacaoTermoTransferenciaCotas ... OK");
	}

	private void enviaEmailParticipesCARTransferenciaCotas(TransferenciaCotasTCRAE transferencia, String template) throws FalhaEnvioEmailException {
		transferenciaCotasBO.enviaEmailParticipesTransferenciaCotas(transferencia, template);
	}
}
