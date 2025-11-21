
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadeImovel;
import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadePessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Default
@Stateless(name = "DocumentoPropriedadeImovelBO")
@Local(IDocumentoPropriedadeImovelBO.class)
public class DocumentoPropriedadeImovelBO extends BaseBO<DocumentoPropriedadeImovel> implements IDocumentoPropriedadeImovelBO {

	@Override
	public List<DocumentoPropriedadePessoa> getDocumentoPropriedadePessoas(DocumentoPropriedadeImovel model) throws SGIException {
		try {
			return dao.<DocumentoPropriedadePessoa> runNamedQuery("DocumentoPropriedadePessoa.findAllByDocumentoPropriedadeImovel")
					.setParam("documentoPropriedadeImovel", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Pessoa> getPessoas(DocumentoPropriedadeImovel model) throws SGIException {
		try {
			List<Pessoa> pairs = new ArrayList<Pessoa>();
			for (DocumentoPropriedadePessoa item : getDocumentoPropriedadePessoas(model)) {
				pairs.add(item.getPessoa());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void deleteDocumentoPropriedadePessoas(DocumentoPropriedadeImovel model) throws SGIException {
		try {
			dao.deleteCollection(model, DocumentoPropriedadePessoa.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getDocumentoPropriedadePessoas().clear();
	}

	/**
	 *
	 */
	@Audited
	@Override
	public DocumentoPropriedadeImovel saveDocumentoPropriedadePessoas(DocumentoPropriedadeImovel model,
																	  List<DocumentoPropriedadePessoa> documentoPropriedadePessoas) throws SGIException {
		try {
			if (model.getDocumentoPropriedadePessoas().isEmpty()) {
				throw new SGIErrorException("É necessário informar pelo menos um requerente na lista de proprietários.");
			}

			model.getDocumentoPropriedadePessoas().removeAll(documentoPropriedadePessoas);

			for(DocumentoPropriedadePessoa propriedadePessoa : documentoPropriedadePessoas){

				dao.delete(propriedadePessoa);
			}

			for (DocumentoPropriedadePessoa item : model.getDocumentoPropriedadePessoas()) {
				if(!item.isExcluido()) {
					item.setDocumentoPropriedadeImovel(model);
				}
			}

			save(model);

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void insertDocumentoPropriedadePessoas(DocumentoPropriedadeImovel model, List<DocumentoPropriedadePessoa> list) throws SGIException {
		deleteDocumentoPropriedadePessoas(model);

		HashMap<DocumentoPropriedadePessoa, Integer> mapDocumentoPropriedadePessoas = new HashMap<DocumentoPropriedadePessoa, Integer>();

		for (DocumentoPropriedadePessoa item : list) {
			item.setDocumentoPropriedadeImovel(model);
			mapDocumentoPropriedadePessoas.put(item, null);
		}
		model.getDocumentoPropriedadePessoas().addAll(new ArrayList<DocumentoPropriedadePessoa>(mapDocumentoPropriedadePessoas.keySet()));

		if (model.getDocumentoPropriedadePessoas().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}


	@Audited
	@Override
	public DocumentoPropriedadeImovel save(DocumentoPropriedadeImovel model,
										   List<DocumentoPropriedadePessoa> documentoPropriedadePessoas) throws SGIException {
		try {
			model = super.save(model);

			insertDocumentoPropriedadePessoas(model, documentoPropriedadePessoas);

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Audited
	@Override
	public List<DocumentoPropriedadeImovel> save(List<DocumentoPropriedadeImovel> list){
		List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel= new ArrayList<DocumentoPropriedadeImovel>();
		try {
			for(DocumentoPropriedadeImovel obj : list){
				listDocumentoPropriedadeImovel.add(super.save(obj));
			}

			return listDocumentoPropriedadeImovel;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<DocumentoPropriedadeImovel> findAllByCAR(CAR car) throws SGIException {
		try {
			return dao.<DocumentoPropriedadeImovel> runNamedQuery(
					"DocumentoPropriedadeImovel.findAllByCAR")
					.setParam("cAR", car).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}


	@Override
	public List<DocumentoPropriedadeImovel> getDocumentoPropriedadeImoveis(
			CAR model) throws SGIException {
		try {
			return dao
					.<DocumentoPropriedadeImovel> runNamedQuery(
							"DocumentoPropriedadeImovel.findAllByCAR")
					.setParam("cAR", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

}
			