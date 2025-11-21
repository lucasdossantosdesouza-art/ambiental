package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.TipoTermo;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ITermoApreensaoParalisacaoBO extends IBaseBO<TermoApreensaoParalisacao> {
	
	public List<BemApreendido> getBemApreendidos(TermoApreensaoParalisacao model) throws SGIException;

	public List<AnimalSoltura> getAnimalSoltura(TermoApreensaoParalisacao model) throws SGIException;

	public TermoApreensaoParalisacao saveTermoSoltura(TermoApreensaoParalisacao model,
													  List<AnimalSoltura> animalSolturaList) throws SGIException;

	public TermoApreensaoParalisacao save(TermoApreensaoParalisacao model,
		List<BemApreendido> bemApreendidos) throws SGIException;

	List<TermoApreensaoParalisacao> findAll() throws SGIException;

	List<TermoApreensaoParalisacao> findAllByTermoPai(Integer termoPaiId) throws SGIException;

	List<TermoApreensaoParalisacao> findAllByTipoTermo(TipoTermo tipoTermoApreensao, AutoInfracao autoInfracaoId) throws SGIException;

	List<TermoApreensaoParalisacao> findAllAutoInfracao(AutoInfracao autoInfracao) throws SGIException;

	List<AutoInfracao> autoCompleteByAutoInfracao(String numero)
			throws SGIException, Exception;
	
	List<TermoApreensaoParalisacao> findFiltered(
			Class<TermoApreensaoParalisacao> clazz, Map<String, Object> filters)
			throws SGIException;
	
}
			