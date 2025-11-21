
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.TipoDocumentoReservaLegal;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DocumentoReservaLegalAprovada;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.util.GeoFeatureUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import org.opengis.feature.Feature;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;

/**
 *
 */
@Default
@Stateless(name = "DocumentoReservaLegalAprovadaBO")
@Local(IDocumentoReservaLegalAprovadaBO.class)
public class DocumentoReservaLegalAprovadaBO extends BaseBO<DocumentoReservaLegalAprovada> implements IDocumentoReservaLegalAprovadaBO {
	
	@Inject GeoFeatureUtil geoFeatureUtil;
	
	/**
	 * 
	 */
	@Override
	public List<DocumentoReservaLegalAprovada> findAllByCarSemTermo(CAR model) throws SGIException {
		try {
			return dao.<DocumentoReservaLegalAprovada> runNamedQuery("DocumentoReservaLegalAprovada.findAllByCARSemTermo")
						.setParam("cAR", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro inesperado ao executar uma consulta à base de dados");
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<DocumentoReservaLegalAprovada> findAllByCarComTermo(CAR model) throws SGIException {
		try {
			return dao.<DocumentoReservaLegalAprovada> runNamedQuery("DocumentoReservaLegalAprovada.findAllByCARComTermo")
						.setParam("cAR", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro inesperado ao executar uma consulta à base de dados");
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public DocumentoReservaLegalAprovada save(DocumentoReservaLegalAprovada model, Processo processo) throws SGIException {
		try {
			model = super.save(model);
			processaDocumentoReservaLegalAprovada(model, processo);
			return model;
		} catch (Exception e) {
			logger.error("Ocorreu um erro ao processar a area de reserva legal aprovada.",e);
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Audited
	@Override
	public DocumentoReservaLegalAprovada save(DocumentoReservaLegalAprovada model) throws SGIException {
		try {
			model = super.save(model);
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void validateAddDocumentoReservaLegalAprovada(DocumentoReservaLegalAprovada model,
			List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada) throws SGIException {
		
			for (DocumentoReservaLegalAprovada obj : documentosReservaLegalAprovada) {

				if(obj.getNumero().equals(model.getNumero())){
					throw new SGIWarnException("Não é possível adicionar dois Documentos de Aprovação de Reserva Legal com o mesmo Número.");
				}
			}
	}
	
	private void processaDocumentoReservaLegalAprovada(
			DocumentoReservaLegalAprovada model, Processo processo) throws SGIException{
		try {
			if(model.getTipoDocumentoReservaLegal().equals(TipoDocumentoReservaLegal.TCTC) || 
					model.getTipoDocumentoReservaLegal().equals(TipoDocumentoReservaLegal.TCUC)){
				model.setProcessoTermo(processo);
			} else if(!model.getTipoDocumentoReservaLegal().equals(TipoDocumentoReservaLegal.OUTRO)) {
				if(processo != null && processo.getEmpreendimento().getShapeFileSHP() != null){
					String[] arrayClasse = new String []{model.getTipoDocumentoReservaLegal().getClasse().toString()};
					List<Feature> features = geoFeatureUtil.getFeaturesByProperty(processo.getEmpreendimento().getShapeFileSHP(), "classe", arrayClasse);
					if(features.size() > 0){
						model.setProcessoTermo(processo);
					}
				}
			}
		} catch (SGIException e) {
			model.setProcessoTermo(null);
			throw e;
		} catch (Exception e) {
			model.setProcessoTermo(null);
			throw new SGIErrorException("Ocorreu um erro ao processar a Reserva Legal Aprovada. Tente novamente ou entre em contato com nosso suporte.");
		}
	}
	
	@Override
	public void deleteDocumentoReservaLegalAprovadas(CAR car, DocumentoReservaLegalAprovada model) throws SGIException {
		try {
			car.getDocumentoReservaLegalAprovadas().remove(model);
			dao.delete(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Double getSomaAreaTermoCompensacaoByCAR(CAR model) throws SGIException {
		try {
			return (Double) dao.getEntityManager()
							.createNamedQuery("DocumentoReservaLegalAprovada.SomaAreaCompensadaByCAR")
								.setParameter("car", model)
									.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Audited
	@Override
	public List<DocumentoReservaLegalAprovada> save(List<DocumentoReservaLegalAprovada> list){
		List<DocumentoReservaLegalAprovada> listDocumentoReservaLegalAprovada= new ArrayList<DocumentoReservaLegalAprovada>();
		try {
			for(DocumentoReservaLegalAprovada obj : list){
				listDocumentoReservaLegalAprovada.add(super.save(obj));
			}

			return listDocumentoReservaLegalAprovada;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<DocumentoReservaLegalAprovada> getDocumentoReservaLegalAprovadas(CAR model) throws SGIException {
		try {
			return dao
					.<DocumentoReservaLegalAprovada> runNamedQuery(
							"DocumentoReservaLegalAprovada.findAllByCAR")
					.setParam("cAR", model).getResultList();
		} catch (Exception e) {
			String message = e.getMessage();
			logger.error(message);
			throw new SGIException(message, SGIException.Level.ERROR);
		}
	}

}