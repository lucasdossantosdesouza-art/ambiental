package br.gov.ms.imasul.siriema.bo;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Schedule;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;

import br.gov.ms.imasul.siriema.domain.SituacaoDAEMS;
import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoTFRM;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.DAEMS;
import br.gov.ms.imasul.siriema.entity.DeclaracaoMinerio;
import br.gov.ms.imasul.siriema.entity.DeclaracaoTFRM;
import br.gov.ms.imasul.siriema.entity.DeclaracaoTFRMDAEMS;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.UFERMS;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless
@Local(IDeclaracaoTFRMBO.class)
public class DeclaracaoTFRMBO extends BaseBO<DeclaracaoTFRM> implements IDeclaracaoTFRMBO {
	
	@Inject UFERMSBO ufermsBO;
	
	@EJB IDAEMSBO daemsBO;
	
	/**
	 * 
	 */
	@Override
	public List<DeclaracaoTFRM> findAll() throws SGIException {
		try {
			return dao.<DeclaracaoTFRM> runNamedQuery("DeclaracaoTFRM.findAll").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}	
	
	/**
	 * 
	 */
	@Override
	public List<DeclaracaoTFRM> findAllByContribuinte(Pessoa pessoaLoggedIn) throws SGIException {
		try {
			return dao.<DeclaracaoTFRM> runNamedQuery("DeclaracaoTFRM.findAllByContribuinte")
						.setParam("contribuinte", pessoaLoggedIn).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<DeclaracaoTFRM> findAllByPaga() throws SGIException {
		try {
			return dao.<DeclaracaoTFRM> runNamedQuery("DeclaracaoTFRM.findAllByPaga")
						.setParam("paga", false).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<DeclaracaoMinerio> getDeclaracaoMinerios(DeclaracaoTFRM model) throws SGIException {
		try {
			return dao.<DeclaracaoMinerio> runNamedQuery("DeclaracaoMinerio.findAllByDeclaracaoTFRM")
						.setParam("declaracaoTFRM", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteDeclaracaoMinerios(DeclaracaoTFRM model) throws SGIException {
		try {
			dao.deleteCollection(model, DeclaracaoMinerio.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getDeclaracaoMinerios().clear();
	}

	/**
	 * 
	 */
	private void insertDeclaracaoMinerios(DeclaracaoTFRM model, List<DeclaracaoMinerio> list) throws SGIException {
		deleteDeclaracaoMinerios(model);

		for (DeclaracaoMinerio item : list) {
			item.setDeclaracaoTFRM(model);
	        if (!model.getDeclaracaoMinerios().contains(item)) {
	        	model.getDeclaracaoMinerios().add(item);
	        }
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public DeclaracaoTFRM save(DeclaracaoTFRM model, 
		List<DeclaracaoMinerio> declaracaoMinerios) throws SGIException {
		try {
			if (model.isPersistent()) {
				setInvalidoDAEMS(model);
			}
			
			model = super.save(model);
			
			insertDeclaracaoMinerios(model, declaracaoMinerios);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * Método que gera a data do Mês de Referência da Declaração da TFRM e recupera o valor vigente da UFERMS nesta data.
	 */
	@Override
	public UFERMS getValorUFERMSMesReferencia(DeclaracaoTFRM model) throws SGIException {
		try {
			DateFormat df = new SimpleDateFormat(DateUtil.DEFAULT_DATE_FORMAT);
			Date data = df.parse("01/" + (model.getMesReferencia().getId()+1) + "/" + model.getAnoReferencia());
			UFERMS uferms = ufermsBO.getUfermsByData(data); 
			
			if (uferms == null || uferms.toString().equals("")) {
				throw new SGIException("Não foi possível recuperar o valor da UFERMS vigente no mês de " + model.getMesReferencia().getValor() + 
						" do ano de " + model.getAnoReferencia() + ". Por favor, tente novamente mais tarde.", SGIException.Level.ERROR);
			}
			
			return uferms;
		} catch (ParseException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}   
	}
	
	/**
	 * Método que calcula o valor da TFRM. Quantidade total extraída e destinada para dentro do estado * 5,75% do Valor da UFERMS + 
	 * 									   Quantidade total extraída e destinada para fora do estado * 11,5% do Valor da UFERMS  
	 */
	@Override
	public Double calculaValorTFRM(DeclaracaoTFRM model) throws SGIException {
		try {
			DecimalFormat decimalFormat = new DecimalFormat("#,###.00");
			
			Double valorTFRM = (model.getTotalDentroEstado() * (model.getUferms().getValor() * 0.0575)) + (model.getTotalForaEstado() * (model.getUferms().getValor() * 0.115));

			valorTFRM = decimalFormat.parse(decimalFormat.format(valorTFRM)).doubleValue();

			return valorTFRM;
		} catch (ParseException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		
	}
	
	/**
	 * Método para cancelar uma Declaração da TFRM ou uma Declaração sem Movimento
	 */
	@Override
	public void cancelarDeclaracaoTFRM(DeclaracaoTFRM model) throws SGIException {
		if (model != null) {
			model.setSituacao(SituacaoDeclaracaoTFRM.CANCELADA);
			dao.update(model);
				
			setInvalidoDAEMS(model);
		}
	}
	
	@SuppressWarnings("static-access")
	@Override
	public void validaMesAnoReferencia(DeclaracaoTFRM model) throws SGIException {
		Calendar cal = Calendar.getInstance();
		
		// Testa se o Mês/Ano de Referência selecionado é de um mês que ainda não terminou ou de um mês que ainda não se iniciou.
		if (model.getAnoReferencia() >= cal.get(Calendar.YEAR)
				&& (model.getMesReferencia().getId() + 1) >= (cal.get(Calendar.MONTH) + 1)) {
			throw new SGIException("Somente é possível realizar Declarações da TFRM para meses anteriores ao corrente.", SGIException.Level.ERROR);
		}
		
		// Testa se o Mês/Ano de Referência selecionado é um mês anterior a data do Decreto.
		if (model.getAnoReferencia() == DeclaracaoTFRM.DATA_DECRETO.get(DeclaracaoTFRM.DATA_DECRETO.YEAR)
				&& (model.getMesReferencia().getId() + 1) < DeclaracaoTFRM.DATA_DECRETO.get(DeclaracaoTFRM.DATA_DECRETO.MONTH)) {
			throw new SGIException("Somente são exigidas Declarações da TFRM a partir de 26/03/2013.", SGIException.Level.ERROR);
		}
		
		// Testa se já existe alguma Declaração da TFRM não cancelada com este mesmo Mês/Ano de Referência. 		
		List<DeclaracaoTFRM> declaracoesContribuinte = findAllByContribuinte(model.getContribuinte());
		for (DeclaracaoTFRM declaracaoTFRM : declaracoesContribuinte) {
			if (!model.equals(declaracaoTFRM)
					&& model.getAnoReferencia().equals(declaracaoTFRM.getAnoReferencia())
					&& model.getMesReferencia().equals(declaracaoTFRM.getMesReferencia())
					&& !declaracaoTFRM.getSituacao().equals(SituacaoDeclaracaoTFRM.CANCELADA)) {
				throw new SGIException("Já existe uma Declaração da TFRM para este Mês/Ano de Referência.",SGIException.Level.ERROR);
			}
		}
	}
	
	@Override
	public Date getDataVencimento(DeclaracaoTFRM declaracaoTFRM) throws ParseException {
		Integer mes = declaracaoTFRM.getMesReferencia().getId() + 1;
		Integer ano = declaracaoTFRM.getAnoReferencia();
		String mesAnoReferencia = String.format("%02d/%d", mes, ano);

		// Períodos desde o decreto, mas antes da implantação do sistema
		if (mesAnoReferencia.equals("03/2013") || mesAnoReferencia.equals("04/2013")) {
			Date d = DateUtil.get("30/06/2013");
			return d;
		}
		
		// Demais períodos
		String startDate = "01/" + mesAnoReferencia;
		Calendar c = Calendar.getInstance();
		c.setTime(DateUtil.get(startDate));
		c.add(Calendar.MONTH, 1);
		c.set(Calendar.DAY_OF_MONTH, c.getActualMaximum(Calendar.DAY_OF_MONTH));
		return c.getTime();
	}
	
	/**
	 * 
	 */
	@Override
	public List<DeclaracaoTFRMDAEMS> getDeclaracaoTFRMDAEMs(DeclaracaoTFRM model) throws SGIException {
		try {
			return dao.<DeclaracaoTFRMDAEMS> runNamedQuery("DeclaracaoTFRMDAEMS.findAllByDeclaracaoTFRM")
						.setParam("declaracaoTFRM", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteDeclaracaoTFRMDAEMs(DeclaracaoTFRM model) throws SGIException {
		try {
			dao.deleteCollection(model, DeclaracaoTFRMDAEMS.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getDeclaracaoTFRMDAEMs().clear();
	}

	/**
	 * 
	 */
	@SuppressWarnings("unused")
	private void insertDeclaracaoTFRMDAEMs(DeclaracaoTFRM model, List<DeclaracaoTFRMDAEMS> list) throws SGIException {
		deleteDeclaracaoTFRMDAEMs(model);

		for (DeclaracaoTFRMDAEMS item : list) {
			item.setDeclaracaoTFRM(model);
	        if (!model.getDeclaracaoTFRMDAEMs().contains(item)) {
	        	model.getDeclaracaoTFRMDAEMs().add(item);
	        }
		}
		if (model.getDeclaracaoTFRMDAEMs().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	@Override
	@Audited
	public DeclaracaoTFRM save(DeclaracaoTFRM model) {
		model = super.save(model);
		
		if (model.getDaems() != null) {
			DeclaracaoTFRMDAEMS item = new DeclaracaoTFRMDAEMS();
			item.setDeclaracaoTFRM(model);
			item.setDaems(model.getDaems());

			if (!model.getDeclaracaoTFRMDAEMs().contains(item)) {
				model.getDeclaracaoTFRMDAEMs().add(item);
			}
		}

		return model;
		
	}
	
	@Override
	public List<DeclaracaoTFRM> findFiltered(Class<DeclaracaoTFRM> clazz, Map<String, Object> filters, Pessoa pessoaLoggedIn) throws SGIException {
		String sql = "";

		if (!pessoaLoggedIn.getTipoPessoa().equals(TipoPessoa.TECNICO)) {
			sql += "SELECT obj FROM DeclaracaoTFRM obj WHERE obj.contribuinte = :contribuinte ";
		} else {
			sql += "SELECT obj FROM DeclaracaoTFRM obj, PessoaJuridica a1 WHERE obj.contribuinte = a1 ";
		}

		try {

			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "") {
					
					if (filter.getKey().toString().equals("minerio")) {
						sql += " AND EXISTS (Select a2.declaracaoTFRM From DeclaracaoMinerio a2 Where obj.id = a2.declaracaoTFRM.id AND a2.minerio = :minerio)";
					}  else if (filter.getKey().toString().equals("cnpjContribuinte")) {
						sql += " AND EXISTS (Select b.id FROM Pessoa a, PessoaJuridica b WHERE a.id = b.id AND obj.contribuinte.id = a.id AND b.cnpj = :cnpjContribuinte)";
					} else if (filter.getKey().toString().equals("nomeContribuinte")) {
						sql += " AND EXISTS (Select b3.id FROM Pessoa a3, PessoaJuridica b3 WHERE a3.id = b3.id AND obj.contribuinte.id = a3.id AND b3.razaoSocial LIKE :nomeContribuinte)";
					}
					else {
						sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}
			}
			
			sql += " ORDER BY obj.anoReferencia DESC, obj.mesReferencia DESC";
			
			if (pessoaLoggedIn.getTipoPessoa().equals(TipoPessoa.TECNICO)) {
				sql += ", a1.razaoSocial ASC";
			}

			BaseQuery<DeclaracaoTFRM> query = dao.<DeclaracaoTFRM> runQuery(sql);
			
			if (!pessoaLoggedIn.getTipoPessoa().equals(TipoPessoa.TECNICO)) {
				query.setParam("contribuinte", pessoaLoggedIn);
			}
			
			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null) {
					if (filter.getKey().toString().equals("anoReferencia")) {
						query.setParam(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
					} else if (filter.getKey().toString().equals("paga")) {
						query.setParam(filter.getKey().toString().replace(".", ""), Boolean.parseBoolean((String)filter.getValue()));
					} else if (filter.getKey().toString().equals("nomeContribuinte")) {
						query.setParam(filter.getKey().toString().replace(".", ""), "%" + filter.getValue().toString() + "%");
					} else {
						query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
					}
				}
			}

			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}
	
	@Override
	@Schedule(second="0", hour="20", minute="0",  info="ScheduleTFRM-atualizaTFRMPaga")
	public void atualizaTFRMPaga() throws SGIException {

		List<DeclaracaoTFRM> declaracoesNaoPagas = findAllByPaga();
		
		for (DeclaracaoTFRM d : declaracoesNaoPagas) {
			List<DeclaracaoTFRMDAEMS> daemss = getDeclaracaoTFRMDAEMs(d);
			
			int totalDAEMSpagas = 0;
			
			for(DeclaracaoTFRMDAEMS b : daemss) {
				DAEMS daems = dao.findById(DAEMS.class, b.getDaems().getId());
				if (daems.getSituacao() != null && daems.getSituacao().equals(SituacaoDAEMS.PAGO) && 
						daems.getValido()!= null && daems.getValido().equals(true)) {
					totalDAEMSpagas++;
				}
			}			
			
			if (totalDAEMSpagas > 0) {
				d.setPaga(true);
				save(d);
			}
		}		
	}
	
	private void setInvalidoDAEMS(DeclaracaoTFRM model) throws SGIException {
		try {
			List<DeclaracaoTFRMDAEMS> declaracoesDAEMS = getDeclaracaoTFRMDAEMs(model);
			
			for (DeclaracaoTFRMDAEMS declaracaoTFRMDAEMS : declaracoesDAEMS) {
				if (declaracaoTFRMDAEMS.getDaems().getValido().equals(true)) {
					declaracaoTFRMDAEMS.getDaems().setValido(false);
					dao.update(declaracaoTFRMDAEMS.getDaems());
				}
			}
			
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public DAEMS getDAEMSInstance(DeclaracaoTFRM model) throws SGIException {
		DAEMS daems = new DAEMS();
		
		try {
			daems.setValido(true);
			daems.setSituacao(SituacaoDAEMS.NAO_PAGO);
			daems.setCodigoTributo(DeclaracaoTFRM.CODIGO_TRIBUTO);
			daems.setDataVencimento(getDataVencimento(model));
			daems.setValorPrincipal(model.getValorTFRM());
			daems.setIdentificacaoContribuinte(model.getContribuinte().getNumeroIdentificacao());
			daems.setNomeContribuinte(model.getContribuinte().getNomePessoa());
			// Formatação da referência. "05/2013"
			Integer mes = model.getMesReferencia().getId() + 1;
			Integer ano = model.getAnoReferencia();
			daems.setMesAnoReferencia(String.format("%02d/%d", mes, ano));
		} catch (ParseException e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao processar os parâmetros de um novo DAEMS.");
		} catch (NullPointerException e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao processar os parâmetros de um novo DAEMS.");
		}
		
		return daems;
	}
}
