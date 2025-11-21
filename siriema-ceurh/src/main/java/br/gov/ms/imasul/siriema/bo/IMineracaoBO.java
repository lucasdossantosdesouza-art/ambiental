package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Mineracao;
import br.gov.ms.imasul.siriema.entity.MineracaoSubstanciaMineral;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IMineracaoBO extends IBaseBO<Mineracao> {

	List<MineracaoSubstanciaMineral> getSubstanciaMinerais(Mineracao model) throws SGIException;

	Mineracao save(Mineracao model, List<MineracaoSubstanciaMineral> list) throws SGIException;

	void deleteSubstanciaMinerais(Mineracao model) throws SGIException;

	
}