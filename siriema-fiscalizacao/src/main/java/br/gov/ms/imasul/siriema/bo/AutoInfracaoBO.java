package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoMovimento;
import br.gov.ms.imasul.siriema.domain.TipoAutoInfracao;
import br.gov.ms.imasul.siriema.domain.UnidadeMonetaria;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.AutoInfracaoRepository;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.SecurityCodeFiscalizacaoUtil;
import br.gov.ms.imasul.siriema.wrapper.CobrancaWrapper;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.*;

/**
 *
 */
@Default
@Stateless(name = "AutoInfracaoBO")
@Local(IAutoInfracaoBO.class)
public class AutoInfracaoBO extends BaseBO<AutoInfracao> implements IAutoInfracaoBO {

	@EJB
	ISequenciaBO sequenciaBO;

	@EJB
	ISituacaoAutoInfracaoBO situacaoAutoInfracaoBO;

	@Inject
	TipoArrecadacaoBoletoBO tipoArrecadacaoBoletoBO;

	@Inject
	UFERMSBO ufermsBO;

	@Inject
	@PessoaLoggedIn
	IPessoa pessoaLoggedIn;

	@Inject
	BoletoBO boletoBO;

	private Boleto primeiraParcelaBoleto;

	@Override
	public List<AutoInfracao> findAll() {
		return dao.<AutoInfracao> runNamedQuery("AutoInfracao.findAll").getResultList();
	}

	/**autoInfracaoBO.getAutoInfracaoReferencias(model)
	 * 
	 */
	@Override
	public List<AutoInfracaoBoleto>
	getAutoInfracaoBoletos(AutoInfracao model)
			throws SGIException {
		try {
			List<AutoInfracaoBoleto> listAutoInfracaoBoleto = dao
					.<AutoInfracaoBoleto> runNamedQuery(
							"AutoInfracaoBoleto.findAllByAutoInfracao")
					.setParam("autoInfracao", model).getResultList();
			evictBoletoCache(listAutoInfracaoBoleto);
			return listAutoInfracaoBoleto;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<AutoInfracao> getAutoByLaudoConstatacao(LaudoConstatacao laudoConstatacao) {
		try {
			return dao.<AutoInfracao>runNamedQuery("AutoInfracao.findAllByLaudoConstatacao")
					.setParam("findAllByLaudoConstatacao", laudoConstatacao)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	/**
	 * 
	 */
	@Override
	public List<Boleto> getBoletos(AutoInfracao model) throws SGIException {
		try {
			List<Boleto> pairs = new ArrayList<Boleto>();
			for (AutoInfracaoBoleto item : getAutoInfracaoBoletos(model)) {
				pairs.add(item.getBoleto());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<AutoInfracao> getAllAutoInfracaoEmAberto() throws SGIException {
		try {
			return dao
					.<AutoInfracao> runNamedQuery(
							"AutoInfracao.findAllBySituacaoPagamento")
					.setParam("situacaoPagamento", false).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public void deleteAutoInfracaoBoletos(AutoInfracaoBoleto autoInfracaoBoleto)
			throws SGIException {
		try {
			new AutoInfracaoRepository(dao.getEntityManager()).delete(autoInfracaoBoleto);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

	}

	public Integer sequenciaAutoInfracao() {
		Long numeroSequencia = (Long) dao.getEntityManager()
				.createNamedQuery("AutoInfracao.sequenciaAutoInfracao")
				.getSingleResult();
		return numeroSequencia.intValue();
	}

	@Audited
	public AutoInfracao save(AutoInfracao model,
			List<AutoInfracaoBoleto> autoInfracaoBoletos,
			UnidadeMonetaria unidadeMonetaria) throws SGIException {
		try {
			// Validações
			validateSave(model, unidadeMonetaria);

			new SituacaoPagamentoAutoInfracaoBO().chooseSituacaoPagamentoAutoInfracao(model,model.getAutoInfracaoBoletos());

			setupSave(model);
						
			if (!model.isPersistent()) {
				model.setSituacao(situacaoAutoInfracaoBO
						.findByCodigo("LAVRADO"));
			} else {
				// nao pode alterar o valor da infração caso haja boletos
				// emitidos pagos
				Boolean possuiPagos = checkBoletosPagosSave(model);

				if (possuiPagos) {
					if (verificaModificacaoMulta(model)) {
						throw new SGIErrorException(
								"Este Auto de Infração possui Boletos emitidos pagos. Valor da Multa não pode ser alterado.");
					}
				} else {
					// caso o valor da multa esteja sendo alterado, cancelar
					// todos os boletos emitidos
					if (verificaModificacaoMulta(model)) {
						cancelarBoletosEmitidosSave(model);
					}
				}
			}

			model = super.save(model);
			super.saveAll(model.getAutoInfracaoBoletos());

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
	/**
	 * Método responsável pela inicialização das variáveis e configuração,
	 * assegurando que elas tenham os valores corretos para a chamada do save
	 *
	 * @param model
	 */
	private void setupSave(AutoInfracao model) throws SGIException {
			if (model.getId() == null) {
			//Gerando próximo número sequencial do auto de infracao.
			gerarNumero(model);
			model.setCodigoDeSeguranca(SecurityCodeFiscalizacaoUtil.geraCodigoSeguranca(model.getNumero()));

			}
	}
	
	
	private synchronized void gerarNumero(AutoInfracao model) {
		
		if (model.getNumero() == null || model.getNumero().isEmpty()) {
			model.setNumero(formataSequence(sequenciaAutoInfracao(), "AI", "/", "%6s"," ", "0"));
		}
	}
	
	
	/**
	 * Método para validação dos valores preenchidos sigam as regras de negócio
	 *
	 * @param model
	 * @param unidadeMonetaria
	 * @throws SGIException
	 */
	// Verificar caso Orgao seja IMASUL Centro de Informação é obrigatório
	private void validateSave(AutoInfracao model,
			UnidadeMonetaria unidadeMonetaria) throws SGIException {

		// if(model.getUnidadeValorMultaAtual() == null &&
		// model.getValorMultaAtual() != null || model.getValorMultaAtual() !=
		// 0)
		// throw new SGIErrorException(
		// "Favor informar uma unidade Monetária.");

		if (model.getOrgaoEmissor() != null
				&& model.getOrgaoEmissor().getNome().equals("IMASUL")
				&& model.getCentroInformacaoEmissor() == null) {
			throw new SGIErrorException(
					"Centro de Informação - Preenchimento obrigatório.");
		}

		// Validando se existe associação de Técnico Responsável
		if (model.getAutoTecnicos() == null
				|| model.getAutoTecnicos().isEmpty()) {
			throw new SGIErrorException(
					"Técnico Responsável - Associação obrigatória.");
		}

		// Validando se campo Data Ciência e Forma Ciência está vazio
		if (model.isPersistent() && model.getSituacao() != null) {
			if (model.getSituacao().getImplicaCiencia()) {
				if (model.getDataCiencia() == null) {
					throw new SGIErrorException(
							"Data Ciência - Preenchimento obrigatório.");
				}
				if (model.getFormaCiencia() == null) {
					throw new SGIErrorException(
							"Forma Ciência - Preenchimento obrigatório.");
				}
			}
		}

		// valida se o campo Unidade Monetária está igual na aba Dados Gerais e
		// Artigos de Leis Infringidos
		validaValorAtualDaMulta(model, unidadeMonetaria);

	}

	private void validaValorAtualDaMulta(AutoInfracao model,
			UnidadeMonetaria unidadeMonetaria) {
		Date date = new Date();

		if (model.getValorMultaAtual() == null) {
			if (model.getDataUltimaAtualizacaoValorMulta() != null) {
				throw new SGIErrorException(
						"Valor Atual da Multa - Preenchimento obrigatório.");
			}
		}

		if (unidadeMonetaria != null
				&& model.getUnidadeValorMultaAtual() != null) {
			if (!model.getUnidadeValorMultaAtual().equals(unidadeMonetaria)) {
				throw new SGIErrorException(
						"Não é Permitido Cadastrar Auto de Infração com Unidades Monetárias Diferentes.");
			}
		}

		if (model.getDataUltimaAtualizacaoValorMulta() != null
				&& model.getDataUltimaAtualizacaoValorMulta().after(date)) {
			throw new SGIErrorException(
					"Data da Última Atualização maior que a data atual.");
		}

		if (model.getValorMultaAtual() != null
				&& model.getUnidadeValorMultaAtual() == null) {
			throw new SGIErrorException(
					"Unidade Monetária -  Preenchimento obrigatório.");
		}

		if (model.getValorMultaAtual() == null
				&& model.getUnidadeValorMultaAtual() != null) {
			throw new SGIErrorException(
					"Valor Atual da Multa -  Preenchimento obrigatório.");
		}
	}

	/*
	 * Método que cancela todos os boletos emitidos de um auto quando o valor da
	 * multa for alterado
	 */
	public void cancelarBoletosEmitidos(AutoInfracao model) {
		List<AutoInfracaoBoleto> boletos = getAutoInfracaoBoletos(model);
		for (AutoInfracaoBoleto b : boletos) {
			Boleto boleto = b.getBoleto();
			boleto.setSituacaoBoleto(SituacaoBoleto.CANCELADO);
			dao.update(boleto);
		}
	}

	public void cancelarBoletosEmitidosSave(AutoInfracao model) {
		for (AutoInfracaoBoleto b : model.getAutoInfracaoBoletos()) {
			Boleto boleto = b.getBoleto();
			boleto.setSituacaoBoleto(SituacaoBoleto.CANCELADO);
			dao.update(boleto);
		}
	}

	@Override
	public Boolean checkBoletosPagos(AutoInfracao model) {
		List<AutoInfracaoBoleto> boletos = getAutoInfracaoBoletos(model);
		Boolean possuiPago = false;
		for (AutoInfracaoBoleto b : boletos) {
			Boleto boleto = b.getBoleto();
			if (boleto.getSituacaoBoleto().equals(SituacaoBoleto.PAGO)) {
				possuiPago = true;
			}
			if (possuiPago)
				break;
		}
		return possuiPago;
	}

	@Override
	public Boolean checkBoletosPagosSave(AutoInfracao model) {
		Boolean possuiPago = false;
		for (AutoInfracaoBoleto b : model.getAutoInfracaoBoletos()) {
			Boleto boleto = b.getBoleto();
			if (boleto.getSituacaoBoleto().equals(SituacaoBoleto.PAGO)) {
				possuiPago = true;
			}
			if (possuiPago)
				break;
		}
		return possuiPago;
	}

	@Override
	public Boolean checkBoletosCancelados(AutoInfracao model) {
		List<AutoInfracaoBoleto> boletos = getAutoInfracaoBoletos(model);
		Boolean possuiCancelado = false;
		for (AutoInfracaoBoleto b : boletos) {
			Boleto boleto = b.getBoleto();
			if (!boleto.getSituacaoBoleto().equals(SituacaoBoleto.CANCELADO)) {
				possuiCancelado = true;
			}
			if (possuiCancelado)
				break;
		}
		return possuiCancelado;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.gov.ms.sgi.crud.bo.BaseBO#delete(br.gov.ms.sgi.crud.entity.IBaseEntity
	 * )
	 */
	@Override
	@Audited
	public void delete(AutoInfracao model) throws SGIException {
		// valida existencia de boletos
		List<AutoInfracaoBoleto> boletos = getAutoInfracaoBoletos(model);
		if (boletos != null && boletos.size() > 0) {
			throw new SGIErrorException(
					"Este Auto de Infração não pode ser excluído pois já possui Boletos emitidos.");
		}

		super.delete(model);
	}

	@Override
	@Audited
	public void cancelar(AutoInfracao model) throws SGIException {
		model.setSituacao(situacaoAutoInfracaoBO.findByCodigo("CANCELADO"));
		dao.update(model);
	}

	@Override
	public List<AutoInfracao> findFiltered(Map<String, Object> filters) {
		System.out.println("AutoInfracaoBO.findFiltered()");
		String sql = "Select obj from AutoInfracao obj Where 1=1";

		for (Map.Entry<String, Object> filter : filters.entrySet()) {

			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("numero")) {
					sql += " AND obj.numero LIKE :numero";
				} else if (filter.getKey().toString()
						.equals("autoInfracao.numeroSerie")) {
					sql += " AND EXISTS (Select ad.autoInfracao.id From AutoDigitalizado ad Where ad.autoInfracao.id = obj.id AND ad.numeroSerie LIKE :numeroSerie)";
				} else if (filter
						.getKey()
						.toString()
						.equals("laudoConstatacao.fiscalizacao.licencaFiscalizada.numero")) {
					sql += " AND obj.laudoConstatacao.fiscalizacao.licencaFiscalizada.numero LIKE :laudoConstatacaofiscalizacaolicencaFiscalizadanumero";
				} else if (filter.getKey().toString()
						.equals("dataEmissaoInicio")) {
					sql += " AND obj.dataHoraEmissao >= :dataEmissaoInicio";
				} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
					sql += " AND obj.dataHoraEmissao <= :dataEmissaoFim";
				} else if (filter.getKey().toString()
						.equals("autoInfracao.nulo")) {
					sql += " AND obj.nulo = :nulo";
				} else if (filter.getKey().toString()
						.equals("tecnicoResponsavel")) {
					sql += " AND EXISTS (Select at.autoInfracao.id From AutoTecnico at Where at.autoInfracao.id = obj.id AND at.tecnico = :tecnicoResponsavel)";
				} else {
					sql += " AND obj." + filter.getKey().toString() + " = :"
							+ filter.getKey().toString().replace(".", "");
				}
			}
		}

		sql += " ORDER BY obj.numero DESC ";

		BaseQuery<AutoInfracao> query = dao.<AutoInfracao> runQuery(sql);

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("numero")) {
					query.setParam(filter.getKey().toString().replace(".", ""),
							"%" + filter.getValue() + "%");
				} else if (filter.getKey().toString()
						.equals("autoInfracao.numeroSerie")) {
					query.setParam("numeroSerie", "%" + filter.getValue() + "%");
				} else if (filter.getKey().toString()
						.equals("situacaoPagamento")) {
					query.setParam(filter.getKey().toString().replace(".", ""),
							filter.getValue());
				} else if (filter.getKey().toString()
						.equals("autoInfracao.nulo")) {
					query.setParam("nulo",
							Boolean.valueOf(filter.getValue().toString()));
				} else if (filter.getKey().toString()
						.equals("dataEmissaoInicio")) {
					Calendar calendarInicio = Calendar.getInstance();
					calendarInicio.setTime((Date) filter.getValue()); // colocando
																		// o
																		// objeto
																		// Date
																		// no
																		// Calendar
					calendarInicio.set(Calendar.HOUR_OF_DAY, 0); // zerando as
																	// horas,
																	// minuots e
																	// segundos..
					calendarInicio.set(Calendar.MINUTE, 0);
					calendarInicio.set(Calendar.SECOND, 0);
					query.setParam(filter.getKey().toString().replace(".", ""),
							calendarInicio.getTime());
				} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
					Calendar calendarFim = Calendar.getInstance();
					calendarFim.setTime((Date) filter.getValue()); // colocando
																	// o objeto
																	// Date no
																	// Calendar
					calendarFim.set(Calendar.HOUR_OF_DAY, 23); // zerando as
																// horas,
																// minuots e
																// segundos..
					calendarFim.set(Calendar.MINUTE, 59);
					calendarFim.set(Calendar.SECOND, 59);
					query.setParam(filter.getKey().toString().replace(".", ""),
							calendarFim.getTime());
				} else {
					query.setParam(filter.getKey().toString().replace(".", ""),
							filter.getValue());
				}
			}
		}

		return query.getResultList();
	}

	@Override
	public List<AutoInfracao> findFiltered(Class<AutoInfracao> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy)
			throws ClassNotFoundException {
		try {
			String sql = "SELECT obj FROM AutoInfracao obj WHERE 1=1";

			/**
			 * Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */

			sql += getSqlFiltered(filters);

			sql += " ORDER BY obj.numero DESC";

			TypedQuery<AutoInfracao> query = dao.createQuery(sql, AutoInfracao.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}

	@Override
	public Long getRowCountFiltered(Map<String, Object> filters, Class<AutoInfracao> clazz) throws ClassNotFoundException {

		try {
			String sql = "SELECT count(obj) FROM AutoInfracao obj WHERE 1=1";

			sql += getSqlFiltered(filters);

			Query query = dao.createQuery(sql);

			setParameterFiltered(filters, query);

			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}

	private String getSqlFiltered(Map<String, Object> filters) {
		String sql = "";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {

			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("numero")) {
					sql += " AND obj.numero LIKE :numero";
				} else if (filter.getKey().toString().equals("numeroSerie")) {
					sql += " AND EXISTS (Select ad.autoInfracao.id From AutoDigitalizado ad Where ad.autoInfracao.id = obj.id AND ad.numeroSerie LIKE :numeroSerie)";
				} else if (filter.getKey().toString().equals("laudoConstatacao.fiscalizacao.licencaFiscalizada.numeracaoAnual")) {
					sql += " AND obj.laudoConstatacao.fiscalizacao.licencaFiscalizada.numeracaoAnual LIKE :laudoConstatacaofiscalizacaolicencaFiscalizadanumeracaoAnual";
				} else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
					sql += " AND obj.dataHoraEmissao >= :dataEmissaoInicio";
				} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
					sql += " AND obj.dataHoraEmissao <= :dataEmissaoFim";
				} else if (filter.getKey().toString().equals("autoInfracao.nulo")) {
					sql += " AND obj.nulo = :nulo";
				} else if (filter.getKey().toString().equals("tecnicoResponsavel")) {
					sql += " AND EXISTS (Select at.autoInfracao.id From AutoTecnico at Where at.autoInfracao.id = obj.id AND at.tecnico = :tecnicoResponsavel)";
				} else {
					sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
				}
			}
		}
		return sql;
	}

	private void setParameterFiltered(Map<String, Object> filters, Query query) {

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("numero")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), "%" + filter.getValue() + "%");
				} else if (filter.getKey().toString().equals("numeroSerie")) {
					query.setParameter("numeroSerie", "%" + filter.getValue() + "%");
				} else if (filter.getKey().toString().equals("situacaoPagamento")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				} else if (filter.getKey().toString().equals("autoInfracao.nulo")) {
					query.setParameter("nulo", Boolean.valueOf(filter.getValue().toString()));
				} else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
					Calendar calendarInicio = Calendar.getInstance();
					calendarInicio.setTime((Date) filter.getValue());
					calendarInicio.set(Calendar.HOUR_OF_DAY, 0);
					calendarInicio.set(Calendar.MINUTE, 0);
					calendarInicio.set(Calendar.SECOND, 0);
					query.setParameter(filter.getKey().toString().replace(".", ""), calendarInicio.getTime());
				} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
					Calendar calendarFim = Calendar.getInstance();
					calendarFim.setTime((Date) filter.getValue());
					calendarFim.set(Calendar.HOUR_OF_DAY, 23);
					calendarFim.set(Calendar.MINUTE, 59);
					calendarFim.set(Calendar.SECOND, 59);
					query.setParameter(filter.getKey().toString().replace(".", ""), calendarFim.getTime());
				} else if (filter.getKey().toString().equals("laudoConstatacao.fiscalizacao.licencaFiscalizada.numeracaoAnual")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), "%" + filter.getValue() + "%");
				} else {
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
	}

	@Override
	public void deleteAutoDigitalizadoArquivo(AutoInfracao model, AutoDigitalizado arquivo) throws SGIException {
		try {
			dao.delete(arquivo);

			if (model.getAutoDigitalizados().contains(arquivo)) {
				model.getAutoDigitalizados().remove(arquivo);
			}

		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void deleteAutoTecnico(AutoInfracao model, AutoTecnico autoTecnico)
			throws SGIException {
		try {
			if (model.getAutoTecnicos() != null
					&& !model.getAutoTecnicos().isEmpty()
					&& model.getAutoTecnicos().contains(autoTecnico)) {
				model.getAutoTecnicos().remove(autoTecnico);
			}

			dao.delete(autoTecnico);

		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<AutoTecnico> findAutoTecnicosByAutoInfracao(
			AutoInfracao autoInfracao) throws SGIException {
		if (autoInfracao != null) {
			return this.dao
					.<AutoTecnico> runNamedQuery(
							"AutoTecnico.findAllByAutoInfracao")
					.setParam("autoInfracao", autoInfracao).getResultList();
		} else {
			return null;
		}
	}

	@Override
	public List<AutoInfracao> findAllByPessoa(Pessoa pessoa)
			throws SGIException {
		try {
			return dao
					.<AutoInfracao> runNamedQuery(
							"AutoInfracao.findAllByPessoa")
					.setParam("pessoa", pessoa).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<AutoInfracaoReferencia> getAutoInfracaoReferencias(
			AutoInfracao model) throws SGIException {
		try {
			return dao
					.<AutoInfracaoReferencia> runNamedQuery(
							"AutoInfracaoReferencia.findAllByAutoInfracao")
					.setParam("autoInfracao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<ReferenciaLegal> getReferenciaLegais(AutoInfracao model)
			throws SGIException {
		try {
			List<ReferenciaLegal> pairs = new ArrayList<ReferenciaLegal>();
			for (AutoInfracaoReferencia item : getAutoInfracaoReferencias(model)) {
				pairs.add(item.getReferenciaLegal());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}


	@Override
	public void deleteAutoInfracaoReferencias(AutoInfracao model)
			throws SGIException {
		try {
			dao.deleteCollection(model, AutoInfracaoReferencia.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAutoInfracaoReferencias().clear();
	}

	/**
	 * Método para Deixar nulo ou não o Auto de Infração
	 *
	 * @param model
	 * @throws SGIException
	 */
	@Override
	public AutoInfracao toggleNulo(AutoInfracao model) {
		if (model != null) {
			model.setNulo(!model.getNulo());

			if (model.getNulo()) {
				cancelarBoletosEmitidos(model);
			}

			return dao.update(model);
		} else {
			throw new SGIErrorException(
					"É necessário no mínimo um item para esta associação.");
		}
	}

	@Override
	public List<AutoInfracao> findAllByNulo(Boolean nulo, QueryPaging paging)
			throws SGIException {
		try {
			return dao
					.<AutoInfracao> createNamedQuery(
							"AutoInfracao.findAll", AutoInfracao.class,
							paging).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public void gerarBoletoAutoInfracao(AutoInfracao model,
			CobrancaWrapper cobranca, Pessoa pessoaLogada) throws SGIException, ParseException {
		generateAutoInfracaoBoletoAndSave(model, cobranca,
				getUnidadeMonetariaByAutoInfracao(model),pessoaLogada);
	}

	public void gerarBoletoParceladoAutoInfracao(AutoInfracao model,
			CobrancaWrapper cobranca, Pessoa pessoaLogada) throws SGIException, ParseException {

		Double[] p = calculaValoresParcelaBoletos(model, cobranca);
		Date dataVencimentoInicialDate = cobranca.getDataVencimento();

		for (int i = 0; i < cobranca.getNumeroParcelas(); i++) {

			Calendar dataAtual = Calendar.getInstance();
			dataAtual.setTime(dataVencimentoInicialDate);
			dataAtual.add(Calendar.MONTH, i);

			cobranca.setDataVencimento(dataAtual.getTime());
			cobranca.setValorLiquidoCobrar(p[i].doubleValue());

			generateAutoInfracaoBoletoAndSave(model, cobranca,
					UnidadeMonetaria.REAL,pessoaLogada);
		}
	}

	private void generateAutoInfracaoBoletoAndSave(AutoInfracao model,
			CobrancaWrapper cobranca, UnidadeMonetaria unidadeMonetaria, Pessoa pessoaLogada) {
		Boleto boleto = new Boleto(
				(PessoaFisica) pessoaLogada,
				model.getLaudoConstatacao().getFiscalizacao()
						.getPessoaFiscalizada(),
				((PessoaFisica) pessoaLoggedIn).getPropriedadesTecnico()
						.getCentroInformacao(),
				null,
				cobranca.getTipoArrecadacaoBoleto(),
				null,
				SituacaoBoleto.EMITIDO,
				model.getSpi(),
				null,
				new Date(),
				cobranca.getDataVencimento(),
				unidadeMonetaria.equals(UnidadeMonetaria.REAL) ? getValorCobrancaCalculadoEmUFERMS(
						model, cobranca) : arredondaDuasCasasDecimais(cobranca.getValorLiquidoCobrar()),
				unidadeMonetaria.equals(UnidadeMonetaria.UFERMS) ? getValorCobrancaCalculadoEmReais(
						model, cobranca) : arredondaDuasCasasDecimais(cobranca.getValorLiquidoCobrar()),
				null, cobranca.getDescricao(), primeiraParcelaBoleto);

		Boleto boletoToSave = dao.insert(boleto);
		dao.flush();
		AutoInfracaoBoleto autoInfracaoBoleto = new AutoInfracaoBoleto(model,
				boletoToSave);
		dao.insert(autoInfracaoBoleto);

		if (primeiraParcelaBoleto == null) {
			primeiraParcelaBoleto = boletoToSave;
		}
	}
	
	public Double arredondaDuasCasasDecimais(Double valor) {
		return new BigDecimal(valor).setScale(2, RoundingMode.CEILING).doubleValue();
	}

	@Override
	public List<AutoInfracaoBoleto> findAllBySituacaoBoleto(AutoInfracao model,
			EnumSet<SituacaoBoleto> situacoesBoleto, boolean include)
			throws SGIException {
		try {
			if (include) {
				return dao
						.<AutoInfracaoBoleto> runNamedQuery(
								"AutoInfracaoBoleto.findAllBySituacaoBoleto")
						.setParam("autoInfracao", model)
						.setParam("situacoes", situacoesBoleto).getResultList();
			} else {
				return dao
						.<AutoInfracaoBoleto> runNamedQuery(
								"AutoInfracaoBoleto.findAllByNotSituacaoBoleto")
						.setParam("autoInfracao", model)
						.setParam("situacoes", situacoesBoleto).getResultList();
			}
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<AutoInfracaoBoleto> findAllAutoInfracaoBoletoDiferenteCancelado(
			AutoInfracao model) {
		return new AutoInfracaoRepository(dao.getEntityManager())
									.findAllAutoInfracaoBoletoDiferenteCancelado(model);
	}

	@Override
	public boolean validaEmissaoBoleto(AutoInfracao model) throws SGIException {
		if (model.getNulo()) {
			throw new SGIException(
					"Não é possível gerar Boletos para Autos de Infração Nulos.",
					SGIException.Level.WARNING);
		} else {
			List<AutoInfracaoBoleto> boletosNaoCanceladosEVencidos = findAllBySituacaoBoleto(
					model, EnumSet.of(SituacaoBoleto.CANCELADO,
							SituacaoBoleto.VENCIDO), false);
			if (!boletosNaoCanceladosEVencidos.isEmpty()) {
				throw new SGIException(
						"Não é possível emitir boletos para esta Auto de Infração, pois um ou mais boletos já emitidos ainda estão válidos.",
						SGIException.Level.WARNING);
			} else {
				return true;
			}
		}

	}

	public void cancelarBoletosVencidos(AutoInfracao model) {
		List<AutoInfracaoBoleto> boletos = findAllBySituacaoBoleto(model,
				EnumSet.of(SituacaoBoleto.VENCIDO), true);
		for (AutoInfracaoBoleto b : boletos) {
			Boleto boleto = b.getBoleto();
			boleto.setSituacaoBoleto(SituacaoBoleto.CANCELADO);
			dao.update(boleto);
		}
	}

	@Override
	public Boolean checkBoletosEmitidos(AutoInfracao model) {
		List<AutoInfracaoBoleto> boletos = getAutoInfracaoBoletos(model);
		Boolean possuiEmitido = false;
		for (AutoInfracaoBoleto b : boletos) {
			Boleto boleto = b.getBoleto();
			if (boleto.getSituacaoBoleto().equals(SituacaoBoleto.EMITIDO)) {
				possuiEmitido = true;
			}
			if (possuiEmitido)
				break;
		}
		return possuiEmitido;
	}

	@Override
	public double getValorPago(AutoInfracao model) {
		List<AutoInfracaoBoleto> listaBoletos = findAllBySituacaoBoleto(model,
				EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO), true);

		double valorPago = 0;
		for (AutoInfracaoBoleto autoInfracaoBoleto : listaBoletos) {
			evictBoletoCache(autoInfracaoBoleto.getBoleto().getId());
			valorPago += autoInfracaoBoleto.getBoleto().getValorPago() != null ? autoInfracaoBoleto.getBoleto().getValorPago() : 0;

		}
		return valorPago;
	}

	private void evictBoletoCache(
			List<AutoInfracaoBoleto> listAutoInfracaoBoleto) {
		for (AutoInfracaoBoleto autoInfracaoBoleto : listAutoInfracaoBoleto) {
			evictBoletoCache(autoInfracaoBoleto.getBoleto().getId());
		}
	}

	private void evictBoletoCache(Object primaryKey) {
		dao.getEntityManager().getEntityManagerFactory().getCache()
				.evict(Boleto.class, primaryKey);
	}

	/**
	 * Verifica se houve modificação no valor da multa
	 * 
	 * @return true quando houver modificação
	 */
	@Override
	public boolean verificaModificacaoMulta(AutoInfracao model) {
		if (model.isPersistent()) {
			AutoInfracao autoInfracao = findById(AutoInfracao.class,
					model.getId());

			return !model.getValorMulta().equals(autoInfracao.getValorMulta());
		}
		return false;
	}

	private Double[] calculaValoresParcelaBoletos(AutoInfracao model,
			CobrancaWrapper cobranca) {
		Double valor = getUnidadeMonetariaByAutoInfracao(model).equals(
				UnidadeMonetaria.UFERMS) ? getValorCobrancaCalculadoEmReais(
				model, cobranca) : cobranca.getValorLiquidoCobrar();

		Integer quantidade = cobranca.getNumeroParcelas();
		Double valorParcela = valor / quantidade;// valor já parcelado

		Double[] p = new Double[cobranca.getNumeroParcelas()];
		for (int i = 0; i < cobranca.getNumeroParcelas(); i++) {
			valor = new BigDecimal(valor).setScale(2, RoundingMode.HALF_EVEN)
					.doubleValue();
			if (getDecimalPlaces(valor / quantidade) > 2) {
				p[i] = new BigDecimal(valorParcela).setScale(2,
						RoundingMode.CEILING).doubleValue();
			} else {
				p[i] = valor / quantidade;
			}
			valor = new Double(valor - p[i]);
			quantidade--;
		}
		return p;
	}

	private int getDecimalPlaces(Double bigDecimal) {
		String string = bigDecimal.toString();// stripTrailingZeros().toPlainString();
		int index = string.indexOf(".");
		return index < 0 ? 0 : string.length() - (index + 1);
	}

	public Double getValorCobrancaCalculadoEmReais(AutoInfracao model,
			CobrancaWrapper cobranca) throws SGIException {
		Double valor = null;
		try {
			UFERMS uferms = ufermsBO.getUfermsByData(DateUtil.today());
			valor = cobranca.getValorLiquidoCobrar() * uferms.getValor();

		} catch (SGIException e) {
			throw new SGIErrorException("Erro ao Calcular Multa");
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return arredondaDuasCasasDecimais(valor);
	}

	public Double getValorCobrancaCalculadoEmUFERMS(AutoInfracao model,
			CobrancaWrapper cobranca) throws SGIException {
		Double valor = null;

		try {
			UFERMS uferms = ufermsBO.getUfermsByData(DateUtil.today());
			valor = (cobranca.getValorLiquidoCobrar() / uferms.getValor());

		} catch (SGIException e) {
			throw new SGIErrorException("Erro ao Calcular Multa");
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return arredondaDuasCasasDecimais(valor);
	}

	@Override
	public List<AutoInfracao> findAllNaoPagoComBoletos() {
		return dao.<AutoInfracao> runNamedQuery(
				"AutoInfracao.findAllNaoPagoComBoletos").getResultList();
	}

	@Override
	public List<AutoInfracao> findAllDiferentePagoAndNaoSeAplicaComBoletos() {
		return new AutoInfracaoRepository(dao.getEntityManager())
					.findAllDiferentePagoAndNaoSeAplicaComBoletos();
	}

	/**
	 * 
	 */
	@Override
	public List<ReferenciaLegal> getIdAndName() {
		return dao
				.<ReferenciaLegal> runNamedQuery(
						"ReferenciaLegal.findIdAndName").setParam("p0", true)
				.getResultList();
	}

	/**
	 * 
	 */
	@Override
	public void anyAutoInfracaoReferencia(List<AutoInfracaoReferencia> lista,
			AutoInfracaoReferencia autoInfracaoReferencia) throws SGIException {
		for (AutoInfracaoReferencia air : lista) {
			if (air.getReferenciaLegal()
					.getNome()
					.equals(autoInfracaoReferencia.getReferenciaLegal()
							.getNome())) {
				throw new SGIException(
						"Não é possível adicionar um Artigo de Lei infringido com uma mesma Referência Legal",
						Level.ERROR);
			}
		}
	}

	public List<AutoInfracaoReferencia> deleteReferenciaLegal(
			List<AutoInfracaoReferencia> list,
			AutoInfracaoReferencia autoInfracaoReferencia) {
		for (AutoInfracaoReferencia air : list) {
			if (air.getReferenciaLegal()
					.getNome()
					.equals(autoInfracaoReferencia.getReferenciaLegal()
							.getNome())) {
				break;
			}
		}
		list.remove(autoInfracaoReferencia);
		return list;
	}

	@Override
	public String getNumerosTermos(Integer autoInfracaoId) {
		try {
			String sql = "Select t.numero From dbo.f_TermoApreensaoParalisacao t Where t.autoInfracao_id = "
					+ autoInfracaoId;
			@SuppressWarnings("unchecked")
			List<String> numeros = dao.getEntityManager()
					.createNativeQuery(sql).getResultList();

			return ObjectUtil.makeStringFromList(numeros, ",");
		} catch (Exception e) {
			logger.error("ERRO. ", e);
			return "";
		}
	}

	@Override
	public List<AutoInfracaoBoleto> recuperaAutoInfracaoBoletosBySPI(String spi) {
		List<Boleto> boletos = boletoBO.findBoletosBySPI(spi);
		List<AutoInfracaoBoleto> autoInfracaoBoletos = new ArrayList<AutoInfracaoBoleto>();

		for (Boleto boleto : boletos) {
			autoInfracaoBoletos.add(new AutoInfracaoBoleto(boleto));
		}

		return autoInfracaoBoletos;
	}

	@Override
	public Date getDataPagamentoBoleto(Boleto boleto) {
		List<MovimentoBoleto> movimentoBoletos = getMovimentoBoletos(boleto);
		for (MovimentoBoleto movimentoBoleto : movimentoBoletos) {
			if (movimentoBoleto.getSituacaoMovimento().equals(
					SituacaoMovimento.PAGO))
				return movimentoBoleto.getDataMovimento();
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<MovimentoBoleto> getMovimentoBoletos(Boleto model)
			throws SGIException {
		try {
			return (List<MovimentoBoleto>) dao
					.createNamedQuery("MovimentoBoleto.findByBoleto")
					.setParameter("boleto", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ReferenciaLegal> autoCompleteReferenciaLegalByNome(String nome)
			throws SGIException, Exception {
		if (nome != null && nome.length() > 0 && !nome.equals("")) {
			return this.dao
					.<ReferenciaLegal> runNamedQuery(
							"ReferenciaLegal.findAllByNome")
					.setParam("nome", "%" + nome + "%").getResultList();
		} else {
			throw new SGIException("Referencia Legal não encontrada",
					Level.WARNING);
		}
	}

	@Override
	public List<ReferenciaLegal> autoCompleteReferenciaLegalByCodigo(
			String codigo) throws SGIException, Exception {
		if (codigo != null && codigo.length() > 0 && !codigo.equals("")) {
			return this.dao
					.<ReferenciaLegal> runNamedQuery(
							"ReferenciaLegal.findAllByCodigo")
					.setParam("codigo", "%" + codigo + "%").getResultList();
		} else {
			throw new SGIException("Referencia Legal não encontrada",
					Level.WARNING);
		}
	}

	@Override
	public List<Boleto> autoCompleteBoletoByNumero(Integer numeroBoleto) {
		List<Boleto> listaBoleto = this.dao
				.<Boleto> runNamedQuery("Boleto.findBoletoByNumeroProcesso")
				.setParam("numeroProcesso", numeroBoleto).getResultList();
		if (listaBoleto.size() == 0) {
			throw new SGIException("Boleto não encontrado", Level.WARNING);
		}
		return listaBoleto;
	}

	@Override
	public AutoInfracaoBoleto findByBoleto(Boleto boleto) {
		try {
			return dao
					.<AutoInfracaoBoleto> runNamedQuery(
							"AutoinfracaoBoleto.findByBoleto")
					.setParam("boleto", boleto).getSingleResult();
		} catch (SGIException e) {
			return null;
		}
	}

	@Override
	public Double converterUFERMStoReais(Double valorUferms) {
		try {
			return boletoBO.getValorUfermsAtual() * valorUferms;

		} catch (SGIException | ParseException e) {
			return null;
		}

	}

	@Override
	public void emitirCobranca(AutoInfracao model, CobrancaWrapper cobranca, Pessoa pessoaLogada) {
		try {
			primeiraParcelaBoleto = null;
			if (cobranca.getNumeroParcelas() > 1) {
				gerarBoletoParceladoAutoInfracao(model, cobranca,pessoaLogada);
			} else {
				gerarBoletoAutoInfracao(model, cobranca,pessoaLogada);
			}
		} catch (Exception e) {
			throw new SGIErrorException(
					"Ocorreu um erro ao tentar emitir a cobrança.");
		}
	}

	@Override
	public UnidadeMonetaria getUnidadeMonetariaByAutoInfracao(AutoInfracao ai) {
		return (ai.getUnidadeValorMultaAtual() == null ? ai
				.getUnidadeValorMulta() : ai.getUnidadeValorMultaAtual());
	}

	public Boleto getPrimeiraParcelaBoleto() {
		return primeiraParcelaBoleto;
	}

	public void setPrimeiraParcelaBoleto(Boleto primeiraParcelaBoleto) {
		this.primeiraParcelaBoleto = primeiraParcelaBoleto;
	}

	@Override
	public void validarAcessoACobranca(AutoInfracao model) {
		if (model != null) {
			model = dao.findById(AutoInfracao.class, model.getId());
			if (model != null && model.getTipo() != null) {
				if (model.getTipo().equals(TipoAutoInfracao.ADVERTENCIA)) {
					if (model.getValorMultaAtual() != null && model.getValorMultaAtual() > 0) {
						if (model.getUnidadeValorMultaAtual() == null) {
							throw new SGIErrorException(
									"Para realizar Cobrança de Auto de Infração do Tipo ADVERTÊNCIA o campo [Unidade Monetária] deve estar preenchido!");
						}
					} else {
						throw new SGIErrorException(
								"Para realizar Cobrança de Auto de Infração do Tipo ADVERTÊNCIA o campo [Valor Atual da Multa] deve estar preenchido!");
					}
				}
			}
		}
	}
	
	@Override
	public void atualizaSituacaoPagamentoAutoInfracao(AutoInfracao model){
		List<AutoInfracaoBoleto> autoInfracaoBoletos = getAutoInfracaoBoletos(model);
		new SituacaoPagamentoAutoInfracaoBO().chooseSituacaoPagamentoAutoInfracao(model, autoInfracaoBoletos);
		model = super.save(model);
	}

}
