package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.InformacaoComplementar;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
/**
 *
 */
@Local
public interface IInformacaoComplementarBO extends IBaseBO<InformacaoComplementar> {
	
	public List<InformacaoComplementar> getOrderedList() throws SGIException;

	List<InformacaoComplementar> findAllByNomeAndAproximacao(String nome,
			Aproximacao aproximacao) throws SGIException;
	
}