
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.DocumentoTipoArquivo;
import br.gov.ms.imasul.siriema.entity.ReferenciaDocumento;
import br.gov.ms.imasul.siriema.entity.TipoArquivo;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.FilterOperator;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/**
 *
 */
@Default
@Stateless(name = "DocumentoBO")
@Local(IDocumentoBO.class)
public class DocumentoBO extends BaseBO<Documento> implements IDocumentoBO {
	
	private static final String PROPERTIES_FILEPATH = "META-INF/modelodocumento.properties";
	
	/**
	 * 
	 */
	@Override
	public List<DocumentoTipoArquivo> getDocumentoTipoArquivos(Documento model) throws SGIException {
		try {
			return dao.<DocumentoTipoArquivo> runNamedQuery("DocumentoTipoArquivo.findAllByDocumento")
						.setParam("documento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<TipoArquivo> getTipoArquivos(Documento model) throws SGIException {
		try {
			List<TipoArquivo> pairs = new ArrayList<TipoArquivo>();
			for (DocumentoTipoArquivo item : getDocumentoTipoArquivos(model)) {
				pairs.add(item.getTipoArquivo());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteDocumentoTipoArquivos(Documento model) throws SGIException {
		try {
			dao.deleteCollection(model, DocumentoTipoArquivo.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getDocumentoTipoArquivos().clear();
	}

	/**
	 * 
	 */
	private void insertDocumentoTipoArquivos(Documento model, List<DocumentoTipoArquivo> list) throws SGIException {
		deleteDocumentoTipoArquivos(model);

		for (DocumentoTipoArquivo item : list) {
			item.setDocumento(model);
	        if (!model.getDocumentoTipoArquivos().contains(item)) {
	        	model.getDocumentoTipoArquivos().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public Documento save(Documento model, 
		List<DocumentoTipoArquivo> documentoTipoArquivos) throws SGIException {
		try {
			model = super.save(model);
			
			insertDocumentoTipoArquivos(model, documentoTipoArquivos);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<DocumentoReferente> getDocumentoReferentePorDocumento(
			Documento documento) {
		List<ReferenciaDocumento> referenciaDocumentos = dao.<ReferenciaDocumento> runNamedQuery("ReferenciaDocumento.findAllByDocumento").
			setParam("documento", documento).getResultList();
		
		ArrayList<DocumentoReferente> documentos = new ArrayList<>();
		
		for(ReferenciaDocumento ref : referenciaDocumentos){
			documentos.add(ref.getDocumentoReferente());
		}
		
		return documentos;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Documento> findFilteredDocumento(Map<String, Object> filters) throws SGIException,
			ClassNotFoundException {
		
		List<FilterOperator> filterOperators = FilterOperator.serialize(filters);
		
		String sql = "SELECT d FROM Documento d WHERE 1=1 ";
		
		for (FilterOperator obj : filterOperators) {
			if (obj.getValue() != null && obj.getValue() != "" ) {
				if (obj.getKey().equals("listReferencias")) {
					List<DocumentoReferente> listaReferencias = (List<DocumentoReferente>) obj.getValue();
					for(int i = 0; i < listaReferencias.size(); i++){
						if(i == 0){
							sql += " AND (";
						} else {
							sql += " OR ";
						}
						sql += " EXISTS(SELECT r"+i+" FROM ReferenciaDocumento r"+i+" WHERE r"+i+".documento = d AND r"+i+".documentoReferente = :referencia"+i+" ) ";
						if (i == listaReferencias.size() -1) {
							sql += " ) ";
						}
					}
				} else {
					sql += " AND d." + obj.getKey() + " " + obj.getOperator().getSimbol() + " :" + obj.getKeyParam();
				}
			}
		}

		TypedQuery<Documento> query = dao.createQuery(sql, Documento.class, new DefaultPaging());
		
		for (FilterOperator obj : filterOperators) {
			if(obj.getValue() != null && obj.getValue() != "" ){
				if(obj.getKey().equals("listReferencias")){
					List<DocumentoReferente> listaReferencias = (List<DocumentoReferente>) obj.getValue();
					for(int i = 0; i < listaReferencias.size(); i++){
						query.setParameter("referencia"+i, listaReferencias.get(i));
					}
				}
				else {
					query.setParameter(obj.getKeyParam(), obj.getValue());
				}
			}
		}
		
		return query.getResultList();
	}
	
	@Override
	public List<Documento> findFiltered(Class<Documento> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {	
		try {
			String sql = "SELECT obj FROM Documento obj WHERE 1=1";
			
			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			
			sql += getSqlFiltered(filters);
			
			sql += " ORDER BY obj.nome DESC";

			TypedQuery<Documento> query = dao.createQuery(sql, Documento.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters, Class<Documento> clazz) throws ClassNotFoundException {

		try {
			String sql = "SELECT count(obj) FROM Documento obj WHERE 1=1";
			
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
				
				String attName = filter.getKey();
				String paramName = ":"+attName.replace(".", "");
				
				if (attName.equals("documentoReferente")) {
					sql += " AND EXISTS (SELECT rd FROM ReferenciaDocumento rd WHERE rd.documento = obj AND rd."+attName+" IN "+paramName+")";
				} else {
					sql += " AND obj."+attName+" LIKE "+paramName;
				}
			}
		}
		return sql;
	}
	
	private void setParameterFiltered(Map<String, Object> filters, Query query) {	
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				
				String attName = filter.getKey();
				String paramName = attName.replace(".", "");
				Object value = filter.getValue();
				
				if(attName.equals("nome") || attName.equals("descricao")) {
					query.setParameter(paramName, "%"+value+"%");
				} else {
					query.setParameter(paramName, value);
				}
			}
		}
	}

	@Override
	public List<Documento> getDocumentosRequeridosPessoa() throws SGIException {
		List<Documento> documentosPessoa = new ArrayList<>();

		documentosPessoa.addAll(getDocumentoByRequeridoPFAndDocumentoReferente());
		documentosPessoa.addAll(getDocumentoByRequeridoPJAndDocumentoReferente());

		return documentosPessoa;
	}
	
	@Override
	public List<Documento> getDocumentosRequeridosPF() throws SGIException {
		try {
			List<ReferenciaDocumento> listReferenciaDocumento =  dao.<ReferenciaDocumento> runNamedQuery("ReferenciaDocumento.findDocumentoByDocumentoReferenteAndRequeridoPF")
					.setParam("documentoReferente", DocumentoReferente.PESSOA)
					.setParam("requeridoPF", true)
					.getResultList();
			
			List<Documento> documentos = new ArrayList<Documento>();
			
			for(ReferenciaDocumento referenciaDocumento : listReferenciaDocumento){
				documentos.add(referenciaDocumento.getDocumento());
			}
			
			return documentos;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<Documento> getDocumentosRequeridosPJ() throws SGIException {
		try {
			List<ReferenciaDocumento> listReferenciaDocumento =  dao.<ReferenciaDocumento> runNamedQuery("ReferenciaDocumento.findDocumentoByDocumentoReferenteAndRequeridoPJ")
					.setParam("documentoReferente", DocumentoReferente.PESSOA)
					.setParam("requeridoPJ", true)
					.getResultList();
			
			List<Documento> documentos = new ArrayList<Documento>();
			
			for(ReferenciaDocumento referenciaDocumento : listReferenciaDocumento){
				documentos.add(referenciaDocumento.getDocumento());
			}
			
			return documentos;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * Recupera o documento a partir da propriedade em modulodocumento.properties
	 */
	@Override
	public Documento findByProperty(String property) {
		try {
			return dao.<Documento> runNamedQuery("Documento.findOneByNome")
						.setParam("nome", getProperty(property)).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * Recupera o documento a partir da propriedade em modulodocumento.properties
	 */
	@Override
	public Documento findByCodigo(String property) {
		try {
			return dao.<Documento> runNamedQuery("Documento.findOneByCodigo")
					.setParam("codigoDocumento", property).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private String getProperty(String property) {
		try {
			InputStream fileInput = this.getClass().getClassLoader().getResourceAsStream(PROPERTIES_FILEPATH);

			Properties properties = new Properties();
			properties.load(fileInput);
			
			return properties.getProperty(property);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return null;
	}
	
	/**
	 * 
	 */
	@Override
	public List<Documento> getDocumentoByRequeridoPFAndDocumentoReferente() throws SGIException {
		try {
			return dao.<Documento> runNamedQuery("Documento.findAllByRequeridoPFAndDocumentoReferente")
						.setParam("documentoReferente", DocumentoReferente.PESSOA).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<Documento> getDocumentoByRequeridoPJAndDocumentoReferente() throws SGIException {
		try {
			return dao.<Documento> runNamedQuery("Documento.findAllByRequeridoPJAndDocumentoReferente")
					.setParam("documentoReferente", DocumentoReferente.PESSOA).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	
	public List<Documento> getDocumentosProcessos() throws SGIException {
		try {
			List<Documento> documentos = dao.<Documento> runNamedQuery("Documento.findAllByDocumentoReferenteOrderedByDocumentoNome")
							.setParam("documentoReferente", 
							DocumentoReferente.PROCESSO).getResultList();
			
			return documentos;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
}
			