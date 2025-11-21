
package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.domain.SituacaoAutorizacaoPesca;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.entity.AutorizacaoAmbientalPesca;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.ModalidadePeriodo;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.MunicipioAutorizacaoPesca;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.TipoArrecadacaoBoleto;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

/**
 *
 */
@Local(IAutorizacaoAmbientalPescaBO.class)
@Stateless(name = "AutorizacaoAmbientalPescaBO")
public class AutorizacaoAmbientalPescaBO extends BaseBO<AutorizacaoAmbientalPesca> implements IAutorizacaoAmbientalPescaBO {
	
	@EJB
	private IModalidadePeriodoBO modalidadePeriodoBO;
	
	@EJB ISecretariaBO secretariaBO;
	
	@Inject BoletoBO boletoBO;
	
	@Inject TipoArrecadacaoBoletoBO tipoArrecadacaoBoletoBO;
	
	/**
	 * 
	 */
	@Override
	public List<MunicipioAutorizacaoPesca> getMunicipioAutorizacaoPescas(AutorizacaoAmbientalPesca model) throws SGIException {
		try {
			return dao.<MunicipioAutorizacaoPesca> runNamedQuery("MunicipioAutorizacaoPesca.findAllByAutorizacaoAmbientalPesca")
						.setParam("autorizacaoAmbientalPesca", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteMunicipioAutorizacaoPescas(AutorizacaoAmbientalPesca model) throws SGIException {
		try {
			dao.deleteCollection(model, MunicipioAutorizacaoPesca.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getMunicipioAutorizacaoPescas().clear();
	}

	/**
	 * 
	 */
	private void insertMunicipioAutorizacaoPescas(AutorizacaoAmbientalPesca model, List<MunicipioAutorizacaoPesca> list) throws SGIException {
		deleteMunicipioAutorizacaoPescas(model);

		for (MunicipioAutorizacaoPesca item : list) {
			item.setAutorizacaoAmbientalPesca(model);
	        if (!model.getMunicipioAutorizacaoPescas().contains(item)) {
	        	model.getMunicipioAutorizacaoPescas().add(item);
	        }
		}
		if (model.getMunicipioAutorizacaoPescas().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IAutorizacaoAmbientalPescaBO#insertBoleto(br.gov.ms.imasul.siriema.entity.AutorizacaoAmbientalPesca)
	 */
	private void insertBoleto(AutorizacaoAmbientalPesca model) throws SGIException {
		if (model != null) {
			if(!model.getAposentadoIdoso()){
				try {
					Boleto boleto = new Boleto();
					boleto.setPessoa(model.getRequerente());
					boleto.setTecnico(null);
					boleto.setCentroInformacao(null);
					boleto.setTipoArrecadacaoBoleto(tipoArrecadacaoBoletoBO.findById(TipoArrecadacaoBoleto.class, 31));
					boleto.setSituacaoBoleto(SituacaoBoleto.EMITIDO);
					boleto.setDataEmissao(new Date());
					Calendar dataVencimento = Calendar.getInstance();  
					dataVencimento.setTime(new Date());
					dataVencimento.add( Calendar.DAY_OF_MONTH , 5 );
					boleto.setDataVencimento(dataVencimento.getTime());
					//				boleto.setValorUferms(boletoBO.getValorUfermsAtual());
					
					boleto.setValorUferms(model.getModalidadePeriodo().getQuantidadeUFERMS());
					DecimalFormat decimalFormat = new DecimalFormat("#,###.00");
					Double valorReal = decimalFormat.parse(decimalFormat.format(model.getValorAutorizacao())).doubleValue();
					boleto.setValorReal(valorReal);
					
					boleto.setObservacao("AA - PESCA AMADORA/DESPORTIVA. Esta Guia de Recolhimento, uma vez quitada, suprirá a ausência da Carteira de Pesca emitida "
							+ "pelo SIRIEMA pelo prazo de até 5 dias a contar do pagamento, desde que acompanhada de documento oficial com foto em nome do pescador e do "
							+ "comprovante de quitação (não sendo aceito comprovante de agendamento para pagamento). "
							+ "\n**NÃO EFETUAR/ACEITAR PAGAMENTO APÓS A DATA DE VENCIMENTO DESTA GUIA.**");
					
					model.setBoleto(boleto);
				} catch (ParseException e) {
					throw new SGIErrorException("Não foi possível converter valor da autorização ambiental de pesca amadora/desportiva.");
				} catch (Exception e) {
					throw new SGIErrorException("Não foi possível inserir boleto para a autorização ambiental de pesca amadora/desportiva.");
				}
			}else{
				if(model.getBoleto() != null){
					model.setBoleto(null);
					model.setSituacao(SituacaoAutorizacaoPesca.ATIVA);
				}
				model.setValorAutorizacao(0D);
			}
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public AutorizacaoAmbientalPesca save(AutorizacaoAmbientalPesca model, 
		List<MunicipioAutorizacaoPesca> municipioAutorizacaoPescas, Boolean checkCienteNormativo) throws SGIException {
		try {
			if (!checkCienteNormativo) {
				throw new SGIException("Para solicitar um nova autorização ambiental de pesca é preciso estar ciente das normas", SGIException.Level.ERROR);
			}
			
			validateEmptyListMunicipioAutorizacaoPesca(municipioAutorizacaoPescas);
			
			if (model.getId() != null) {
//				Cancelar o boleto 
				try {
					Boleto boleto = model.getBoleto();
					
					if(model.getAposentadoIdoso()){
						boleto.setSituacaoBoleto(SituacaoBoleto.PAGO);
					}
					if (!boleto.getSituacaoBoleto().equals(SituacaoBoleto.PAGO) && !boleto.getSituacaoBoleto().equals(SituacaoBoleto.DUPLICADO)) {
						boleto.setSituacaoBoleto(SituacaoBoleto.CANCELADO);
						dao.update(boleto);
						//Metodo para esvaziar o cache de entidades do legado para que a atualização seja simultanea
						Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.Boleto.class, boleto.getId());

					}
					
				} catch (Exception e) {
					throw new SGIErrorException("Não foi possível atualizar o boleto da Autorização Ambiental de Pesca.");
				} finally {
					model.setSituacao(SituacaoAutorizacaoPesca.PENDENTE);
				}
			} else {
				model.setCodigoSeguranca(Long.toOctalString(System.currentTimeMillis()));
			}
			
			if(model.getAposentadoIdoso() != null && model.getAposentadoIdoso()){
				model.setDataVencimento(calculaDataVencimentoAnual(model.getDataExpedicao()));
			}

			insertBoleto(model);
			
			model = super.save(model);
			
			insertMunicipioAutorizacaoPescas(model, municipioAutorizacaoPescas);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private Date calculaDataVencimentoAnual(Date dataCriacao) {
		Calendar c = Calendar.getInstance();
		c.setTime(dataCriacao);
		c.add(Calendar.YEAR,1);

		Date dataVenciemnto = c.getTime();
		return dataVenciemnto;
	}

	@Override
	public void validateAddMunicipioAutorizacaoPesca(MunicipioAutorizacaoPesca municipioAutorizacaoPesca, List<MunicipioAutorizacaoPesca> listaMunicipioAutorizacaoPescas) throws SGIException {
		//Um mesmo Municipio não pode estar associado mais de uma vez na lista
		if (listaMunicipioAutorizacaoPescas != null && !listaMunicipioAutorizacaoPescas.isEmpty()) {
			for (MunicipioAutorizacaoPesca obj : listaMunicipioAutorizacaoPescas) {
				if (obj.getMunicipio().equals(municipioAutorizacaoPesca.getMunicipio())) {
					throw new SGIErrorException("Município já associado.");
				}
			}
		}
	}
	
	@Override
	public void validateEmptyListMunicipioAutorizacaoPesca(List<MunicipioAutorizacaoPesca> listaMunicipioAutorizacaoPescas) throws SGIException {
		if (listaMunicipioAutorizacaoPescas == null || listaMunicipioAutorizacaoPescas.isEmpty()) {
			throw new SGIErrorException("É necessario ao menos um município associado.");
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IAutorizacaoAmbientalPescaBO#setDatasAutorizacaoAmbientalPesca(br.gov.ms.imasul.siriema.entity.AutorizacaoAmbientalPesca)
	 */
	@Override
	public void setDatasAutorizacaoAmbientalPesca(AutorizacaoAmbientalPesca autorizacaoAmbientalPesca) throws SGIException {
		if(autorizacaoAmbientalPesca==null)
			return;
		Date dataAtual = new Date();
		if (autorizacaoAmbientalPesca.getId() == null) {
			autorizacaoAmbientalPesca.setDataAutorizacao(dataAtual);
		}
		autorizacaoAmbientalPesca.setDataExpedicao(dataAtual);
		Calendar dataVencimento = Calendar.getInstance();  
		dataVencimento.setTime(dataAtual);
		dataVencimento.add( Calendar.DAY_OF_MONTH , 5 );
		autorizacaoAmbientalPesca.setDataVencimento(dataVencimento.getTime());
		if(autorizacaoAmbientalPesca.getAposentadoIdoso() != null){
			if(autorizacaoAmbientalPesca.getAposentadoIdoso()){
				autorizacaoAmbientalPesca.setDataVencimento(null);
			}
		}
	}
	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IAutorizacaoAmbientalPescaBO#listaAutorizacaoByRequerente(br.gov.ms.imasul.siriema.entity.PessoaFisica)
	 */
	@Override
	public List<AutorizacaoAmbientalPesca> findAllByRequerente(PessoaFisica requerente) throws SGIException {
		if (requerente != null) {
			try {
				return dao.<AutorizacaoAmbientalPesca> runNamedQuery("AutorizacaoAmbientalPesca.findAllByRequerente").setParam("requerente", requerente).getResultList();
			} catch (Exception e) {
				throw new SGIErrorException("Não foi possível efetuar a consulta de autorizações por requerente.");
			}
		}
		return null;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IAutorizacaoAmbientalPescaBO#findValorAutorizacaoByModalidadePeriodo(br.gov.ms.imasul.siriema.entity.ModalidadePeriodo)
	 */
	@Override
	public Double findValorAutorizacaoByModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) throws SGIException {
		if (modalidadePeriodo.getModalidade() != null && modalidadePeriodo.getPeriodoModalidadePesca() != null) {
			ModalidadePeriodo modalidadePeriodoTemp = modalidadePeriodoBO.findById(ModalidadePeriodo.class, modalidadePeriodo.getId());
			if (modalidadePeriodoTemp != null) {
				try {
					return modalidadePeriodoTemp.getQuantidadeUFERMS() * boletoBO.getValorUfermsAtual();
				} catch (ParseException e) {
					throw new SGIErrorException("Falha de conversão. "+e.getMessage());
				}
			} else {
				throw new SGIException("Não foi possivel localizar está modalidade e período.", Level.ERROR);
			}
		} else {
			throw new SGIException("Não foi possivel atualizar o valor da autorização apartir da UFERMS.", Level.ERROR);
		}
	}


	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IAutorizacaoAmbientalPescaBO#findFilteredAutorizacao()
	 */
	@Override
	public List<AutorizacaoAmbientalPesca> findFiltered(Class<AutorizacaoAmbientalPesca> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String sortOrder, String... sortFields) throws ClassNotFoundException {
		StringBuffer sql = new StringBuffer();
		sql.append(" SELECT obj ");
		sql.append(" FROM AutorizacaoAmbientalPesca obj ");

		sql.append(getSqlFiltered(filters));

		for (int i = 0; i < sortFields.length; i++) {
			if (sortFields[i] != null) {
				if (i == 0) { sql.append(" ORDER BY "); }
				else { sql.append(","); }
				sql.append(String.format(" obj.%s %s "
								,sortFields[i]
								,sortOrder
						  ));
			}
		}
		
		TypedQuery<AutorizacaoAmbientalPesca> query = dao.createQuery(sql.toString(), AutorizacaoAmbientalPesca.class, new DefaultPaging());
		query.setFirstResult(startingAt);
		query.setMaxResults(maxPerPage);
		
		setParameterFiltered(query, filters);
		
		return query.getResultList();
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters, Class<AutorizacaoAmbientalPesca> clazz) throws ClassNotFoundException {
		try {
			StringBuffer sql = new StringBuffer();
			sql.append(" SELECT count(obj) ");
			sql.append(" FROM AutorizacaoAmbientalPesca obj ");

			sql.append(getSqlFiltered(filters));
			
			Query query = dao.createQuery(sql.toString());
			
			setParameterFiltered(query, filters);
			
			return (Long) query.getSingleResult();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private String getSqlFiltered(Map<String, Object> filters) {
		List<String> criteria = new ArrayList<String>();
		for (String filtro : filters.keySet()) {
			if (filters.get(filtro) != null) {
				if (filtro.equals("municipio")) {
					criteria.add(" EXISTS(SELECT map FROM MunicipioAutorizacaoPesca map WHERE map.autorizacaoAmbientalPesca = obj AND map.municipio = :municipio) ");
				} else if (filtro.equals("dataAutorizacaoInicio")) {
					criteria.add(" obj.dataAutorizacao >= :dataAutorizacaoInicio ");
				} else if (filtro.equals("dataAutorizacaoFim")) {
					criteria.add(" obj.dataAutorizacao <= :dataAutorizacaoFim ");
				} else {
					criteria.add(String.format(" obj.%s = :%s "
									,filtro
									,filtro.replaceAll("\\W", "")
							  	));
				}
			}
		}
		
		StringBuffer sql = new StringBuffer();
		for (int i = 0; i < criteria.size(); i++) {
			if (i == 0) { sql.append(" WHERE "); }
			else { sql.append(" AND "); }
			sql.append(criteria.get(i));
		}
		return sql.toString();
	}

	private void setParameterFiltered(Query query, Map<String, Object> filters) {
		for (String filtro : filters.keySet()) {
			if (filters.get(filtro) != null) {
				query.setParameter(filtro.replaceAll("\\W", ""), filters.get(filtro));
			}
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IAutorizacaoAmbientalPescaBO#imprimirListaAutorizacaoAmbientalPesca(java.util.List)
	 */
	@Override
	public JasperPrint imprimirListaAutorizacaoAmbientalPesca(String caminhoRelatorio, List<AutorizacaoAmbientalPesca> listAutorizacaoAmbientalPesca) throws SGIException, JRException {
		Map<String,Object> params = new HashMap<String,Object>();
		if (listAutorizacaoAmbientalPesca != null && !listAutorizacaoAmbientalPesca.isEmpty()) {
			return JasperFillManager.fillReport(caminhoRelatorio + "/" + "secpesca_SinteticoAutorizacaoAmbientalPesca.jasper", params, new JRBeanCollectionDataSource(listAutorizacaoAmbientalPesca));
		} else {
			throw new SGIException("Lista autorização ambiental de pesca vazia.", Level.ERROR);
		}
	}
	

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IAutorizacaoAmbientalPescaBO#imprimirAutorizacaoAmbientalPesca(br.gov.ms.imasul.siriema.entity.AutorizacaoAmbientalPesca)
	 */
	@Override
	public JasperPrint imprimirAutorizacaoAmbientalPesca(String caminhoRelatorio, AutorizacaoAmbientalPesca autorizacaoAmbientalPesca, Connection conn) throws SGIException, JRException {
		Map<String,Object> params = new HashMap<String,Object>();
		if (autorizacaoAmbientalPesca != null) {
			try {
				params.put("requerente", autorizacaoAmbientalPesca.getRequerente().getId());
				params.put("id", autorizacaoAmbientalPesca.getId());
				params.put("serverHost", XContext.VariableModule.getVariableByName("SERVER.HOST"));
				
				if(autorizacaoAmbientalPesca.getAposentadoIdoso()){
					return JasperFillManager.fillReport(caminhoRelatorio + "/" + "secpesca_AutorizacaoAmbientalPescaAmadoraAposentadoIdoso.jasper", params, conn);
				}
				return JasperFillManager.fillReport(caminhoRelatorio + "/" + "secpesca_AutorizacaoAmbientalPescaAmadora.jasper", params, conn);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir a autorização");
			}
		} else {
			throw new SGIException("Autorização ambiental pesca obritatória.", Level.ERROR);
		}
	}

	@Override
	public AutorizacaoAmbientalPesca findByCodigoSegurancaSituacao(String codigoSeguranca) throws SGIException {
		if (codigoSeguranca != null && !codigoSeguranca.equals("")) {
			return dao.<AutorizacaoAmbientalPesca> runNamedQuery("AutorizacaoAmbientalPesca.findByCodigoSegurancaSituacao").
					setParam("codigoSeguranca", codigoSeguranca).setParam("situacaoAtiva", SituacaoAutorizacaoPesca.ATIVA).
					getSingleResult();
		} else {
			throw new SGIErrorException("O código informado não pertence a uma Carteira Amadora Válida.");
		}
	}
	
	public String getSecretaria(){
		return secretariaBO.getSecretaria();
	}
	
	@Override
	public JasperPrint imprimirAutorizacaoAmbientalSintetico(String caminhoRelatorio, Map<String, Object> filters, Connection conn) 
			throws SGIException, JRException {
		if (filters != null && !filters.isEmpty()) {
			try {
				
				Map<String,Object> params = gerarParametrosParaRelatoriaDePesca(filters);
				params.put("secretaria", getSecretaria());
				
				return JasperFillManager.fillReport(caminhoRelatorio + "/" + "secpesca_SinteticoAutorizacaoAmbientalPesca.jasper", params, conn);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir as fichas de coleta.");
			}
		} else {
			throw new SGIException("Plano de monitoramento obritatório.", Level.ERROR); 
		}
	}
	
	private Map<String,Object> gerarParametrosParaRelatoriaDePesca(Map<String, Object> filters){
		Map<String,Object> params = new HashMap<String,Object>();
		for (String filtro : filters.keySet()) {
			if (filters.get(filtro) != null) {
				if (filtro.equals("municipio")){
					Municipio mun = (Municipio) filters.get("municipio");
					params.put("municipio_id", mun.getId());
					
				}else if(filtro.equals("modalidadePeriodo")){
					ModalidadePeriodo mod = (ModalidadePeriodo) filters.get("modalidadePeriodo");
					params.put("modalidadePeriodo_id", mod.getId());
				}else if(filtro.equals("situacao")){
					SituacaoAutorizacaoPesca situacao = (SituacaoAutorizacaoPesca) filters.get("situacao");
					params.put("situacao_id", situacao.getId());
				}else if(filtro.equals("requerente")){
					Pessoa pessoa = (Pessoa) filters.get("requerente");
					params.put("requerente_id", pessoa.getId());
					
				}else if(filtro.equals("dataAutorizacaoInicio")){
					String dataInicio = montarDataParaRelatorio((Date)filters.get("dataAutorizacaoInicio"));
					params.put("dataAutorizacaoInicio", dataInicio);
				}else if(filtro.equals("dataAutorizacaoFim")){
					String dataFim = montarDataParaRelatorio((Date)filters.get("dataAutorizacaoFim"));
					params.put("dataAutorizacaoFim", dataFim);
				}
			}
		}
		
		return params;
	}
	
	private String montarDataParaRelatorio(Date data){
		String dataFormatada = "";
		
		GregorianCalendar dataCal = new GregorianCalendar();  
		dataCal.setTime(data);
		dataFormatada = dataCal.get(Calendar.YEAR) + "-" + (dataCal.get(Calendar.MONTH)+1) + "-" + dataCal.get(Calendar.DAY_OF_MONTH);
		
		return dataFormatada;
	}
	
	@Override
	public Boolean isIdoso(PessoaFisica pessoaLogada) {
		if (pessoaLogada.getSexo() != null) {
			switch (pessoaLogada.getSexo()) {
			case MASCULINO:
				return isIdosoMasculino(pessoaLogada);
			case FEMININO:
				return isIdosoFeminino(pessoaLogada);
			}
		}
		return false;
	}
	
	private Boolean isIdosoMasculino(PessoaFisica pessoaLogada) {
		return pessoaLogada.getIdade() >= 65 ? true : false;
	}
	
	private Boolean isIdosoFeminino(PessoaFisica pessoaLogada) {
		return pessoaLogada.getIdade() >= 60 ? true : false;
	}
}
			