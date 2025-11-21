package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.TipoTermo;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.SecurityCodeFiscalizacaoUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import org.joda.time.LocalDate;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Default
@Stateless(name = "TermoApreensaoParalisacaoBO")
@Local(ITermoApreensaoParalisacaoBO.class)
public class TermoApreensaoParalisacaoBO extends BaseBO<TermoApreensaoParalisacao> implements ITermoApreensaoParalisacaoBO {
	
	@EJB ISequenciaBO sequenciaBO;

	/**
	 * 
	 */
	@Override
	public List<TermoApreensaoParalisacao> findAll() throws SGIException {
		try {
			return dao.<TermoApreensaoParalisacao> runNamedQuery("TermoApreensaoParalisacao.findAll").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<TermoApreensaoParalisacao> findAllByTipoTermo(TipoTermo tipoTermoApreensao, AutoInfracao autoInfracaoId) throws SGIException {
		try {
			return dao.<TermoApreensaoParalisacao> runNamedQuery("TermoApreensaoParalisacao.findAllByTipoTermo")
					.setParam("tipoTermoApreensao", TipoTermo.APREENSAO)
					.setParam("autoInfracaoId", autoInfracaoId)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<TermoApreensaoParalisacao> findAllByTermoPai(Integer termoPaiId) throws SGIException {
		try {
			return dao.<TermoApreensaoParalisacao> runNamedQuery("TermoApreensaoParalisacao.findAllByTermoPai")
					.setParam("termoApreensaoParalisacaoPaiId", termoPaiId)
					.getResultList();
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao processar essa requisição.");
		}
	}

	@Override
	public List<TermoApreensaoParalisacao> findAllAutoInfracao(AutoInfracao autoInfracao) throws SGIException {
		try {
			return dao.<TermoApreensaoParalisacao>runNamedQuery("TermoApreensaoParalisacao.findAllAutoInfracao")
					.setParam("autoInfracao", autoInfracao)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<BemApreendido> getBemApreendidos(TermoApreensaoParalisacao model) throws SGIException {
		try {
			return dao.<BemApreendido> runNamedQuery("BemApreendido.findAllByTermoApreensaoParalisacao")
						.setParam("termoApreensaoParalisacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<AnimalSoltura> getAnimalSoltura(TermoApreensaoParalisacao model) throws SGIException {
		try {
			return dao.<AnimalSoltura> runNamedQuery("AnimalSoltura.findAllByTermoApreensaoParalisacao")
					.setParam("termoApreensaoParalisacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void insertBemApreendidos(TermoApreensaoParalisacao model, List<BemApreendido> list) throws SGIException {
		
		List<BemApreendido> listPersistent = getBemApreendidos(model);
		
		listPersistent.removeAll(list);
		
		deleteBensApreendidos(listPersistent);

		model.getBemApreendidos().clear();
		
		for (BemApreendido item : list) {
			item.setTermoApreensaoParalisacao(model);
			model.getBemApreendidos().add(item);
		}
	}

	private void insertAnimaisSoltura(TermoApreensaoParalisacao model, List<AnimalSoltura> list) throws SGIException {

		List<AnimalSoltura> listPersistent = getAnimalSoltura(model);

		listPersistent.removeAll(list);

		for (AnimalSoltura item : list) {
			item.setTermoApreensaoParalisacao(model);
			model.getAnimaisSoltura().add(item);
		}
	}
	
	private void deleteBensApreendidos(List<BemApreendido> bensApreendidos) {
		for (BemApreendido bemApreendido : bensApreendidos) {
			dao.<BemApreendido>delete(bemApreendido);
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public TermoApreensaoParalisacao save(TermoApreensaoParalisacao model, 
		List<BemApreendido> bemApreendidos) throws SGIException {
		try {
			if (bemApreendidos.isEmpty() && (model.getTipoTermo().equals(TipoTermo.APREENSAO))) {
				throw new SGIErrorException("É necessário associar no mínimo um bem para o termo de apreensão.");
			}
			else if (bemApreendidos.isEmpty() && (model.getTipoTermo().equals(TipoTermo.FIEL_DEPOSITARIO))){
				throw new SGIErrorException("É necessário associar no mínimo um bem para o termo de fiel depositário.");
			}
			else if (bemApreendidos.isEmpty() && (model.getTipoTermo().equals(TipoTermo.DOACAO))){
				throw new SGIErrorException("É necessário associar no mínimo um bem para o termo de doação.");
			}
			else {
				insertBemApreendidos(model, bemApreendidos);

				if (model.getId() == null) {
					geraNumeroPontoMonitoramento(model);
					model.setCodigoDeSeguranca(SecurityCodeFiscalizacaoUtil.geraCodigoSeguranca(model.getNumero()));
				}
				model = super.save(model);
			}
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public TermoApreensaoParalisacao saveTermoSoltura(TermoApreensaoParalisacao model,
													  List<AnimalSoltura> animalSolturaList) throws SGIException {
		try {
			if (animalSolturaList.isEmpty() && model.getTipoTermo().equals(TipoTermo.SOLTURA)) {
				throw new SGIErrorException("É necessário associar no mínimo um bem para o termo de soltura.");
			} else {
				insertAnimaisSoltura(model, animalSolturaList);
				if (model.getId() == null) {
					geraNumeroPontoMonitoramento(model);
					model.setCodigoDeSeguranca(SecurityCodeFiscalizacaoUtil.geraCodigoSeguranca(model.getNumero()));
				}

				model = super.save(model);
			}

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private synchronized void geraNumeroPontoMonitoramento(TermoApreensaoParalisacao model) throws SGIException {
		Calendar now = Calendar.getInstance();

		if (model.getId() == null) {
			if(TipoTermo.APREENSAO.equals(model.getTipoTermo())){
				model.setNumero(geraNumeroSequencial("TA"));
			}else if(TipoTermo.PARALISACAO.equals(model.getTipoTermo())){
				model.setNumero(geraNumeroSequencial("TP"));
			}else if(TipoTermo.DOACAO.equals(model.getTipoTermo())){
				model.setNumero(geraNumeroSequencial("TD"));
			}else if(TipoTermo.FIEL_DEPOSITARIO.equals(model.getTipoTermo())){
				model.setNumero(geraNumeroSequencial("TF"));
			}else if(TipoTermo.SOLTURA.equals(model.getTipoTermo())){
				model.setNumero(geraNumeroSequencial("TS"));
			}
		}
	}

	private String geraNumeroSequencial(String sigla) {
		int currentYear = LocalDate.now().getYear();

		return sigla + sequenciaBO.getNextValueWithYear("TermoApreensaoParalisacao.numero", String.valueOf(currentYear), '0', 6)
				+ "/" + currentYear;
	}
	
	@Override
	public List<AutoInfracao> autoCompleteByAutoInfracao(String numero) throws SGIException, Exception {
		if (numero != null && numero.length() > 0 && !numero.equals("")) {
			String sql = "Select a from AutoInfracao a WHERE a.numero LIKE :numero";
			
			BaseQuery<AutoInfracao> query = dao.<AutoInfracao> runQuery(sql);
			query.setParam("numero", "%"+numero+"%");				
			return query.getResultList();

		} else {
			throw new SGIException("Auto de Infração não encontrado.", Level.WARNING);
		}
	}
	
	@Override
	public List<TermoApreensaoParalisacao> findFiltered(Class<TermoApreensaoParalisacao> clazz, Map<String, Object> filters) throws SGIException {
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj Where 1=1 ";

		try {

			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "") {
					
					if (filter.getKey().toString().equals("numero") || filter.getKey().toString().equals("numeroSerie")) {
						sql += " AND obj." + filter.getKey().toString() + " Like :" + filter.getKey().toString().replace(".", "");
					} else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
						sql += " AND obj.dataHoraEmissao >= :dataEmissaoInicio";
					} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
						sql += " AND obj.dataHoraEmissao <= :dataEmissaoFim";
					} else {
						sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}
			}
			
			sql += " ORDER BY obj.numero DESC";

			BaseQuery<TermoApreensaoParalisacao> query = dao.<TermoApreensaoParalisacao> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null) {
					if (filter.getKey().toString().equals("numero") || filter.getKey().toString().equals("numeroSerie")) {
						query.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
					} else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
						Calendar calendarInicio = Calendar.getInstance();  
						calendarInicio.setTime((Date)filter.getValue()); //colocando o objeto Date no Calendar  
						calendarInicio.set(Calendar.HOUR_OF_DAY, 0); //zerando as horas, minuots e segundos..  
						calendarInicio.set(Calendar.MINUTE, 0);  
						calendarInicio.set(Calendar.SECOND, 0);
					    query.setParam(filter.getKey().toString().replace(".", ""), calendarInicio.getTime());
					} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
						Calendar calendarFim = Calendar.getInstance();  
						calendarFim.setTime((Date)filter.getValue()); //colocando o objeto Date no Calendar  
						calendarFim.set(Calendar.HOUR_OF_DAY, 23); //zerando as horas, minuots e segundos..  
						calendarFim.set(Calendar.MINUTE, 59);  
						calendarFim.set(Calendar.SECOND, 59);
					    query.setParam(filter.getKey().toString().replace(".", ""), calendarFim.getTime());
					} else {
						query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
					}
				}
			}

			return query.getResultList();

		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	@Audited
	public void delete(TermoApreensaoParalisacao model) throws SGIException {
		if(model == null || model.getId() == null ) throw new SGIErrorException("Favor selecionar um Termo para ser excluído.");

		for (BemApreendido bemApreendido : model.getBemApreendidos()) {
			if (!bemApreendido.getDestinacaoBemApreendidos().isEmpty()) {
				throw new SGIErrorException("Este termo não pode ser excluído pois um ou mais de seus bens apreendidos foram destinados.");
			}
		}

		this.verificaSeTemTermoFilho(model);

		dao.delete(model);
	}

	private void verificaSeTemTermoFilho(TermoApreensaoParalisacao model) {
		if(model != null && model.getId() != null){
			List<TermoApreensaoParalisacao> list = this.findAllByTermoPai(model.getId());
			if (list != null && !list.isEmpty()) throw new SGIErrorException("Este termo não pode ser excluído " +
					"pois um ou mais termos estão associados à ele.");
		}
	}
	
}
