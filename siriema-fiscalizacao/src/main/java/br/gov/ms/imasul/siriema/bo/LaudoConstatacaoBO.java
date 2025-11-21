package br.gov.ms.imasul.siriema.bo;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.PersistenceException;

import br.gov.ms.imasul.siriema.domain.SituacaoFiscalizacao;
import br.gov.ms.imasul.siriema.domain.SituacaoLaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.FiscalizacaoTecnico;
import br.gov.ms.imasul.siriema.entity.ItemLaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.LaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.LaudoDigitalizado;
import br.gov.ms.imasul.siriema.entity.LaudoTecnico;
import br.gov.ms.imasul.siriema.entity.NotificacaoFiscal;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.util.SecurityCodeFiscalizacaoUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
@Default
@Stateless(name = "LaudoConstatacaoBO")
@Local(ILaudoConstatacaoBO.class)
public class LaudoConstatacaoBO extends BaseBO<LaudoConstatacao> implements ILaudoConstatacaoBO {
	
	@EJB 
	IFiscalizacaoBO fiscalizacaoBO;
	
	@EJB ISequenciaBO sequenciaBO;
	
	@Override
	public List<LaudoConstatacao> findFiltered(Map<String, Object> filters) {

		String sql = "Select obj from LaudoConstatacao obj Where 1=1";
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("numero")) {
					sql += " AND obj." + filter.getKey().toString() + " LIKE :" + filter.getKey().toString();
				}else if  (filter.getKey().toString().equals("numeroLicenca")) {
					sql += " AND obj.fiscalizacao.licencaFiscalizada.numeracaoAnual LIKE :" + filter.getKey().toString();
				} else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
					sql += " AND obj.dataHoraEmissao >= :dataEmissaoInicio";
				} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
					sql += " AND obj.dataHoraEmissao <= :dataEmissaoFim";
				} else if (filter.getKey().toString().equals("tecnicoResponsavel")) {
					sql += " AND EXISTS (Select lt.laudoConstatacao.id From LaudoTecnico lt Where lt.laudoConstatacao.id = obj.id AND lt.tecnico = :tecnicoResponsavel)"; 
				} else if (filter.getKey().toString().equals("numeroSerie")) {
					sql += " AND EXISTS (Select ld.laudoConstatacao.id From LaudoDigitalizado ld Where ld.laudoConstatacao.id = obj.id AND ld.numeroSerie LIKE :numeroSerie)";
				} else {
					sql += " AND obj."+filter.getKey().toString()+" = :"+filter.getKey().toString().replace(".", "");
				} 
			}
		}
		
		sql += " ORDER BY obj.numero DESC ";
		
		BaseQuery<LaudoConstatacao> query = dao.<LaudoConstatacao> runQuery(sql);

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("numero") || filter.getKey().toString().equals("numeroSerie")) {
					query.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
				}else if(filter.getKey().toString().equals("numeroLicenca")) {
					query.setParam(filter.getKey().toString(), "%"+filter.getValue()+"%");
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
				} else if (filter.getKey().toString().equals("tecnicoResponsavel")) {
//					query.setParam(filter.getKey().toString().replace(".", ""), ((Tecnico) filter.getValue()).getId());
					query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
				} 
				else {
					query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
		
		return query.getResultList();
	}
	
	/**
	 * 
	 */
	@Override
	public List<LaudoConstatacao> getOrderedList() throws SGIException {
		try {
			return dao.<LaudoConstatacao> runNamedQuery("LaudoConstatacao.getOrderedList").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<NotificacaoFiscal> getNotificacaoFiscais(LaudoConstatacao model) throws SGIException {
		try {
			return dao.<NotificacaoFiscal> runNamedQuery("NotificacaoFiscal.findAllByLaudoConstatacao")
						.setParam("laudoConstatacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteNotificacaoFiscais(LaudoConstatacao model) throws SGIException {
		try {
			dao.deleteCollection(model, NotificacaoFiscal.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getNotificacaoFiscais().clear();
	}

	/**
	 * 
	 */
	private void insertNotificacaoFiscais(LaudoConstatacao model, List<NotificacaoFiscal> list) throws SGIException {
		deleteNotificacaoFiscais(model);

		for (NotificacaoFiscal item : list) {
			item.setLaudoConstatacao(model);
	        if (!model.getNotificacaoFiscais().contains(item)) {
	        	model.getNotificacaoFiscais().add(item);
	        }
		}
		if (model.getNotificacaoFiscais().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<AutoInfracao> getAutoInfracoes(LaudoConstatacao model) throws SGIException {
		try {
			return dao.<AutoInfracao> runNamedQuery("AutoInfracao.findAllByLaudoConstatacao")
						.setParam("laudoConstatacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteAutoInfracoes(LaudoConstatacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AutoInfracao.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAutoInfracoes().clear();
	}

	/**
	 * 
	 */
	private void insertAutoInfracoes(LaudoConstatacao model, List<AutoInfracao> list) throws SGIException {
		deleteAutoInfracoes(model);

		for (AutoInfracao item : list) {
			item.setLaudoConstatacao(model);
	        if (!model.getAutoInfracoes().contains(item)) {
	        	model.getAutoInfracoes().add(item);
	        }
		}
		if (model.getAutoInfracoes().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	private synchronized void gerarNumero(LaudoConstatacao model) {
		String  numero = "";
		int currentYear = Calendar.getInstance().get(Calendar.YEAR);
		
		if (model.getNumero() == null || model.getNumero().isEmpty()) {
				//numero LaudoConstatacao
				model.setNumero(formataSequence(sequenciaLaudoConstatacao(), "LC", "/", "%6s"," ", "0"));
							
				//Número da Fiscalização
				numero = sequenciaBO.getNextValueWithYear("Fiscalizacao.numero", String.valueOf(currentYear), '0', 6);
				model.getFiscalizacao().setNumero("FC"+ numero +"/"+ currentYear);
			}
		
	}
	
	 public Integer sequenciaLaudoConstatacao(){
	        Long numeroSequencia = (Long) dao.getEntityManager().createNamedQuery("LaudoConstatacao.sequenciaLaudoConstatacao").getSingleResult();
	        return numeroSequencia.intValue();
	    }
	 
	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as regras de negócio
	 *
	 * @param model
	 * @throws Exception 
	 */
	private void validateSave(LaudoConstatacao model) throws SGIException{
		//Validando se a Pessoa foi selecionada
		if(model.getFiscalizacao().getPessoaFiscalizada() == null){
			throw new SGIErrorException("Pessoa - Preenchimento obrigatório.");
		}
		//Validando se existe associação de Técnico Responsável
		if (model.getLaudoTecnicos() == null || model.getLaudoTecnicos().isEmpty()) {
//			throw new SGIErrorException("Técnico Responsável - Preenchimento obrigatório.");
			throw new SGIErrorException("Técnico Responsável - Associação obrigatória.");
		}
		//Verificando se a Data e Hora da Emissão foram digitadas
		if(model.getDataHoraEmissao() == null){
			throw new SGIErrorException("Data/Hora da Emissão - Preenchimento obrigatório.");
		}
		//Verificar caso Orgao seja ÓRGÃO AMBIENTAL Centro de Informação é obrigatório
		if (model.getOrgaoEmissor() != null && model.getOrgaoEmissor().getNome().equals("IMASUL") 
				&& model.getCentroInformacaoEmissor() == null) {
			throw new SGIErrorException("Centro de Informação - Preenchimento obrigatório.");
		}
	}
	
	/**
	 * Método responsável pela inicialização das variáveis e configuração,
	 * assegurando que elas tenham os valores corretos para a chamada do save
	 *
	 * @param model
	 */
	private void setupSave(LaudoConstatacao model) throws SGIException {
		
		
		if (model.getId() == null) {
			//Gerando próximo número sequencial.
			gerarNumero(model);
			//Setando situação do Laudo de Constatação novo para "LAVRADO"
			model.setSituacao(SituacaoLaudoConstatacao.LAVRADO);
			//Setando situação da fiscalização para realizada
			model.getFiscalizacao().setSituacao(SituacaoFiscalizacao.REALIZADA);
			model.setCodigoDeSeguranca(SecurityCodeFiscalizacaoUtil.geraCodigoSeguranca(model.getNumero()));
		}
		
		// Atualizar Orgao e Centro de Informação de Fiscalização
		if (model.getFiscalizacao() != null) {
			model.getFiscalizacao().setOrgaoFiscalizador(model.getOrgaoEmissor());
			model.getFiscalizacao().setCentroInformacao(model.getCentroInformacaoEmissor());
			try {
				insertFisicalizacaoTecnicos(model);
			} catch (SGIException e) {
				throw new SGIErrorException(e.getMessage());
			}

		}
		
		// Atualizar data de ciência para null caso seja diferente da situação DADO_CIENCIA
		if (!model.getSituacao().equals(SituacaoLaudoConstatacao.DADO_CIENCIA)) {
			model.setDataCiencia(null);
		}
	}
	
	private void insertFisicalizacaoTecnicos(LaudoConstatacao model) throws SGIException {
		try {
			// remover todos os tecnicos da fiscalizacao
			model.getFiscalizacao().getFiscalizacaoTecnicos().clear();
			fiscalizacaoBO.deleteAllFiscalizacaoTecnico(model.getFiscalizacao());
			
			dao.flush();
			
			// incluir novos tecnicos do laudo de constatacao
			for (LaudoTecnico laudoTecnico : model.getLaudoTecnicos()) {
				FiscalizacaoTecnico fiscalizacaoTecnico = new FiscalizacaoTecnico();
				fiscalizacaoTecnico.setFiscalizacao(model.getFiscalizacao());
				fiscalizacaoTecnico.setTecnico(laudoTecnico.getTecnico());
				model.getFiscalizacao().getFiscalizacaoTecnicos().add(fiscalizacaoTecnico);
			}
		} catch (Exception e) {
			throw new SGIErrorException("Não foi possível inserir técnicos em fiscalização do laudo de constatação.");
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public LaudoConstatacao save(LaudoConstatacao model) throws SGIException {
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
	
	/**
	 * 
	 */
	@Audited
	@Override
	public LaudoConstatacao save(LaudoConstatacao model, 
		List<NotificacaoFiscal> notificacaoFiscais,
		List<AutoInfracao> autoInfracoes) throws SGIException {
		try {
			
			model = super.save(model);
			
			insertNotificacaoFiscais(model, notificacaoFiscais);
    	
			insertAutoInfracoes(model, autoInfracoes);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	@Audited
	public void delete(LaudoConstatacao model) throws SGIException {
		dao.flush();
		//Verificando se há dependência de Notificações Fiscais
		if (model.getNotificacaoFiscais() != null && model.getNotificacaoFiscais().size() > 0) {
			throw new SGIErrorException("Este Laudo de Constatação está associado a uma Notificação Fiscal e não pode ser excluído.");
		}
		//Verificando se há dependência de Autos de Infração
		if (model.getAutoInfracoes() != null && model.getAutoInfracoes().size() > 0) {
			throw new SGIErrorException("Este Laudo de Constatação está associado a um Auto de Infração e não pode ser excluído.");
		}
		
		super.delete(model);
	}
	
	@Override
	public List<LaudoConstatacao> autoCompleteByNumero(String numero) throws SGIException, Exception {
		if (numero != null && numero.length() > 0 && !numero.equals("")) {
			return this.dao.<LaudoConstatacao>runNamedQuery("LaudoConstatacao.findAllByNumero").setParam("numero", "%" + numero + "%").getResultList();
		} else {
			throw new SGIException("Laudo não encontrado!", Level.WARNING);
		}
	}
	
	@Override
	public List<LaudoConstatacao> findAllByPessoaFiscalizada(Pessoa pessoa) throws SGIException {
		if (pessoa != null) {
			return this.dao.<LaudoConstatacao>runNamedQuery("LaudoConstatacao.findAllByPessoaFiscalizada")
					.setParam("pessoaFiscalizada", pessoa)
					.getResultList();
		} else {
			throw new SGIException("Laudo não encontrado!", Level.WARNING);
		}
	}
	
	@Override
	public List<LaudoConstatacao> findAllByPessoaFiscalizadaSituacao(Pessoa pessoa) throws SGIException {
		if (pessoa != null) {
			return this.dao
					.<LaudoConstatacao> runNamedQuery(
							"LaudoConstatacao.findAllByPessoaFiscalizadaSituacao")
					.setParam("pessoaFiscalizada", pessoa)
					.setParam("situacao", SituacaoLaudoConstatacao.LAVRADO)
					.getResultList();
		} else {
			throw new SGIException("Laudo não encontrado!", Level.WARNING);
		}
	}
	
	@Override
	public List<LaudoConstatacao> findAllByPessoaFiscalizada(Pessoa pessoa, LaudoConstatacao laudoConstatacao) throws SGIException {
		if (pessoa != null) {
			return this.dao
					.<LaudoConstatacao> runNamedQuery(
							"LaudoConstatacao.findAllByPessoaFiscalizadaOuSituacao")
					.setParam("pessoaFiscalizada", pessoa)
					.setParam("situacao", SituacaoLaudoConstatacao.LAVRADO)
					.setParam("laudoConstatacaoId", laudoConstatacao.getId())
					.getResultList();
		} else {
			throw new SGIException("Laudo não encontrado!", Level.WARNING);
		}
	}
	
	@Override
	public void deleteLaudoDigitalizadoArquivo(LaudoConstatacao model, LaudoDigitalizado arquivo) throws SGIException {
		try {
			dao.deleteCollection(model, LaudoDigitalizado.class);

			if(model.getLaudoDigitalizados().contains(arquivo)){
				model.getLaudoDigitalizados().remove(arquivo);
			}
			
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void deleteLaudoTecnico(LaudoConstatacao model, LaudoTecnico laudoTecnico) throws SGIException {
		try {
			if(model.getLaudoTecnicos() != null && !model.getLaudoTecnicos().isEmpty() 
					&& model.getLaudoTecnicos().contains(laudoTecnico)){
				model.getLaudoTecnicos().remove(laudoTecnico);
			}
			
			if (model.getFiscalizacao().getFiscalizacaoTecnicos() != null && !model.getFiscalizacao().getFiscalizacaoTecnicos().isEmpty()) {
				FiscalizacaoTecnico fiscalizacaoTecnicoRemove = new FiscalizacaoTecnico();
				for (FiscalizacaoTecnico fiscalizacaoTecnico : model.getFiscalizacao().getFiscalizacaoTecnicos()) {
					if (fiscalizacaoTecnico.getTecnico().equals(laudoTecnico.getTecnico())) {
						fiscalizacaoTecnicoRemove = fiscalizacaoTecnico; 
					}
				}
				model.getFiscalizacao().getFiscalizacaoTecnicos().remove(fiscalizacaoTecnicoRemove);
			}			
			
			dao.delete(laudoTecnico);
			
			fiscalizacaoBO.deleteFiscalizacaoTecnico(model.getFiscalizacao(), laudoTecnico.getTecnico());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}	

	@Override
	public List<LaudoTecnico> findLaudoTecnicosByLaudoConstatacao(LaudoConstatacao laudoConstatacao) throws SGIException {
		if (laudoConstatacao != null) {
			return this.dao.<LaudoTecnico>runNamedQuery("LaudoTecnico.findAllByLaudoConstatacao")
					.setParam("laudoConstatacao", laudoConstatacao)
					.getResultList();
		} else {
			return null;
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.ILaudoConstatacaoBO#getOrderedList(java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String[])
	 */
	@Override
	public List<LaudoConstatacao> findAllOrdered(Integer startingAt,Integer maxPerPage, String order, String... sort) throws SGIException {
		try {
			
			String sql = "SELECT obj FROM LaudoConstatacao obj";
			
			/*
			 * ORDENANDO
			 */
			sql += " Order By";
			if (sort.length > 0) {
				for (int i = 0; i < sort.length; i++) {
					sql += " obj." + sort[i] ;
					if (i < sort.length-1) {
						sql += ",";
					}
				}
				if(!order.isEmpty()){
					if (order.equals("ASCENDING")) {
						sql += " ASC";
					}
					if (order.equals("DESCENDING")) {
						sql += " DESC";
					}
				}
			} else { 
				sql += " obj.numero DESC ";
			}
			
			BaseQuery<LaudoConstatacao> query = 
					dao.<LaudoConstatacao> runQuery(sql)
						.setMaxResults(maxPerPage)
						.setFirstResult(startingAt);

			return query.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistencia.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}
	
	@Override
	public List<ItemLaudoConstatacao> getConstatacao(LaudoConstatacao model) throws SGIException {
		try {
			return dao.<ItemLaudoConstatacao> runNamedQuery("ItemLaudoConstatacao.findAllByLaudoConstatacao")
						.setParam("laudoConstatacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	@Audited
	public LaudoConstatacao save(LaudoConstatacao model, List<ItemLaudoConstatacao> listaItemLaudoConstatacao) throws SGIException {
		try {
			
			if (listaItemLaudoConstatacao == null || listaItemLaudoConstatacao.isEmpty()) {
				throw new SGIErrorException("Itens de Constatação - Associação obrigatória.");
			}
			
			// Inicializando / manipulando atributos
			setupSave(model);
			
			model = super.save(model);
			
			insertItemConstatacao(model, listaItemLaudoConstatacao);
			
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private void insertItemConstatacao(LaudoConstatacao model, List<ItemLaudoConstatacao> list) throws SGIException {
		deleteItemConstatacao(model);

		for (ItemLaudoConstatacao item : list) {
			item.setLaudoConstatacao(model);
	        if (!model.getItemLaudoConstatacoes().contains(item)) {
	        	model.getItemLaudoConstatacoes().add(item);
	        }
		}
		if (model.getItemLaudoConstatacoes().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	private void deleteItemConstatacao(LaudoConstatacao model) throws SGIException {
		try {
			dao.deleteCollection(model, ItemLaudoConstatacao.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getItemLaudoConstatacoes().clear();
	}
}