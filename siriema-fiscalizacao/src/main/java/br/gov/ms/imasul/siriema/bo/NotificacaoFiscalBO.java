package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoNota;
import br.gov.ms.imasul.siriema.domain.SituacaoNotificacao;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.SecurityCodeFiscalizacaoUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Schedule;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.text.ParseException;
import java.util.*;

/**
 *
 */
@Default
@Stateless(name = "NotificacaoFiscalBO")
@Local(INotificacaoFiscalBO.class)
public class NotificacaoFiscalBO extends BaseBO<NotificacaoFiscal> implements
		INotificacaoFiscalBO {

	@EJB
	ISequenciaBO sequenciaBO;

	@Override
	public List<NotificacaoFiscal> findFiltered(Map<String, Object> filters) {

		String sql = "Select obj from NotificacaoFiscal obj Where 1=1";

		for (Map.Entry<String, Object> filter : filters.entrySet()) {

			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("numero")) {
					sql += " AND obj." + filter.getKey().toString() + " LIKE :"
							+ filter.getKey().toString();
				} else if (filter.getKey().toString().equals("numeroSerie")) {
					sql += " AND EXISTS (Select nd.notificacaoFiscal.id From NotificacaoDigitalizada nd Where nd.notificacaoFiscal.id = obj.id AND nd.numeroSerie LIKE :numeroSerie)";
				} else if (filter.getKey().toString()
						.equals("dataEmissaoInicio")) {
					sql += " AND obj.dataHoraEmissao >= :dataEmissaoInicio";
				} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
					sql += " AND obj.dataHoraEmissao <= :dataEmissaoFim";
				} else if (filter.getKey().toString()
						.equals("tecnicoResponsavel")) {
					sql += " AND EXISTS (Select nt.notificacaoFiscal.id From NotificacaoTecnico nt Where nt.notificacaoFiscal.id = obj.id AND nt.tecnico = :tecnicoResponsavel)";
				} else {
					sql += " AND obj." + filter.getKey().toString() + " = :"
							+ filter.getKey().toString().replace(".", "");
				}
			}
		}

		sql += " ORDER BY obj.numero DESC";

		BaseQuery<NotificacaoFiscal> query = dao
				.<NotificacaoFiscal> runQuery(sql);

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("numero")
						|| filter.getKey().toString().equals("numeroSerie")) {
					query.setParam(filter.getKey().toString().replace(".", ""),
							"%" + filter.getValue() + "%");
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
	public List<NotificacaoFiscal> findFiltered(Class<NotificacaoFiscal> clazz,
			Integer startingAt, Integer maxPerPage,
			Map<String, Object> filters, String order, String... orderBy)
			throws ClassNotFoundException {
		try {
			String sql = "SELECT obj FROM NotificacaoFiscal obj WHERE 1=1";

			/**
			 * Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */

			sql += getSqlFiltered(filters);

			sql += " ORDER BY obj.numero DESC";

			TypedQuery<NotificacaoFiscal> query = dao.createQuery(sql,
					NotificacaoFiscal.class, new DefaultPaging(startingAt,
							maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}

	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<NotificacaoFiscal> clazz) throws ClassNotFoundException {

		try {
			String sql = "SELECT count(obj) FROM NotificacaoFiscal obj WHERE 1=1";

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
					sql += " AND obj." + filter.getKey().toString() + " LIKE :"
							+ filter.getKey().toString();
				} else if (filter.getKey().toString().equals("numeroSerie")) {
					sql += " AND EXISTS (Select nd.notificacaoFiscal.id From NotificacaoDigitalizada nd Where nd.notificacaoFiscal.id = obj.id AND nd.numeroSerie LIKE :numeroSerie)";
				} else if (filter.getKey().toString()
						.equals("dataEmissaoInicio")) {
					sql += " AND obj.dataHoraEmissao >= :dataEmissaoInicio";
				} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
					sql += " AND obj.dataHoraEmissao <= :dataEmissaoFim";
				} else if (filter.getKey().toString()
						.equals("tecnicoResponsavel")) {
					sql += " AND EXISTS (Select nt.notificacaoFiscal.id From NotificacaoTecnico nt Where nt.notificacaoFiscal.id = obj.id AND nt.tecnico = :tecnicoResponsavel)";
				} else {
					sql += " AND obj." + filter.getKey().toString() + " = :"
							+ filter.getKey().toString().replace(".", "");
				}
			}
		}

		return sql;
	}

	private void setParameterFiltered(Map<String, Object> filters, Query query) {

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getValue() != null) {
					if (filter.getKey().toString().equals("numero")
							|| filter.getKey().toString().equals("numeroSerie")) {
						query.setParameter(
								filter.getKey().toString().replace(".", ""),
								"%" + filter.getValue() + "%");
					} else if (filter.getKey().toString()
							.equals("dataEmissaoInicio")) {
						Calendar calendarInicio = Calendar.getInstance();
						calendarInicio.setTime((Date) filter.getValue()); // colocando
																			// o
																			// objeto
																			// Date
																			// no
																			// Calendar
						calendarInicio.set(Calendar.HOUR_OF_DAY, 0); // zerando
																		// as
																		// horas,
																		// minuots
																		// e
																		// segundos..
						calendarInicio.set(Calendar.MINUTE, 0);
						calendarInicio.set(Calendar.SECOND, 0);
						query.setParameter(
								filter.getKey().toString().replace(".", ""),
								calendarInicio.getTime());
					} else if (filter.getKey().toString()
							.equals("dataEmissaoFim")) {
						Calendar calendarFim = Calendar.getInstance();
						calendarFim.setTime((Date) filter.getValue()); // colocando
																		// o
																		// objeto
																		// Date
																		// no
																		// Calendar
						calendarFim.set(Calendar.HOUR_OF_DAY, 23); // zerando as
																	// horas,
																	// minuots e
																	// segundos..
						calendarFim.set(Calendar.MINUTE, 59);
						calendarFim.set(Calendar.SECOND, 59);
						query.setParameter(
								filter.getKey().toString().replace(".", ""),
								calendarFim.getTime());
					} else {
						query.setParameter(
								filter.getKey().toString().replace(".", ""),
								filter.getValue());
					}
				}
			}
		}
	}

	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as
	 * regras de negócio
	 *
	 * @param model
	 * @throws Exception
	 */
	/*
	 * private void validateSave(NotificacaoFiscal model) throws SGIException{
	 * 
	 * }
	 */

	/**
	 * Método responsável pela inicialização das variáveis e configuração,
	 * assegurando que elas tenham os valores corretos para a chamada do save
	 *
	 * @param model
	 */
	private void setupSave(NotificacaoFiscal model) {
		if (model.getNumero() == null || model.getNumero().isEmpty()) {
			int currentYear = Calendar.getInstance().get(Calendar.YEAR);
			Integer sequencia = sequenciaBO.sequenciaNotificacaoFiscal();
			String nextFormattedValue = String.format("%6s", sequencia)
					.replace(' ', '0');
			model.setNumero("NT" + nextFormattedValue + "/" + currentYear);
			model.setCodigoDeSeguranca(SecurityCodeFiscalizacaoUtil.geraCodigoSeguranca(model.getNumero()));

		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public NotificacaoFiscal save(NotificacaoFiscal model) throws SGIException {
		try {
			// Validações
			validateSave(model);
			// Inicializando / manipulando atributos
			setupSave(model);

			model = super.save(model);

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	@Audited
	public NotificacaoFiscal save(NotificacaoFiscal model, List<Nota> listaNota)
			throws SGIException {
		try {
			// Validações
			validateSave(model, listaNota);

			// Validar se existem itens associados
			if (listaNota == null || listaNota.isEmpty()) {
				throw new SGIErrorException(
						"Itens de Notificação - Associação obrigatória.");
			}

			// Inicializando / manipulando atributos
			setupSave(model);

			model = super.save(model);

			insertNotas(model, listaNota);

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as
	 * regras de negócio
	 *
	 * @param model
	 * @throws Exception
	 */
	private void validateSave(NotificacaoFiscal model) throws SGIException {
		// Verificar caso Orgao seja IMASUL Centro de Informação é obrigatório
		if (model.getOrgaoEmissor() != null
				&& model.getOrgaoEmissor().getNome().equals("IMASUL")
				&& model.getCentroInformacaoEmissor() == null) {
			throw new SGIErrorException(
					"Centro de Informação - Preenchimento obrigatório.");
		}

		// Validando se existe associação de Técnico Responsável
		if (model.getNotificacaoTecnicos() == null
				|| model.getNotificacaoTecnicos().isEmpty()) {
			throw new SGIErrorException(
					"Técnico Responsável - Associação obrigatória.");
		}
	}

	private void validateSave(NotificacaoFiscal model, List<Nota> listaNota)
			throws SGIException {
		// Verificar caso Orgao seja IMASUL Centro de Informação é obrigatório
		if (model.getOrgaoEmissor() != null
				&& model.getOrgaoEmissor().getNome().equals("IMASUL")
				&& model.getCentroInformacaoEmissor() == null) {
			throw new SGIErrorException(
					"Centro de Informação - Preenchimento obrigatório.");
		}

		// Validando se existe associação de Técnico Responsável
		if (model.getNotificacaoTecnicos() == null
				|| model.getNotificacaoTecnicos().isEmpty()) {
			throw new SGIErrorException(
					"Técnico Responsável - Associação obrigatória.");
		}
		if (model.getSituacao() != null
				&& model.getSituacao().equals(SituacaoNotificacao.DADO_CIENCIA)) {
			for (Nota nota : listaNota) {
				if (nota.getSituacao().equals(SituacaoNota.LAVRADO)) {
					nota.setSituacao(SituacaoNota.AGUARDANDO_PROTOCOLO);
				}
			}
		}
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
	public void delete(NotificacaoFiscal model) throws SGIException {
		dao.flush();
		super.delete(model);
	}

	public synchronized String gerarNumero(NotificacaoFiscal model,
			Integer currentYear) {
		return sequenciaBO.getNextValueWithYear("NotificacaoFiscal.numero",
				String.valueOf(currentYear), '0', 6);
	}

	@Override
	public void deleteNotificacaoTecnico(NotificacaoFiscal model,
			NotificacaoTecnico notificacaoTecnico) throws SGIException {
		try {
			if (model.getNotificacaoTecnicos() != null
					&& !model.getNotificacaoTecnicos().isEmpty()
					&& model.getNotificacaoTecnicos().contains(
							notificacaoTecnico)) {
				model.getNotificacaoTecnicos().remove(notificacaoTecnico);
			}

			dao.delete(notificacaoTecnico);

		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void deleteNotificacaoDigitalizadaArquivo(NotificacaoFiscal model,
			NotificacaoDigitalizada arquivo) throws SGIException {
		try {
			dao.delete(arquivo);

			if (model.getNotificacaoDigitalizadas().contains(arquivo)) {
				model.getNotificacaoDigitalizadas().remove(arquivo);
			}
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<NotificacaoTecnico> findNotificacaoTecnicosByNotificacaoFiscal(
			NotificacaoFiscal notificacaoFiscal) throws SGIException {
		if (notificacaoFiscal != null) {
			return this.dao
					.<NotificacaoTecnico> runNamedQuery(
							"NotificacaoTecnico.findAllByNotificacaoFiscal")
					.setParam("notificacaoFiscal", notificacaoFiscal)
					.getResultList();
		} else {
			return null;
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Nota> getNotas(NotificacaoFiscal model) throws SGIException {
		try {
			return dao.<Nota> runNamedQuery("Nota.findAllByNotificacaoFiscal")
					.setParam("notificacaoFiscal", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void deleteNotas(NotificacaoFiscal model) throws SGIException {
		try {
			dao.deleteCollection(model, Nota.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getNotas().clear();
	}

	/**
	 * 
	 */
	private void insertNotas(NotificacaoFiscal model, List<Nota> list)
			throws SGIException {
		deleteNotas(model);

		for (Nota item : list) {
			item.setNotificacaoFiscal(model);
			if (!model.getNotas().contains(item)) {
				model.getNotas().add(item);
			}
		}
		if (model.getNotas().isEmpty()) {
			throw new SGIErrorException(
					"É necessário no mínimo um item para esta associação.");
		}
	}

	@Schedule(second = "0", minute = "05", hour = "00", info = "")
	private void atualizarSituacaoVencida() throws SGIException, ParseException {
		List<NotificacaoFiscal> list = dao
				.<NotificacaoFiscal> runNamedQuery(
						"NotificacaoFiscal.findAllBySituacao")
				.setParam("situacao", SituacaoNotificacao.DADO_CIENCIA)
				.getResultList();

		for (NotificacaoFiscal notificacaoFiscal : list) {
			List<Nota> notasList = getNotas(notificacaoFiscal);
			int numNotas = notasList.size();

			for (Nota nota : notasList) {
				boolean vencido = DateUtil.add(
						notificacaoFiscal.getDataCiencia(), nota.getPrazo(),
						Calendar.DAY_OF_MONTH).before(DateUtil.today());

				if (nota.getSituacao()
						.equals(SituacaoNota.AGUARDANDO_PROTOCOLO) && vencido) {
					nota.setSituacao(SituacaoNota.VENCIDO);
					numNotas--;
				}
			}

			if (numNotas == 0) {
				notificacaoFiscal.setSituacao(SituacaoNotificacao.VENCIDA);
			}
		}
	}

	@Override
	public List<NotificacaoFiscal> findAll(Class<NotificacaoFiscal> clazz,
			Integer startingAt, Integer maxPerPage, String order,
			String... sort) throws SGIException {
		return super.findAll(clazz, startingAt, maxPerPage, order, sort);
	}

	@Override
	public List<NotificacaoFiscal> findByPessoaFiscalizada(Pessoa pessoaFiscalizada) throws SGIException {
		List<NotificacaoFiscal> resultList = new ArrayList<>();
		if (pessoaFiscalizada != null) {
			try {
				resultList = this.dao.<NotificacaoFiscal>runNamedQuery(
                        "NotificacaoFiscal.findAllByPessoaFiscalizada")
                        .setParam("pessoaFiscalizada", pessoaFiscalizada)
                        .getResultList();
			} catch (Exception e) {
				throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
			}
		}
		return resultList;
	}
}