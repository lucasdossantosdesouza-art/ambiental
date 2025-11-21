
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ComprovanteDispensaDocumento;
import br.gov.ms.imasul.siriema.entity.DispensaDocumento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.util.List;

/**
 *
 */
@Default
@Stateless(name = "DispensaDocumentoBO")
@Local(IDispensaDocumentoBO.class)
public class DispensaDocumentoBO extends BaseBO<DispensaDocumento> implements IDispensaDocumentoBO {

	
	/**
	 * 
	 */
	@Override
	public List<ComprovanteDispensaDocumento> getComprovanteDispensaDocumentos(DispensaDocumento model) throws SGIException {
		try {
			return dao.<ComprovanteDispensaDocumento> runNamedQuery("ComprovanteDispensaDocumento.findAllByDispensaDocumento")
						.setParam("dispensaDocumento", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	private void deleteComprovanteDispensaDocumentos(DispensaDocumento model) throws SGIException {
		try {
			dao.deleteCollection(model, ComprovanteDispensaDocumento.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		model.getComprovanteDispensaDocumentos().clear();
	}

	/**
	 * 
	 */
	private void insertComprovanteDispensaDocumentos(DispensaDocumento model, List<ComprovanteDispensaDocumento> list) throws SGIException {
		deleteComprovanteDispensaDocumentos(model);

		for (ComprovanteDispensaDocumento item : list) {
			item.setDispensaDocumento(model);
	        if (!model.getComprovanteDispensaDocumentos().contains(item)) {
	        	model.getComprovanteDispensaDocumentos().add(item);
	        }
		}
		if (model.getComprovanteDispensaDocumentos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public DispensaDocumento save(DispensaDocumento model, 
		List<ComprovanteDispensaDocumento> comprovanteDispensaDocumentos) throws SGIException {
		try {
			model = super.save(model);
			
			insertComprovanteDispensaDocumentos(model, comprovanteDispensaDocumentos);
    	
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public DispensaDocumento getDispensaDocumentos(CAR model) throws SGIException {
		try {
			return dao
					.<DispensaDocumento> runNamedQuery(
							"DispensaDocumento.findAllByCAR")
					.setParam("cAR", model).getSingleResult();
		} catch (Exception e) {
			String message = e.getMessage();
			logger.error(message);
			throw new SGIErrorException(message);
		}
	}
	
}
			