
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadeImovel;
import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadePessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.List;

@Local
public interface IDocumentoPropriedadeImovelBO extends IBaseBO<DocumentoPropriedadeImovel> {
	
	List<DocumentoPropriedadePessoa> getDocumentoPropriedadePessoas(DocumentoPropriedadeImovel model) throws SGIException;

	List<Pessoa> getPessoas(DocumentoPropriedadeImovel model) throws SGIException;
	
	DocumentoPropriedadeImovel save(DocumentoPropriedadeImovel model,
		List<DocumentoPropriedadePessoa> documentoPropriedadePessoas) throws SGIException;

	public List<DocumentoPropriedadeImovel> save(List<DocumentoPropriedadeImovel> list);

	public List<DocumentoPropriedadeImovel> findAllByCAR(CAR car) throws SGIException;

	List<DocumentoPropriedadeImovel> getDocumentoPropriedadeImoveis(
			CAR model) throws SGIException;

	DocumentoPropriedadeImovel saveDocumentoPropriedadePessoas(DocumentoPropriedadeImovel model,
		List<DocumentoPropriedadePessoa> documentoPropriedadePessoas) throws SGIException;

}
			