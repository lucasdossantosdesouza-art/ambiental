package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.servlet.http.HttpServletRequest;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.domain.StatusDeclaracaoAtividadeIsenta;
import br.gov.ms.imasul.siriema.entity.AtividadeIsentas;
import br.gov.ms.imasul.siriema.entity.DeclaracaoAtividadeIsentas;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.Relatorio;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.FilterOperator;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
@Local(IDeclaracaoAtividadeIsentasBO.class)
@Stateless(name = "DeclaracaoAtividadeLicencaBO")
public class DeclaracaoAtividadeIsentasBO extends BaseBO<DeclaracaoAtividadeIsentas> implements IDeclaracaoAtividadeIsentasBO {
	
	private static final int CURRENT_YEAR = Calendar.getInstance().get(Calendar.YEAR);
	
	@Inject RelatorioBO relatorioBO;
	
	@EJB ISequenciaBO sequenciaBO;
	
	@Override
	public List<DeclaracaoAtividadeIsentas> findAll() {
		try {
			List<DeclaracaoAtividadeIsentas> listDeclaracao = dao.<DeclaracaoAtividadeIsentas> runNamedQuery("DeclaracaoAtividadeIsentas.findAll").getResultList();
			return listDeclaracao; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}		
	}
	
	@Override
	public DeclaracaoAtividadeIsentas findDeclaracaoByCodigoSeguranca(String codigoSeguranca) {
		DeclaracaoAtividadeIsentas declaracao = dao.<DeclaracaoAtividadeIsentas> runNamedQuery("DeclaracaoAtividadeIsentas.findByCodigoSeguranca")
				.setParam("codigoSeguranca", codigoSeguranca).getSingleResult();
		return declaracao;
	}
	
	@Override
	public JasperPrint imprimirDeclaracaoAmbiental(String caminhoRelatorio, String caminhoSubRelatorio, 
			DeclaracaoAtividadeIsentas declaracao, Connection conn) throws SGIException, JRException {
		Map<String,Object> params = new HashMap<String,Object>();
		if (declaracao != null) {
			try {
				Relatorio report = relatorioBO.findByName("Relatório de Declaração de Atividade Isentas");
				params.put("pkDeclaracaoAtividadeIsentas", declaracao.getId().toString());
				params.put("REPORT_PATH", caminhoRelatorio);
                params.put("pkLicenca", declaracao.getAtividadeIsentas().getId());
				params.put("SERVER_NAME", this.getPartePrincipalDaUrlDaRequisicao());
				String fullCaminho = caminhoRelatorio + "/" + report.getFileName().replace(JasperUtil.PREFIX, "");
				return JasperFillManager.fillReport(fullCaminho, params, conn);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir a autorização");
			}
		} else {
			throw new SGIException("Autorização ambiental pesca obritatória.", Level.ERROR);
		}
	}

	@Override
	public DeclaracaoAtividadeIsentas save(DeclaracaoAtividadeIsentas model) {
		
		if(model != null){
			model.setNumero(sequenciaBO.getNextValueWithYear("DeclaracaoAtividadeIsenta.numero", String.valueOf(CURRENT_YEAR), '0', 6));
			model.setStatusDeclaracao(StatusDeclaracaoAtividadeIsenta.EMITIDO);
			model.setCodigoSeguranca(geraCodigoSeguranca());
		}
		model = super.save(model);
		dao.flush();
		dao.refresh(model);
		return model;
	}
	
	@Override
	public String geraCodigoSeguranca(){
		Random r = new Random(System.currentTimeMillis());
		String s = Long.toOctalString(r.nextLong()).substring(0,16);
		return s;
	}
	
	@Override
	public int countFindAllByPessoa(Pessoa pessoa) {
		return findAllByPessoa(pessoa).size();
	}

	@Override
	public List<DeclaracaoAtividadeIsentas> findAllByPessoa(Pessoa pessoa) {
		
		try {
			return dao.<DeclaracaoAtividadeIsentas> runNamedQuery("DeclaracaoAtividadeIsenta.findAllByPessoa")
					.setParam("pessoa", pessoa)
						.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<DeclaracaoAtividadeIsentas> findAllByPessoa(Pessoa pessoa, Integer startingAt, Integer maxPerPage, String sortField, String order){
		
		try {
			
			StringBuffer sql = new StringBuffer();
			sql.append("SELECT dec FROM DeclaracaoAtividadeIsentas dec WHERE dec.pessoa = :pessoa ORDER BY dec.");
			if(sortField != null){
				sql.append(sortField);
			}else{
				sql.append("numero");
			}
			sql.append(" ");
			if(order.equals("ASCENDING")){
				sql.append("ASC");				
			}else{
				sql.append("DESC");
			}
			

			return dao.<DeclaracaoAtividadeIsentas>runQuery(sql.toString()).setFirstResult(startingAt).setMaxResults(maxPerPage).setParam("pessoa", pessoa).getResultList();			
			
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		
	}
	
	@Override
	public List<DeclaracaoAtividadeIsentas> findFilteredDeclaracao(Map<String, Object> filters, StatusDeclaracaoAtividadeIsenta status, String numeroDeclaracao, AtividadeIsentas atividadeIsenta) throws SGIException, ClassNotFoundException {
		List<FilterOperator> filterOperators = FilterOperator.serialize(filters);

		String sql = "Select a from DeclaracaoAtividadeIsentas a Where 1=1";
		
		try {
			for (FilterOperator obj : filterOperators) {
				if (obj.getValue() != null && obj.getValue() != "" ) {
					if (obj.getKey().equals("pessoa.id")) {
						sql += " And a." + obj.getKey() + " = :" + obj.getKeyParam();
					}
						
				}
			}
			
			if(status != null){
				sql += " AND a.statusDeclaracao = :status";
			}
			
			if(numeroDeclaracao != null && !numeroDeclaracao.isEmpty()){
				sql += " AND a.numeroAnual = :numero";
			}
			
			if(atividadeIsenta != null){
				sql += " AND a.atividadeIsentas = :atividadeIsenta";
			}
			
			BaseQuery<DeclaracaoAtividadeIsentas> query = dao.<DeclaracaoAtividadeIsentas> runQuery(sql);
			
			for (FilterOperator obj : filterOperators) {
				if (obj.getValue() != null && obj.getValue() != "" ) {
					query.setParam(obj.getKeyParam(), obj.getValue());
				}
			}
			
			if(status != null){
				query.setParam("status", status);
			}
			
			if(numeroDeclaracao != null && !numeroDeclaracao.isEmpty()){
				query.setParam("numero", numeroDeclaracao);
			}
			
			if(atividadeIsenta != null){
				query.setParam("atividadeIsenta", atividadeIsenta);
			}
			
			return (List<DeclaracaoAtividadeIsentas>) query.getResultList();
			
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override       
	public List<DeclaracaoAtividadeIsentas> findFiltered(Class<DeclaracaoAtividadeIsentas> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		String sql = "SELECT obj FROM DeclaracaoAtividadeIsentas obj Where 3=3 ";

		try {

			sql += getSqlFiltered(filters);
			
			if (orderBy.length > 0) {
				sql += " Order By";

				for (int i = 0; i < orderBy.length; i++) {
					sql += " obj." + orderBy[i] + " " + order;
					if (i < orderBy.length-1) {
						sql += ",";
					}
				}
			}

			TypedQuery<DeclaracaoAtividadeIsentas> query = dao.createQuery(sql, DeclaracaoAtividadeIsentas.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}
	
	private String getSqlFiltered(Map<String, Object> filters) {
		/**
		 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
		 */
		String sql = "";
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("numeroAnual")) {
					sql += " AND obj." + filter.getKey().toString() + " like :numeroAnual"  ;
				}
				 else{
					sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
				}
			}
		}
		return sql;
	}

	private void setParameterFiltered(Map<String, Object> filters,
			Query query) {
		/**
		 *  Itera o HashMap para a definição dos parâmetros.
		 */
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("id")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
				} else if (filter.getKey().toString().equals("numeroAnual")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
				}else{
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
	}

	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<DeclaracaoAtividadeIsentas> clazz) throws ClassNotFoundException {
		try{
			
			String sql = "Select count(obj) from DeclaracaoAtividadeIsentas obj Where 1=1 ";
			
			sql += getSqlFiltered(filters);
			
			Query query = dao.createQuery(sql);
	
			setParameterFiltered(filters, query);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}
	
	@Override
	public JasperPrint imprimirDeclaracaoAtividadeIsenta(String caminhoRelatorio, DeclaracaoAtividadeIsentas declaracao,
			Connection conn) throws SGIException, JRException {
		Map<String,Object> params = new HashMap<String,Object>();
		if (declaracao != null) {
			params.put("pkDeclaracaoAtividadeIsentas", declaracao.getId());
			params.put("pkLicenca", declaracao.getAtividadeIsentas().getId());
			params.put("REPORT_PATH", caminhoRelatorio);
			params.put("SERVER_NAME", this.getPartePrincipalDaUrlDaRequisicao());
			return JasperFillManager.fillReport(caminhoRelatorio + "/" + "DA_AtividadesIsentas.jasper", params, conn);
		} else {
			throw new SGIException("Lista autorização ambiental de pesca vazia.", Level.ERROR);
		}
	}

	private String getPartePrincipalDaUrlDaRequisicao() {
		HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
		String requestUrl = request.getRequestURL().toString().toLowerCase();
		return requestUrl.substring(0, requestUrl.indexOf("gpla"));
	}

}